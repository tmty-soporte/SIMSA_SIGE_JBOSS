package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LecturesDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.RutasDO;
import com.tecmty.db.bean.RutasVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.MonitorLecturasForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.math.BigDecimal;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import org.json.simple.JSONObject;


public class MonitorLecturasAction extends ActionBase{
    
    private static Log log = LogFactory.getLog(MonitorLecturasAction.class);
    
    /**This is the main action called from the Struts framework.
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                    HttpServletRequest request, HttpServletResponse response, 
                    Pager pager) throws IOException, ServletException, 
                                        SCAException {
        MonitorLecturasForm clForm= (MonitorLecturasForm)form;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        String sRet = "success";
        if("cagarSubRuta".equals(clForm.getAxn())){
            try{
                List lTmp = new ArrayList();
                List lParams = new ArrayList();
                lParams.add(new Long(clForm.getSubsistema()));
                lParams.add(new Long(clForm.getSector()));
                for (Iterator i = 
                     DataAccessObject.select("SELECT DISTINCT SUBROUTE_ID FROM ROUTES\n" + 
                     "WHERE SUB_ID=? AND ROUTE_ID=? ORDER BY SUBROUTE_ID", lParams, null,new ConnectorVO()).iterator(); 
                     i.hasNext(); ) {
                    String rdrId = 
                        Long.toString(((Double)((HashMap)i.next()).get("SUBROUTE_ID")).longValue());
                    lTmp.add(new ComboBean(rdrId, rdrId));
                }
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("subRutas", (Object)lTmp);
                
                lTmp = new ArrayList();
                for (Iterator i = 
                     DataAccessObject.select("\"select ccc_period from cat_commercial_calendar " +
                     "where sub_id = ? and sec_id = ? and sysdate > ccc_read order by ccc_period asc\n"
                     , lParams, null,new ConnectorVO()).iterator(); 
                     i.hasNext(); ) {
                    String periodno = 
                        Long.toString(((Double)((HashMap)i.next()).get("CCC_PERIOD")).longValue());
                    lTmp.add(new ComboBean(periodno, periodno));
                }
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("periodos", (Object)lTmp);
                clForm.setAxn("");
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }else if ("consulta".equals(clForm.getAxn())) {
            // Verificar que se hayan elegido opciones en los combos. No es obligatorio el periodo.
            String sub = clForm.getSubsistema();
            String sec = clForm.getSector();
            String subruta = clForm.getSubRuta();
            String period = clForm.getPeriodo();
            String start_latitude = "", start_longitude = "", start_zoom = "";
            try{
                 // Debes cargar la posicion inicial de la ruta solicitada
                List lParams = new ArrayList();
                lParams.add(new Long(sub));
                lParams.add(new Long(sec));
                for(Iterator i = DataAccessObject.select("" +
                "select START_LATITUDE, START_LONGITUDE, START_ZOOM from sub_x_sec where sub_id = ? and sec_id = ?",lParams,null,new ConnectorVO()).iterator();
                i.hasNext();){
                    Object tmp = i.next();
                    start_latitude = (String)((HashMap)tmp).get("START_LATITUDE");
                    start_longitude = (String)((HashMap)tmp).get("START_LONGITUDE");
                    start_zoom = (String)((HashMap)tmp).get("START_ZOOM");
                }
                 // Deberas de cargar la ruta "oficial" primero "Etiquetas Azules"
                List base_route = new ArrayList();
                lParams.add(new Long(subruta));
                
                String latLngBlue = "'";
                String sGeoJsonBlue = "{\n" + 
                "       \"type\": \"FeatureCollection\",\n" + 
                "       \"name\": \"json_monitoreoLec\",\n" + 
                "       \"crs\": {\n" + 
                "               \"type\": \"name\",\n" + 
                "               \"properties\": {\n" + 
                "                       \"name\": \"urn:ogc:def:crs:OGC:1.3:CRS84\"\n" + 
                "               }\n" + 
                "       },\n" + 
                "       \"features\":  [";
                long cont = 1;
                for(Iterator i = DataAccessObject.select(
                    "select orden.order_id,lt.geolatitude,lt.geolongitude,orden.acc_id,lt.lot_id,\n" + 
                    "cln_name||' '||cln_lname_1||' '||cln_lname_2 client_name,rte_description,\n" + 
                    "ind_description,lt.lot_street, lt.lot_street_num, lt.lot_zip_code\n" + 
                    "from \n" + 
                    "(\n" +
                    "SELECT LEVEL ORDER_ID ,R.ACC_ID, R.SUB_ID, route_id, R.ACC_ID_NEXT_ROUTE, R.SUBROUTE_ID \n" + 
                    "          FROM (\n" + 
                    "                 SELECT * FROM ROUTES \n" + 
                    "                WHERE 1=1 AND ROUTES.SUB_ID= ? AND ROUTE_ID= ? \n" + 
                    "                )   R      \n" + 
                    "         WHERE 1=1\n" + 
                    "    START WITH R.ACC_ID IS NULL CONNECT BY R.ACC_ID = PRIOR R.ACC_ID_NEXT_ROUTE" +
                    ") orden \n" + 
                    "left join accounts acc on (orden.acc_id=acc.acc_id)\n" +
                    "left join lots lt on acc.lot_id = lt.lot_id\n" + 
                    "left join clients cl on acc.CLN_ID = cl.CLN_ID\n" + 
                    "left join cat_rates cr on acc.RTE_ID = cr.RTE_ID\n" + 
                    "left join cat_industries ci on (acc.rte_id = ci.RTE_ID and acc.IND_ID = ci.IND_ID)\n" + 
                    "where geolatitude is not null and geolongitude is not null AND SUBROUTE_ID= ? \n" + 
                    "order by order_id",
                    lParams,null,new ConnectorVO()).iterator(); i.hasNext();){
                    Object tmp = i.next();
                    
                    String latitud="",longitud="",cuenta="",orden="",lote="",calle="",nombre="",tarifa="",giro="",numero_calle ="",codigopostal = "";
                    if(((HashMap)tmp).get("GEOLATITUDE") != null) latitud = (String)((HashMap)tmp).get("GEOLATITUDE");
                    if(((HashMap)tmp).get("GEOLONGITUDE") != null) longitud = (String)((HashMap)tmp).get("GEOLONGITUDE");
                    if(((HashMap)tmp).get("ORDER_ID") != null) orden = Long.toString(((Double)((HashMap)tmp).get("ORDER_ID")).longValue());
                    if(cont == 1) {((HashMap)tmp).put("POSITION","1");cont++;}else{((HashMap)tmp).put("POSITION","2");}
                    if(((HashMap)tmp).get("ACC_ID") != null) cuenta = Long.toString(((Double)((HashMap)tmp).get("ACC_ID")).longValue());
                    if(((HashMap)tmp).get("LOT_ID") != null) lote = Long.toString(((Double)((HashMap)tmp).get("LOT_ID")).longValue());
                    if(((HashMap)tmp).get("CLIENT_NAME") != null) nombre = (String)((HashMap)tmp).get("CLIENT_NAME");
                    if(((HashMap)tmp).get("RTE_DESCRIPTION") != null) tarifa = (String)((HashMap)tmp).get("RTE_DESCRIPTION");
                    if(((HashMap)tmp).get("IND_DESCRIPTION") != null) giro = (String)((HashMap)tmp).get("IND_DESCRIPTION");
                    if(((HashMap)tmp).get("LOT_STREET") != null) calle = (String)((HashMap)tmp).get("LOT_STREET");
                    if(((HashMap)tmp).get("LOT_STREET_NUM") != null) numero_calle = Long.toString(((Double)((HashMap)tmp).get("LOT_STREET_NUM")).longValue());
                    if(((HashMap)tmp).get("LOT_ZIP_CODE") != null) codigopostal = (String)((HashMap)tmp).get("LOT_ZIP_CODE");
                    
                    LotesVO tmpLot = new LotesVO();
                    tmpLot.setGeolatitude(latitud);
                    tmpLot.setGeolongitude(longitud);
                    tmpLot.setOrderId(Long.parseLong(orden));
                    tmpLot.setAccId(Long.parseLong(cuenta));
                    tmpLot.setLotId(Long.parseLong(lote));
                    tmpLot.setClnName(nombre);
                    tmpLot.setRteDescription(tarifa);
                    tmpLot.setIndDescription(giro);
                    tmpLot.setLotStreet(calle);
                    tmpLot.setLotStreetNum(Long.parseLong(numero_calle==""?"0":numero_calle));
                    tmpLot.setLotZipCode(codigopostal);
                    base_route.add(tmpLot);
                    
                    JSONObject resultJSON = new JSONObject();
                    resultJSON.put( "", tmp);
                    
                    String geoJSONTmp = resultJSON.toJSONString();
                    String geoJSON = geoJSONTmp.substring(4, geoJSONTmp.length()-1);
                    
                    sGeoJsonBlue += "{\n" + 
                    "                   \"type\": \"Feature\",\n" + 
                    "                   \"properties\": " + geoJSON + ",\n" + 
                    "                   \"geometry\": {\n" + 
                    "                           \"type\": \"Point\",\n" + 
                    "                           \"coordinates\": ["+longitud+","+latitud+"]\n" + 
                    "                   }" +
                    "}\n";
                    
                    if ( i.hasNext() == false){
                        sGeoJsonBlue += "  ]\n" + 
                        "    }";
                    } else {
                        sGeoJsonBlue += ",\n";
                    }
                    
                    latLngBlue += longitud + "," + latitud;
                    
                     if(i.hasNext()==false){
                         latLngBlue += "'";
                     }else{
                         latLngBlue += ":";
                     }
                }
                
                // Cargar las lecturas del periodo solicitado "Etiquetas Rojos"
                 String latLngRed = "'";
                 String sGeoJsonRed = "{\n" + 
                 "       \"type\": \"FeatureCollection\",\n" + 
                 "       \"name\": \"json_monitoreoLec\",\n" + 
                 "       \"crs\": {\n" + 
                 "               \"type\": \"name\",\n" + 
                 "               \"properties\": {\n" + 
                 "                       \"name\": \"urn:ogc:def:crs:OGC:1.3:CRS84\"\n" + 
                 "               }\n" + 
                 "       },\n" + 
                 "       \"features\": [";
                 
                List lect_route = new ArrayList();
                lParams.add(2, new Long(period));
                cont = 1;
                for(Iterator i = DataAccessObject.select(
                    "select orden.order_id,lect_geolatitude,lect_geolongitude,orden.acc_id,\n" + 
                    "''||nvl(L.LECT_LECTURE,'') LECT_LECTURE,orden.sub_id,orden.route_id,anm_description from \n" + 
                    "(\n" +
                    " SELECT LEVEL ORDER_ID ,R.ACC_ID, R.SUB_ID, route_id, R.ACC_ID_NEXT_ROUTE, R.SUBROUTE_ID \n" + 
                    "          FROM (\n" + 
                    "                 SELECT * FROM ROUTES \n" + 
                    "                WHERE 1=1 AND ROUTES.SUB_ID= ? AND ROUTE_ID= ? \n" + 
                    "                )   R      \n" + 
                    "         WHERE 1=1\n" + 
                    "    START WITH R.ACC_ID IS NULL CONNECT BY R.ACC_ID = PRIOR R.ACC_ID_NEXT_ROUTE" + 
                    ") orden \n" + 
                    "left join lectures L on (L.ACC_ID=orden.acc_id and ccal_id= ? )\n" + 
                    "left join cat_anomalies can on L.anm_id = can.anm_id\n" +
                    "where lect_geolatitude is not null and lect_geolongitude is not null AND SUBROUTE_ID= ? \n" + 
                    "order by order_id",
                    lParams,null,new ConnectorVO()).iterator(); i.hasNext();){
                    Object tmp = i.next();
                    String latitud="",longitud="",cuenta="",lectura="",anomalia="",orden="";
                    Timestamp fechahora = null;
                    if(((HashMap)tmp).get("LECT_GEOLATITUDE") != null) latitud = ((Double)((HashMap)tmp).get("LECT_GEOLATITUDE")).toString();
                    if(((HashMap)tmp).get("LECT_GEOLONGITUDE") != null) longitud = ((Double)((HashMap)tmp).get("LECT_GEOLONGITUDE")).toString();
                    if(cont == 1) {((HashMap)tmp).put("POSITION","1");cont++;}else{((HashMap)tmp).put("POSITION","2");}
                    if(((HashMap)tmp).get("ACC_ID") != null) cuenta = Long.toString(((Double)((HashMap)tmp).get("ACC_ID")).longValue());
                    if(((HashMap)tmp).get("ACC_ID") != null) orden = Long.toString(((Double)((HashMap)tmp).get("ORDER_ID")).longValue());
                    if(((HashMap)tmp).get("LECT_LECTURE") != null) lectura = (String)((HashMap)tmp).get("LECT_LECTURE");
                    if(((HashMap)tmp).get("ANM_DESCRIPTION") != null) anomalia = (String)((HashMap)tmp).get("ANM_DESCRIPTION");
                    //if(((HashMap)tmp).get("CREATED_DATETIME") != null) fechahora = (Timestamp)((HashMap)tmp).get("CREATED_DATETIME");
                    LecturesVO tmpLect = new LecturesVO();
                    tmpLect.setOrderId(Long.parseLong(orden));
                    tmpLect.setLectGeolatitude(new BigDecimal(latitud==""?"0":latitud));
                    tmpLect.setLectGeolongitude(new BigDecimal(longitud==""?"0":longitud));
                    tmpLect.setAccId(Long.parseLong(cuenta));
                    tmpLect.setLectLecture(new Double(lectura==""?"0":lectura).doubleValue());
                    tmpLect.setAnmDescription(anomalia);
                    /*if(fechahora!=null)
                        tmpLect.setCreatedDatetime(fechahora);*/
                    lect_route.add(tmpLect);
                    
                    JSONObject resultJSON = new JSONObject();
                    resultJSON.put("", tmp);
                    
                    String geoJSONTmp = resultJSON.toJSONString();
                    String geoJSON = geoJSONTmp.substring(4, geoJSONTmp.length()-1);
                    
                    sGeoJsonRed += "{\n" + 
                    "                   \"type\": \"Feature\",\n" + 
                    "                   \"properties\": " + geoJSON + ",\n" + 
                    "                   \"geometry\": {\n" + 
                    "                           \"type\": \"Point\",\n" + 
                    "                           \"coordinates\": ["+longitud+","+latitud+"]\n" + 
                    "                   }" +
                    "}\n";
                    
                    if(i.hasNext()==false){
                        sGeoJsonRed += "  ]\n" + 
                    "    }";
                    }else{
                        sGeoJsonRed += ",\n";
                    }
                    
                    
                    latLngRed += longitud + "," + latitud;
                    
                     if(i.hasNext()==false){
                         latLngRed += "'";
                     }else{
                         latLngRed += ":";
                     }
                }
                
                if(base_route.size()>0){
                    request.setAttribute("rutaBase",base_route);
                    request.setAttribute("geojsonBlue",sGeoJsonBlue);
                    request.setAttribute("latLngBlue",latLngBlue);
                }else{
                    request.setAttribute("sinRutaBase","OK");
                    request.setAttribute("geojsonBlue","'NO_RESULT'");
                    request.setAttribute("latLngBlue","'NO_RESULT'");
                }
                if(lect_route.size()>0){
                    request.setAttribute("rutaLeida",lect_route);
                    request.setAttribute("geojsonRed",sGeoJsonRed);
                    request.setAttribute("latLngRed",latLngRed);
                }else{
                    request.setAttribute("sinRutaLeida","OK");
                    request.setAttribute("geojsonRed","'NO_RESULT'");
                    request.setAttribute("latLngRed","'NO_RESULT'");
                }
                clForm.setStartLatitude(start_latitude);
                clForm.setStartLongitude(start_longitude);
                clForm.setStartZoom(start_zoom);
                
                request.setAttribute("loadMap","OK");
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }else if("backToMenu".equals(clForm.getAxn())){
            sRet="menu";
            clForm.setAxn("");
        }
        
        return sRet;
    }
    
    protected RutasVO buildFilterForFindRoutes(FormBase form) {
        MonitorLecturasForm forma = (MonitorLecturasForm)form;
        String sTmp = null;
        RutasVO doRow = new RutasVO();
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setRouteId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubRuta()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setSubRouteId(Long.parseLong(sTmp));
        return doRow;
    }
    
    protected LecturesDO buildFilterForFindLectures(FormBase form) {
        MonitorLecturasForm forma = (MonitorLecturasForm)form;
        String sTmp = null;
        LecturesDO doRow = new LecturesDO();
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPeriodo()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setComercialCal(sTmp);
        return doRow;
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("subsistemaGR") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistemaGR", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresGR") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectoresGR", (Object)lTmp);
            }
            if (sesion.getAttribute("subRutas") == null) {
                List lTmp = new ArrayList();
                for (Iterator i = 
                     DataAccessObject.select("SELECT RDR_ID FROM READERS", 
                                             null, null, null, 
                                             new ConnectorVO()).iterator(); 
                     i.hasNext(); ) {
                    String rdrId = 
                        Long.toString(((Double)((HashMap)i.next()).get("RDR_ID")).longValue());
                    lTmp.add(new ComboBean(rdrId, rdrId));
                }
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("subRutas", (Object)lTmp);
            }
            if (sesion.getAttribute("periodos") == null) {
                List lTmp = new ArrayList();
                for (Iterator i = 
                     DataAccessObject.select("select distinct(ccal_id) ccc_period \n" + 
                     "from lectures \n" + 
                     "where 1=1\n" + 
                     "order by ccc_period desc", 
                                             null, null, null, new ConnectorVO()).iterator(); i.hasNext(); ) {
                    String periodno = (String)((HashMap)i.next()).get("CCC_PERIOD");
                    lTmp.add(new ComboBean(periodno, periodno));
                }
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("periodos", (Object)lTmp);
            }
            if (sesion.getAttribute("lecturistas") == null) {
                List lTmp = FacturacionMngr.getLecturistas();
                sesion.setAttribute("lecturistas", (Object)lTmp);
            }
            if (sesion.getAttribute("banderaRutas") == null){
                String bool = "";
                for (Iterator i = 
                     DataAccessObject.select("SELECT VALUE FROM GENERAL_PARAMETERS\n" + 
                                             "WHERE 1 = 1 \n" + 
                                             "AND NAME = 'FLAG_ROUTES'", 
                                             null, null, null, new ConnectorVO()).iterator(); i.hasNext(); ) {
                    bool = (String)((HashMap)i.next()).get("VALUE");
                }
                sesion.setAttribute("banderaRutas", bool);
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }


    protected void do2form4edit(DataObject sourceDO, FormBase targetForm) {
    }

    protected DataObject edit(DataObject doFilter, Connection conGlobal) {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) {
        return null;
    }

    protected int insert(DataObject doRow, Connection conGlobal) {
        return 0;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) {
        return 0;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {
        return null;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int delete(RutasDO doFilter, Connection conGlobal) throws SCAException {

        return 0;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) {
        return Collections.EMPTY_LIST;
    }

    protected List find(DataObject doFilter, Connection conGlobal) {
        List lRet = null;

        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {

        return null;
    }    
    /*private static Date getDateForm(FormBase form){
        MonitorLecturasForm forma = (MonitorLecturasForm)form;
        String sTmp;
        Date dRet = null;
        if ((sTmp = forma.getFecha()) != null && sTmp.length() != 0) {

            try {
                dRet = Constants.DATE_FORMAT.parse(sTmp);
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        }
        return dRet;
    }*/
}

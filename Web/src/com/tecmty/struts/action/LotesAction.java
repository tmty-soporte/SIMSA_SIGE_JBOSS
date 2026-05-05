package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.CatResidentialZoneDO;
import com.tecmty.db.bean.CatResidentialZoneVO;
import com.tecmty.db.bean.CatTipoCalleDO;
import com.tecmty.db.bean.CatTipoDeInteriorDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.RutasVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.CatTowersDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.CatConceptsDAO;
import com.tecmty.db.dao.CatResidentialZoneDAO;
import com.tecmty.db.dao.CatSectorxResidentialZoneDAO;
import com.tecmty.db.dao.CatTipoCalleDAO;
import com.tecmty.db.dao.CatTipoDeInteriorDAO;
import com.tecmty.db.dao.LotesDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LotesForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import org.json.simple.JSONObject;


public class LotesAction extends ActionBase {
    private static Log log = LogFactory.getLog(LotesAction.class);

    /**Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * self.insert: Abre la página de Alta de Lote
     * findSubSec: Localiza los sectores y subsistemas asociados a una colonia
     * self.edit: Abre la página de Actualización de Lote y carga en la página el lote que se desea modificar.
     * self.update: Actualiza el lote.
     * find: Actualiza el Pager y realiza una busqueda.
     * insertLote: Inserta en la tabla de lotes.
     * cancelar	: Encargado de regresarte a la pantalla principal
     * 
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @param pager el objeto Pager que contiene el conjunto de datos a mostrar
     * @return
     * @throws IOException
     * @throws ServletException
     * @throws com.tecmty.SCAException
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        boolean isAjax = false;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;


        if ("self.insert".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            LotesForm lotForm = (LotesForm)forma;
            lotForm.setLotCircuitNum(null);
            lotForm.setCiudad4e(null);
            lotForm.setSubsistema4e(null);
            lotForm.setSector4e(null);
            lotForm.setManzana4e(null);
            lotForm.setLote4e(null);
            lotForm.setFraccion4e(null);
            lotForm.setCircHidraulico4e(null);
            lotForm.setCalle4e(null);
            lotForm.setNumExt4e(null);
            lotForm.setNumInt4e(null);
            lotForm.setCodigoPostal4e(null);
            lotForm.setNumCatastral4e(null);
            lotForm.setSubsistema4e(null);
            lotForm.setSector4e(null);
            lotForm.setTipoCalle4e(null);
            lotForm.setTipoInt4e(null);
            lotForm.setOrientacion4e(null);
            lotForm.setEstatus4e(null);
            lotForm.setColonia4e(null);
            HttpSession sesion = request.getSession();
            sesion.setAttribute("altaact", "0");
            
            sRet = "altalote";
        }
        
        if ("self.update".equals(forma.getAxn())) {
            LotesForm lotForm = (LotesForm)forma;
            /////
            LotesVO filterTmp = new LotesVO();
            LotesVO lotTmp = new LotesVO();
            filterTmp.setLotId(Long.parseLong(lotForm.getLotId4e()));
            try {
                lotTmp = LotesDAO.getLotesRow(filterTmp);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            /////
            HttpSession sesion = request.getSession();
            long cta = Long.parseLong(lotForm.getLotId4e());
            String estado = null;
            try {
                estado = LotesDAO.getEstatusLote(cta);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            if (estado != null) { //hay una cuenta asociada

                LotesDO doTmp = (LotesDO)buildRowForUpdate(forma, request);
                if (doTmp.getLotStatus().equals(Constants.INACTIV)) {
                    request.setAttribute("estadoLote", "estado");
                    sRet = "altalote";
                } else {
                    LotesDO doRow = (LotesDO)buildRowForUpdate(forma, request);
                    try {
                        long lotId = 
                            LotesDAO.getLotId(doRow.getSubId(), doRow.getSecId(), 
                                              doRow.getLotBlock(), 
                                              doRow.getLotLot(), 
                                              doRow.getLotFraction());
                        if (lotId > 0 && 
                            lotId != Long.parseLong(lotForm.getLotId4e())) {
                            request.setAttribute("lotes.loteexistente", 
                                                 Constants.LOTES_LOCALIZACION_EXISTENTE);
                            forma.setAxn("findSubSec");
                            sRet = "altalote";
                        } else {
                            /////////////////
                            ActionErrors aes = getErrors(request);
                            Connection con = null;
                            try {
                                con = 
        DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                                if (doRow.getLotIntNum() == null) {
                                    UpdateLotIntNum(doRow.getLotId(), con);
                                }
                                if (doRow.getCitId() == 0) {
                                    UpdateCitId(doRow.getLotId(), con);
                                }
                                update(doRow, 
                                       buildFilterForUpdate(forma, request), 
                                       con);

                                long accId = 
                                    Long.parseLong(sesion.getAttribute("lote.accview").toString());
                                if ((lotTmp.getSubId() != doRow.getSubId()) || 
                                    (lotTmp.getSecId() != doRow.getSecId()) && 
                                    accId > 0) {
                                    List lTmp = LotesDAO.getAccInRoutes(accId);
                                    RutasVO voTmp = new RutasVO();
                                    if (lTmp != 
                                        null) { //tenemos que hacer modificaciones en Routes
                                        voTmp = (RutasVO)lTmp.get(0);
                                        if (voTmp.getAccId() > 0 && 
                                            voTmp.getAccIdNextRoute() > 0 && 
                                            voTmp.getAccId1() == 0 && 
                                            voTmp.getAccIdNextRoute1() > 0) {
                                            //1er caso: La cuenta esta al inicio de la lista ligada
                                            LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                                        voTmp.getAccIdNextRoute(), 
                                                                        voTmp.getAccId1(), 
                                                                        voTmp.getAccIdNextRoute1(), 
                                                                        voTmp.getSubId(), 
                                                                        voTmp.getRouteId(), 
                                                                        voTmp.getSubRouteId(), 
                                                                        1, 
                                                                        con);
                                        } else {
                                            if (voTmp.getAccId() > 0 && 
                                                voTmp.getAccIdNextRoute() == 
                                                0 && voTmp.getAccId1() > 0 && 
                                                voTmp.getAccIdNextRoute1() > 
                                                0) {
                                                //2do caso: La cuenta esta al final de la lista ligada
                                                LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                                            voTmp.getAccIdNextRoute(), 
                                                                            voTmp.getAccId1(), 
                                                                            voTmp.getAccIdNextRoute1(), 
                                                                            voTmp.getSubId(), 
                                                                            voTmp.getRouteId(), 
                                                                            voTmp.getSubRouteId(), 
                                                                            2, 
                                                                            con);
                                            } else {
                                                if (voTmp.getAccId() > 0 && 
                                                    voTmp.getAccIdNextRoute() > 
                                                    0 && 
                                                    voTmp.getAccId1() > 0 && 
                                                    voTmp.getAccIdNextRoute1() > 
                                                    0) {
                                                    //3er caso: La cuenta esta en medio de la lista ligada
                                                    LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                                                voTmp.getAccIdNextRoute(), 
                                                                                voTmp.getAccId1(), 
                                                                                voTmp.getAccIdNextRoute1(), 
                                                                                voTmp.getSubId(), 
                                                                                voTmp.getRouteId(), 
                                                                                voTmp.getSubRouteId(), 
                                                                                3, 
                                                                                con);
                                                } else {
                                                    if (voTmp.getAccId() > 0 && 
                                                        voTmp.getAccIdNextRoute() == 
                                                        0 && 
                                                        voTmp.getAccId1() == 
                                                        0 && 
                                                        voTmp.getAccIdNextRoute1() > 
                                                        0) {
                                                        //4to caso: Solamente existe una cuenta asignada para un sub_id - route_id dentro de routes (caso muy extraño que pase)
                                                        LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                                                    voTmp.getAccIdNextRoute(), 
                                                                                    voTmp.getAccId1(), 
                                                                                    voTmp.getAccIdNextRoute1(), 
                                                                                    voTmp.getSubId(), 
                                                                                    voTmp.getRouteId(), 
                                                                                    voTmp.getSubRouteId(), 
                                                                                    4, 
                                                                                    con);
                                                    }
                                                }
                                            }

                                        }
                                    }
                                }
                                sRet = "find";
                                forma.setAxn(null);
                                con.commit();
                            } catch (SQLException e) {
                                log.error("ERRROR " + e.getMessage());
                                sRet = "altalote";
                                aes.add("lotes.insercionerror", 
                                        new ActionMessage("lotes.insercionerror"));
                                saveErrors(request, aes);
                                request.setAttribute("lotes.insercionerror", 
                                                     "OK");
                                try {
                                    con.rollback();
                                } catch (SQLException f) {
                                    log.error(f.getMessage());
                                }
                            } finally {
                                try {
                                    if (con != null)
                                        con.close();
                                } catch (SQLException e) {
                                    log.error(e.getMessage());
                                }
                            }
                            /////////////////
                        }

                    } catch (SQLException e) {
                        throw new SCAException(e);
                    }

                }
            } else {
                LotesDO doRow = (LotesDO)buildRowForUpdate(forma, request);
                try {
                    long lotId = 
                        LotesDAO.getLotId(doRow.getSubId(), doRow.getSecId(), 
                                          doRow.getLotBlock(), 
                                          doRow.getLotLot(), 
                                          doRow.getLotFraction());
                    if (lotId > 0 && 
                        lotId != Long.parseLong(lotForm.getLotId4e())) {
                        request.setAttribute("lotes.loteexistente", 
                                             Constants.LOTES_LOCALIZACION_EXISTENTE);
                        forma.setAxn("findSubSec");
                        sRet = "altalote";
                    } else {
                        //////////////
                        ActionErrors aes = getErrors(request);
                        Connection con = null;
                        try {
                            con = 
        DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                            if (doRow.getLotIntNum() == null) {
                                UpdateLotIntNum(doRow.getLotId(), con);
                            }
                            if (doRow.getCitId() == 0) {
                                UpdateCitId(doRow.getLotId(), con);
                            }
                            update(doRow, buildFilterForUpdate(forma, request), 
                                   con);

                            long accId = 
                                Long.parseLong(sesion.getAttribute("lote.accview").toString());
                            if ((lotTmp.getSubId() != doRow.getSubId()) || 
                                (lotTmp.getSecId() != doRow.getSecId()) && 
                                accId > 0) {
                                List lTmp = LotesDAO.getAccInRoutes(accId);
                                RutasVO voTmp = new RutasVO();
                                if (lTmp != 
                                    null) { //tenemos que hacer modificaciones en Routes
                                    voTmp = (RutasVO)lTmp.get(0);
                                    if (voTmp.getAccId() > 0 && 
                                        voTmp.getAccIdNextRoute() > 0 && 
                                        voTmp.getAccId1() == 0 && 
                                        voTmp.getAccIdNextRoute1() > 0) {
                                        //1er caso: La cuenta esta al inicio de la lista ligada
                                        LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                                    voTmp.getAccIdNextRoute(), 
                                                                    voTmp.getAccId1(), 
                                                                    voTmp.getAccIdNextRoute1(), 
                                                                    voTmp.getSubId(), 
                                                                    voTmp.getRouteId(), 
                                                                    voTmp.getSubRouteId(), 
                                                                    1, con);
                                    } else {
                                        if (voTmp.getAccId() > 0 && 
                                            voTmp.getAccIdNextRoute() == 0 && 
                                            voTmp.getAccId1() > 0 && 
                                            voTmp.getAccIdNextRoute1() > 0) {
                                            //2do caso: La cuenta esta al final de la lista ligada
                                            LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                                        voTmp.getAccIdNextRoute(), 
                                                                        voTmp.getAccId1(), 
                                                                        voTmp.getAccIdNextRoute1(), 
                                                                        voTmp.getSubId(), 
                                                                        voTmp.getRouteId(), 
                                                                        voTmp.getSubRouteId(), 
                                                                        2, 
                                                                        con);
                                        } else {
                                            if (voTmp.getAccId() > 0 && 
                                                voTmp.getAccIdNextRoute() > 
                                                0 && voTmp.getAccId1() > 0 && 
                                                voTmp.getAccIdNextRoute1() > 
                                                0) {
                                                //3er caso: La cuenta esta en medio de la lista ligada
                                                LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                                            voTmp.getAccIdNextRoute(), 
                                                                            voTmp.getAccId1(), 
                                                                            voTmp.getAccIdNextRoute1(), 
                                                                            voTmp.getSubId(), 
                                                                            voTmp.getRouteId(), 
                                                                            voTmp.getSubRouteId(), 
                                                                            3, 
                                                                            con);
                                            } else {
                                                if (voTmp.getAccId() > 0 && 
                                                    voTmp.getAccIdNextRoute() == 
                                                    0 && 
                                                    voTmp.getAccId1() == 0 && 
                                                    voTmp.getAccIdNextRoute1() > 
                                                    0) {
                                                    //4to caso: Solamente existe una cuenta asignada para un sub_id - route_id dentro de routes (caso muy extraño que pase)
                                                    LotesDAO.deleteUpdateRoutes(voTmp.getAccId(), 
                                                                                voTmp.getAccIdNextRoute(), 
                                                                                voTmp.getAccId1(), 
                                                                                voTmp.getAccIdNextRoute1(), 
                                                                                voTmp.getSubId(), 
                                                                                voTmp.getRouteId(), 
                                                                                voTmp.getSubRouteId(), 
                                                                                4, 
                                                                                con);
                                                }
                                            }
                                        }

                                    }
                                }
                            }
                            sRet = "find";
                            forma.setAxn(null);
                            con.commit();
                        } catch (SQLException e) {
                            log.error("ERRROR " + e.getMessage());
                            sRet = "altalote";
                            aes.add("lotes.insercionerror", 
                                    new ActionMessage("lotes.insercionerror"));
                            saveErrors(request, aes);
                            request.setAttribute("lotes.insercionerror", "OK");
                            //request.setAttribute("otroscargos.error","No se pudo finalizar el proceso, favor de volver a intentarlo, si vuelve a ocurrir favor de comunicarlo al administrador del sistema");
                            try {
                                con.rollback();
                            } catch (SQLException f) {
                                log.error(f.getMessage());
                            }
                        } finally {
                            try {
                                if (con != null)
                                    con.close();
                            } catch (SQLException e) {
                                log.error(e.getMessage());
                            }
                        }
                        //////////////
                    }

                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            }

        }
        if ("insertLote".equals(forma.getAxn())) {
            LotesDO doRow = (LotesDO)buildRowForInsert(forma, request);
            long lotId = 0;
            int iRet = 0;
            try {
                lotId = 
                        LotesDAO.getLotId(doRow.getSubId(), doRow.getSecId(), doRow.getLotBlock(), 
                                          doRow.getLotLot(), 
                                          doRow.getLotFraction());
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            if (lotId == 
                0) { //el numero de localización a insertar no existe por lo tanto procedemos a agregarlo
                iRet = insertLote(doRow, null, request);
                if (iRet == 0){
                    sRet = "altalote";
                    forma.setAxn("findSubSec");
                }                    
                else{
                    sRet = "find";
                    forma.setAxn(null);
                }
            } else { //si no el numero de localizacion ya existe y mandamos el alerta
                request.setAttribute("lotes.loteexistente", 
                                     Constants.LOTES_LOCALIZACION_EXISTENTE);
                                     
                forma.setAxn("findSubSec");
                sRet = "altaLote";
            }

        } 
        if("axnajax".equals(forma.getAxn())) {
            sRet = "ajax";
            forma.setAxn("findTower");
            isAjax = true;
        }
        if ("findTower".equals(forma.getAxn())) {
            LotesForm lotForm = (LotesForm)forma;
            
            try{
            JSONObject resultJSON = new JSONObject();
                                if(Integer.parseInt(lotForm.getColonia()) == -1 ){
                               
                                    List lTmp = CatSectorxResidentialZoneDAO.getAllTowersAjax(null);
                                    resultJSON.put( "Cantidad", "TODO");
                                    resultJSON.put( "hashMap", lTmp);
                                    request.setAttribute( "resultado" , resultJSON.toJSONString() );
                                }
                                else if(Integer.parseInt(lotForm.getColonia()) > 0){
                                List lTmp = CatSectorxResidentialZoneDAO.getTowersAjax(Long.parseLong(lotForm.getColonia()));    
                                resultJSON.put( "hashMap", lTmp);
                                
                                request.setAttribute( "resultado" , resultJSON.toJSONString() );
                                }
            }catch (Exception e) {
                log.debug("Error buscar: " + e.getMessage());
            }
           
        }
        if ("findSubSec".equals(forma.getAxn())) {
            LotesForm lotForm = (LotesForm)forma;
            HttpSession sesion = request.getSession();
            try {
                if ((lotForm.getColonia4e() != null)) {
                    String codigoPostal = CatResidentialZoneDAO.getCodigoPostal(lotForm.getColonia4e());
                    lotForm.setCodigoPostal4e(codigoPostal);
                    List lSubSec = CatSectorxResidentialZoneDAO.getSubsistemaSector(Long.parseLong(lotForm.getColonia4e()));
                    if(lSubSec.size() > 0){
                        SubsystemDO doOrder = new SubsystemDO();
                        doOrder.setSubId(0);
                        List lSubTmp = new ArrayList();
                        List lSecTmp = new ArrayList();
                        long subActual = ((SubsystemDO)((List)lSubSec.get(0)).get(0)).getSubId();
                        long secActual = ((SectorsDO)((List)lSubSec.get(0)).get(1)).getSecId();
                        for(int i = 0;i < lSubSec.size();i++){
                            SubsystemDO subsystem = (SubsystemDO)((List)lSubSec.get(i)).get(0);
                            SectorsDO sector = (SectorsDO)((List)lSubSec.get(i)).get(1);
                            if(i == 0){
                               lSubTmp.add(subsystem);
                            }else{
                                SubsystemDO subsystemTmp = (SubsystemDO)((List)lSubSec.get(i-1)).get(0);
                                if(subsystem.getSubId() != subsystemTmp.getSubId()){
                                    lSubTmp.add(subsystem);
                                }
                            }
                            if(subsystem.getSubId() == subActual){
                                lSecTmp.add(sector);
                            }
                            
                        }
                        sesion.setAttribute("lotes.SUBSISTEMAALTA", (Object)lSubTmp);
                        sesion.setAttribute("lotes.SECTORALTA", (Object)lSecTmp);
                        lotForm.setSubsistema4e(Long.toString(subActual));
                        lotForm.setSector4e(Long.toString(secActual));
                    }
                    List lTowers = CatSectorxResidentialZoneDAO.getTowersXRzn(Long.parseLong(lotForm.getColonia4e()));
                    if(lTowers.size() > 0){
                        CatTowersDO doOrder = new CatTowersDO();
                        doOrder.setToId(0);
                        List lTowerTmp = new ArrayList();
                        for(int i = 0;i < lTowers.size();i++){
                            CatTowersDO tower = (CatTowersDO)((List)lTowers.get(i)).get(0);
                            if(i == 0){
                               lTowerTmp.add(tower);
                            }else{
                                CatTowersDO towerTmp = (CatTowersDO)((List)lTowers.get(i-1)).get(0);
                                if(tower.getToId() != towerTmp.getToId()){
                                    lTowerTmp.add(tower);
                                }
                            }
                            
                        }
                        CatTowersDO doTowerTmp = new CatTowersDO();
                        doTowerTmp.setToId(-1);
                        doTowerTmp.setToName("");
                        lTowerTmp.add(0, doTowerTmp);
                        sesion.setAttribute("lotes.TO_ID", (Object)lTowerTmp);
                    }
                }
            } catch (SCAException e) {
                throw new SCAException(e);
            }

            sRet = "altalote";
        }
        if ("findSectors".equals(forma.getAxn())) {
            LotesForm lotForm = (LotesForm)forma;
            HttpSession sesion = request.getSession();
            try {
                if ((lotForm.getColonia4e() != null)) {
                    List lSubSec = CatSectorxResidentialZoneDAO.getSubsistemaSector(Long.parseLong(lotForm.getColonia4e()));
                    if(lSubSec.size() > 0){
                        SubsystemDO doOrder = new SubsystemDO();
                        doOrder.setSubId(0);
                        List lSubTmp = new ArrayList();
                        List lSecTmp = new ArrayList();
                        for(int i = 0;i < lSubSec.size();i++){
                            SubsystemDO subsystem = (SubsystemDO)((List)lSubSec.get(i)).get(0);
                            SectorsDO sector = (SectorsDO)((List)lSubSec.get(i)).get(1);
                            if(i == 0){
                               lSubTmp.add(subsystem);
                            }else{
                                SubsystemDO subsystemTmp = (SubsystemDO)((List)lSubSec.get(i-1)).get(0);
                                if(subsystem.getSubId() != subsystemTmp.getSubId()){
                                    lSubTmp.add(subsystem);
                                }
                            }
                            if(subsystem.getSubId() == Long.parseLong(lotForm.getSubsistema4e())){
                                lSecTmp.add(sector);
                            }
                            
                        }
                        sesion.setAttribute("lotes.SUBSISTEMAALTA", (Object)lSubTmp);
                        sesion.setAttribute("lotes.SECTORALTA", (Object)lSecTmp);
                        lotForm.setSector4e(Long.toString(((SectorsDO)lSecTmp.get(0)).getSecId()));
                    }
                    List lTowers = CatSectorxResidentialZoneDAO.getTowersXRzn(Long.parseLong(lotForm.getColonia4e()));
                    if(lTowers.size() > 0){
                        CatTowersDO doOrder = new CatTowersDO();
                        doOrder.setToId(0);
                        List lTowerTmp = new ArrayList();
                        for(int i = 0;i < lTowers.size();i++){
                            CatTowersDO tower = (CatTowersDO)((List)lTowers.get(i)).get(0);
                            if(i == 0){
                               lTowerTmp.add(tower);
                            }else{
                                CatTowersDO towerTmp = (CatTowersDO)((List)lTowers.get(i-1)).get(0);
                                if(tower.getToId() != towerTmp.getToId()){
                                    lTowerTmp.add(tower);
                                }
                            }
                            
                        }
                        CatTowersDO doTowerTmp = new CatTowersDO();
                        doTowerTmp.setToId(-1);
                        doTowerTmp.setToName("");
                        lTowerTmp.add(0, doTowerTmp);
                        sesion.setAttribute("lotes.TO_ID", (Object)lTowerTmp);
                    }
                }
            } catch (SCAException e) {
                throw new SCAException(e);
            }
            sRet = "altalote";
        }
        if ("self.edit".equals(forma.getAxn())) {

            LotesForm lotForm = (LotesForm)forma;
            String[] cbid = forma.getCbId();
            String sTmp = cbid[0];
            request.setAttribute("lotesview", LotesDAO.getLote(sTmp));
            LotesVO voTmp = LotesDAO.getLote(sTmp);
            HttpSession sesion = request.getSession();
            sesion.setAttribute("lote.accview", new Long(voTmp.getAccId()));
            sTmp = sTmp.substring(8, sTmp.length() - 1);
            lotForm.setLotId4e(sTmp);
            do2form4edit((DataObject)request.getAttribute("lotesview"), forma);
            try {
                if ((lotForm.getColonia4e() != null)) {
                    List lSubSec = CatSectorxResidentialZoneDAO.getSubsistemaSector(Long.parseLong(lotForm.getColonia4e()));
                    if(lSubSec.size() > 0){
                        SubsystemDO doOrder = new SubsystemDO();
                        doOrder.setSubId(0);
                        List lSubTmp = new ArrayList();
                        List lSecTmp = new ArrayList();
                        for(int i = 0;i < lSubSec.size();i++){
                            SubsystemDO subsystem = (SubsystemDO)((List)lSubSec.get(i)).get(0);
                            SectorsDO sector = (SectorsDO)((List)lSubSec.get(i)).get(1);
                            if(i == 0){
                               lSubTmp.add(subsystem);
                            }else{
                                SubsystemDO subsystemTmp = (SubsystemDO)((List)lSubSec.get(i-1)).get(0);
                                if(subsystem.getSubId() != subsystemTmp.getSubId()){
                                    lSubTmp.add(subsystem);
                                }
                            }
                            if(subsystem.getSubId() == Long.parseLong(lotForm.getSubsistema4e())){
                                lSecTmp.add(sector);
                            }
                            
                        }
                        sesion.setAttribute("lotes.SUBSISTEMAALTA", (Object)lSubTmp);
                        sesion.setAttribute("lotes.SECTORALTA", (Object)lSecTmp);
                    }
                    List lTowers = CatSectorxResidentialZoneDAO.getTowersXRzn(Long.parseLong(lotForm.getColonia4e()));
                    if(lTowers.size() > 0){
                        CatTowersDO doOrder = new CatTowersDO();
                        doOrder.setToId(0);
                        List lTowerTmp = new ArrayList();
                        for(int i = 0;i < lTowers.size();i++){
                            CatTowersDO tower = (CatTowersDO)((List)lTowers.get(i)).get(0);
                            if(i == 0){
                               lTowerTmp.add(tower);
                            }else{
                                CatTowersDO towerTmp = (CatTowersDO)((List)lTowers.get(i-1)).get(0);
                                if(tower.getToId() != towerTmp.getToId()){
                                    lTowerTmp.add(tower);
                                }
                            }
                            
                        }
                        CatTowersDO doTowerTmp = new CatTowersDO();
                        doTowerTmp.setToId(-1);
                        doTowerTmp.setToName("");
                        lTowerTmp.add(0, doTowerTmp);
                        sesion.setAttribute("lotes.TO_ID", (Object)lTowerTmp);
                    }
                }
            } catch (SCAException e) {
                throw new SCAException(e);
            }
            sesion.setAttribute("altaact", "1");
            forma.setAxn("insert");
            sRet = "altalote";
        }
               
        if ("cancelar".equals(forma.getAxn())) {
            forma.setAxn("");
            pager.setPager(null);
            pager.setPageSize(1);
            forma.reset(mapping, request);
            sRet = "success";
        }
        if ("find".equals(sRet)) {
            List regs = find(buildFilterForFindAfterUpdate(forma), null);
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }


        return sRet;
    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    /**Es la función encargada de Insertar un registro en la tabla de lotes
     * @param doRow es el objeto que contiene la informacion que se va a insertar
     * @param conGlobal
     * @return regresa un 1 si se realizó la inserción si no regresa un 0
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepción
     */
    private int insertLote(DataObject doRow, Connection conGlobal, 
                           HttpServletRequest request) throws SCAException {
        ActionErrors aes = getErrors(request);
        int iRet = 0;
        try {
            iRet = LotesDAO.insert((LotesDO)doRow, conGlobal);
        } catch (SQLException e) {
            aes.add("lotes.insercionerror", 
                    new ActionMessage("lotes.insercionerror"));
            saveErrors(request, aes);
            request.setAttribute("lotes.insercionerror", "OK");
            log.error(e.getMessage());
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    /**Es la funcion encargada de Actualizar un registro en la base de datos
     * @param doRow Es el objeto que contiene la informacion que se va a actualizar
     * @param doFilter Es el objeto que contiene el filtrado que se va a realizar
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException Si algun dato viene incorrecto, se manda una excepción
     */
    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
LotesDAO.update((LotesDO)doRow, (LotesDO)doFilter, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());

        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)LotesDAO.select((LotesDO)doFilter, (LotesDO)null, 
                                                conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    /**Es la función que se encarga de buscar un lote deseado
     * @param doFilter Es el objeto que contiene el filtrado que se va a realizar
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = 
LotesDAO.getSelectLotes(doFilter, "L.LAST_UPDATE_DATETIME DESC");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    /**Es la funcion que se encarga de construir un registro para insertar
     * @param form Es el objeto mediante el cual se toman los datos que se van a insertar
     * @param request
     * @return regresa un objeto del tipo DataObject que contiene los datos que se van a insertar
     */
    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        LotesForm forma = (LotesForm)form;
        LotesDO doRow = new LotesDO();

        long lTmp = 0;
        String sTmp = null;

        if ((sTmp = forma.getBetweenStreets4e()) != null && sTmp.length() != 0){
            doRow.setBetweenStreets(sTmp);
        }
        if ((sTmp = forma.getManzana4e()) != null && sTmp.length() != 0) {
            doRow.setLotBlock(sTmp);
        }
        if ((sTmp = forma.getLote4e()) != null && sTmp.length() != 0) {
            lTmp = forma.getLote4e().length();
            doRow.setLotLot(sTmp);
        }
        if ((sTmp = forma.getFraccion4e()) != null && sTmp.length() != 0) {
            lTmp = forma.getFraccion4e().length();
            if (lTmp == 1)
                sTmp = "0" + sTmp;
            doRow.setLotFraction(sTmp);
        }
        if ((sTmp = forma.getCircHidraulico4e()) != null && sTmp.length() != 0)
            doRow.setLotCircuitNum(Long.parseLong(sTmp));
        if ((sTmp = forma.getTipoCalle4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSttId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCalle4e()) != null && sTmp.length() != 0)
            doRow.setLotStreet(sTmp);
        if ((sTmp = forma.getNumExt4e()) != null && sTmp.length() != 0)
            doRow.setLotStreetNum(Long.parseLong(sTmp));
        if ((sTmp = forma.getTipoInt4e()) != null && sTmp.length() != 0 && 
            !"-1".equals(sTmp))
            doRow.setCitId(Long.parseLong(sTmp));
        if ((sTmp = forma.getNumInt4e()) != null && sTmp.length() != 0)
            doRow.setLotIntNum(sTmp);
        if ((sTmp = forma.getOrientacion4e()) != null && sTmp.length() != 0)
            doRow.setLotOrient(sTmp);
        if ((sTmp = forma.getCodigoPostal4e()) != null && sTmp.length() != 0)
            doRow.setLotZipCode(sTmp);
        if ((sTmp = forma.getNumCatastral4e()) != null && sTmp.length() != 0)
            doRow.setLotCatNum(sTmp);
        if ((sTmp = forma.getColonia4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubsistema4e()) != null && sTmp.trim().length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector4e()) != null && sTmp.trim().length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getEstatus4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setLotStatus(sTmp);
        if ((sTmp = forma.getCiudad4e()) != null && sTmp.length() != 0)
            doRow.setLotCity(sTmp);
        if ((sTmp = forma.getLotCircuitNum()) != null && sTmp.length() != 0) {
            lTmp = forma.getLotCircuitNum().length();
            doRow.setLotCircuitNum(Long.parseLong(sTmp));
            System.out.println("valor:"+ forma.getLotCircuitNum());
        }
        if ((sTmp = forma.getTorre()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))  {
            lTmp = forma.getTorre().length();
            doRow.setToId(Long.parseLong(sTmp));
        }

        Date userNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        doRow.setLastUpdateDateTime(userNow);
        doRow.setCreatedDateTime(userNow);
        doRow.setCreatedUser(user.getUserId());
        doRow.setLastUpdateUser(user.getUserId());

        return doRow;
    }

    /**Es la funcion que se encarga de construir un registro con los datos que se van a actualizar
     * @param form Es el objeto que contiene los datos que se van a tomar para su actualizacion
     * @param request
     * @return regresa un objeto del tipo DataObject con el registro que se va a actualizar
     */
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        LotesForm forma = (LotesForm)form;
        LotesDO doRow = new LotesDO();

        UserSession user = getUser(request);
        String sTmp = null;

        doRow.setBetweenStreets(forma.getBetweenStreets4e());
        if ((sTmp = forma.getLotId4e()) != null && sTmp.length() != 0)
            doRow.setLotId(Long.parseLong(sTmp));
        if ((sTmp = forma.getManzana4e()) != null && sTmp.length() != 0) {
            doRow.setLotBlock(sTmp);
        }
        if ((sTmp = forma.getLote4e()) != null && sTmp.length() != 0) {
            doRow.setLotLot(sTmp);
        }
        if ((sTmp = forma.getFraccion4e()) != null && sTmp.length() != 0) {
            doRow.setLotFraction(sTmp);
        }
        if ((sTmp = forma.getLotCircuitNum()) != null && sTmp.length() != 0)
            doRow.setLotCircuitNum(Long.parseLong(sTmp));
        if ((sTmp = forma.getTipoCalle4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSttId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCalle4e()) != null && sTmp.length() != 0)
            doRow.setLotStreet(sTmp);
        if ((sTmp = forma.getNumExt4e()) != null && sTmp.length() != 0)
            doRow.setLotStreetNum(Long.parseLong(sTmp));
        if ((sTmp = forma.getTipoInt4e()) != null && sTmp.length() != 0 && 
            !"-1".equals(sTmp))
            doRow.setCitId(Long.parseLong(sTmp));
        if ((sTmp = forma.getNumInt4e()) != null && sTmp.length() != 0)
            doRow.setLotIntNum(sTmp);
        if ((sTmp = forma.getOrientacion4e()) != null && sTmp.length() != 0)
            doRow.setLotOrient(sTmp);
        if ((sTmp = forma.getCodigoPostal4e()) != null && sTmp.length() != 0)
            doRow.setLotZipCode(sTmp);
        if ((sTmp = forma.getNumCatastral4e()) != null && sTmp.length() != 0)
            doRow.setLotCatNum(sTmp);
        if ((sTmp = forma.getColonia4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubsistema4e()) != null && sTmp.trim().length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector4e()) != null && sTmp.trim().length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getEstatus4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setLotStatus(sTmp);
        if ((sTmp = forma.getCiudad4e()) != null && sTmp.length() != 0)
            doRow.setLotCity(sTmp);
        if ((sTmp = forma.getTorre()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1")) {
            doRow.setToId(Long.parseLong(sTmp));
        }

        Date userNow = new Timestamp(System.currentTimeMillis());
        doRow.setLastUpdateDateTime(userNow);
        doRow.setLastUpdateUser(user.getUserId());

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            LotesDO doFilter = new LotesDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    /**Es la funcion que se encarga de construir un registro con los datos que se van a actualizar
     * @param form Es el objeto que contiene los datos que se van a tomar para su actualizacion
     * @param request
     * @return regresa un objeto del tipo DataObject con el registro que se va a actualizar
     */
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        LotesForm forma = (LotesForm)form;
        LotesVO doRow = new LotesVO();

        String sTmp = null;

        if ((sTmp = forma.getTower()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setTowerId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getManzana()) != null && sTmp.length() != 0)
            doRow.setLotBlock(sTmp);
        if ((sTmp = forma.getLote()) != null && sTmp.length() != 0)
            doRow.setLotLot(sTmp);
        if ((sTmp = forma.getFraccion()) != null && sTmp.length() != 0)
            doRow.setLotFraction(sTmp);
        if ((sTmp = forma.getLotCircuitNum()) != null && sTmp.length() != 0)
            doRow.setLotCircuitNum(Long.parseLong(sTmp));
        if ((sTmp = forma.getCalle()) != null && sTmp.length() != 0)
            doRow.setLotStreet(sTmp);
        if ((sTmp = forma.getCodigoPostal()) != null && sTmp.length() != 0)
            doRow.setLotZipCode(sTmp);
        if ((sTmp = forma.getNumCatastral()) != null && sTmp.length() != 0)
            doRow.setLotCatNum(sTmp);
        if ((sTmp = forma.getColonia()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));
            
        return doRow;
    }

    /**Funcion encargada de realizar un filtrado despues de insertar o editar un lote
     * esto con el fin de que el usuario unicamente visualize el registro que inserto o
     * editó
     * @param form es el objeto del cual se toman los datos para realizar el filtrado
     * @return regresa un DataObject con el filtrado requerido
     */
    protected DataObject buildFilterForFindAfterUpdate(FormBase form) {
        LotesForm forma = (LotesForm)form;
        LotesVO doRow = new LotesVO();

        String sTmp = null;
        long lTmp = 0;
        //if ((sTmp = forma.getLotId4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1")) 
        if ("self.update".equals(forma.getAxn())) //para una edicion
            doRow.setLotId(Long.parseLong(forma.getLotId4e()));
        else { //para una insercion
            doRow.setSubId(Long.parseLong(forma.getSubsistema4e()));
            doRow.setSecId(Long.parseLong(forma.getSector4e()));
            sTmp = forma.getManzana4e();
            lTmp = forma.getManzana4e().length();
            if (lTmp == 1)
                sTmp = "00" + sTmp;
            if (lTmp == 2)
                sTmp = "0" + sTmp;
            doRow.setLotBlock(sTmp);

            sTmp = forma.getLote4e();
            lTmp = forma.getLote4e().length();
            if (lTmp == 1)
                sTmp = "00" + sTmp;
            if (lTmp == 2)
                sTmp = "0" + sTmp;
            doRow.setLotLot(sTmp);

            sTmp = forma.getFraccion4e();
            lTmp = forma.getFraccion4e().length();
            if (lTmp == 1)
                sTmp = "0" + sTmp;
            doRow.setLotFraction(sTmp);
        }
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        LotesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new LotesDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    /**Es la funcion encargada de realizar un filtrado para la actualizacion de un lote
     * @param form Es el objeto que contiene el dato que se va a filtrar
     * @param request
     * @return regresa un objeto del tipo DataObject que contiene el filtrado que se va a realizar
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        LotesDO doRow = new LotesDO();
        LotesForm forma = (LotesForm)form;
        doRow.setLotId(Long.parseLong(forma.getLotId4e()));
        return doRow;
    }

    /**Es la funcion que se encarga de cargar en la pagina de Actualizacion de lotes la informacion del lote
     * a ser actualizado
     * @param sourceDO Es el objeto que contiene la informacion a mostrar
     * @param form Es el objeto a quien se le asigna la informacion que contiene el objeto SourceDO para se mostrada en
     * pantalla
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        LotesVO doRow = (LotesVO)sourceDO;
        LotesForm forma = (LotesForm)form;

        forma.setBetweenStreets4e(null);
        forma.setSubsistema4e(null);
        forma.setSector4e(null);
        forma.setManzana4e(null);
        forma.setLote4e(null);
        forma.setFraccion4e(null);
        forma.setCircHidraulico4e(null);
        forma.setEstatus4e(null);
        forma.setOrientacion4e(null);
        forma.setTipoCalle4e(null);
        forma.setCalle4e(null);
        forma.setNumExt4e(null);
        forma.setTipoInt4e(null);
        forma.setNumInt4e(null);
        forma.setColonia4e(null);
        forma.setNumCatastral4e(null);
        forma.setCodigoPostal4e(null);
        forma.setCiudad4e(null);
        forma.setLotCircuitNum(null);
        
        if (doRow != null) {
            
            forma.setBetweenStreets4e(doRow.getBetweenStreets());
            forma.setSubsistema4e(Long.toString(doRow.getSubId()));
            forma.setSector4e(Long.toString(doRow.getSecId()));
            forma.setManzana4e(doRow.getLotBlock());
            forma.setLote4e(doRow.getLotLot());
            forma.setFraccion4e(doRow.getLotFraction());
            //forma.setCircHidraulico4e(Long.toString(doRow.getLotCircuitNum()));
            forma.setEstatus4e(doRow.getLotStatus());
            forma.setOrientacion4e(doRow.getLotOrient());
            forma.setTipoCalle4e(Long.toString(doRow.getSttId()));
            forma.setCalle4e(doRow.getLotStreet());
            forma.setNumExt4e(Long.toString(doRow.getLotStreetNum()));
            forma.setTipoInt4e(Long.toString(doRow.getCitId()));
            forma.setNumInt4e(doRow.getLotIntNum());
            forma.setColonia4e(Long.toString(doRow.getRznId()));
            forma.setNumCatastral4e(doRow.getLotCatNum());
            forma.setCodigoPostal4e(doRow.getLotZipCode());
            forma.setCiudad4e(doRow.getLotCity());
            forma.setLotCircuitNum(Long.toString(doRow.getLotCircuitNum()));
            forma.setTorre(Long.toString(doRow.getToId()));
        }

    }

    /**Es la funcion necesaria para mostrar la informacion de los combos
     * @param sesion La informacion de los combos siempre es mostrada cuando esta en session
     * @param request
     * @param form 
     */
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("lotes.SUBSISTEMA") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(-1);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.SUBSISTEMA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.TOWER") == null) {
                List lTmp = CatSectorxResidentialZoneDAO.getTower(null);
                CatTowersDO dotmp = new CatTowersDO();
                dotmp.setTowerId(-1);
                dotmp.setTowerName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.TOWER", (Object)lTmp);
               
            }
            if (sesion.getAttribute("lotes.SECTOR") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(-1);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.SECTOR", (Object)lTmp);
            }
            
            List lSubTmp = new ArrayList();
            SubsystemDO doSubTmp = new SubsystemDO();
            doSubTmp.setSubId(-1);
            doSubTmp.setSubName("");
            lSubTmp.add(0, doSubTmp);
            sesion.setAttribute("lotes.SUBSISTEMAALTA", (Object)lSubTmp);
            
            List lSecTmp = new ArrayList();
            SectorsDO doSecTmp = new SectorsDO();
            doSecTmp.setSecId(-1);
            doSecTmp.setSecName("");
            lSecTmp.add(0, doSecTmp);
            sesion.setAttribute("lotes.SECTORALTA", (Object)lSecTmp);
            
            List lTowerTmp = new ArrayList();
            CatTowersDO doTowerTmp = new CatTowersDO();
            doTowerTmp.setToId(-1);
            doTowerTmp.setToName("");
            lTowerTmp.add(0, doTowerTmp);
            sesion.setAttribute("lotes.TO_ID", (Object)lTowerTmp);
            
            if (sesion.getAttribute("lotes.TIPOCALLE") == null) {
                CatTipoCalleDO doOrder = new CatTipoCalleDO();
                doOrder.setSttDescription("");
                List lTmp = 
                    CatTipoCalleDAO.select((CatTipoCalleDO)null, doOrder, 
                                           null);
                CatTipoCalleDO dotmp = new CatTipoCalleDO();
                dotmp.setSttDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.TIPOCALLE", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.TIPOCALLEALTA") == null) {
                CatTipoCalleDO doOrder = new CatTipoCalleDO();
                doOrder.setSttDescription("");
                List lTmp = 
                    CatTipoCalleDAO.select((CatTipoCalleDO)null, doOrder, 
                                           null);
                sesion.setAttribute("lotes.TIPOCALLEALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.COLONIAALTA") == null) {
                CatResidentialZoneVO doOrder = new CatResidentialZoneVO();
                doOrder.setRznName("");
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneDO)null, 
                                                 doOrder, null);
                CatResidentialZoneDO doTmp = new CatResidentialZoneDO();
                doTmp.setRznId(-1);
                doTmp.setRznName("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("lotes.COLONIAALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.TIPOCOLONIA") == null) {
                CatResidentialZoneVO doOrder = new CatResidentialZoneVO();
                doOrder.setRznName("");
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneVO)null, 
                                                 doOrder, null);
                CatResidentialZoneVO dotmp = new CatResidentialZoneVO();
                dotmp.setRznId(-1);
                dotmp.setRznName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.TIPOCOLONIA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.TIPOCOLONIAALTA") == null) {
                CatResidentialZoneVO doOrder = new CatResidentialZoneVO();
                doOrder.setRznName("");
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneVO)null, 
                                                 doOrder, null);
                sesion.setAttribute("lotes.TIPOCOLONIAALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.TIPOINTERIOR") == null) {
                //List lTmp = LotesDAO.getTipoInterior();
                CatTipoDeInteriorDO doOrder = new CatTipoDeInteriorDO();
                doOrder.setCitId(-1);
                List lTmp = 
                    CatTipoDeInteriorDAO.select((CatTipoDeInteriorDO)null, 
                                                doOrder, null);
                CatTipoDeInteriorDO dotmp = new CatTipoDeInteriorDO();
                dotmp.setCitId(-1);
                dotmp.setCitName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.TIPOINTERIOR", (Object)lTmp);
            }
            
            if(sesion.getAttribute("lotes.Circuit")==null){
                List lTmp = LotesDAO.getCircuit(null);
                LotesVO doTmp = new LotesVO();
                //doTmp.setUnitId(-1);
                //doTmp.setConDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("lotes.Circuit", lTmp);
            }
            
            
            if (sesion.getAttribute("lotes.ORIENTACION") == null) {
                sesion.setAttribute("lotes.ORIENTACION", 
                                    (Object)Constants.getOrientacionAlta());
            }
            if (sesion.getAttribute("lotes.ESTATUSALTA") == null) {
                sesion.setAttribute("lotes.ESTATUSALTA", 
                                    (Object)Constants.getEstadosACIN());
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    /**Es la funcion encargada de construir un objeto con el filtrado para la busqueda de sectores y subsitema
     * @param form Es el objeto que contiene la unformacion con lo que se realiza el filtrado
     * @return regresa un objeto del tipo DataObject con el filtrado que se va realizar
     */
    public static DataObject buildFilterForFindSubSec(FormBase form) {
        LotesForm forma = (LotesForm)form;
        LotesVO doRow = new LotesVO();
        String sTmp = null;
        if ((sTmp = forma.getColonia4e()) != null)
            doRow.setRznId(Long.parseLong(sTmp));

        return doRow;
    }

    /**Es la funcion que se encarga de encontrar los sectores y subistemas asignados a una colonia
     * @param doFilter Es el objeto que contiene la informacion con la que se va a realizar el filtrado para la busqueda
     * @return regresa una lista con los elementos encontrados
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected List findSubSec(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
LotesDAO.getSubSecVO((LotesVO)doFilter, "ss.sub_name,s.sec_name");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(LotesVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
    /////////->	funcion pone en nulo numero interior
    private static final String UPDATE_LOT_INT_NUM = 
        "UPDATE LOTS SET LOT_INT_NUM=NULL WHERE LOT_ID=? ";


    public static void UpdateLotIntNum(long lotId, 
                                       Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lotId));
        DataAccessObject.executeUpdate(UPDATE_LOT_INT_NUM, lParams, conGlobal, 
                                       new ConnectorVO());

    }
    ////////////////

    /////////-> funcion pone en nulo tipo de interior
    private static final String UPDATE_CIT_ID = 
        "UPDATE LOTS SET CIT_ID=NULL WHERE LOT_ID=? ";


    public static void UpdateCitId(long lotId, 
                                   Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lotId));
        DataAccessObject.executeUpdate(UPDATE_CIT_ID, lParams, conGlobal, 
                                       new ConnectorVO());

    }
    ////////////////

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}

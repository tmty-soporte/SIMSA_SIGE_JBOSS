package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.RutasDO;
import com.tecmty.db.bean.RutasVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.RutasDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mariadb.dao.LecturesDAO;
import com.tecmty.mngr.ConstantsMngr;
//import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.GeneraRutasMngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.GenerarRutasForm;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import com.tecmty.util.StringUtil;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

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
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class GenerarRutasAction extends ActionBase {
    private static Log log = LogFactory.getLog(GenerarRutasAction.class);

    /**This is the main action called from the Struts framework.
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     */
    public

    String doAction(ActionMapping mapping, ActionForm form, 
                    HttpServletRequest request, HttpServletResponse response, 
                    Pager pager) throws IOException, ServletException, 
                                        SCAException {
        FormBase forma = (FormBase)form;
        GenerarRutasForm fRoutes = (GenerarRutasForm)forma;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        boolean paginacion = false;
        List regs = null;
        String sRet = "success";
        if(!connectToMariaDB())
            request.setAttribute("mariaDB","2");
        else{
            if(!"".equals(forma.getAxn()))
                request.setAttribute("mariaDB","0");
            else 
                request.setAttribute("mariaDB","1");
        }
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        if (forma.getAxn() == null || forma.getAxn().equals("")) {
            forma.reset(mapping, request);
            fRoutes.setPeriodo("");
            fRoutes.setRutasSeleccionadas(null);
        }
        if ("consulta".equals(forma.getAxn())) {
            fRoutes.setPeriodo("");
            fRoutes.setRutasSeleccionadas(null);
            /*  try {
                FacturacionMngr.eliminaCuentasRuta(); // elimina las cuentas que no pertenecen a algun sector
            }
            catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            }*/
            //List lRoutes = FacturacionMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes));
            List lRoutes = GeneraRutasMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes));//TODO

            regs = lRoutes;
            paginacion = true;
        }
        if ("generar".equals(forma.getAxn())) {
            try {
                generatorRoutesArchives(buildRowsForGenerator(fRoutes));
                //Cambia el estatus
                
                request.setAttribute("finalizado", 
                                     Constants.ARCHIVOS_GENERADOS);
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            }
            //regs = FacturacionMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes));
            regs = GeneraRutasMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes));//TODO            
            paginacion = true;
        }
        if ("checkLectSumm".equals(forma.getAxn())) {
            GeneraRutasMngr.checkLecturesSummary(fRoutes, request);
            regs = GeneraRutasMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes)); //TODO
            paginacion = true;
        }
        
        if ("sincronizarMDB".equals(forma.getAxn())) {
            //System.out.println("Sincronizar a Maria DB");
            try {
                GeneraRutasMngr.transferInfoToMariaDB();
                request.setAttribute("finalizado", "La informacion se sincronizo correctamente.");
            } catch (Exception ex) {
                log.error("Error al transferir informacion a MariaDB");
                log.error(ex.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            }
            regs = GeneraRutasMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes)); 
            paginacion = true;
            
        }
        if ("imprimirSubRuta".equals(forma.getAxn())) {

            Connection con = null;
            try {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                String sTmp = 
                    LecturesMngr.imprimeSubRutas(buildRowsForGenerator(fRoutes), 
                                                 us, con);
                con.commit();

                if (sTmp != null) {
                    ReportCaller rc = new ReportCaller("REP23_RUTAS.rdf", "CACHE", "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                    request.setAttribute(FORWARD_RET,
                        rc.runReport(Long.parseLong(sTmp)));
                    
                    sRet = null;
                }
                forma.setAxn(null);
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    log.fatal(ex.getMessage());
                }
            } finally {
                try {
                    con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
        }

        if ("checkMariadb".equals(forma.getAxn())) {
            GeneraRutasMngr.checkMariadbLectures(fRoutes, request);
            regs = GeneraRutasMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes)); //TODO
            paginacion = true;
        }

        if ("transferFinal".equals(forma.getAxn())) {
            try {
                String result = transferToMariaDB(buildRowsForGenerator(fRoutes), fRoutes.getPeriodo());
                //Cambia el estatus

                request.setAttribute("finalizado", result);
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            }
            //regs = FacturacionMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes));
            regs = GeneraRutasMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes)); //TODO
            paginacion = true;
        }

        if ("updateLecturista".equals(forma.getAxn())) {
            String[] sTmp = forma.getCbId();
            String cad = sTmp[0];

            String sSepara2 = cad.split("=")[1];

            String sRuta = sSepara2.split(",")[0];


            String sSepara3 = cad.split("=")[2];
            String subruta = sSepara3.split(",")[0];


            String sSepara4 = cad.split("=")[3];
            String subsistema = sSepara4.split("}")[0];


            RutasDO doFilter = new RutasDO();
            doFilter.setSubId(Long.parseLong(subsistema));
            doFilter.setRouteId(Long.parseLong(sRuta));
            doFilter.setSubRouteId(Long.parseLong(subruta));

            log.debug("lecturista" + fRoutes.getLecturista());
            RutasDO doTmp = new RutasDO();
            doTmp.setRdrId(Long.parseLong(fRoutes.getLecturista()));

            try {
                RutasDAO.update(doTmp, doFilter, null);
            } catch (SQLException e) {
                log.error(e.getMessage());
            }


            //List lRoutes = FacturacionMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes));
            List lRoutes = GeneraRutasMngr.getArchivesRoutes(buildFilterForFindRoutes(fRoutes));//TODO

            regs = lRoutes;
            paginacion = true;

        }
        if (paginacion) {
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            fRoutes.setAxn(fRoutes.getAxnPager());
            navigate(pager, forma, sesion, request, us);
        }
        return sRet;

    }

    /**Este Metodo es cargado cuando se hace la peticion el request, en este metodo se crea una lista de datos
     * que se obtienen de una tabla de la base de datos, esta lista se usa para cargar las opciones de los combobox
     * @param form el ActionForm o bean que va a compañando a la soicitud.
     * @param request La solicitud que se esta procesando.
     * @param sesion La session que esta activa en este momento.
     */
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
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
            if (sesion.getAttribute("lecturistas") == null) {
                //List lTmp = FacturacionMngr.getLecturistas();
                List lTmp = GeneraRutasMngr.getLecturistas();//TODO
                sesion.setAttribute("lecturistas", (Object)lTmp);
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

    protected int delete(RutasDO doFilter, 
                         Connection conGlobal) throws SCAException {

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


    /**Este metodo recibe un FormBase y lo usa para llenar los datos del bean del tipo RutasVO que se retorna.
     * 
     * @param form  Es un objeto de tipo FormBase que tiene los datos que se agregaron desde la vista.
     * @return      Regresa un objeto del tipo RutasVO conteniedo los datos que se le pasaron desde el form.
     */
    protected RutasVO buildFilterForFindRoutes(FormBase form) {
        GenerarRutasForm forma = (GenerarRutasForm)form;
        String sTmp = null;
        RutasVO doRow = new RutasVO();
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRouteId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubRuta()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubRouteId(Long.parseLong(sTmp));

        return doRow;
    }

    /**Este metodo recibe un FormBase al cual le extrae la lisa de CbId que se enviaron desde la vista, los pasa a un
     * arreglo tipo string para luego recorrerlo y extraerle los valores que tiene como llavey luego regresarlos en 
     * una lista de arreglos.
     * 
     * @param form Es un objeto de tipo FormBase que tiene los datos que se agregaron desde la vista.
     * @return Regresa un List de arreglos con todas las llaves.
     * @throws com.tecmty.SCAException
     */
    protected List buildRowsForGenerator(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            RutasVO doFilter = new RutasVO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    /**Recibe un objeto tipo List para luego iterarlo, y cada posicion la castea al tipo RutasVO para tener acceso a 
     * los valores de sus variables y usarlas para enviarlas como parametros a la funcio que generara los archivos de texto.
     * 
     * @param doList
     * @return
     * @throws com.tecmty.SCAException
     */
    protected void generatorRoutesArchives(List doList) throws SQLException {
        long route;
        long subRoute;
        long subSistema;
        for (Iterator it = doList.iterator(); it.hasNext(); ) {
            RutasVO doFilter = (RutasVO)it.next();
            route = doFilter.getRouteId();
            subRoute = doFilter.getSubRouteId();
            subSistema = doFilter.getSubId();
            try {
                //FacturacionMngr.writeRutaXML(subSistema, route, subRoute);
                GeneraRutasMngr.writeRutaXML(subSistema, route, subRoute);//TODO
            } catch (SQLException e) {
                throw e;
            }
        }

    }
    
    protected String transferToMariaDB(List doList, String periodo) throws SQLException {
        long route;
        long subRoute;
        String error="";
        String correcta="";
        long subSistema;
        try {
            String key = ConstantsMngr.getGeneralParameter(Constants.TRANSFER_KEY);
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                RutasVO doFilter = (RutasVO)it.next();
                route = doFilter.getRouteId();
                subRoute = doFilter.getSubRouteId();
                subSistema = doFilter.getSubId();
                //FacturacionMngr.transferRutaToMariaDB(subSistema, route, subRoute, key);
                GeneraRutasMngr.transferRutaToMariaDB(subSistema, route, subRoute, periodo, key); //TODO
                correcta += "22";
            }
        } catch (SQLException e) {
            throw e;
        }
        return finalString(error,correcta);
    }

    private boolean connectToMariaDB() {
        try {
            return "TRUE".equals(ConstantsMngr.getGeneralParameter("TRANS_TOMA_LECT"));
        } catch (SQLException e) {
            log.error("Error en la conexión a la base de datos");
            return false;
        }
    }

    private boolean lastTransfer(String sub, String sec, String route, 
                                 String periodo) throws SQLException {
        String url="";
        url = ConstantsMngr.getGeneralParameter("MARIADB_URL");
        List lParams=new ArrayList();
        lParams.add(periodo);
        lParams.add(sub);
        lParams.add(sec);
        lParams.add(route);
        return !LecturesDAO.exists(lParams,url);
    }

    private String finalString(String error, String correcta) {
        String sRet=""; 
        if(error.length()>0){
            sRet = "Las siguientes rutas se encuentran en proceso de captura y no pueden ser transferidas nuevamente a Toma de Lecturas: \\r\\n"+error;
            if(correcta.length()>0){
                sRet += "\\r\\nEl resto de las rutas seleccionadas fueron transferidas satisfactoriamente.";
            }
        } else {
            sRet = "Transferencia exitosa a Toma de Lecturas.";
        }
        return sRet;
    }
}

package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.AccxConceptsDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.RequestVO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.AccxConceptsDAO;
import com.tecmty.db.dao.MicromedicionDAO;
import com.tecmty.db.dao.RequestDAO;
import com.tecmty.db.dao.ReqxConceptDAO;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.GeneracionContratoForm;
import com.tecmty.struts.util.ReportCaller;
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
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class GeneracionContratoAction extends ActionBase {
    private static Log log = LogFactory.getLog(GeneracionContratoAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * @autor Omar Torres
     * 
     * doForward.entregaFactura:   Acción que lleva a cabo la impresión de una factura para una solicitud. Además 
     * cambia el estatus de la solicitud a CONTRATO ENTREGADO
     * doForward.entregaContrato:   Acción que lleva a cabo la impresión de un contrato para una solicitud. Además 
     * cambia el estatus de la solicitud a CONTRATO ENTREGADO
     * 
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @param request El HTTP Request que estamos procesando.
     * @param response La HTTP Response que estamos procesando.
     * @param pager La paginación de los datos obtenidos que en un momento se vallan a imprimir
     * @return Regresa una cadena que sera el Fordward del Strut
     * @throws IOException lanza excepción en caso de un error en la lógica
     * @throws ServletException lanza excepción en caso de un error en la lógica
     * @throws com.tecmty.SCAException lanza excepción en caso de un error en la lógica
     */
    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       ServletException, 
                                                       SCAException {
        FormBase forma = (FormBase)form;
        GeneracionContratoForm fGeneracionContrato = 
            (GeneracionContratoForm)forma;
        fGeneracionContrato.setAccept("");
        ActionForward afRet = null;
        UserSession user = getUser(request);
        HttpSession sesion = request.getSession();
        Connection con = null;
        Date dNow = new Timestamp(System.currentTimeMillis());
        String[] cbid = fGeneracionContrato.getCbId();

        String sSolicitud = cbid[0];
        
        String solicitud = sSolicitud.split("/")[0];
        solicitud = solicitud.substring(8, solicitud.length() - 1);

        long folio = 0;
        long cuenta = 
            0; //esta variable se usara para los contratos anonimos (contratos cargados a la cuenta)
        String tipoId = null;
        String sFolId = null;
        /*
        if ("doForward.enviaReporte".equals(forma.getAxn())) {
            // esto es una prueba, el 123 hay que sacarlo de la secuencia de la tabla de dt_reports
            long rdtId = 123;
            ReportCaller rc =
                new ReportCaller( "REP_019.rdf", "PRINTER", "/oracle/product/10.2.0/mt_1/facturassec01sub02.pdf",
                                 "PDF");
            afRet = rc.runReport(rdtId);
        }*/
        if ("doForward.entregaFactura".equals(forma.getAxn())) {
            /*try {
                long bandTipoContrato = 0;  //0 para folio, 1 para cuenta (anonimo)
                List lTmp = buildRowsForDelete(fGeneracionContrato, request);
                //if (validaGeneracionContrato(lTmp, Constants.STATUS_CONTRATO_PAGADO,
                //                             Constants.STATUS_CONTRATO_ENTREGADO)) {
					folio = ServiciosMngr.getFolioGeneracionContrato(Long.parseLong(solicitud));
                                        /// si el folio es 0 entonces imprimiremos la factura de un contrato cargado a la cuenta
                                        if(folio==0){
                                            cuenta = ServiciosMngr.getCuentaGeneracionContrato(Long.parseLong(solicitud));
                                        }
                                        if(cuenta>0)
                                            bandTipoContrato = 1;
                                        else
                                            bandTipoContrato = 0;
                                        ///
					con = DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
										  Constants.PASSWORD, Constants.DATASOURCE_NAME,
										  Constants.DATA_SOURCE_CONNECTION,Constants.DRIVER);
                                        if(bandTipoContrato==0)
                                            tipoId = ServiciosMngr.printGeneracionFactura(Long.toString(folio),user,con,0);
                                        else
                                            tipoId = ServiciosMngr.printGeneracionFactura(Long.toString(cuenta),user,con,1);
                    RequestDO doRow = new RequestDO();
                    doRow.setReqStatus(Constants.STATUS_CONTRATO_ENTREGADO);
                    doRow.setLastUpdateDateTime(dNow);
                    doRow.setLastUpdateUser(user.getUserId());
                    RequestDO doFilter = (RequestDO)lTmp.get(0);
                    RequestDAO.update(doRow, doFilter, null);
                    long rdtId = Long.parseLong(tipoId);
                    ReportCaller rc = new ReportCaller( "REP19_FACCONTRATO.rdf", "CACHE", "", "PDF");
                    afRet = rc.runReport(rdtId);
                //} else {
                //    String sMsj = "Imposible Imprimir Contrato.<br><br>";
                //    sMsj += "La Solicitude deben tener estatus CONTRATO PAGADO";
                //    request.setAttribute("solicitudInvalida", sMsj);
                //}
                List regs = find(buildFilterForFind(forma, request), null);
                HttpSession sesion = request.getSession();
				sesion.setAttribute("flujo.generacioncontratocuenta", null);
                UserSession us = (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
            } catch (SQLException e) {
                log.error("<<<< E R R O R    D E    E N T R E G A  : " + e.getMessage());
            }*/
            try {
                
                List lTmp = buildRowsForDelete(fGeneracionContrato, request);
                //if (validaGeneracionContrato(lTmp, Constants.STATUS_CONTRATO_PAGADO, 
                //                             Constants.STATUS_CONTRATO_ENTREGADO)) {
                folio = 
                        ServiciosMngr.getFolioGeneracionContrato(Long.parseLong(solicitud));
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                sFolId = 
                        ServiciosMngr.printGeneracionFactura(Long.toString(folio), 
                                                             user, con);

                RequestDO doRow = new RequestDO();
                doRow.setReqStatus(Constants.STATUS_CONTRATO_ENTREGADO);
                doRow.setLastUpdateDateTime(dNow);
                doRow.setLastUpdateUser(user.getUserId());
                //RequestDO doFilter = (RequestDO)lTmp.get(0);
                RequestDO doFilter = new RequestDO();
                doFilter.setReqId(Long.parseLong(solicitud));
                RequestDAO.update(doRow, doFilter, null);
                long rdtId = Long.parseLong(sFolId);
                ReportCaller rc = 
                    new ReportCaller( "REP19_FACCONTRATO.rdf", "CACHE", 
                                     "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
                //} else {
                //    String sMsj = "Imposible Imprimir Contrato.<br><br>";
                //    sMsj += "La Solicitude deben tener estatus CONTRATO PAGADO";
                //    request.setAttribute("solicitudInvalida", sMsj);
                //}
                List regs = find(buildFilterForFind(forma, request), null);
                //HttpSession sesion = request.getSession();
                sesion.setAttribute("flujo.generacioncontratocuenta", null);
                UserSession us = 
                    (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
            } catch (SQLException e) {
                log.error("<<<< E R R O R    D E    E N T R E G A  : " + 
                          e.getMessage());
            }
        }
        if ("doForward.entregaContrato".equals(forma.getAxn())) {
            try {
                long bandTipoContrato = 
                    0; //0 para folio, 1 para cuenta (anonimo)
                List lTmp = buildRowsForDelete(fGeneracionContrato, request);

                //if (validaGeneracionContrato(lTmp, Constants.STATUS_CONTRATO_PAGADO, 
                //							 Constants.STATUS_CONTRATO_ENTREGADO)) {
                folio = 
                        ServiciosMngr.getFolioGeneracionContrato(Long.parseLong(solicitud));
                /// si el folio es 0 entonces imprimiremos la factura de un contrato cargado a la cuenta
                if (folio == 0) {
                    cuenta = 
                            ServiciosMngr.getCuentaGeneracionContrato(Long.parseLong(solicitud));
                }
                if (cuenta > 0)
                    bandTipoContrato = 1;
                else
                    bandTipoContrato = 0;
                ///
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                if (bandTipoContrato == 0)
                    tipoId = 
                            ServiciosMngr.printGeneracionContrato(Long.toString(folio), 
                                                                  user, con, 
                                                                  0,Long.parseLong(solicitud));
                else
                    tipoId = 
                            ServiciosMngr.printGeneracionContrato(Long.toString(cuenta), 
                                                                  user, con, 
                                                                  1,Long.parseLong(solicitud));

                RequestDO doRow = new RequestDO();
                doRow.setReqStatus(Constants.STATUS_CONTRATO_ENTREGADO);
                doRow.setLastUpdateDateTime(dNow);
                doRow.setLastUpdateUser(user.getUserId());
                //RequestDO doFilter = (RequestDO)lTmp.get(0);
                RequestDO doFilter = new RequestDO();
                doFilter.setReqId(Long.parseLong(solicitud));
                RequestDAO.update(doRow, doFilter, null);
                long rdtId = Long.parseLong(tipoId);
                ReportCaller rc = 
                    new ReportCaller( "REP20_CONTRATO.rdf", "CACHE", 
                                     "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"), "NO");
                afRet = rc.runReport(rdtId);
                //} else {
                //	String sMsj = "Imposible Imprimir Contrato.<br><br>";
                //	sMsj += "La Solicitude deben tener estatus CONTRATO PAGADO";
                //	request.setAttribute("solicitudInvalida", sMsj);
                //}
                List regs = find(buildFilterForFind(forma, request), null);
                //HttpSession sesion = request.getSession();
                sesion.setAttribute("flujo.generacioncontratocuenta", null);
                UserSession us = 
                    (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
            } catch (SQLException e) {
                log.error("<<<< E R R O R    D E    E N T R E G A  : " + 
                          e.getMessage());
            }
        }

        return afRet;
    }

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * @autor Miguel Aguilar
     * 
     * genera.Contrato:     Se lleva a cabo la busqueda de una o más solicitudes. Si una o más solicitudes, tiene un 
     * estatus distinto a LOCALIZACION ASIGNADA, asigna al request un atributo que desplegará en 
     * pantalla un mensaje de imposibilidad de generación de contrato; si las solicitudes son 
     * válidas, busca los conceptos a cobrar en el momento de la generación del contrato y cambia 
     * el estatus de la solicitud a CONTRATO POR PAGAR
     * inspeccion.Contrato: Levanta una inspección a una solicitud de ser necesaria. Solamente podrán darse de alta 
     * inspecciones cuando la solicitud tenga estatus de CON PROBLEMAS o POSIBLE INSPECCION.
     * 
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @param request El HTTP Request que estamos procesando.
     * @param response La HTTP Response que estamos procesando.
     * @param pager La paginación de los datos obtenidos que en un momento se vallan a imprimir
     * @return Regresa una cadena que sera el Fordward del Strut
     * @throws IOException lanza excepción en caso de un error en la lógica
     * @throws ServletException lanza excepción en caso de un error en la lógica
     * @throws com.tecmty.SCAException lanza excepción en caso de un error en la lógica
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        UserSession user = getUser(request);
        //Date dNow = new Timestamp(System.currentTimeMillis());
        List regs = new ArrayList();
        HttpSession sesion = request.getSession();
        boolean pagerTable = false;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        if (forma.getAxn()==null){
            sesion.setAttribute("flujogeneracontratoasigloc",null);
            sesion.removeAttribute("flujogeneracontratoasigloc");
        }
        if ("genera.Contrato".equals(forma.getAxn())) {
            //inicia validación de que el folio tenga al menos un cargo para la generación del contrato

            List lCargos = new ArrayList();
            long generaContrato = 0;
            try {
                GeneracionContratoForm fGeneracionContrato = 
                    (GeneracionContratoForm)forma;
                fGeneracionContrato.setAccept("");
                String[] cbid = fGeneracionContrato.getCbId();

                String sSolicitud = cbid[0];
                String solicitud = sSolicitud.split("/")[0];
                solicitud = solicitud.substring(8, solicitud.length() - 1);
                /*long folio = 
                    ServiciosMngr.getFolioGeneracionContrato(Long.parseLong(solicitud));

                if (folio > 0) {
                    lCargos = ServiciosMngr.getCargosFolioContrato(folio);
                    generaContrato = 1;
                } else {*/ //si el folio es 0 hablamos de un contrato anonimo, procedemos a crear la cuenta
                    log.debug("flujo " + 
                              sesion.getAttribute("flujo.generacioncontratocuenta"));
                    if (sesion.getAttribute("flujo.generacioncontratocuenta") == 
                        null)
                        sesion.setAttribute("flujo.generacioncontratocuenta", 
                                            "iniciaflujo.generacioncontratocuenta");
                    if ("iniciaflujo.generacioncontratocuenta".equals(sesion.getAttribute("flujo.generacioncontratocuenta"))) {
                        ActionErrors aes = getErrors(request);
                        Connection con = null;
                        try {
                            con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                            UsersVO voUser = new UsersVO();
                            voUser.setUserId(user.getUserId());
                            voUser.setDeptId(user.getDepartment());
                            RequestDO doTmp = findRequest(solicitud, con);
                            RequestDO doFilter = new RequestDO();
                            RequestDO doRow = new RequestDO();
                            Date dNow = 
                                new Timestamp(System.currentTimeMillis());
                            doFilter.setReqId(doTmp.getReqId());
                            long numCuenta = VentanillasMngr.getAccountId(con);
                            doRow.setReqStatus(Constants.STATUS_CARGADO_A_LA_CUENTA);
                            doRow.setLastUpdateDateTime(dNow);
                            doRow.setLastUpdateUser(voUser.getUserId());
                            doRow.setAccId(numCuenta);
                            creaCuenta(numCuenta, doTmp, voUser, con);
                            RequestDAO.update(doRow, doFilter, con);
                            doRow.setReqId(doFilter.getReqId());
                            creaConceptosCuenta(numCuenta, doRow, voUser, con);
                            insertOTM(Constants.INSTALACION_MEDIDOR, numCuenta, 
                                      doTmp, voUser, con);
                            con.commit();
                            request.setAttribute("generacioncontrato.cuentacreada", 
                                                 Constants.GENERACION_CONTRATO_CUENTA_CREADA_1 + 
                                                 numCuenta + 
                                                 Constants.GENERACION_CONTRATO_CUENTA_CREADA_2);
                            sesion.setAttribute("flujo.generacioncontratocuenta", 
                                                "terminaflujo.generacioncontratocuenta");
                        } catch (SQLException e) {
                            log.error("ERRROR " + e.getMessage());
                            aes.add("generacioncontratocuenta.error", 
                                    new ActionMessage("generacioncontratocuenta.error"));
                            saveErrors(request, aes);
                            request.setAttribute("generacioncontratocuenta.error", 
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
                    }
                /*}*/

            } catch (Exception e) {
                throw new SCAException(e);
            }
            //termina validación de que el folio tenga al menos un cargo para la generación del contrato
            if (generaContrato == 
                1) { //es porque tenemos un folio y generamos el contrato
                List lMovs = new ArrayList();
                List lTmp = 
                    buildRowsForValidarContrato(forma, lMovs, user.getUserId());
                if (validaGeneracionContrato(lTmp, 
                                             Constants.STATUS_LOCALIZACION_ASIGNADA, 
                                             Constants.STATUS_LOCALIZACION_ASIGNADA)) {
                    if (lCargos != null) {
                        ServiciosMngr.cargoContrato((RequestDO)lTmp.get(0), 
                                                    lMovs, user.getUserId());
                        forma.reset(mapping, request);
                    } else
                        request.setAttribute("generacontrato.cargofolio", 
                                             Constants.FOLIO_CARGOS_CONTRATO);
                } else {
                    String sMsj = 
                        "Imposible Generar Contrato.<br><br>La Solicitud debe tener estatus LOCALIZACION ASIGNADA";
                    request.setAttribute("solicitudInvalida", sMsj);
                }
            }
            if (!"terminaflujo.generacioncontratocuenta".equals(sesion.getAttribute("flujo.generacioncontratocuenta"))) {
                regs = 
findSolicitud(buildFilterForFind(forma, request), null, request);
                pagerTable = true;
            } else {
                pager.setPager(null);
                pager.setPageSize(1);
                sRet = "success";
            }

        }
        if ("inspeccion.Contrato".equals(forma.getAxn())) {
            GeneracionContratoForm fGeneracionContrato = (GeneracionContratoForm)forma;
            fGeneracionContrato.setAccept("");
            sesion.setAttribute("flujo.generacioncontratocuenta", null);
            List lTmp = buildRowsForDelete(forma, request);
            List lTmpValidate = RequestDAO.getSolicitudesStatus(lTmp);
            if (validaGeneracionContrato(lTmpValidate, 
                                         Constants.STATUS_CON_PROBLEMAS, 
                                         Constants.STATUS_POSIBLE_INSPECCION)) {
                for (Iterator it = lTmpValidate.iterator(); it.hasNext(); ) {
                    if ("ERROR".equals(ServiciosMngr.cargoInspeccionContratos((RequestDO)it.next(), 
                                                                              user.getUserId()))) {
                        String sMsj = "Imposible Generar Inspección.<br><br>";
                        sMsj += 
                                "Favor de intentarlo nuevamente. Si el problema persiste, favor de comunicarlo al Administrador del Sistema";
                        request.setAttribute("solicitudInvalida", sMsj);
                    }
                }
            } else {
                String sMsj = "Imposible Generar Inspección.<br><br>";
                sMsj += 
                        "Las Solicitudes deben tener estatus EN PROBLEMAS o POSIBLE INSPECCION";
                request.setAttribute("solicitudInvalida", sMsj);
            }
            regs = 
findSolicitud(buildFilterForFind(forma, request), null, request);
            pagerTable = true;

        }
        
        if ("assignLocation".equals(forma.getAxn())) {
            GeneracionContratoForm fGeneracionContrato = (GeneracionContratoForm)forma;
            if(sesion.getAttribute("flujogeneracontratoasigloc") == null)
            {
                int lLots = update(buildRowForUpdate(forma, request), buildFilterForUpdate(forma, request), null);
                if (lLots == 1) 
                    fGeneracionContrato.setAccept("1");
                else
                    fGeneracionContrato.setAccept("4");
                sesion.setAttribute("flujogeneracontratoasigloc","OK");
            }
            regs = findSolicitud(buildFilterForFind(forma, request), null, request);
            pagerTable = true;
        }
        
        if ("findRequest".equals(forma.getAxn())) {
            GeneracionContratoForm fGeneracionContrato = (GeneracionContratoForm)forma;
            fGeneracionContrato.setAccept("");
            //HttpSession sesion = request.getSession();
            regs = findSolicitud(buildFilterForFind(forma, request), null, request);
            pagerTable = true;
            /* user = (UserSession)sesion.getAttribute("session.user");
		     int pgSize = user.getPageSize();
		     pager.setPager(regs);
		     pager.setPageSize(pgSize);*/
        } /*
        if ("entrega.Contrato".equals(forma.getAxn())) {
            try {
                List lTmp = buildRowsForDelete(forma, request);
                if (validaGeneracionContrato(lTmp, Constants.STATUS_CONTRATO_PAGADO,
                                             Constants.STATUS_CONTRATO_PAGADO)) {
                    RequestDO doRow = new RequestDO();
                    doRow.setReqStatus(Constants.STATUS_CONTRATO_ENTREGADO);
                    doRow.setLastUpdateDateTime(dNow);
                    doRow.setLastUpdateUser(user.getUserId());
                    RequestDO doFilter = (RequestDO)lTmp.get(0);
                    RequestDAO.update(doRow, doFilter, null);
                } else {
                    String sMsj = "Imposible Imprimir Contrato.<br><br>";
                    sMsj += "La Solicitude deben tener estatus CONTRATO PAGADO";
                    request.setAttribute("solicitudInvalida", sMsj);
                }
                regs = findSolicitud(buildFilterForFind(forma, request), null);
                pagerTable = true;
            } catch (SQLException e) {
                log.error("<<<< E R R O R    D E    E N T R E G A  : " + e.getMessage());
            }
        }*/
        if (pagerTable) {
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
        }
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    /**Funcion encargada de cambiar solicitudes a estatus de CONTRATO_PAGADO
     * @param doList es la lista que contiene las solicitudes a las cuales se les cambiará el estatus
     * @param conGlobal es el objeto que establece la conexión con la base de datos
     * @return regresa 0 si no se hizo la actualizacion o 1 si se hizo
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                RequestDO doRow = new RequestDO();
                RequestDO doFilter = (RequestDO)it.next();
                doRow.setReqStatus(Constants.STATUS_CONTRATO_CANCELADO);
                iRet = RequestDAO.cancelContrato(doRow, doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    /**
     * Cambia el estatus de la solicitud a CONTRATO POR PAGAR
     * 
     * @autor Miguel Aguilar
     * 
     * @param doList Lista de solicitudes a procesar
     * @param conGlobal tipo de conexión a utilizar
     * @return regresa entero
     * @throws com.tecmty.SCAException Lanza excepción en caso de error en la lógica
     */
    protected int generarContrato(List doList, 
                                  Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                RequestDO doRow = new RequestDO();
                RequestDO doFilter = (RequestDO)it.next();
                doRow.setReqStatus(Constants.STATUS_CONTRATO_POR_PAGAR);
                iRet = RequestDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
        RequestDAO.update((RequestDO)doRow, (RequestDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    /**Funcion encargada de encontrar las solicitudes buscadas por el usuario
     * @param doFilter es el objeto que contiene el filtrado de la busqueda
     * @param conGlobal es el objeto que establece la conexion con la base de datos
     * @return regresa una lista con los registros encontrados
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        //return null;
        List lRet = null;
        try {
            lRet = 
RequestDAO.getRequest4Generation(doFilter, "fol_id desc,req_id desc");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected List findSolicitud(DataObject doFilter, Connection conGlobal, 
                                 HttpServletRequest request) throws SCAException {
        List lRet = null;
        HttpSession sesion = request.getSession();
        sesion.setAttribute("flujo.generacioncontratocuenta", null);
        try {
            lRet = 
RequestDAO.getRequest4Generation(doFilter, "fol_id desc,req_id desc");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    /**Funcion encargada de contruir una lista de los registros seleccionados para cambiarles su estatus
     * @param form
     * @param request
     * @return
     * @throws com.tecmty.SCAException
     */
    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            RequestDO doFilter = new RequestDO();
            try {
                //////
                String sSolicitud = ids[i];
                String solicitud = sSolicitud.split("/")[0];
                //////
                doFilter.buildPk(solicitud);
                //doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    /**
     * Función que construye las solicitudes a ser cambiadas de estatus, y los movimientos a ser insertados según cada
     * concepto asociado a la solicitud.
     * 
     * Contruye las llaves primarias de las solicitudes seleccionadas y por cada solicitud, busca sus conceptos 
     * asociados que posteriormente serán insertados en la tabla de Movements
     * 
     * @autor Miguel Aguilar
     * 
     * @param form contiene los datos a ser procesados
     * @param lMovs entra lista de movimientos vacia, para ser agregados cada uno de los movimientos encontrados
     * @param user usuario que esta realizando la acción
     * @return regresa lista con las solicitudes contruidas
     * @throws com.tecmty.SCAException Lanza excepción en caso de error en la lógica
     */
    protected List buildRowsForValidarContrato(FormBase form, List lMovs, 
                                               String user) throws SCAException {
        List lRet = new ArrayList();

        try {
            String[] ids = form.getCbId();
            for (int i = 0; i < ids.length; i++) {
                RequestDO doFilter = new RequestDO();
                try {
                    //////
                    String sSolicitud = ids[i];
                    String solicitud = sSolicitud.split("/")[0];
                    //////
                    doFilter.buildPk(solicitud);
                    //doFilter.buildPk(ids[i]);
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new SCAException("NO_ROW_SELECTED");
                }
                lRet.add(doFilter);
                for (Iterator it = 
                     ReqxConceptDAO.getReqxConId(doFilter.getReqId()).iterator(); 
                     it.hasNext(); ) {
                    MovementsDO doMov = new MovementsDO();
                    RequestVO voReq = (RequestVO)it.next();
                    doMov.setFolId(voReq.getFolId());
                    doMov.setConId(voReq.getConId());
                    doMov.setCreatedUser(user);
                    doMov.setLastUpdateUser(user);
                    lMovs.add(doMov);
                }
            }
            lRet = RequestDAO.getSolicitudesStatus(lRet);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        GeneracionContratoForm forma = (GeneracionContratoForm)form;
        RequestDO doRow = new RequestDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);

        String sTmp = null;
        if ((sTmp = forma.getLotId()) != null && sTmp.length() != 0)
            doRow.setLotId(Long.parseLong(sTmp));

        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setReqStatus(Constants.STATUS_LOCALIZACION_ASIGNADA);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        RequestDO doRow = new RequestDO();
        
        GeneracionContratoForm forma = (GeneracionContratoForm)form;
        doRow.setReqId(Long.parseLong(forma.getReqId()));
        doRow.setReqStatus(Constants.STATUS_POR_ASIGNAR_LOCALIZACION);

        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("gencont.tipoStatus") == null)
            sesion.setAttribute("gencont.tipoStatus", 
                                (Object)Constants.getRequestsStatus());
    }

    /**Funcion encargada de construir un objeto que servirá de filtrado para la busqueda
     * @param form es el objeto mediante el cual se toman los datos para realizar el filtrado
     * @param request
     * @return regresa un objeto de tipo RequestVO con el filtrado requerido
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exepcion
     */
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        GeneracionContratoForm forma = (GeneracionContratoForm)form;
        RequestVO voRow = new RequestVO();
        String sTmp = null;
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            voRow.setFolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
            voRow.setClnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getReqId()) != null && sTmp.length() != 0)
            voRow.setReqId(Long.parseLong(sTmp));
        if ((sTmp = forma.getReqStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            voRow.setReqStatus(sTmp);
        voRow.setReqType(String.valueOf(Constants.REQ_TYPE_CONTRATO));
        return voRow;
    }

    /**
     * Función que valida que las solicitudes seleccionadas para la generación de contrato, contengan estatus de 
     * LOCALIZACION ASIGNADA.
     * 
     * @autor Miguel Aguilar
     * 
     * @param doList Lista de Solicitudes a validar
     * @return regresa tru si todas las solicitudes son válidas; de lo contrario regresa false;    
     * @throws com.tecmty.SCAException Lanza excepción en caso de error en la lógica
     */
    protected boolean validaGeneracionContrato(List doList, String status1, 
                                               String status2) throws SCAException {
        boolean valido = true;
        for (Iterator it = doList.iterator(); it.hasNext() && valido; ) {
            RequestDO doTmp = new RequestDO();
            doTmp = (RequestDO)it.next();
            String estatus = null;
            try {
                estatus = 
                        ServiciosMngr.getEstatusGeneracionContrato(doTmp.getReqId());
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            if (!(status1.equals(estatus) || status2.equals(estatus)))
                valido = false;
        }
        return valido;
    }

    private static String QUERY_SOLICITUD = 
        "SELECT REQ_ID, ACC_ID, CLN_ID, RTE_ID, LOT_ID, IND_ID, REQ_STATUS, LAST_UPDATE_DATETIME, " + 
        "LAST_UPDATE_USER " + "FROM REQUESTS WHERE REQ_ID = ?";

    private static RequestDO findRequest(String solicitud, 
                                         Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(solicitud);
        List lTmp = new ArrayList();
        for (Iterator i = 
             RequestDAO.select(QUERY_SOLICITUD, lParams, conGlobal, 
                               new ConnectorVO()).iterator(); i.hasNext(); ) {
            lTmp.add(RequestDO.buildFromDO((HashMap)i.next()));
        }
        return (RequestDO)lTmp.get(0);
    }

    private static void creaCuenta(long cuenta, RequestDO doReq, 
                                   UsersVO voUser, 
                                   Connection conGlobal) throws SQLException {
        AccountsDO doAcc = new AccountsDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        doAcc.setAccId(cuenta);
        doAcc.setRteId(doReq.getRteId());
        doAcc.setLotId(doReq.getLotId());
        doAcc.setIndId(doReq.getIndId());
        doAcc.setClnId(doReq.getClnId());
        doAcc.setTacId(Constants.TAC_ID_NORMAL);
        doAcc.setCacId(Constants.CAC_ID_NORMAL);
        //Como nunca se va a inspeccionar un contrato anonimo su consumo es 10
        doAcc.setConsumoSugerido(10);
        doAcc.setAverageConsumption(doAcc.getConsumoSugerido());
        doAcc.setAccStatus(Constants.ACTIV);
        doAcc.setCreatedDateTime(dNow);
        doAcc.setCreatedUser(voUser.getUserId());
        doAcc.setLastUpdateDateTime(dNow);
        doAcc.setLastUpdateUser(voUser.getUserId());
        doAcc.setAccDiameter(Constants.DMT_ID_SIN_DIAMETRO);
        AccountsDAO.insert(doAcc, conGlobal);
        log.debug("******* CUENTA  CREADA *******");
    }

    private static final String GET_CONCEPTS_REQUEST = 
        "SELECT REQ_ID, CON_ID FROM REQ_X_CONCEPT WHERE REQ_ID= ?";

    private static void creaConceptosCuenta(long cuenta, RequestDO doReq, 
                                            UsersVO voUser, 
                                            Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(doReq.getReqId()));
        Date dNow = new Timestamp(System.currentTimeMillis());
        for (Iterator it = 
             DataAccessObject.select(GET_CONCEPTS_REQUEST, lParams, conGlobal, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AccxConceptsDO doTmp = new AccxConceptsDO();
            doTmp.setAccId(cuenta);
            doTmp.setConId(((Double)((HashMap)it.next()).get("CON_ID")).longValue());
            doTmp.setCreatedDateTime(dNow);
            doTmp.setCreatedUser(voUser.getUserId());
            doTmp.setLastUpdateDateTime(dNow);
            doTmp.setLastUpdateUser(voUser.getUserId());
            doTmp.setAccxConStatus(Constants.ACTIV);
            AccxConceptsDAO.insert(doTmp, conGlobal);
        }
        log.debug("***** CONCEPTOS DE CUENTA  CREADOS *****");
    }

    private static void insertOTM(String trabajo, long cuenta, 
                                  RequestDO doDoTmp, UsersVO voUser, 
                                  Connection conGlobal) throws SQLException {
        MicromedicionDO doTmp = new MicromedicionDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        doTmp.setAccId(cuenta);
        log.debug("deparment " + voUser.getDeptId());
        doTmp.setOriginDep(voUser.getDeptId());
        doTmp.setCreatedDatetime(dNow);
        doTmp.setCreatedUser(voUser.getUserId());
        doTmp.setLastUpdateDateTime(dNow);
        doTmp.setLastUpdateUser(voUser.getUserId());
        doTmp.setInsertDate(dNow);
        doTmp.setStatus(Constants.POR_IMPRIMIR);

        RequestDO doReqtmp = (RequestDO)doDoTmp;
        if (doReqtmp.getLotId() != 0) //lote
            doTmp.setHisLotId(doReqtmp.getLotId());
        if (doReqtmp.getClnId() != 0) //cliente
            doTmp.setHisClnId(doReqtmp.getClnId());
        if (doReqtmp.getIndId() > 0) //ind
            doTmp.setHisIndId(doReqtmp.getIndId());
        else
            doTmp.setHisIndId(0);
        doTmp.setHisAccDiameter(Constants.DMT_ID_SIN_DIAMETRO); //Diametro
        doTmp.setHisAverageConsumption(10); //Consumo
        doTmp.setHisMbrId(0);
        doTmp.setHisLecture(0); //lectura
        doTmp.setHisLecturePrev(0); //lectura previa
        if (doReqtmp.getRteId() != 0) //tarifa
            doTmp.setHisRteId(doReqtmp.getRteId());

        if (trabajo.equals(Constants.INSTALACION_MEDIDOR)) {
            doTmp.setAnomaly(Constants.SIN_MEDIDOR_ANM_ID);
            doTmp.setJobId(Constants.JOBID_INSTALA_MED);
        } else if (trabajo.equals(Constants.RETIRO_MEDIDOR)) {
            doTmp.setAnomaly(Constants.CANCELACION_CUENTA_ANM_ID);
            doTmp.setJobId(Constants.JOBID_RETIRA_MED);
        }
        MicromedicionDAO.insert(doTmp, conGlobal);
        log.debug("***** OTM " + trabajo + "*****");
    }
}

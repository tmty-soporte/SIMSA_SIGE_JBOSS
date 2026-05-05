package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.AccxConceptsDO;
import com.tecmty.db.bean.CatAnomaliasDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatGirosDO;
import com.tecmty.db.bean.CatMetersBrandsDO;
import com.tecmty.db.bean.CatObservacionPredDO;
import com.tecmty.db.bean.CatResultsDO;
import com.tecmty.db.bean.CatTarifasDO;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.bean.DepartamentosDO;
import com.tecmty.db.bean.InspectionsDO;
import com.tecmty.db.bean.InspectionsVO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.AccxConceptsDAO;
import com.tecmty.db.dao.CatAnomaliasDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatGirosDAO;
import com.tecmty.db.dao.CatMetersBrandDAO;
import com.tecmty.db.dao.CatObservacionPredDAO;
import com.tecmty.db.dao.CatResultsDAO;
import com.tecmty.db.dao.CatTarifasDAO;
import com.tecmty.db.dao.ClientsDAO;
import com.tecmty.db.dao.DepartamentosDAO;
import com.tecmty.db.dao.InspectionsDAO;
import com.tecmty.db.dao.RequestDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.InspectionsMngr;
import com.tecmty.mngr.MicromedicionMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.InspectionsForm;
import com.tecmty.struts.util.ForwardParameters;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Date;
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


public class InspectionsAction extends ActionBase {
    private static Log log = LogFactory.getLog(InspectionsAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * self.insert 		: Abre la página Alta de Inspecciones
     * findAccount 		: Pone en pantalla la informacion de un cliente segun el no. de cuenta
     * findFolio   		: Pone en pantalla la informacion de un cliente segun el no. de folio 
     * cambiarServicios	: Carga los giros asociados a una tarifa y los servicios asociados a la cuenta
     * guardarServicios : Guarda en la sesion los cambios realizados a la cuenta respecto a su tarifa, giro y servicios
     * insertInspection : Encargada de insertar un registro en inspecciones y regresar a la pantalla de inspecciones,
     * 					  cobros o aclaraciones segun de donde se este llamando
     * regresaimprimir  : Encargada de regresarte a la pantalla principal filtrando por la inspección
     * cancelar			: Encargado de regresarte a la pantalla de donde se esten mandando llamar (inspecciones, cobros o aclaraciones)
     * findNoti			: Encargado de buscar una orden de inspección
     * self.view		: Muestra la pantalla de resultado de inspección en modo de consulta
     * self.edit		: Muestra la pantalla de resultado de inspección en modo de edición
     * self.update		: Actualiza los datos de la captura de la inspección
     * cambiarServicios : Cambia los servicios asociados a la cuenta (esto es de manera temporal, los cambios realmente se
     * 					  guardan al momento de terminar la orden de inspeccion, es decir, al dar click en el botón guardar)
     * guardarServicios 	: Guarda los servicios asociados a la cuenta (esto es de manera temporal, los cambios realmente se
     * 					  	  guardan al momento de terminar la orden de inspeccion, es decir, al dar click en el botón guardar)
     * self.viewAclaraciones: Regresa a la pantalla de Aclaraciones
     
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @param pager el objeto Pager que contiene el conjunto de datos a mostrar
     * @throws IOException
     * @throws ServletException
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        ActionErrors aes = getErrors(request);
        HttpSession sesion = request.getSession();
        if (forma.getAxn() == null) {
            LimpiarPantalla(forma);
        }
        if ("self.insert".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            sRet = "insertRow";
        }
        if ("insertInspection".equals(forma.getAxn())) {
            InspectionsForm iForm = ((InspectionsForm)forma);
            String source = iForm.getSource();
            String accId = iForm.getAccId();
            InspectionsVO voTmp = 
                (InspectionsVO)(buildRowForInsert(forma, request));
            long iRet = 0;
            if (voTmp != null) {
                iRet = insertInspection(voTmp, null);
                if (iRet == 0) { //no se hizo la insercion
                    aes.add("inspecciones.inspeccioneserror", 
                            new ActionMessage("inspecciones.inspeccioneserror"));
                    saveErrors(request, aes);
                    request.setAttribute("inspecciones.inspeccioneserror", 
                                         "OK");
                    sRet = "insertRow";
                } else {
                    if (source != null && source.equals("cobros.do")) {
                        ForwardParameters fp = 
                            new ForwardParameters(mapping.findForward("cobros"));
                        fp.put("axn", "findAccount");
                        fp.put("accId", accId);
                        request.setAttribute(FORWARD_RET, 
                                             fp.forward("", false, false));
                        sRet = null;
                    }
                    if (source != null && source.equals("aclaraciones.do")) {
                        ForwardParameters fp = 
                            new ForwardParameters(mapping.findForward("aclaraciones"));
                        fp.put("axn", "inspeccionesView");
                        fp.put("accId", accId);
                        request.setAttribute(FORWARD_RET, 
                                             fp.forward("", false, false));
                        sRet = null;
                    }
                    if (source != null && source.equals("inspections.do")) {
                        //((InspectionsForm)forma).setAccId("");
                        List regs = 
                            find(buildFilterForFindInsert(forma), null);
                        ((InspectionsForm)forma).setAccId(null);
                        ((InspectionsForm)forma).setFolId(null);
                        pager.setPager(regs);
                        if (regs.size() > 0)
                            pager.setPageSize(regs.size());
                        else
                            pager.setPageSize(1);
                    }
                    forma.reset(mapping, request);
                }
            } else {
                if (source != null && source.equals("cobros.do")) {
                    ForwardParameters fp = 
                        new ForwardParameters(mapping.findForward("cobros"));
                    fp.put("axn", "findAccount");
                    fp.put("accId", accId);
                    request.setAttribute(FORWARD_RET, 
                                         fp.forward("", false, false));
                    sRet = null;
                }
                if (source != null && source.equals("aclaraciones.do")) {
                    ForwardParameters fp = 
                        new ForwardParameters(mapping.findForward("aclaraciones"));
                    fp.put("axn", "inspeccionesView");
                    fp.put("accId", accId);
                    request.setAttribute(FORWARD_RET, 
                                         fp.forward("", false, false));
                    sRet = null;
                }
                if (source != null && source.equals("inspections.do")) {
                    //((InspectionsForm)forma).setAccId("");
                    List regs = find(buildFilterForFindInsert(forma), null);
                    ((InspectionsForm)forma).setAccId(null);
                    ((InspectionsForm)forma).setFolId(null);
                    pager.setPager(regs);
                    if (regs.size() > 0)
                        pager.setPageSize(regs.size());
                    else
                        pager.setPageSize(1);
                }
                forma.reset(mapping, request);
            }

        }
        if ("regresaimprimir".equals(forma.getAxn())) {
            String sTmp = ((InspectionsForm)forma).getInsId4e();
            sTmp = sTmp.substring(8, sTmp.length() - 1);
            InspectionsVO doFilter = new InspectionsVO();
            doFilter.setInsId(Long.parseLong(sTmp));
            List regs = find(doFilter, null);
            pager.setPager(regs);
            if (regs.size() > 0)
                pager.setPageSize(regs.size());
            else
                pager.setPageSize(1);
            forma.reset(mapping, request);
        }
        if ("cancelar".equals(forma.getAxn())) {
            InspectionsForm iForm = ((InspectionsForm)forma);
            String source = iForm.getSource();
            String accId = iForm.getAccId();
            if (source != null && source.equals("cobros.do")) {
                ForwardParameters fp = 
                    new ForwardParameters(mapping.findForward("cobros"));
                fp.put("axn", "findAccount");
                fp.put("accId", accId);
                request.setAttribute(FORWARD_RET, 
                                     fp.forward("", false, false));
                sRet = null;
            }
            if (source != null && source.equals("aclaraciones.do")) {
                ForwardParameters fp = 
                    new ForwardParameters(mapping.findForward("aclaraciones"));
                fp.put("axn", "inspeccionesView");
                fp.put("accId", accId);
                request.setAttribute(FORWARD_RET, 
                                     fp.forward("", false, false));
                sRet = null;
            }
            if (source != null && source.equals("inspections.do")) {
                /*List regs = find(buildFilterForFind(forma, request), null);
                pager.setPager(regs);
                if (regs.size() > 0)
                    pager.setPageSize(regs.size());
                else
					pager.setPageSize(1);*/
                forma.setAxn("");
                pager.setPager(null);
                pager.setPageSize(1);
                sRet = "success";
            }
            forma.reset(mapping, request);
        }
        if ("self.viewAclaraciones".equals(forma.getAxn())) {
            request.setAttribute("regresaAclaraciones", 
                                 ((InspectionsForm)forma).getTipo());
            forma.setAxn("self.view");
        }
        if ("findAccount".equals(forma.getAxn())) {

            DataObject doTmp = 
                findCuenta(InspectionsMngr.buildFilterForFindCuenta(forma));
            request.setAttribute("busquedaAccount", doTmp);
            InspectionsMngr.do2form4editALTA(doTmp, forma);
            InspectionsForm iForm = (InspectionsForm)form;
            iForm.setFolId("");
            String source = iForm.getSource();
            if (source != null && 
                (source.equals("cobros.do") || source.equals("aclaraciones.do"))) {
                request.setAttribute("folioDisabled", "");
            }
            sRet = "insertRow";
        } else if ("findFolio".equals(forma.getAxn())) {
            DataObject doTmp = 
                findFolio(InspectionsMngr.buildFilterForFindFolio(forma));
            request.setAttribute("busquedaAccount", doTmp);
            InspectionsMngr.do2form4editALTA(doTmp, forma);
            InspectionsForm f = (InspectionsForm)form;
            f.setAccId("");
            sRet = "insertRow";
        } else if ("findNoti".equals(forma.getAxn())) {
            DataObject doTmp = 
                findNoti(InspectionsMngr.buildFilterForFindNoti(forma));

            request.setAttribute("inspeccionview", doTmp);
            do2form4edit(doTmp, forma);
            //aqui validaré para saber si la inspección ya esta terminada y es la última que se le a levantado para que se le pueda editar

            if (Long.parseLong(((InspectionsForm)forma).getAccId4e()) > 
                0) { //la inspección esta asociada a una cuenta
                List lTmp = null;
                try {
                    lTmp = 
InspectionsMngr.getLastInspectionAccount(Long.parseLong(((InspectionsForm)forma).getAccId4e()));
                    if (lTmp != null) {
                        InspectionsVO voTmp2 = (InspectionsVO)lTmp.get(0);

                        if (Constants.TERMINADA.equals(voTmp2.getStatus()) && 
                            Long.parseLong(((InspectionsForm)forma).getInsId4e()) == 
                            voTmp2.getInsId())
                            request.setAttribute("ultimateInspections", "OK");
                        else
                            request.setAttribute("ultimateInspections", 
                                                 "FAIL");
                    } else
                        request.setAttribute("ultimateInspections", "FAIL");
                } catch (SQLException e) {
                    throw new SCAException(e.getMessage());
                }
            } else { //la inspección esta asociada a un folio
                List lTmp = null;

                try {
                    lTmp = 
InspectionsMngr.getLastInspectionFolio(Long.parseLong(((InspectionsForm)forma).getFolId4e()));
                    if (lTmp != null) {
                        InspectionsVO voTmp2 = (InspectionsVO)lTmp.get(0);

                        if (Constants.TERMINADA.equals(voTmp2.getStatus()) && 
                            Long.parseLong(((InspectionsForm)forma).getInsId4e()) == 
                            voTmp2.getInsId())
                            request.setAttribute("ultimateInspections", "OK");
                        else
                            request.setAttribute("ultimateInspections", 
                                                 "FAIL");
                    } else
                        request.setAttribute("ultimateInspections", "FAIL");
                } catch (SQLException e) {
                    throw new SCAException(e.getMessage());
                }
            }
            //termina validación
            forma.setAxn("self.edit");
            sRet = "editRow";
        } 
        
        else if ("self.update".equals(forma.getAxn())) {
                    List lUpdates = new ArrayList();
                    List lInserts = new ArrayList();
                    long conId = 0;
                    AccxConceptsDO doAccxCon = new AccxConceptsDO();
                    InspectionsDO doFilter = 
                        (InspectionsDO)buildFilterForUpdate(forma, request);
                    List lUpdatesFinal = new ArrayList();
                    List lInsertsFinal = new ArrayList();
                    if ("true".equals(((InspectionsForm)forma).getBandTarifa()) && 
                        "false".equals(((InspectionsForm)forma).getBandTarifa2())) {
                        List lAnterior = new ArrayList();
                        List lActual = new ArrayList();
                        if ((List)sesion.getAttribute("inspecciones.listavieja") != 
                            null)
                            lAnterior = 
                                    (List)sesion.getAttribute("inspecciones.listavieja");
                        if ((List)sesion.getAttribute("inspecciones.listanueva") != 
                            null)
                            lActual = 
                                    (List)sesion.getAttribute("inspecciones.listanueva");
                        for (Iterator i = lAnterior.iterator(); i.hasNext(); ) {
                            doAccxCon = (AccxConceptsDO)i.next();
                            conId = doAccxCon.getConId();
                            int bandInactivos = 
                                0; //bandera que valida si un servicio ha sido retirado de la cuenta
                            for (int j = 0; j < lActual.size(); j++) {
                                if (conId == 
                                    Long.parseLong(lActual.get(j).toString())) {
                                    bandInactivos = 
                                            1; //el concepto no se quito por lo tanto lo dejamos igual
                                }
                            }
                            if (bandInactivos == 
                                0) { //si no la encontro se agrega a la lista de conceptos inactivos
                                lUpdates.add(new Long(conId));
                            }
                        }
                        long conIdlActual = 0;
                        for (int j = 0; j < lActual.size(); j++) {
                            conIdlActual = Long.parseLong(lActual.get(j).toString());
                            int bandInsert = 
                                0; //bandera que valida si se le va a agregar un nuevo servicio a la cuenta
                            for (Iterator i = lAnterior.iterator(); i.hasNext(); ) {
                                doAccxCon = (AccxConceptsDO)i.next();
                                conId = doAccxCon.getConId();
                                if (conIdlActual == conId) {
                                    bandInsert = 
                                            1; //el concepto ya existe por lo tanto no se agrega
                                }
                            }
                            if (bandInsert == 0) {
                                lInserts.add(new Long(conIdlActual)); //si no lo encontró lo agregamos a la lista de de inserciones
                            }
                        }

                        UserSession user = getUser(request);
                        Date dNow = new Timestamp(System.currentTimeMillis());


                        for (int i = 0; i < lUpdates.size(); i++) {
                            AccxConceptsDO doUpdates = new AccxConceptsDO();
                            doUpdates.setAccId(Long.parseLong(((InspectionsForm)forma).getAccId4e()));
                            doUpdates.setConId(Long.parseLong(lUpdates.get(i).toString()));
                            lUpdatesFinal.add(doUpdates);
                        }


                        for (int i = 0; i < lInserts.size(); i++) {
                            AccxConceptsDO doInserts = new AccxConceptsDO();
                            doInserts.setAccId(Long.parseLong(((InspectionsForm)forma).getAccId4e()));
                            doInserts.setConId(Long.parseLong(lInserts.get(i).toString()));
                            doInserts.setCreatedDateTime(dNow);
                            doInserts.setCreatedUser(user.getUserId());
                            doInserts.setLastUpdateDateTime(dNow);
                            doInserts.setLastUpdateUser(user.getUserId());
                            doInserts.setAccxConStatus(Constants.ACTIV);
                            lInsertsFinal.add(doInserts);
                        }
                    }
                    Connection con = null;
                    try {
                        con = 
        DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                               Constants.PASSWORD, 
                                               Constants.DATASOURCE_NAME, 
                                               Constants.DATA_SOURCE_CONNECTION, 
                                               Constants.DRIVER);
                        con.setAutoCommit(false);
                        if ("true".equals(((InspectionsForm)forma).getBandTarifa()) && 
                            "false".equals(((InspectionsForm)forma).getBandTarifa2())) {
                            //InactivaMany(lUpdatesFinal, con, request);
                            deleteManyConcepts(lUpdatesFinal, con);
                            InsertMany(lInsertsFinal, con);
                        }
                        String bandTarifa = ((InspectionsForm)forma).getBandTarifa();
                        String bandTarifa2 = ((InspectionsForm)forma).getBandTarifa2();
                        updateInspection(bandTarifa, bandTarifa2, 
                                         buildRowForUpdate(forma, request), doFilter, 
                                         con);
                        con.commit();
                        request.setAttribute("inspecciones.noticapturada", 
                                             Constants.INSPECCIONES_CAPTURA_CORRECTA);
                        //FIXME
                        forma.setAxn("self.view");
                        request.setAttribute("bandView", "OK");
                    } catch (SQLException e) {
                        log.error("ERRROR " + e.getMessage());
                        aes.add("inspecciones.inspeccioneserror", 
                                new ActionMessage("inspecciones.inspeccioneserror"));
                        saveErrors(request, aes);
                        request.setAttribute("inspecciones.inspeccioneserror", "OK");
                        try {
                            con.rollback();
                        } catch (SQLException e1) {
                            throw new SCAException(e1);
                        }
                        //throw new SCAException(e);
                        log.error(e.getMessage());
                    } finally {
                        con = null;
                    }

                    //aqui validaré para saber si la inspección ya esta terminada y es la última que se le a levantado para que se le pueda editar

                    if (Long.parseLong(((InspectionsForm)forma).getAccId4e()) > 
                        0) { //la inspección esta asociada a una cuenta
                        List lTmp = null;
                        try {
                            lTmp = 
        InspectionsMngr.getLastInspectionAccount(Long.parseLong(((InspectionsForm)forma).getAccId4e()));
                            if (lTmp != null) {
                                InspectionsVO voTmp2 = (InspectionsVO)lTmp.get(0);

                                if (Constants.TERMINADA.equals(voTmp2.getStatus()) && 
                                    Long.parseLong(((InspectionsForm)forma).getInsId4e()) == 
                                    voTmp2.getInsId())
                                    request.setAttribute("ultimateInspections", "OK");
                                else
                                    request.setAttribute("ultimateInspections", 
                                                         "FAIL");
                            } else
                                request.setAttribute("ultimateInspections", "FAIL");
                        } catch (SQLException e) {
                            throw new SCAException(e.getMessage());
                        }
                    } else { //la inspección esta asociada a un folio
                        List lTmp = null;
                        try {
                            lTmp = 
        InspectionsMngr.getLastInspectionFolio(Long.parseLong(((InspectionsForm)forma).getFolId4e()));
                            if (lTmp != null) {
                                InspectionsVO voTmp2 = (InspectionsVO)lTmp.get(0);
                                if (Constants.TERMINADA.equals(voTmp2.getStatus()) && 
                                    Long.parseLong(((InspectionsForm)forma).getInsId4e()) == 
                                    voTmp2.getInsId())
                                    request.setAttribute("ultimateInspections", "OK");
                                else
                                    request.setAttribute("ultimateInspections", 
                                                         "FAIL");
                            } else
                                request.setAttribute("ultimateInspections", "FAIL");
                        } catch (SQLException e) {
                            throw new SCAException(e.getMessage());
                        }
                    }
                    //termina validación
                    //forma.setAxn("self.edit");
                    InspectionsDO doTmp = InspectionsMngr.getInspection(doFilter);
                    do2form4edit(doTmp, forma);
                    request.setAttribute("inspeccionview", doTmp);
                    sRet = "editRow";
        }
        
        if ("self.view".equals(forma.getAxn())) {
            sesion.removeAttribute("inspecciones.listanueva");
            String sId = ((InspectionsForm)forma).getInsId4e();
            
            //Si existe la bandera de view desde guardar, se arregla el ID
            if(request.getAttribute("bandView") != null){
                sId = "{INS_ID=" + sId + "}";
                request.removeAttribute("bandView");
            }
            
            InspectionsVO voTmp = InspectionsMngr.getInspection(sId);

            //aqui validaré para saber si la inspección ya esta terminada y es la última que se le a levantado para que se le pueda editar
            if (voTmp.getAccId() > 
                0) { //la inspección esta asociada a una cuenta
                List lTmp = null;
                try {
                    lTmp = 
InspectionsMngr.getLastInspectionAccount(voTmp.getAccId());
                    if (lTmp != null) {
                        InspectionsVO voTmp2 = (InspectionsVO)lTmp.get(0);

                        if (Constants.TERMINADA.equals(voTmp2.getStatus()) && 
                            voTmp.getInsId() == voTmp2.getInsId())
                            request.setAttribute("ultimateInspections", "OK");
                        else
                            request.setAttribute("ultimateInspections", 
                                                 "FAIL");
                    } else
                        request.setAttribute("ultimateInspections", "FAIL");
                } catch (SQLException e) {
                    throw new SCAException(e.getMessage());
                }
            } else { //la inspección esta asociada a un folio
                List lTmp = null;
                try {

                    lTmp = 
InspectionsMngr.getLastInspectionFolio(voTmp.getFolId());
                    if (lTmp != null) {
                        InspectionsVO voTmp2 = (InspectionsVO)lTmp.get(0);

                        if (Constants.TERMINADA.equals(voTmp2.getStatus()) && 
                            voTmp.getInsId() == voTmp2.getInsId())
                            request.setAttribute("ultimateInspections", "OK");
                        else
                            request.setAttribute("ultimateInspections", 
                                                 "FAIL");
                    } else
                        request.setAttribute("ultimateInspections", "FAIL");
                } catch (SQLException e) {
                    throw new SCAException(e.getMessage());
                }
            }
            //termina validación
            request.setAttribute("inspeccionview", voTmp);
            do2form4edit(voTmp, forma);
            ((InspectionsForm)forma).setInsId4e(voTmp.getPk().toString());
            sRet = "editRow";
        } else if ("self.edit".equals(forma.getAxn())) {
            String sId = ((InspectionsForm)forma).getInsId4e();
            if(sId.indexOf("INS_ID") == -1){
                sId = "{INS_ID=" + sId + "}";
            }
            request.setAttribute("inspeccionview", 
                                 InspectionsMngr.getInspection(sId));
            do2form4edit((DataObject)request.getAttribute("inspeccionview"), 
                         forma);

            // debo identificar si es folio y ademas folio de Contrato
            if (((InspectionsForm)forma).getFolId4e() != null && 
                !"".equals(((InspectionsForm)forma).getFolId4e())) {
                try {
                    long lReqType = 
                        VentanillasMngr.getFolioType(((InspectionsForm)forma).getFolId4e(), 
                                                     null);
                    if (lReqType == Constants.REQ_TYPE_CONTRATO) {
                        request.setAttribute("folioContrato", "OK");
                    }
                } catch (SQLException e) {
                    log.debug("ERROR " + e.getMessage());
                }
            }

            try {
                if (((InspectionsForm)forma).getTarifaCombo() == null || 
                    "null".equals(((InspectionsForm)forma).getTarifaCombo()) || 
                    "".equals(((InspectionsForm)forma).getTarifaCombo()))
                    ((InspectionsForm)forma).setTarifaCombo("0");
                //List lTmp = ServiciosMngr.getConceptosServicios( ((InspectionsForm)forma).getTarifa4e() );
                sesion.setAttribute("giro.GIRID", 
                                    (Object)ServiciosMngr.getGirosFromTarifa(((InspectionsForm)forma).getTarifaCombo()));
            } catch (SQLException e) {
                throw new SCAException(e);
            }

            //aqui validaré para saber si la inspección ya esta terminada y es la última que se le a levantado para que se le pueda editar

            if (Long.parseLong(((InspectionsForm)forma).getAccId4e()) > 
                0) { //la inspección esta asociada a una cuenta
                List lTmp = null;
                try {
                    lTmp = 
InspectionsMngr.getLastInspectionAccount(Long.parseLong(((InspectionsForm)forma).getAccId4e()));
                    if (lTmp != null) {
                        InspectionsVO voTmp2 = (InspectionsVO)lTmp.get(0);

                        if (Constants.TERMINADA.equals(voTmp2.getStatus()) && 
                            Long.parseLong(((InspectionsForm)forma).getInsId4e()) == 
                            voTmp2.getInsId())
                            request.setAttribute("ultimateInspections", "OK");
                        else
                            request.setAttribute("ultimateInspections", 
                                                 "FAIL");
                    } else
                        request.setAttribute("ultimateInspections", "FAIL");
                } catch (SQLException e) {
                    throw new SCAException(e.getMessage());
                }
            } else { //la inspección esta asociada a un folio
                List lTmp = null;
                try {

                    lTmp = 
InspectionsMngr.getLastInspectionFolio(Long.parseLong(((InspectionsForm)forma).getFolId4e()));
                    if (lTmp != null) {
                        InspectionsVO voTmp2 = (InspectionsVO)lTmp.get(0);

                        if (Constants.TERMINADA.equals(voTmp2.getStatus()) && 
                            Long.parseLong(((InspectionsForm)forma).getInsId4e()) == 
                            voTmp2.getInsId())
                            request.setAttribute("ultimateInspections", "OK");
                        else
                            request.setAttribute("ultimateInspections", 
                                                 "FAIL");
                    } else
                        request.setAttribute("ultimateInspections", "FAIL");
                } catch (SQLException e) {
                    throw new SCAException(e.getMessage());
                }
            }
            //termina validación

            sRet = "editRow";
        } 
        if ("cambiarServicios".equals(forma.getAxn())) {
            try {
                List lTmp = new ArrayList();
                List laccxConcepts = new ArrayList();
                if (((InspectionsForm)forma).getTarifaCombo() == null || 
                    "null".equals(((InspectionsForm)forma).getTarifaCombo()) || 
                    "".equals(((InspectionsForm)forma).getTarifaCombo()))
                    ((InspectionsForm)forma).setTarifaCombo("0");
                ((InspectionsForm)forma).setPrioridadTemporal(Long.toString(InspectionsMngr.getPriorityTemp(Long.parseLong(((InspectionsForm)forma).getTarifaCombo()))));
                lTmp = ServiciosMngr.getConceptosServicios(((InspectionsForm)forma).getTarifaCombo());
                laccxConcepts = 
                        InspectionsMngr.getAccxConcepts(Long.parseLong(((InspectionsForm)forma).getAccId4e()));
                sesion.setAttribute("giro.GIRID", 
                                    (Object)ServiciosMngr.getGirosFromTarifa(((InspectionsForm)forma).getTarifaCombo()));
                //log.debug("lTmp "+lTmp.size());
                request.setAttribute("conceptos", (Object)lTmp); //servicios asociados a la tarifa
                //Si tengo en memoria conceptos elegidos, se muestran en pantalla
                //Si no, muestra los encontrados en Base de Datos
                if(sesion.getAttribute("inspecciones.listanueva") != null){
                    List lConMemo = (List)sesion.getAttribute("inspecciones.listanueva");
                    List lConTmp = new ArrayList();
                    for(Iterator it = lConMemo.iterator(); it.hasNext(); ){
                        String sTmp = (String)it.next();
                        AccxConceptsDO doTmp = new AccxConceptsDO();
                        doTmp.setConId( Long.parseLong(sTmp) );
                        lConTmp.add(doTmp);
                    }
                    request.setAttribute("conceptosCuenta", (Object)lConTmp);
                }else
                    request.setAttribute("conceptosCuenta", (Object)laccxConcepts); //servicios asociados a la cuenta
                sesion.setAttribute("inspecciones.listavieja", 
                                    (Object)laccxConcepts);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            sRet = "cambiarServiciosPopUp";
        }

        if ("guardarServicios".equals(forma.getAxn())) {
            List lLista2 = new ArrayList();
            String[] cbid = forma.getCbId();
            for (int j = 0; j < forma.getCbId().length; j++) {
                String sTmp = cbid[j];
                sTmp = sTmp.substring(8, sTmp.length() - 1);
                lLista2.add(sTmp);
            }
            sRet = "cambiarServiciosPopUp";
            request.setAttribute("cerrarPopUp", "OK");
            sesion.setAttribute("inspecciones.listanueva", (Object)lLista2);
            ((InspectionsForm)forma).setBandTarifa("true");
        }

        if ("cancelaIns".equals(forma.getAxn())) {
            Connection con = null;
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                con.setAutoCommit(false);
                cancelaMasivas(InspectionsMngr.buildRowForUpdateStatusCancelada(forma), 
                               request, con);
                con.commit();
            } catch (SQLException e) {
                try {
                    con.rollback();
                    log.error("ERRROR " + e.getMessage());
                    aes.add("inspecciones.inspeccioneserror", 
                            new ActionMessage("inspecciones.inspeccioneserror"));
                    saveErrors(request, aes);
                    request.setAttribute("inspecciones.inspeccioneserror", 
                                         "OK");
                } catch (SQLException e1) {
                    throw new SCAException(e1);
                }
                //throw new SCAException(e);
                log.error(e.getMessage());
            }
            List regs = find(buildFilterForFind(forma, request), null);
            sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";

        }
        return sRet;
    }


    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       SCAException, 
                                                       ServletException {
        FormBase lf = (FormBase)form;
        InspectionsForm fInspections = (InspectionsForm)lf;
        ActionForward afRet = null;
        Connection con = null;
        List lTmp = null;
        UserSession user = getUser(request);
        HttpSession session = request.getSession();
        try {
            lTmp = buildRowsForPrint(fInspections);
            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            //String pTmp = InspectionsMngr.getReportsPath(con); 
            String sTmp = InspectionsMngr.printOTI(lTmp, user, con);

            if ("doForward.printOTI".equals(lf.getAxn())) {
                long rdtId = Long.parseLong(sTmp);
                ReportCaller rc = 
                    new ReportCaller("REP16_INSPECCIONES.rdf", 
                                     "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            }

        } catch (SCAException ex) {
            log.error(ex);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        return afRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    /**
     * 
     * Inserta en la tabla de Inspecciones los datos necesarios para dar de alta una inspección 
     * Actualiza en la tabla de Clientes los teléfonos del cliente si es que fueron modifucados
     * 
     * @param doRow Contiene los datos a insertar en la tabla de Inspecciones
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException Si no puede llevar a cabo la inserción de la lista de VO's.
     */
    private int insertInspection(DataObject doRow, 
                                 Connection conGlobal) throws SCAException {
        int iRet = 0;
        Connection con = conGlobal;
        try {
            if (con == null) {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                con.setAutoCommit(false);
            }
            InspectionsDO inspTmp = 
                InspectionsMngr.getInspectionsRows((InspectionsVO)doRow);
            if (inspTmp != null) {
                iRet = InspectionsDAO.insert(inspTmp, con);
                ClientsDO doTmp = 
                    InspectionsMngr.buildRowForUpdateClients((InspectionsVO)doRow);
                if (doTmp != null) {
                    ClientsDAO.update(doTmp, 
                                      InspectionsMngr.buildFilterForUpdateClients((InspectionsVO)doRow), 
                                      con);
                }
                con.commit();
                return 1;
            }
        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException e1) {
                throw new SCAException(e1);
            }
            //throw new SCAException(e);
            log.error(e.getMessage());
        } finally {
            con = null;
        }
        return iRet;
    }

    /**Funcion declarada debido a que hereda de una clase superior y es abstracta, no se utiliza
     * @param doList
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException
     */
    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = InspectionsDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }
    
    /**Función encargada de eliminar los servicios que se le han quitado a una cuenta
     * @param doList es la lista de servicios a inactivarse
     * @param conGlobal es la conexión
     * @return regresa 1 o 0 segun se hizo o no la actualización
     * @throws com.tecmty.SCAException si algún dato viene incorrecto, se manda una excepción
     */
    protected int deleteManyConcepts(List doList, Connection conGlobal) throws SQLException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                AccxConceptsDO doFilter = (AccxConceptsDO)it.next();
                iRet = AccxConceptsDAO.delete(doFilter, conGlobal);
            }
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
        return iRet;
    }

    /**Función encargada de inactivar los servicios que se le han quitado a una cuenta
     * @param doList es la lista de servicios a inactivarse
     * @param conGlobal es la conexión
     * @param request
     * @return regresa 1 o 0 segun se hizo o no la actualización
     * @throws com.tecmty.SCAException si algún dato viene incorrecto, se manda una excepción
     */
    protected int InactivaMany(List doList, Connection conGlobal, 
                               HttpServletRequest request) throws SQLException {
        UserSession user = getUser(request);
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                AccxConceptsDO doRow = new AccxConceptsDO();
                AccxConceptsDO doFilter = (AccxConceptsDO)it.next();
                Date dNow = new Timestamp(System.currentTimeMillis());
                doRow.setLastUpdateDateTime(dNow);
                doRow.setLastUpdateUser(user.getUserId());
                doRow.setAccxConStatus(Constants.INACTIV);

                iRet = AccxConceptsDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
        return iRet;
    }

    /**Función encargada de agregar nuevos servicios a una cuenta
     * @param doList es la lista de servicios a agregarse
     * @param conGlobal es la conexión
     * @return regresa 1 o 0 segun se hizo o no la inserción
     * @throws com.tecmty.SCAException si ocurre la exepcion quiere decir que el servicio ya lo tenia la cuenta pero inactivo
     * asi que se procede nuevamente a activarlo
     */
    protected int InsertMany(List doList, 
                             Connection conGlobal) throws SQLException {
        int iRet = 0;

        for (Iterator it = doList.iterator(); it.hasNext(); ) {
            AccxConceptsDO doRow = new AccxConceptsDO();
            doRow = (AccxConceptsDO)it.next();
            try {
                iRet = AccxConceptsDAO.insert(doRow, conGlobal);
            } catch (SQLException e) {
                //si es 0 no hizo la insercion porque quiere decir que el concepto ya estaba pero inactivo
                //asi que se hace la actualizacion a activo
                AccxConceptsDO doFilter = new AccxConceptsDO();
                doFilter.setAccId(doRow.getAccId());
                doFilter.setConId(doRow.getConId());
                try {
                    iRet = AccxConceptsDAO.update(doRow, doFilter, conGlobal);
                } catch (Exception f) {
                    throw new SQLException(f.getMessage());
                }

            }

        }

        return iRet;
    }


    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    /**Función encargada de actualizar los datos de la captura de la orden de micromedición
     * @param doRow Es el objeto que contiene los datos a actualizarse
     * @param doFilter Es el objeto que contiene el filtrado para hacer la actualización
     * @param conGlobal Es el objeto que establece la conexión
     * @return regresa 0 o 1 segun se haya o no realizado la actualización
     * @throws com.tecmty.SCAException , si algun dato esta incorrecto se manda una exepción
     */
    private int updateInspection(String bandTarifa, String bandTarifa2, 
                                 DataObject doRow, DataObject doFilter, 
                                 Connection conGlobal) throws SCAException, 
                                                              SQLException {
        int iRet = 0;
        int iRetMet = 0;
        int iRetCln = 0;
        int iRetAcc = 0;
        int iRetReq = 0;
        Connection con = conGlobal;
        try {
            if (con == null) {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                con.setAutoCommit(false);
            }
            iRet = 
InspectionsDAO.update(InspectionsMngr.buildRowForUpdateInspections(doRow), 
                      (InspectionsDO)doFilter, con);
            if (iRet == 0) {
                iRet = 2;
            } else if (iRet == 1)
                iRet = 0;

            /*  MetersDO metTmp = InspectionsMngr.buildRowForUpdateCatMeters((InspectionsVO)doRow);
            if (metTmp != null) {
                Date dNow = new Timestamp(System.currentTimeMillis());
                metTmp.setLastUpdateDateTime(dNow);
                metTmp.setLastUpdateUser(((InspectionsVO)doRow).getLastUpdateUser());
                iRetMet =
                        MetersDAO.update(metTmp, InspectionsMngr.buildFilterForUpdateCatMeters((InspectionsVO)doRow),
                                         con);
                if (iRetMet == 0) {
                    iRetMet = 2;
                } else if (iRetMet == 1)
                    iRetMet = 0;
            }*/
            ClientsDO doTmp = 
                InspectionsMngr.buildRowForUpdateClients((InspectionsVO)doRow);
            if (doTmp != null) {
                Date dNow = new Timestamp(System.currentTimeMillis());
                doTmp.setLastUpdateDateTime(dNow);
                doTmp.setLastUpdateUser(((InspectionsVO)doRow).getLastUpdateUser());
                iRetCln = 
                        ClientsDAO.update(doTmp, InspectionsMngr.buildFilterForUpdateClients((InspectionsVO)doRow), 
                                          con);
                if (iRetCln == 0) {
                    iRetCln = 2;
                } else if (iRetCln == 1)
                    iRetCln = 0;

            }
            AccountsDO doTemp = 
                InspectionsMngr.buildRowForUpdateAccounts(bandTarifa, 
                                                          bandTarifa2, 
                                                          (InspectionsVO)doRow);
            if (doTemp != null) {
                Date dNow = new Timestamp(System.currentTimeMillis());
                doTemp.setLastUpdateDateTime(dNow);
                doTemp.setLastUpdateUser(((InspectionsVO)doRow).getLastUpdateUser());
                iRetAcc = 
                        AccountsDAO.update(doTemp, InspectionsMngr.buildFilterForUpdateAccounts((InspectionsVO)doRow), 
                                           con);
                if (iRetAcc == 0) {
                    iRetAcc = 2;
                } else if (iRetAcc == 1)
                    iRetAcc = 0;

            }
            RequestDO reqTmp = 
                InspectionsMngr.buildRowForUpdateRequest((InspectionsVO)doRow);
            if (reqTmp != null) {
                Date dNow = new Timestamp(System.currentTimeMillis());
                reqTmp.setLastUpdateDateTime(dNow);
                reqTmp.setLastUpdateUser(((InspectionsVO)doRow).getLastUpdateUser());
                iRetReq = 
                        RequestDAO.update(reqTmp, InspectionsMngr.buildFilterForUpdateRequest((InspectionsVO)doRow), 
                                          con);
                if (iRetReq == 0) {
                    iRetReq = 2;
                } else if (iRetReq == 1)
                    iRetReq = 0;

            }


            if /*|| iRetReq ==2*/(iRetMet == 2 || iRetCln == 2 || 
                                  iRetAcc == 2 || iRet == 2) {
                //con.rollback();
                throw new SQLException("ERROR");
            }
            if /*&& iRetReq == 0*/(iRetMet == 0 && iRetCln == 0 && 
                                   iRetAcc == 0 && iRet == 0) {
                //con.commit();
            }
        } catch (Exception e) {
            /*try {
                con.rollback();
            } catch (SQLException e1) {
                throw new SCAException(e1);
            }*/
            throw new SQLException(e.getMessage());
        } /*finally {
            con = null;
        }*/
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)InspectionsDAO.select((InspectionsDO)doFilter, (InspectionsDO)null, 
                                                      conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        lRet = 
InspectionsDAO.getInspectionsVO((InspectionsVO)doFilter, "i.ins_id desc");
        return lRet;
    }


    protected InspectionsVO findNoti(DataObject doFilter) throws SCAException {
        InspectionsVO voRet = null;

        try {
            voRet = 
                    InspectionsDAO.getInspectionsNotiVO((InspectionsVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return voRet;
    }

    /**
     * 
     * Hace una búsqueda de todos los datos asociados a una cuenta especifica
     * 
     * @param doFilter Filtros por los que se hara la búsqueda
     * @return
     * @throws com.tecmty.SCAException
     */
    protected InspectionsVO findCuenta(DataObject doFilter) throws SCAException {
        InspectionsVO voRet = null;

        try {
            voRet = 
                    InspectionsDAO.getInspectionsCuentaVO((InspectionsVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return voRet;
    }

    /**
     * 
     * Hace una búsqueda de todos los datos asociados a un no. de folio especifico
     * 
     * @param doFilter Filtros por los que se hara la búsqueda
     * @return
     * @throws com.tecmty.SCAException
     */
    protected InspectionsVO findFolio(DataObject doFilter) throws SCAException {
        InspectionsVO voRet = null;

        try {
            voRet = 
                    InspectionsDAO.getInspectionsFolioVO((InspectionsVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return voRet;
    }


    /**Función encargada de construir el objeto que tendrá los datos a actualizarse
     * @param form es el objeto de donde se toman los datos
     * @param request
     * @return regresa un DataObject con los datos que se van a actualizar
     * @throws com.tecmty.SCAException , si algun dato viene incorrecto, se manda una excepcion
     */
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        InspectionsForm forma = (InspectionsForm)form;
        InspectionsVO doRow = new InspectionsVO();
        String sTmp = null;
        UserSession user = getUser(request);
        doRow.setLastUpdateUser(user.getUserId());
        if ((sTmp = forma.getInsId4e()) != null && sTmp.length() != 0)
            doRow.setInsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAccId4e()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAdults4e()) != null && sTmp.length() != 0)
            doRow.setAdults(Long.parseLong(sTmp));
        if ((sTmp = forma.getAlberca4e()) != null && sTmp.length() != 0)
            doRow.setPool(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnomaly4e()) != null && sTmp.length() != 0)
            doRow.setAnomaly(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnomalyMeter4e()) != null && sTmp.length() != 0)
            doRow.setAnomalyMeter(Long.parseLong(sTmp));
        if ((sTmp = forma.getComercialCal()) != null && sTmp.length() != 0)
            doRow.setComercialCal(sTmp);
        if ((sTmp = forma.getApAire4e()) != null && sTmp.length() != 0)
            doRow.setAirConditioner(Long.parseLong(sTmp));
        if ((sTmp = forma.getBomba4e()) != null && sTmp.length() != 0)
            doRow.setPump(Long.parseLong(sTmp));
        if ((sTmp = forma.getCelular4e()) != null && sTmp.length() != 0)
            doRow.setClnTelCel(sTmp);
        if ((sTmp = forma.getChildren4e()) != null && sTmp.length() != 0)
            doRow.setChildren(Long.parseLong(sTmp));
        if ((sTmp = forma.getCisterna4e()) != null && sTmp.length() != 0)
            doRow.setCistern(Long.parseLong(sTmp));
        if ((sTmp = forma.getComments4e()) != null && sTmp.length() != 0)
            doRow.setComments(sTmp);
        if ((sTmp = forma.getFecha4e()) != null && sTmp.length() != 0) {
            try {
                doRow.setExecutionDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        if ((sTmp = forma.getFolio()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(forma.getFolio()));
        if ((sTmp = forma.getFolId4e()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        doRow.setInternalLeak(Long.parseLong(forma.getFugaInterna4e()));
        if ((sTmp = forma.getHidro4e()) != null && sTmp.length() != 0)
            doRow.setHidro(Long.parseLong(sTmp));
        if ((sTmp = forma.getInspector4e()) != null && sTmp.length() != 0)
            doRow.setInspector(sTmp);
        if ((sTmp = forma.getRealAttendant4e()) != null && sTmp.length() != 0)
            doRow.setrealAttendant(sTmp);
        if ((sTmp = forma.getJardin4e()) != null && sTmp.length() != 0)
            doRow.setGarden(Double.parseDouble(sTmp));
        if ((sTmp = forma.getIrrigationType4e()) != null)
            doRow.setIrrigationType(Long.parseLong(sTmp));
        else
            doRow.setIrrigationType(-1);

        if ((sTmp = forma.getLectureMeter4e()) != null && sTmp.length() != 0)
            doRow.setLectureMeter(Double.parseDouble(sTmp));
        if ((sTmp = forma.getLotComments4e()) != null && !sTmp.equals("-1"))
            doRow.setObsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPipeDiameter4e()) != null && !sTmp.equals("-1"))
            doRow.setPipeDiameter(Long.parseLong(sTmp));
        if ((sTmp = forma.getPromSug4e()) != null && sTmp.length() != 0)
            doRow.setAverageSuggested(Long.parseLong(sTmp));
        if ((sTmp = forma.getResult4e()) != null && sTmp.length() != 0)
            doRow.setResult(Long.parseLong(sTmp));
        doRow.setStatus(Constants.TERMINADA);
        if ((sTmp = forma.getTanque4e()) != null && sTmp.length() != 0)
            doRow.setTank(Long.parseLong(sTmp));
        if ((sTmp = forma.getTelefono4e()) != null && sTmp.length() != 0)
            doRow.setClnTel(sTmp);
        if ((sTmp = forma.getTelefono24e()) != null && sTmp.length() != 0)
            doRow.setClnTel2(sTmp);
        if ((sTmp = forma.getWashingMachine4e()) != null && sTmp.length() != 0)
            doRow.setWashingMachine(Long.parseLong(sTmp));
        if ((sTmp = forma.getWc4e()) != null && sTmp.length() != 0)
            doRow.setWc(Long.parseLong(sTmp));
        if ((sTmp = forma.getInspector4e()) != null && sTmp.length() != 0)
            doRow.setInspector(sTmp);
        //if ((sTmp = forma.getTarifa4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
        if ("true".equals(forma.getBandTarifa())) {
            if ((sTmp = forma.getTarifaCombo()) != null && 
                sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setTrfId(Long.parseLong(sTmp));
            if ((sTmp = forma.getGiro4e()) != null && !sTmp.equals("-1"))
                doRow.setIndId(Long.parseLong(sTmp));
        }
        if ((sTmp = forma.getMeter4e()) != null && sTmp.length() != 0) {
            doRow.setMeter(sTmp);
            doRow.setMeterValidate(Constants.POR_VERIFICAR);
        }
        if ((sTmp = forma.getMarca4e()) != null && sTmp.length() != 0)
            doRow.setInsMetMbr(Long.parseLong(sTmp));

        return doRow;
    }

    /**Función declara porque hereda de una clase superior, no se utiliza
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
            InspectionsDO doFilter = new InspectionsDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    /**Función encagada de realizar un filtrado para la realización de las búsquedas
     * @param form , es el objeto de donde se toman los datos para realizar el filtrado
     * @param request
     * @return regresa un DataObject con los datos mediante el cual se realizaran los filtrados
     * @throws com.tecmty.SCAException , si algun dato viene incorrecto, se manda una excepcion
     */
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        InspectionsForm forma = (InspectionsForm)form;
        InspectionsVO doRow = new InspectionsVO();
        String sTmp = null;
        if ((sTmp = forma.getNotiInicial()) != null && sTmp.length() != 0)
            doRow.setInsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getNotiFinal()) != null && sTmp.length() != 0)
            doRow.setNotiFinal(Long.parseLong(sTmp));
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFechaInicial()) != null && sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setInsertDate(fdateComp);
            } catch (ParseException e) {
                throw new SCAException(e);
            }   
        }
        if ((sTmp = forma.getFechaFinal()) != null && sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setFechaFinal(fdateComp);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setStatus(sTmp);
        if ((sTmp = forma.getInspector()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setInspector(sTmp);
        if ((sTmp = forma.getLotComments()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setObsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getResult()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setResult(Long.parseLong(sTmp));
        if ((sTmp = forma.getOriginDep()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setOriginDep(Long.parseLong(sTmp));
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMeter()) != null && sTmp.length() != 0)
            doRow.setAccMeter(sTmp);
        if ((sTmp = forma.getAnomaly()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAnomaly(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubsistema(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSector(Long.parseLong(sTmp));
        if (forma.getFolioContrato().equals("S")) {
            doRow.setFolioContrato(1);
        }
        return doRow;
    }

    /**Función encargada de realizar un filtrado después de insertar una orden de inspección
     * @param form , es el objeto de donde se toman los datos para filtrar
     * @return regresa un DataObject que contiene los filtrados que se van a realizar
     * @throws com.tecmty.SCAException , si algún dato viene incorrecto, se manda una exepción
     */
    protected DataObject buildFilterForFindInsert(FormBase form) throws SCAException {
        InspectionsForm forma = (InspectionsForm)form;
        InspectionsVO doRow = new InspectionsVO();
        String sTmp = null;

        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));

        return doRow;
    }

    /**Función encargada de contruir un registro para insertar una orden de inspección
     * @param form , es el objeto mediante el cual se toman los datos
     * @param request
     * @return regresa un DataObject con los datos que se van a insertar
     * @throws com.tecmty.SCAException , si algun dato viene incorrecto, se manda una exepción
     */
    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        InspectionsForm forma = (InspectionsForm)form;
        InspectionsVO doRow = new InspectionsVO();

        String sTmp = null;
        UserSession user = getUser(request);
        doRow.setCreatedUser(user.getUserId());
        doRow.setOriginDep(user.getDepartment());
        doRow.setLastUpdateUser(user.getUserId());
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAttendant4e()) != null && sTmp.length() != 0)
            doRow.setAttendant(sTmp);
        if ((sTmp = forma.getApplicant4e()) != null && sTmp.length() != 0)
            doRow.setApplicant(sTmp);
        if ((sTmp = forma.getTel24e()) != null && sTmp.length() != 0)
            doRow.setClnTel2(sTmp);
        if ((sTmp = forma.getTelCel4e()) != null && sTmp.length() != 0)
            doRow.setClnTelCel(sTmp);
        if ((sTmp = forma.getAnomaly4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1")) {
            doRow.setAnomaly(Long.parseLong(sTmp));
        } else
            doRow.setAnomaly(0);
        //forma.setAccId(null);
        //forma.setFolId(null);
        doRow.setModId(InspectionsMngr.buildFilterForFindModulo());

        if (doRow.getAccId() > 0) {
            InspectionsVO doRowHis = new InspectionsVO();
            List lHis = null;
            try {
                lHis = 
InspectionsMngr.getHisAccountInspection(Long.parseLong(forma.getAccId()));
                doRowHis = (InspectionsVO)lHis.get(0);

                if (doRowHis.getLotId() > 0)
                    doRow.setHisLotId(doRowHis.getLotId());
                if (doRowHis.getClnId() > 0)
                    doRow.setHisClnId(doRowHis.getClnId());
                if (doRowHis.getTrfId() > 0)
                    doRow.setHisRteId(doRowHis.getTrfId());
                if (doRowHis.getIndId() >= 0)
                    doRow.setHisIndId(doRowHis.getIndId());
                if (doRowHis.getAccMeter() != null && 
                    doRowHis.getAccMeter().length() > 1)
                    doRow.setHisMetId(doRowHis.getAccMeter());
                if (doRowHis.getMbrId() > -1)
                    doRow.setHisMbrId(doRowHis.getMbrId());
                if (doRowHis.getTacId() > -1)
                    doRow.setHisTacId(doRowHis.getTacId());
                if (doRowHis.getAccDiameter() >= 0)
                    doRow.setHisAccDiameter(doRowHis.getAccDiameter());
                if (doRowHis.getDueMonths() >= 0)
                    doRow.setHisDueMonths(doRowHis.getDueMonths());
                if (doRowHis.getCccPeriod() != null && 
                    doRowHis.getCccPeriod().length() > 1)
                    doRow.setHisInvoiceMonth(doRowHis.getCccPeriod());
                if (doRowHis.getFechaInstalacion() != null)
                    doRow.setHisMetInstalationDate(doRowHis.getFechaInstalacion());
                if (doRowHis.getAccAverageConsumtion() >= 0)
                    doRow.setHisAverageConsumtion(doRowHis.getAccAverageConsumtion());


            } catch (SQLException e) {
                throw new SCAException(e);
            }
            if (!InspectionsMngr.inspectionStatusValidate(doRow.getAccId())) {
                try {
                    doRow.setInsId(InspectionsDAO.getInsId());
                    request.setAttribute("altaOTI.insId", 
                                         Constants.INSPECCIONES_NUMERO_INSPECCION + 
                                         (doRow.getInsId()));
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                return doRow;
            } else {
                request.setAttribute("validaStatus", 
                                     new Long(doRow.getAccId()));
                return null;
            }
        } else {
            if (!InspectionsMngr.inspectionStatusValidateFolio(doRow.getFolId())) {
                try {
                    doRow.setInsId(InspectionsDAO.getInsId());
                    request.setAttribute("altaOTI.insId", 
                                         Constants.INSPECCIONES_NUMERO_INSPECCION + 
                                         (doRow.getInsId()));
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                return doRow;
            } else {
                request.setAttribute("validaStatusFolio", 
                                     new Long(doRow.getFolId()));
                return null;
            }
        }


    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        InspectionsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new InspectionsDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    /**Función encargada de realizar un filtrado por inspección (NOTI), despues de haber realizado la inserción
     * @param form , es el objeto que contiene los datos mediante la cual se realiza el filtrado
     * @param request
     * @return regresa un DataObject que contiene los datos mediante el cual se realizará el filtrado
     * @throws com.tecmty.SCAException
     */
    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        InspectionsVO doRow = new InspectionsVO();
        doRow.setInsId(Long.parseLong(((InspectionsForm)form).getInsId4e()));

        return doRow;
    }


    /**Función encargada de cargar los datos generales de la inspección al momento de capturarla
     * @param sourceDO es el objeto que contiene los datos a mostrar en pantalla
     * @param form es el objeto a la cual se le asignan los valores que contiene el sourceDO
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        InspectionsVO doRow = (InspectionsVO)sourceDO;
        InspectionsForm forma = (InspectionsForm)form;

        forma.setAdults4e("");
        forma.setAlberca4e("");
        forma.setAnomaly4e("");
        forma.setApAire4e("");
        forma.setApplicant4e("");
        forma.setAttendant4e("");
        forma.setBomba4e("");
        forma.setCelular4e("");
        forma.setChildren4e("");
        forma.setCisterna4e("");
        forma.setClientType4e("");
        forma.setComments4e("");
        forma.setDireccion4e("");
        forma.setFecha4e("");
        forma.setFolId4e("");
        forma.setFugaInterna4e("");
        forma.setHidro4e("");
        forma.setJardin4e("");
        forma.setIrrigationType4e("");
        forma.setLectureMeter4e("");
        forma.setLotComments4e("");
        forma.setMeter4e("");
        forma.setOriginDep4e("");
        forma.setPersonas4e("");
        forma.setPipeDiameter4e("");
        forma.setPipeDiametertoma4e("");
        forma.setPromSug4e("");
        forma.setResult4e("");
        forma.setSector4e("");
        forma.setStatus4e("");
        forma.setSubsistema4e("");
        forma.setTanque4e("");
        forma.setTarifa4e("");
        forma.setPrioridadCuenta("");
        forma.setBandTarifa("false");
        forma.setBandTarifa2("false");
        forma.setTelefono4e("");
        forma.setTelefono24e("");
        forma.setWashingMachine4e("");
        forma.setWc4e("");
        forma.setRealAttendant4e("");
        forma.setMarca4e("");

        if (doRow != null) {
            forma.setAdults4e(Long.toString(doRow.getAdults()));
            forma.setAlberca4e(Long.toString(doRow.getPool()));
            forma.setAnomaly4e(Long.toString(doRow.getAnomaly()));
            forma.setApAire4e(Long.toString(doRow.getAirConditioner()));
            forma.setApplicant4e(doRow.getApplicant());
            forma.setAttendant4e(doRow.getAttendant());
            forma.setBomba4e(Long.toString(doRow.getPump()));
            forma.setCelular4e(doRow.getClnTelCel());
            forma.setChildren4e(Long.toString(doRow.getChildren()));
            forma.setCisterna4e(Long.toString(doRow.getCistern()));
            //forma.setClientType4e(Long.toString(doRow.getClientType()));
            forma.setComments4e(doRow.getComments());
            forma.setDireccion4e(doRow.getClnFiscalAddr());
            if (doRow.getCaptureDate() != null)
                forma.setFecha4e(Constants.DATE_FORMAT.format(doRow.getCaptureDate()));
            else
                forma.setFecha4e(Constants.DATE_FORMAT.format(new Date()));
            forma.setFolId4e(Long.toString(doRow.getFolId()));
            forma.setFugaInterna4e(Long.toString(doRow.getInternalLeak()));
            forma.setHidro4e(Long.toString(doRow.getHidro()));
            forma.setInsId4e(Long.toString(doRow.getInsId()));
            forma.setJardin4e(Double.toString(doRow.getGarden()));
            forma.setIrrigationType4e(Long.toString(doRow.getIrrigationType()));
            forma.setLectureMeter4e(Double.toString(doRow.getLectureMeter()));
            forma.setLotComments4e(Long.toString(doRow.getObsId()));
            forma.setMeter4e(doRow.getAccMeter());
            forma.setOriginDep4e(Long.toString(doRow.getOriginDep()));
            forma.setPersonas4e(Long.toString(doRow.getPersons()));
            forma.setPipeDiameter4e(Long.toString(doRow.getDiameterId()));
            forma.setPromSug4e(Long.toString(doRow.getAverageSuggested()));
            forma.setResult4e(Long.toString(doRow.getResult()));
            forma.setSector4e(doRow.getSecName());
            forma.setStatus4e(doRow.getStatus());
            forma.setSubsistema4e(doRow.getSubName());
            forma.setTanque4e(Long.toString(doRow.getTank()));
            //forma.setTarifa4e(doRow.getTrfDescription());
            forma.setTelefono4e(doRow.getClnTel());
            forma.setTelefono24e(doRow.getClnTel2());
            forma.setWashingMachine4e(Long.toString(doRow.getWashingMachine()));
            forma.setWc4e(Long.toString(doRow.getWc()));
            forma.setRealAttendant4e(doRow.getRealAttendant());
            forma.setAnomaly4e(Long.toString(doRow.getAnomaly()));
            forma.setComercialCal(doRow.getComercialCal());
            forma.setAccId4e(Long.toString(doRow.getAccId()));


            forma.setTarifaCombo(Long.toString(doRow.getTrfId()));
            forma.setGiro4e(Long.toString(doRow.getIndId()));
            forma.setPrioridadCuenta(Long.toString(doRow.getRtePriority()));

            try {
                forma.setMarca4e(Long.toString(InspectionsMngr.getMbrIdACCOUNTS(Long.toString(doRow.getAccId()))));
            } catch (SQLException e) {
                log.error("Error al obtener los combos", e);
            }
        }
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        InspectionsMngr.combo(sesion);
        try {

            if (sesion.getAttribute("diametrosName") == null) {
                CatDiameterDO doOrder = new CatDiameterDO();
                doOrder.setDmtValue(0);
                List lTmp = 
                    CatDiameterDAO.select((CatDiameterDO)null, doOrder, null);
                sesion.setAttribute("diametrosName", (Object)lTmp);
            }

            if (sesion.getAttribute("inspectoresName") == null) {
                List lTmp = InspectionsMngr.getInspectoresName();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("inspectoresName", (Object)lTmp);
            }
            if (sesion.getAttribute("inspectoresNameInsert") == null) {
                List lTmp = InspectionsMngr.getInspectoresName();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("inspectoresNameInsert", (Object)lTmp);
            }
            if (sesion.getAttribute("catmetersbrand.METID") == null) {
                CatMetersBrandsDO doOrder = new CatMetersBrandsDO();
                doOrder.setMbrDescription("");
                List lTmp = 
                    CatMetersBrandDAO.select((CatMetersBrandsDO)null, doOrder, 
                                             null);
                sesion.setAttribute("catmetersbrand.METID", (Object)lTmp);
            }

            if (sesion.getAttribute("catobspred.OBSID") == null) {
                CatObservacionPredDO doOrder = new CatObservacionPredDO();
                doOrder.setObsDescription("");
                List lTmp = 
                    CatObservacionPredDAO.select((CatObservacionPredDO)null, 
                                                 doOrder, null);
                CatObservacionPredDO dotmp = new CatObservacionPredDO();
                dotmp.setObsId(-1);
                dotmp.setObsDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("catobspred.OBSID", (Object)lTmp);
            }

            if (sesion.getAttribute("anomaliasAlta") == null) {
                CatAnomaliasDO doOrder = new CatAnomaliasDO();
                doOrder.setAnmDescription("");
                CatAnomaliasDO doTmp = new CatAnomaliasDO();
                doTmp.setModId(InspectionsMngr.buildFilterForFindModulo());
                List lTmp = 
                    CatAnomaliasDAO.select((CatAnomaliasDO)doTmp, doOrder, 
                                           null);
                doTmp.setAnmId(-1);
                doTmp.setAnmDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("anomaliasAlta", (Object)lTmp);
            }
            if (sesion.getAttribute("anomaliasResultado") == null) {
                CatAnomaliasDO doOrder = new CatAnomaliasDO();
                doOrder.setAnmDescription("");
                CatAnomaliasDO doTmp = new CatAnomaliasDO();
                doTmp.setModId(MicromedicionMngr.buildFilterForFindModulo());
                List lTmp = 
                    CatAnomaliasDAO.select((CatAnomaliasDO)doTmp, doOrder, 
                                           null);
                sesion.setAttribute("anomaliasResultado", (Object)lTmp);
            }
            if (sesion.getAttribute("tipoclientes.TCLID") == null) {
                /*CatTipoClientesDO doOrder = new CatTipoClientesDO();
				doOrder.setTclDescription("");
				List lTmp =   CatTipoClientesDAO.select((CatTipoClientesDO)null, doOrder, null);
				sesion.setAttribute("tipoclientes.TCLID", lTmp);*/
            }
            if (sesion.getAttribute("catresultsI") == null) {
                CatResultsDO doOrder = new CatResultsDO();
                doOrder.setResDescription("");
                CatResultsDO doTmp = new CatResultsDO();
                doTmp.setModId(InspectionsMngr.buildFilterForFindModulo());
                List lTmp = 
                    CatResultsDAO.select((CatResultsDO)doTmp, doOrder, null);
                doTmp.setResId(-1);
                doTmp.setResDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("catresultsI", (Object)lTmp);
            }

            if (sesion.getAttribute("catresults.RESIDINS") == null) {
                CatResultsDO doOrder = new CatResultsDO();
                doOrder.setResDescription("");
                CatResultsDO doTmp = new CatResultsDO();
                doTmp.setModId(InspectionsMngr.buildFilterForFindModulo());
                List lTmp = 
                    CatResultsDAO.select((CatResultsDO)doTmp, doOrder, null);
                doTmp.setResId(-1);
                doTmp.setResDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("catresults.RESIDINS", (Object)lTmp);
            }

            if (sesion.getAttribute("catresults.Contrato") == null) {
                List lTmp = CatResultsDAO.getResultsInsContrato();
                sesion.setAttribute("catresults.Contrato", (Object)lTmp);
            }

            if (sesion.getAttribute("subsistema.SUBID") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("subsistema.SUBID", (Object)lTmp);
            }
            if (sesion.getAttribute("sectores.SECID") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sectores.SECID", (Object)lTmp);
            }
            if (sesion.getAttribute("tarifa.TARID") == null) {
                CatTarifasDO doOrder = new CatTarifasDO();
                doOrder.setRteId(0);
                List lTmp = 
                    CatTarifasDAO.select((CatTarifasDO)null, doOrder, null);
                CatTarifasDO dotmp = new CatTarifasDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tarifa.TARID", (Object)lTmp);
            }
            if (sesion.getAttribute("giro.GIRID") == null) {
                CatGirosDO doOrder = new CatGirosDO();
                doOrder.setIndDescription("");
                List lTmp = 
                    CatGirosDAO.select((CatGirosDO)null, doOrder, null);
                CatGirosDO dotmp = new CatGirosDO();
                dotmp.setIndId(-1);
                dotmp.setIndDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("giro.GIRID", (Object)lTmp);
            }
            if (sesion.getAttribute("departamentos.DEPID") == null) {

                DepartamentosDO doOrder = new DepartamentosDO();
                doOrder.setDeptoName("");
                List lTmp = 
                    DepartamentosDAO.select((DepartamentosDO)null, doOrder, 
                                            null);
                DepartamentosDO dotmp = new DepartamentosDO();
                dotmp.setDeptoId(-1);
                dotmp.setDeptoName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("departamentos.DEPID", (Object)lTmp);
            }

            if (sesion.getAttribute("inspecciones.Status") == null) {
                sesion.setAttribute("inspecciones.Status", 
                                    (Object)InspectionsDAO.getEstatusInspecciones());
            }
            if (sesion.getAttribute("riegoresults.RIEID") == null) {
                List lTmp = Constants.getEstadosMAAU();
                sesion.setAttribute("riegoresults.RIEID", (Object)lTmp);
            }
            if (sesion.getAttribute("lavadorasresults.LAVID") == null) {
                List lTmp = Constants.getEstadosLAVADORAS();
                sesion.setAttribute("lavadorasresults.LAVID", (Object)lTmp);
            }
            if (sesion.getAttribute("inspecciones.folioContrato") == null)
                sesion.setAttribute("inspecciones.folioContrato", 
                                    (Object)Constants.getEstadosTSI());
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    /**Función encargada de construir la lista de las ordenes de inspección que se van a imprimir
     * @param form , es el objeto que contiene la información de la cual se toman los datos
     * @return regresa una lista de las inspecciones que se van a imprimir
     * @throws com.tecmty.SCAException , si algun dato viene incorrecto, se manda una exepción
     */
    protected List buildRowsForPrint(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        InspectionsForm fIns = (InspectionsForm)form;
        String sId = fIns.getInsId4e();
        if (ids.length <= 0 || 
            (fIns.getInsId4e() != null && ids.length > 0 && "".equals(fIns.getInsId4e()))) {
            InspectionsDO doFilter = new InspectionsDO();
            if (sId.indexOf("{") == -1)
                sId = "{INS_ID=" + sId + "}";
            doFilter.buildPk(sId);
            lRet.add(Long.toString(doFilter.getInsId()));
        } else {
            for (int i = 0; i < ids.length; i++) {
                InspectionsDO doFilter = new InspectionsDO();
                try {
                    doFilter.buildPk(ids[i]);
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new SCAException("NO_ROW_SELECTED");
                }
                //doFilter.setClnId(Long.parseLong(ids[i])); Esta linea se omitió
                lRet.add(Long.toString(doFilter.getInsId()));
            }
            // fIns.setInsId4e("");
        }
        return lRet;
    }

    /**Función que se encarga de limpiar ciertos elementos en la pantalla
     * @param form, es el objeto que contiene la información que se va a mostrar
     */
    private void LimpiarPantalla(FormBase form) {
        InspectionsForm forma = (InspectionsForm)form;
        forma.setAccId("");
        forma.setFolId("");
        forma.setAxn("");

    }

    protected int cancelaMasivas(List doList, HttpServletRequest request, 
                                 Connection conGlobal) throws SCAException, 
                                                              SQLException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                InspectionsDO doRow = new InspectionsDO();
                InspectionsDO doFilter = (InspectionsDO)it.next();
                UserSession user = getUser(request);
                Date dNow = new Date();
                doRow.setLastUpdateUser(user.getUserId());
                doRow.setLastUpdateDateTime(dNow);
                doRow.setStatus(Constants.CANCELADA);
                iRet = InspectionsDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
        return iRet;
    }

}

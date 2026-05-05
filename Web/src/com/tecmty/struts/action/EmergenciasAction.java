package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatClaseFugaDO;
import com.tecmty.db.bean.CatOrigenFugaDO;
import com.tecmty.db.bean.CatTipoFugaDO;
import com.tecmty.db.bean.CatTipoNotificacionDO;
import com.tecmty.db.bean.CatTipoTelefonoDO;
import com.tecmty.db.bean.EmergenciesDO;
import com.tecmty.db.bean.EmergenciesVO;
import com.tecmty.db.bean.TecnicosVO;
import com.tecmty.db.dao.CatClaseFugaDAO;
import com.tecmty.db.dao.CatOrigenFugaDAO;
import com.tecmty.db.dao.CatTipoFugaDAO;
import com.tecmty.db.dao.CatTipoNotificacionDAO;
import com.tecmty.db.dao.CatTipoTelefonoDAO;
import com.tecmty.db.dao.EmergenciesDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.EmergenciesMngr;
import com.tecmty.mngr.QuejasMngr;
import com.tecmty.struts.form.EmergenciasForm;
import com.tecmty.struts.form.FormBase;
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


public class EmergenciasAction extends ActionBase {
    private static Log log = LogFactory.getLog(EmergenciasAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        HttpSession sesion = request.getSession();
        FormBase forma = (FormBase)form;
        ActionErrors aes = getErrors(request);
        EmergenciasForm emerForm = (EmergenciasForm)forma;


        if (forma.getAxn() == null) {
            fLimpiarPantalla(emerForm);
        }

        if ("cancelar".equals(forma.getAxn())) {
            sesion.removeAttribute("cancelar");
            emerForm.setAccId("");
            emerForm.setAccId4e("");
            emerForm.setAccIdEmergencias("");
        }
        if ("self.insert".equals(forma.getAxn())) {
            if (emerForm.getBandera() != null && 
                emerForm.getBandera().equals("SI")) {
                sesion.setAttribute("Aclaraciones", "OK");
                emerForm.setBandera("");
            } else {
                sesion.removeAttribute("Aclaraciones");
            }
            sesion.removeAttribute("backToAclarations");
            sesion.removeAttribute("cancelar");
            if (emerForm.getAccId().length() > 0) {
                sesion.setAttribute("backToAclarations", "OK");
                forma.reset(mapping, request);
                sRet = "insertRow";


                Date dNow = new Timestamp(System.currentTimeMillis());
                String fechaCompleta = 
                    Constants.DATE_TIME_FORMAT2.format(dNow);
                String sFecha = fechaCompleta.split("_")[0];
                String sHora = fechaCompleta.split("_")[1];
                String sMinuto = fechaCompleta.split("_")[3];
                String sMeridiano = fechaCompleta.split("_")[4];
                emerForm.setEmrDate4e(sFecha);
                emerForm.setHora4e(sHora);
                emerForm.setMinuto4e(sMinuto);
                emerForm.setAmPm4e(sMeridiano);
                forma.setAxn("findAccount");
            } else {

                sesion.setAttribute("cancelar", "OK");
                forma.reset(mapping, request);
                sRet = "insertRow";


                Date dNow = new Timestamp(System.currentTimeMillis());
                String fechaCompleta = 
                    Constants.DATE_TIME_FORMAT2.format(dNow);
                String sFecha = fechaCompleta.split("_")[0];
                String sHora = fechaCompleta.split("_")[1];
                String sMinuto = fechaCompleta.split("_")[3];
                String sMeridiano = fechaCompleta.split("_")[4];
                emerForm.setEmrDate4e(sFecha);
                emerForm.setHora4e(sHora);
                emerForm.setMinuto4e(sMinuto);
                emerForm.setAmPm4e(sMeridiano);

            }
        }

        if ("insertEmergency".equals(forma.getAxn())) {

            EmergenciesVO voTmp = 
                (EmergenciesVO)(buildRowForInsert(forma, request));
            if (voTmp != null) {
                long iRet = 0;
                long accId = 0;

                try {
                    accId = EmergenciesMngr.getAccId(voTmp.getAccId());
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                if (accId == 0 && emerForm.getAccId() != null && 
                    emerForm.getAccId().length() != 0) {
                    request.setAttribute("noExisteCuenta", 
                                         Constants.CUENTA_CLIENTE_INEXISTENTE);
                    sRet = "insertRow";

                } else {
                    iRet = insertEmergency(voTmp, null);
                    if (iRet == 0) {
                        saveErrors(request, aes);
                        request.setAttribute("emergencias.emergenciaserror", 
                                             "OK");

                        sRet = "insertRow";
                    }

                }
            } else {
                long iRet = 0;
                iRet = insertEmergency(voTmp, null);
                if (iRet == 0) {
                    aes.add("emergencias.emergenciaserror", 
                            new ActionMessage("emergencias.emergenciaserror"));
                    saveErrors(request, aes);
                    request.setAttribute("emergencias.emergenciaserror", "OK");

                    sRet = "insertRow";
                }
            }
            if (voTmp != null) {
                emerForm.setEmrId(String.valueOf(voTmp.getEmrId()));
                List regs = new ArrayList();
                regs = find(buildFilterForFind(emerForm, request), null);
                if (regs.size() > 0) {
                    pager.setPager(regs);
                    pager.setPageSize(regs.size());
                }
                emerForm.setEmrId("");
                emerForm.setEmrFinal("");
            } else {
                request.setAttribute("emergenciaExistente", 
                                     Constants.EMERGENCIAS_EXISTENTE);

                sRet = "insertRow";
            }

            if (sesion.getAttribute("Aclaraciones") != null && 
                sesion.getAttribute("Aclaraciones").equals("OK")) {
                try {
                    List lEmergencias = 
                        AclaracionesMngr.getEmergenciesAccount(emerForm.getAccId());
                    request.setAttribute("datosEmergencias", 
                                         (Object)lEmergencias);

                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                sRet = "aclaraEmergencias";
                sesion.removeAttribute("Aclaraciones");
            }


        }


        if ("findAccount".equals(forma.getAxn())) {
            DataObject doTmp = 
                findCuenta(EmergenciesMngr.filter4FindCuenta(forma));
            if (doTmp != null && doTmp.size() != 0) {
                EmergenciesVO voTmp = (EmergenciesVO)doTmp;
                emerForm.setEmrPhone4e(voTmp.getClnTel());
                emerForm.setEmrAdress4e(voTmp.getDomicilio());
                emerForm.setEmrCaller4e(voTmp.getCliente());
                request.setAttribute("busquedaAccount", doTmp);
                sRet = "insertRow";
            } else {
                //request.setAttribute("noExisteCuenta", 
                //                    Constants.CUENTA_CLIENTE_INEXISTENTE);
                sRet = "insertRow";
            }

        }

        if ("self.edit".equals(forma.getAxn())) {
            sesion.removeAttribute("backToAclarations");
            sesion.removeAttribute("Aclaraciones");
            sesion.setAttribute("cancelar", "OK");
            String eId = emerForm.getEmrId4e();
            EmergenciesVO voTmp = EmergenciesMngr.getEmergencias(eId);
           // if (voTmp.getAccId() > 0) se comento porque no dejaba llenar el request cuando la emergencia no tenia una cuenta
                request.setAttribute("emergenciasCuenta", voTmp);
            request.setAttribute("emergenciasModificacion", voTmp);
            do2form4edit(voTmp, forma);
            sRet = "editRow";
        }
        if ("self.editAclarations".equals(forma.getAxn())) {
            sesion.setAttribute("Aclaraciones","OK");
            sesion.removeAttribute("cancelar");
            sesion.setAttribute("backToAclarations", "OK");
            String eId = emerForm.getEmrId4e();
            EmergenciesVO voTmp = EmergenciesMngr.getEmergencias(eId);
          //  if (voTmp.getAccId() > 0)
                request.setAttribute("emergenciasCuenta", voTmp);
            request.setAttribute("emergenciasModificacion", voTmp);
            do2form4edit(voTmp, forma);
            sRet = "editRow";
        }

        if ("self.update".equals(forma.getAxn())) {
                 EmergenciesDO doFilter = 
                (EmergenciesDO)buildFilterForUpdate(forma, request);
            EmergenciesDO doRow = 
                (EmergenciesDO)buildRowForUpdate(forma, request);
            update(doRow, doFilter, null);
            List regs = new ArrayList();
            regs = find(doFilter, null);
            if (regs.size() > 0) {
                pager.setPager(regs);
                pager.setPageSize(regs.size());
            }
            if(sesion.getAttribute("Aclaraciones") != null && sesion.getAttribute("Aclaraciones").equals("OK")){
                try {
                    List lEmergencias = 
                        AclaracionesMngr.getEmergenciesAccount(emerForm.getAccId());
                    request.setAttribute("datosEmergencias", 
                                         (Object)lEmergencias);

                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                sRet="aclaraEmergencias";
                sesion.removeAttribute("Aclaraciones");
            }
            else{
                sRet = "success";

            }
        }

        return sRet;
    }

    private void fLimpiarPantalla(EmergenciasForm emerForm) {
        emerForm.setEmrId("");
        emerForm.setEmrFinal("");
        emerForm.setAccId("");
        emerForm.setLcId("-1");
        emerForm.setLoId("-1");
        emerForm.setEmrCaller("");
        emerForm.setEmrPhone("");
        emerForm.setPtId("-1");
        emerForm.setTechniciansName("-1");
        emerForm.setFechaInicial("");
        emerForm.setFechaFinal("");
        emerForm.setHora("");
        emerForm.setMinuto("");
        emerForm.setAmPm("-1");
        emerForm.setEmrTruth("-1");
        emerForm.setEmrStatus("-1");
        emerForm.setNtId("-1");
    }

    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       SCAException, 
                                                       ServletException {
        FormBase lf = (FormBase)form;
        EmergenciasForm fEmergencias = (EmergenciasForm)lf;
        ActionForward afRet = null;
        Connection con = null;
        List lTmp = null;
        UserSession user = getUser(request);
        HttpSession session = request.getSession();
        try {
            lTmp = buildRowsForPrint(fEmergencias);
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            String sTmp = QuejasMngr.printQueja(lTmp, user, con);
            if ("doForward.printEmergencia".equals(lf.getAxn())) {
                long rdtId = Long.parseLong(sTmp);
                ReportCaller rc = 
                    new ReportCaller("REP36_EMERGENCIAS.rdf", "CACHE", "", 
                                     "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            }

        } catch (Exception ex) {
            log.error(ex);
            try {
                con.rollback();
            } catch (SQLException e) {
                log.error( e.getMessage() );
            }
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.debug(e.getMessage());
                throw new SCAException(e);
            }
        }

        return afRet;
    }


    private int insertEmergency(DataObject doRow, 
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
            EmergenciesDO doTmp = 
                EmergenciesMngr.getEmergenciesRows((EmergenciesVO)doRow);
            if (doTmp != null)

            {
                iRet = EmergenciesDAO.insert(doTmp, con);
            }

            con.commit();
            return 1;
        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException el) {
                throw new SCAException(el);
            }
            log.error(e.getMessage());
        } finally {
            con = null;
        }
        return iRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = EmergenciesDAO.insert((EmergenciesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                EmergenciesDO doRow = new EmergenciesDO();
                EmergenciesDO doFilter = (EmergenciesDO)it.next();
                doRow.setEmrStatus(Constants.INACTIV);
                iRet = EmergenciesDAO.update(doRow, doFilter, conGlobal);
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
EmergenciesMngr.UpdateEmergencies((EmergenciesDO)doRow, (EmergenciesDO)doFilter, 
                                  null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;


        return doRet;
    }

    protected EmergenciesVO findCuenta(DataObject doFilter) throws SCAException {
        EmergenciesVO voRet = null;
        try {
            voRet = 
                    EmergenciesDAO.getEmergenciasCuentaVO((EmergenciesVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;

        lRet = 
EmergenciesDAO.getEmergenciesVO((EmergenciesVO)doFilter, "emr.emr_id");
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        EmergenciasForm forma = (EmergenciasForm)form;
        EmergenciesVO doRow = new EmergenciesVO();

        String sTmp = null;
        UserSession user = getUser(request);
        doRow.setCreatedUser(user.getUserId());
        doRow.setLastUpdateUser(user.getUserId());
        Date dNow = new Timestamp(System.currentTimeMillis());
        doRow.setCreatedDatetime(dNow);
        doRow.setEmrStatus(Constants.LLAMADA_PENDIENTE);
        /*
        try {
            doRow.setEmrId(EmergenciesMngr.getEmergenciesSeq(null));
        } catch (SQLException e) {
            log.error("error al filtar por ID de emergencia: " + 
                      e.getMessage());
        }*/
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getEmrAdress4e()) != null && sTmp.length() != 0)
            doRow.setEmrAdress(sTmp);
        if ((sTmp = forma.getEmrPhone4e()) != null && sTmp.length() != 0)
            doRow.setEmrPhone(sTmp);
        if ((sTmp = forma.getEmrStreetsBetween4e()) != null && 
            sTmp.length() != 0)
            doRow.setEmrStreetsBetween(sTmp);
        if ((sTmp = forma.getEmrComments4e()) != null && sTmp.length() != 0)
            doRow.setEmrComments(sTmp);
        if ((sTmp = forma.getEmrCaller4e()) != null && sTmp.length() != 0)
            doRow.setEmrCaller(sTmp);
        if ((sTmp = forma.getLcId4e()) != null && !sTmp.equals("-1"))
            doRow.setLcId(Long.parseLong(sTmp));
        if ((sTmp = forma.getNtId4e()) != null && !sTmp.equals("-1"))
            doRow.setNtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTchnId4e()) != null && !sTmp.equals("-1"))
            doRow.setTchnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getLoId4e()) != null && !sTmp.equals("-1"))
            doRow.setLoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPtId4e()) != null && !sTmp.equals("-1"))
            doRow.setPtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getEmrTruth4e()) != null && sTmp.length() != 0)
            doRow.setEmrTruth(Long.parseLong(sTmp));
        if((sTmp = forma.getCreatedUser())!= null && sTmp.length() != 0 && 
            sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setCreatedUser(sTmp);
        if ((sTmp = forma.getEmrDate4e()) != null && sTmp.length() != 0) {
            try {
                doRow.setEmrDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        }
        if ((sTmp = forma.getEmrHour4e()) != null && sTmp.length() != 0)
            doRow.setEmrHour(sTmp);

        if (forma.getAccId() != null && 
            forma.getAccId().length() != 0) { //aqui valido que me hayan ingresado una cuenta
            if (!EmergenciesMngr.emergenciaStatusValidacion(doRow.getAccId())) {
                try {
                    doRow.setEmrId(EmergenciesDAO.getEmrId());
                    request.setAttribute("altaEmergencia.emrId", 
                                         Constants.EMERGENCIAS_NUMERO_EMERGENCIA + 
                                         (doRow.getEmrId()));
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
            try {
                doRow.setEmrId(EmergenciesDAO.getEmrId());
                request.setAttribute("altaEmergencia.emrId", 
                                     Constants.EMERGENCIAS_NUMERO_EMERGENCIA + 
                                     (doRow.getEmrId()));
                return doRow;
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }

    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {

        EmergenciasForm forma = (EmergenciasForm)form;
        EmergenciesDO doRow = new EmergenciesDO();
        String sTmp = null;

        try {
            if ((sTmp = forma.getCreatedUser4e()) != null && sTmp.length() != 0)
                doRow.setCreatedUser(sTmp);
            if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
                doRow.setAccId(Long.parseLong(sTmp));
            if ((sTmp = forma.getEmrAdress4e()) != null && sTmp.length() != 0)
                doRow.setEmrAdress(sTmp);
            if ((sTmp = forma.getEmrPhone4e()) != null && sTmp.length() != 0)
                doRow.setEmrPhone(sTmp);
            if ((sTmp = forma.getEmrStreetsBetween4e()) != null && 
                sTmp.length() != 0)
                doRow.setEmrStreetsBetween(sTmp);
            if ((sTmp = forma.getEmrComments4e()) != null && 
                sTmp.length() != 0)
                doRow.setEmrComments(sTmp);
            if ((sTmp = forma.getEmrCaller4e()) != null && sTmp.length() != 0)
                doRow.setEmrCaller(sTmp);
            if ((sTmp = forma.getLcId4e()) != null && !sTmp.equals("-1"))
                doRow.setLcId(Long.parseLong(sTmp));
            if ((sTmp = forma.getNtId4e()) != null && !sTmp.equals("-1"))
                doRow.setNtId(Long.parseLong(sTmp));
            if ((sTmp = forma.getTchnId4e()) != null && !sTmp.equals("-1"))
                doRow.setTchnId(Long.parseLong(sTmp));
            if ((sTmp = forma.getLoId4e()) != null && !sTmp.equals("-1"))
                doRow.setLoId(Long.parseLong(sTmp));
            if ((sTmp = forma.getPtId4e()) != null && !sTmp.equals("-1"))
                doRow.setPtId(Long.parseLong(sTmp));
            if ((sTmp = forma.getEmrTruth4e()) != null && sTmp.length() != 0)
                doRow.setEmrTruth(Long.parseLong(sTmp));
            if ((sTmp = forma.getEmrDate4e()) != null && sTmp.length() != 0) {
                try {
                    doRow.setEmrDate(Constants.DATE_FORMAT.parse(sTmp));
                } catch (ParseException e) {
                    log.error(e.getMessage());
                }
            }
            if ((sTmp = forma.getEmrHour4e()) != null && sTmp.length() != 0)
                doRow.setEmrHour(sTmp);
            doRow.setEmrStatus(forma.getEmrStatus4e());
            UserSession user = getUser(request);
            doRow.setLastUpdateUser(user.getUserId());
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setLastUpdateDatetime(dNow);
            if ((sTmp = forma.getLtId4e()) != null && !sTmp.equals("-1"))
                doRow.setLtId(Long.parseLong(sTmp));
            if ((sTmp = forma.getArrHour4e()) != null && sTmp.length() != 0)
                doRow.setEmrArrivalHour(sTmp);
            if ((sTmp = forma.getDetHour4e()) != null && sTmp.length() != 0)
                doRow.setEmrDetectionHour(sTmp);
            if ((sTmp = forma.getFinHour4e()) != null && sTmp.length() != 0)
                doRow.setEmrFinishHour(sTmp);
            if ((sTmp = forma.getSitComment4e()) != null && sTmp.length() != 0)
                doRow.setEmrSituationComments(sTmp);
            if ((sTmp = forma.getWorkComment4e()) != null && 
                sTmp.length() != 0)
                doRow.setEmrWorkComments(sTmp);
            if ((sTmp = forma.getObsComment4e()) != null && sTmp.length() != 0)
                doRow.setEmrObservationComments(sTmp);

        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {

        return null;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException { //buildfilter->buildfilterforfind

        EmergenciasForm forma = (EmergenciasForm)form;
        EmergenciesVO doRow = new EmergenciesVO();
        String sTmp = null;
        String sHour = "";


        if (forma.getHora() != null && !"".equals(forma.getHora()) && 
            forma.getMinuto() != null && !"".equals(forma.getMinuto()) && 
            forma.getAmPm() != null && !"".equals(forma.getAmPm()) && 
            !"-1".equals(forma.getAmPm())) {
            sHour = 
                    forma.getHora() + ":" + forma.getMinuto() + " " + forma.getAmPm();
        }

        if ((sTmp = forma.getEmrId()) != null && sTmp.length() != 0) {
            doRow.setEmrId(Long.parseLong(sTmp));
        }
        if ((sTmp = forma.getEmrFinal()) != null && sTmp.length() != 0) {
            doRow.setEmrFinal(Long.parseLong(sTmp));
        }
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getLcId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setLcId(Long.parseLong(sTmp));
        if ((sTmp = forma.getLoId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setLoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getEmrCaller()) != null && sTmp.length() != 0)
            doRow.setEmrCaller(sTmp);
        if ((sTmp = forma.getEmrPhone()) != null && sTmp.length() != 0)
            doRow.setEmrPhone(sTmp);
        if ((sTmp = forma.getPtId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setPtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getNtId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setNtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTechniciansName()) != null && 
            sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setTechniciansName(sTmp);
        if ((sTmp = forma.getFechaInicial()) != null && sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setEmrDate(fdateComp);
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

        if (sHour != null && sHour.length() != 0) {
            doRow.setEmrHour(sHour);
        }
        if ((sTmp = forma.getEmrTruth()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setEmrTruth(Long.parseLong(sTmp));
        if ((sTmp = forma.getEmrStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setEmrStatus(sTmp);
        if ((sTmp = forma.getCreatedUser()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setCreatedUser(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {

        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        //armar un VO del tipo EmergenciesVO unicamente seteando el id de la emergencia, el id en teoria
        //te tiene el filtro de la forma

        EmergenciesVO doRow = new EmergenciesVO();
        EmergenciasForm forma = (EmergenciasForm)form;
        doRow.setEmrId(Long.parseLong(forma.getEmrId4e()));

        return doRow;
    }


    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        //setear los datos a la forma atravez del VO que se trajo la consulta

        EmergenciesVO doRow = (EmergenciesVO)sourceDO;
        EmergenciasForm forma = (EmergenciasForm)form;
        forma.setCreatedUser4e("");
        forma.setEmrId4e("");
        forma.setLcId4e("");
        forma.setLoId4e("");
        forma.setEmrCaller4e("");
        forma.setEmrPhone4e("");
        forma.setPtId4e("");
        forma.setEmrAdress4e("");
        forma.setEmrStreetsBetween4e("");
        forma.setNtId4e("");
        forma.setTchnId4e("");
        forma.setEmrHour4e("");
        forma.setEmrTruth4e("");
        forma.setEmrComments4e("");
        forma.setEmrStatus4e("");
        forma.setHora4e("");
        forma.setMinuto4e("");
        forma.setAmPm4e("");
        forma.setEmrDate4e("");
        forma.setCreatedUser4e(doRow.getCreatedUser());
        forma.setEmrId4e(Long.toString(doRow.getEmrId()));
        forma.setLcId4e(Long.toString(doRow.getLcId()));
        forma.setLoId4e(Long.toString(doRow.getLoId()));
        forma.setEmrCaller4e(doRow.getEmrCaller());
        forma.setEmrPhone4e(doRow.getEmrPhone());
        forma.setPtId4e(Long.toString(doRow.getPtId()));
        forma.setNtId4e(Long.toString(doRow.getNtId()));
        forma.setTchnId4e(Long.toString(doRow.getTchnId()));
        log.debug(doRow.getEmrDate());
        forma.setEmrDate4e(Constants.DATE_FORMAT.format(doRow.getEmrDate()));
        forma.setEmrHour4e(doRow.getEmrHour());
        forma.setEmrTruth4e(Long.toString(doRow.getEmrTruth()));
        forma.setEmrStatus4e(doRow.getEmrStatus());
        forma.setEmrAdress4e(doRow.getEmrAdress());
        forma.setEmrStreetsBetween4e(doRow.getEmrStreetsBetween());
        forma.setNtId4e(Long.toString(doRow.getNtId()));
        forma.setEmrComments4e(doRow.getEmrComments());
        forma.setHora4e(doRow.getEmrHour().split(":")[0]);
        forma.setMinuto4e(doRow.getEmrHour().split(":")[1].substring(0, 2));
        forma.setAmPm4e(doRow.getEmrHour().split(":")[1].substring(forma.getEmrHour4e().split(":")[1].length() - 
                                                                   2, 
                                                                   forma.getEmrHour4e().split(":")[1].length()));

        forma.setArrHour4e(doRow.getEmrArrivalHour().split(":")[0]);
        forma.setArrMin4e(doRow.getEmrArrivalHour().split(":")[1].substring(0, 
                                                                            2));
        forma.setArrMerid4e(doRow.getEmrArrivalHour().split(":")[1].substring(doRow.getEmrArrivalHour().split(":")[1].length() - 
                                                                              2, 
                                                                              doRow.getEmrArrivalHour().split(":")[1].length()));
        forma.setDetHour4e(doRow.getEmrDetectionHour().split(":")[0]);
        forma.setDetMin4e(doRow.getEmrDetectionHour().split(":")[1].substring(0, 
                                                                              2));
        forma.setDetMerid4e(doRow.getEmrDetectionHour().split(":")[1].substring(doRow.getEmrDetectionHour().split(":")[1].length() - 
                                                                                2, 
                                                                                doRow.getEmrDetectionHour().split(":")[1].length()));
        forma.setFinHour4e(doRow.getEmrFinishHour().split(":")[0]);
        forma.setFinMin4e(doRow.getEmrFinishHour().split(":")[1].substring(0, 
                                                                           2));
        forma.setFinMerid4e(doRow.getEmrFinishHour().split(":")[1].substring(doRow.getEmrFinishHour().split(":")[1].length() - 
                                                                             2, 
                                                                             doRow.getEmrFinishHour().split(":")[1].length()));
        forma.setSitComment4e(doRow.getEmrSituationComments());
        forma.setWorkComment4e(doRow.getEmrWorkComments());
        forma.setObsComment4e(doRow.getEmrObservationComments());
        forma.setLtId4e(String.valueOf(doRow.getLtId()));
    }

    protected List buildRowsForPrint(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            EmergenciesDO doFilter = new EmergenciesDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(Long.toString(doFilter.getEmrId()));
        }
        return lRet;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("lcId.FIND") == null) {
                CatClaseFugaDO soOrder = new CatClaseFugaDO();
                soOrder.setLcId(0);
                CatClaseFugaDO doFilter = new CatClaseFugaDO();
                doFilter.setLcStatus(Constants.ACTIV);
                List lTmp = 
                    CatClaseFugaDAO.select((CatClaseFugaDO)doFilter, soOrder, 
                                           null);

                CatClaseFugaDO doTmp = new CatClaseFugaDO();
                doTmp.setLcId(-1);
                doTmp.setLcDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("lcId.FIND", (Object)lTmp);
            }
            if (sesion.getAttribute("loId.FIND") == null) {
                CatOrigenFugaDO soOrder = new CatOrigenFugaDO();
                soOrder.setLoId(0);
                CatOrigenFugaDO doFilter = new CatOrigenFugaDO();
                doFilter.setLoStatus(Constants.ACTIV);
                List lTmp = 
                    CatOrigenFugaDAO.select((CatOrigenFugaDO)doFilter, soOrder, 
                                            null);

                CatOrigenFugaDO doTmp = new CatOrigenFugaDO();
                doTmp.setLoId(-1);
                doTmp.setLoDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("loId.FIND", (Object)lTmp);
            }
            if (sesion.getAttribute("ptId.FIND") == null) {
                CatTipoTelefonoDO soOrder = new CatTipoTelefonoDO();
                soOrder.setPtId(0);
                CatTipoTelefonoDO doFilter = new CatTipoTelefonoDO();
                doFilter.setPtStatus(Constants.ACTIV);
                List lTmp = 
                    CatTipoTelefonoDAO.select((CatTipoTelefonoDO)doFilter, 
                                              soOrder, null);

                CatTipoTelefonoDO doTmp = new CatTipoTelefonoDO();
                doTmp.setPtId(-1);
                doTmp.setPtDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("ptId.FIND", (Object)lTmp);
            }
            if (sesion.getAttribute("ntId.FIND") == null) {
                CatTipoNotificacionDO soOrder = new CatTipoNotificacionDO();
                soOrder.setNtId(0);
                CatTipoNotificacionDO doFilter = new CatTipoNotificacionDO();
                doFilter.setNtStatus(Constants.ACTIV);
                List lTmp = 
                    CatTipoNotificacionDAO.select((CatTipoNotificacionDO)doFilter, 
                                                  soOrder, null);

                CatTipoNotificacionDO doTmp = new CatTipoNotificacionDO();
                doTmp.setNtId(-1);
                doTmp.setNtDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("ntId.FIND", (Object)lTmp);
            }
            if (sesion.getAttribute("ntId.EDIT") == null) {
                CatTipoNotificacionDO soOrder = new CatTipoNotificacionDO();
                soOrder.setNtId(0);
                CatTipoNotificacionDO doFilter = new CatTipoNotificacionDO();
                doFilter.setNtStatus(Constants.ACTIV);
                List lTmp = 
                    CatTipoNotificacionDAO.select((CatTipoNotificacionDO)doFilter, 
                                                  soOrder, null);
                sesion.setAttribute("ntId.EDIT", (Object)lTmp);
            }
            if (sesion.getAttribute("tchnName.FIND") == null) {
                List lTmp = EmergenciesMngr.getTecnicosName();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("tchnName.FIND", (Object)lTmp);
            }
            if (sesion.getAttribute("emrStatus.FIND") == null) {
                sesion.setAttribute("emrStatus.FIND", 
                                    (Object)EmergenciesDAO.getEstatusEmergencias());
            }
            if (sesion.getAttribute("AmPm") == null) {
                List lTmp = Constants.getAmPm();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("AmPm", (Object)lTmp);
            }

            if (sesion.getAttribute("emergencias.AmPm") == null) {
                sesion.setAttribute("emergencias.AmPm", 
                                    (Object)Constants.getAmPm());
            }
            if (sesion.getAttribute("claseFuga.EDIT") == null) {
                CatClaseFugaDO doTmp = new CatClaseFugaDO();
                List lTmp = EmergenciesMngr.getClaseFuga();
                doTmp.setLcDescription("");
                doTmp.setLcId(-1);
                lTmp.add(0, doTmp);
                sesion.setAttribute("claseFuga.EDIT", (Object)lTmp);
            }
            if (sesion.getAttribute("tipoFuga.EDIT") == null) {
                CatTipoFugaDO doFilter = new CatTipoFugaDO();
                doFilter.setLtStatus(Constants.ACTIV);
                CatTipoFugaDO doOrder = new CatTipoFugaDO();
                doOrder.setLtDescription(" ");
                CatTipoFugaDO doTmp = new CatTipoFugaDO();
                doTmp.setLtDescription("");
                doTmp.setLtId(-1);
                List lTmp = CatTipoFugaDAO.select(doFilter, doOrder, null);
                lTmp.add(0, doTmp);
                sesion.setAttribute("tipoFuga.EDIT", (Object)lTmp);
            }
            if (sesion.getAttribute("origenFuga.EDIT") == null) {
                CatOrigenFugaDO doTmp = new CatOrigenFugaDO();
                doTmp.setLoDescription("");
                List lTmp = EmergenciesMngr.getOrigenFuga();
                doTmp.setLoId(-1);
                lTmp.add(0, doTmp);
                sesion.setAttribute("origenFuga.EDIT", (Object)lTmp);
            }


            if (sesion.getAttribute("notificacion.EDIT") == null) {
                CatTipoNotificacionDO doTmp = new CatTipoNotificacionDO();
                doTmp.setNtDescription("");
                List lTmp = EmergenciesMngr.getTipoNotificacion();
                doTmp.setNtId(-1);
                lTmp.add(0, doTmp);
                sesion.setAttribute("notificacion.EDIT", (Object)lTmp);
            }
            if (sesion.getAttribute("tecnicos.EDIT") == null) {
                TecnicosVO teTmp = new TecnicosVO();
                teTmp.setName("");
                teTmp.setTchnId(-1);
                List lTmp = EmergenciesMngr.getTecnicos();
                lTmp.add(0, teTmp);
                sesion.setAttribute("tecnicos.EDIT", (Object)lTmp);
            }

            if (sesion.getAttribute("tipotelefono.EDIT") == null) {
                CatTipoTelefonoDO telTmp = new CatTipoTelefonoDO();
                telTmp.setPtDescription("");
                List lTmp = EmergenciesMngr.getTelefono();
                telTmp.setPtId(-1);
                lTmp.add(0, telTmp);
                sesion.setAttribute("tipotelefono.EDIT", (Object)lTmp);
            }


            if (sesion.getAttribute("emrStatus.EDIT") == null) {
                List lTmp = Constants.getEstatusSolicitudAlta();
                sesion.setAttribute("emrStatus.EDIT", (Object)lTmp);
            }

            if (sesion.getAttribute("truth.FIND") == null) {
                sesion.setAttribute("truth.FIND", 
                                    (Object)Constants.getEstadosT12());
            }
            sesion.removeAttribute("createdUser.FIND");
            if (sesion.getAttribute("createdUser.FIND") == null) {
               List lTmp = EmergenciesMngr.getCreatedUser();
               lTmp.add(0, new ComboBean("-1", ""));
               sesion.setAttribute("createdUser.FIND", (Object)lTmp);
            }

        } catch (SQLException e) {
            log.error("error al cargar los combos: " + e.getMessage());
        }
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}

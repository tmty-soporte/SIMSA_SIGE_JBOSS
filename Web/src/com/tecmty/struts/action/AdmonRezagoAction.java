package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatLimiterDevicesDO;
import com.tecmty.db.bean.CatResidentialZoneDO;
import com.tecmty.db.bean.CatTarifasDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.bean.WorkOrderDO;
import com.tecmty.db.bean.WorkOrderVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatLimiterDevicesDAO;
import com.tecmty.db.dao.CatResidentialZoneDAO;
import com.tecmty.db.dao.CatTarifasDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.PayLocalizationsDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.db.dao.WorkOrderDAO;
import com.tecmty.db.bean.ReasonCancellationWODO;
import com.tecmty.mngr.MovementsMngr;
import com.tecmty.mngr.RezagoMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.struts.form.AdmonRezagoForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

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


public class AdmonRezagoAction extends ActionBase {
    private static Log log = LogFactory.getLog(AdmonRezagoAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        HttpSession sesion = request.getSession();
        ActionErrors aes = getErrors(request);
        AdmonRezagoForm rezagoForm = ((AdmonRezagoForm)forma);
        Connection con = null;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        if ("DeleteTerm".equals(forma.getAxn())) {
            //deleteManyTerm(buildRowsForDelete(forma, request), null);       

            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                con.setAutoCommit(false);


                List lFilter = buildRowsForDelete(forma, request);


                for (Iterator it = lFilter.iterator(); it.hasNext(); ) {
                    WorkOrderDO doFilter = (WorkOrderDO)it.next();
                    String ltmp = 
                        WorkOrderDAO.getAccount(doFilter.getPk().toString().substring(7, 
                                                                                      doFilter.getPk().toString().length()-1));
                    rezagoForm.setAccId(ltmp.substring(0, ltmp.length() - 2));
                    System.out.println("substring" + rezagoForm.getAccId());
                    rezagoForm.setTipoOrden4e(rezagoForm.getTipoOrden());
                    System.out.println("ORDEN" + rezagoForm.getTipoOrden4e());
                    
                        updateOrderTerm(rezagoForm.getTipoOrden4e(), 
                                    buildRowForUpdateTerm(forma, request), 
                                    doFilter, con, request);
                  
        } 
            con.commit();
          
            
            
            } catch (SQLException e) {
                log.error("ERRROR " + e.getMessage());
                aes.add("rezago.rezagoeserror", 
                        new ActionMessage("rezago.rezagoerror"));
                saveErrors(request, aes);
                request.setAttribute("rezago.rezagoerror", "OK");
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
            forma.setAxn("find");
        }
        if ("deleteOne".equals(forma.getAxn())) {
            UserSession user = getUser(request);
            Date dNow =  new Timestamp(System.currentTimeMillis());
            
            try {
                con = 
        DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                RezagoMngr.deleteOne(Long.parseLong(rezagoForm.getNOrden4e()), user.getUserId(), dNow, rezagoForm.getCancelComment(),Long.parseLong(rezagoForm.getRcanWOId()),con);    
                con.commit();
            } catch (SQLException e) {
                log.error("ERRROR " + e.getMessage());
                aes.add("rezago.rezagoeserror", 
                        new ActionMessage("rezago.rezagoerror"));
                saveErrors(request, aes);
                request.setAttribute("rezago.rezagoerror", "OK");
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
            if(rezagoForm.getFlagCancel().equals("cancelOne") ){
                forma.setAxn("find");
            }
            else {
                 WorkOrderDO doFilter = 
                     (WorkOrderDO)buildFilterForUpdate(forma, request);
                request.setAttribute("rezagoview", RezagoMngr.getOrder(doFilter));
                do2form4edit((DataObject)request.getAttribute("rezagoview"), 
                             forma);
                forma.setAxn("self.edit");
                sRet = "editRow"; 
            }
        }
        if ("cancelView".equals(forma.getAxn())) {
            rezagoForm.setFlagCancel("cancelView");
            sRet = "cancelOrder";
        }
        if ("cancelVOne".equals(forma.getAxn())) {         
            rezagoForm.setFlagCancel("cancelOne");
            sRet = "cancelOrder";
        }
        if ("find".equals(forma.getAxn())) {
            rezagoForm.setAccId(null);
            rezagoForm.setTipoOrden4e(null);
            sesion.removeAttribute("backToAclarations");
            List regs = new ArrayList();
            regs = find(buildFilterForFind(forma, request), null);
            if (regs.size() > 0) {
                pager.setPager(regs);
                pager.setPageSize(regs.size());
            }
        }
        if ("self.view".equals(forma.getAxn())) {
            sesion.removeAttribute("backToAclarations");
            String sId = rezagoForm.getNOrden4e();
            if (sId.indexOf("{") == -1)
                sId = "{WO_ID=" + sId + "}";
            WorkOrderVO voTmp = RezagoMngr.getOrder(sId);
            request.setAttribute("rezagoview", voTmp);
            sRet = "editRow";
        }
        if ("self.editAclarations".equals(forma.getAxn())){
            sesion.setAttribute("backToAclarations","OK");
            String sId = rezagoForm.getNOrden4e();
            if (sId.indexOf("{") == -1)
                sId = "{WO_ID=" + sId + "}";
            WorkOrderVO voTmp = RezagoMngr.getOrder(sId);
            request.setAttribute("rezagoview", voTmp);
            sRet = "editRow";
            forma.setAxn("self.view");
        }
        if ("self.edit".equals(forma.getAxn())) {
            String sId = rezagoForm.getNOrden4e();
            sesion.removeAttribute("backToAclarations");
            if (sId.indexOf("{") == -1)
                sId = "{WO_ID=" + sId + "}";
            request.setAttribute("rezagoview", RezagoMngr.getOrder(sId));
            do2form4edit((DataObject)request.getAttribute("rezagoview"), 
                         forma);
            forma.setAxn("self.edit");
            sRet = "editRow";
        }
        if ("self.update".equals(forma.getAxn())) {
            WorkOrderDO doFilter = 
                (WorkOrderDO)buildFilterForUpdate(forma, request);

            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                con.setAutoCommit(false);
                updateOrder(rezagoForm.getTipoOrden4e(), 
                            buildRowForUpdate(forma, request), doFilter, con, 
                            request);
                con.commit();
                request.setAttribute("rezago.nordencapturada", 
                                     Constants.REZAGO_CAPTURA_CORRECTA);
            } catch (SQLException e) {
                log.error("ERRROR " + e.getMessage());
                aes.add("rezago.rezagoeserror", 
                        new ActionMessage("rezago.rezagoerror"));
                saveErrors(request, aes);
                request.setAttribute("rezago.rezagoerror", "OK");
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
            request.setAttribute("rezagoview", RezagoMngr.getOrder(doFilter));
            do2form4edit((DataObject)request.getAttribute("rezagoview"), 
                         forma);
            forma.setAxn("self.edit");
            sRet = "editRow";
        }
        if ("findOrder".equals(forma.getAxn())) {
            DataObject doTmp = 
                findOrder(RezagoMngr.buildFilterForFindOrder(forma));
            sesion.removeAttribute("backToAclarations");
            request.setAttribute("rezagoview", doTmp);
            do2form4edit(doTmp, forma);
            forma.setAxn("self.edit");
            sRet = "editRow";
        }
        if ("cancelar".equals(forma.getAxn())) {
            forma.setAxn("");
            pager.setPager(null);
            pager.setPageSize(1);

        }

        if ("printWorkOrder".equals(forma.getAxn())) {
            try {
                AdmonRezagoForm fRezago = (AdmonRezagoForm)forma;
                sesion.removeAttribute("backToAclarations");
                UserSession user = getUser(request);

                con = DBConnector.getConnection(Constants.URL_STR, 
                                          Constants.DO_SCHEMA, 
                                          Constants.PASSWORD, 
                                          Constants.DATASOURCE_NAME, 
                                          Constants.DATA_SOURCE_CONNECTION, 
                                          Constants.DRIVER);
                String sTmp = RezagoMngr.printWorkOrder(buildRowsForPrint(fRezago), user, con);
                con.commit();

                ReportCaller rc = 
                    new ReportCaller("REP34_REZAGO.rdf", "CACHE", "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                request.setAttribute(FORWARD_RET, 
                                     rc.runReport(Long.parseLong(sTmp)));
                sRet = null;
            } catch (SCAException ex) {
                log.error(ex);
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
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
        AdmonRezagoForm fRezago = (AdmonRezagoForm)lf;
        ActionForward afRet = null;
        Connection con = null;
        List lTmp = null;
        UserSession user = getUser(request);
        HttpSession sesion = request.getSession();
        try {
            lTmp = buildRowsForPrint(fRezago);
            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            String sTmp = RezagoMngr.printWorkOrder(lTmp, user, con);
            if ("doForward.printWorkOrder".equals(lf.getAxn())) {
                long rdtId = Long.parseLong(sTmp);
                ReportCaller rc = 
                    new ReportCaller("REP34_REZAGO.rdf", "CACHE", "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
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


    protected int deleteManyTerm(List doList, 
                                 Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                WorkOrderDO doRow = new WorkOrderDO();
                WorkOrderDO doFilter = (WorkOrderDO)it.next();
                doRow.setWoStatus(Constants.TERMINADA);
                iRet = WorkOrderDAO.update(doRow, doFilter, conGlobal);
            }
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
                WorkOrderDO doRow = new WorkOrderDO();
                WorkOrderDO doFilter = (WorkOrderDO)it.next();
                doRow.setWoStatus(Constants.CANCELADA);
                iRet = WorkOrderDAO.update(doRow, doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        lRet = WorkOrderDAO.getOrdenRezago((WorkOrderVO)doFilter);
        return lRet;
    }
    


    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        AdmonRezagoForm forma = (AdmonRezagoForm)form;
        WorkOrderVO doRow = new WorkOrderVO();
        String sTmp = null;
        UserSession user = getUser(request);
        doRow.setLastUpdateUser(user.getUserId());
        System.out.println(forma.getTipoOrden4e());
        System.out.println("checked de valvula cerrada: " + forma.getClosedValve4e());
        if ((sTmp = forma.getNOrden4e()) != null && sTmp.length() != 0)
            doRow.setWoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAccId4e()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFechaRealizacion4e()) != null && 
            sTmp.length() != 0)
            try {
                doRow.setRealizationDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        if (Constants.TIPO_ORDEN_CORTE == 
            Long.parseLong(forma.getTipoOrden4e()) || 
            Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR == 
            Long.parseLong(forma.getTipoOrden4e())) {
            if ((sTmp = forma.getUbicacionToma4e()) != null && 
                !sTmp.equals("-1")) {
                if (Constants.INTERIOR.equals(sTmp))
                    doRow.setPipeLocation(1);
                if (Constants.EXTERIOR.equals(sTmp))
                    doRow.setPipeLocation(2);
            }
            if ((sTmp = forma.getAtendio4e()) != null && sTmp.length() != 0)
                doRow.setWoApplicant(sTmp);
            if ((sTmp = forma.getLectura4e()) != null && sTmp.length() != 0)
                doRow.setLecture(Double.parseDouble(sTmp));
            if ((sTmp = forma.getEstadoMedidor4e()) != null && 
                !sTmp.equals("-1")) {
                if (Constants.COMPLETO.equals(sTmp))
                    doRow.setPipeStatus(1);
                if (Constants.INCOMPLETO.equals(sTmp))
                    doRow.setPipeStatus(2);
            }
            if ((sTmp = forma.getDiametroMedidor4e()) != null && 
                !sTmp.equals("-1"))
                doRow.setPipeDiameter(Long.parseLong(sTmp));
            if ((sTmp = forma.getMaterialMedidor4e()) != null && 
                sTmp.length() != 0)
                doRow.setPipeMaterial(sTmp);
            if (Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR == 
                Long.parseLong(forma.getTipoOrden4e())) {
                if ((sTmp = forma.getDispositivoLimitador4e()) != null && 
                    sTmp.length() != 0)
                    doRow.setDevId(Long.parseLong(sTmp));
            }    
        }
        if (Long.parseLong(forma.getTipoOrden4e())!= Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR){
            if ((sTmp=forma.getClosedValve4e()) != null && sTmp.equals("1")) {
                doRow.setClosedValveComment(Long.parseLong(sTmp));
            }
            if ((sTmp=forma.getPadLocked4e()) != null && sTmp.equals("1")) {
                doRow.setPadLockedComment(Long.parseLong(sTmp));
            }
            if ((sTmp=forma.getMeterRemoval4e()) != null && sTmp.equals("1")) {
                doRow.setMeterRemovalComment(Long.parseLong(sTmp));
            }
            if ((sTmp=forma.getOtherCommentsF4e()) != null && sTmp.equals("1")) {
                doRow.setOtherCommentsFlag(Long.parseLong(sTmp));
            }
            if ((sTmp=forma.getOtherComments()) != null && sTmp.length()!= 0) {
                doRow.setOtherComments(sTmp);
            }
            if ((sTmp=forma.getLectura4e()) != null && sTmp.length() != 0){
                doRow.setLecture(Double.parseDouble(sTmp));
            }
        }
        if ((sTmp = forma.getComments4e()) != null && sTmp.length() != 0)
            doRow.setWoComments(sTmp);
        doRow.setWoStatus(Constants.TERMINADA);
        return doRow;
    }

    protected DataObject buildRowForUpdateTerm(FormBase form, 
                                               HttpServletRequest request) throws SCAException {
        AdmonRezagoForm forma = (AdmonRezagoForm)form;
        WorkOrderVO doRow = new WorkOrderVO();
        String sTmp = null;
        UserSession user = getUser(request);
        doRow.setLastUpdateUser(user.getUserId());
        if ((sTmp = forma.getNOrden()) != null && sTmp.length() != 0)
            doRow.setWoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFechaRealizacion4e()) != null && 
            sTmp.length() != 0)
            try {
                doRow.setRealizationDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        if (Constants.TIPO_ORDEN_CORTE == 
            Long.parseLong(forma.getTipoOrden()) || 
            Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR == 
            Long.parseLong(forma.getTipoOrden())) {
            if ((sTmp = forma.getUbicacionToma4e()) != null && 
                !sTmp.equals("-1")) {
                if (Constants.INTERIOR.equals(sTmp))
                    doRow.setPipeLocation(1);
                if (Constants.EXTERIOR.equals(sTmp))
                    doRow.setPipeLocation(2);
            }
            if ((sTmp = forma.getAtendio4e()) != null && sTmp.length() != 0)
                doRow.setWoApplicant(sTmp);
            if ((sTmp = forma.getLectura4e()) != null && sTmp.length() != 0)
                doRow.setLecture(Double.parseDouble(sTmp));
            if ((sTmp = forma.getEstadoMedidor4e()) != null && 
                !sTmp.equals("-1")) {
                if (Constants.COMPLETO.equals(sTmp))
                    doRow.setPipeStatus(1);
                if (Constants.INCOMPLETO.equals(sTmp))
                    doRow.setPipeStatus(2);
            }
            if ((sTmp = forma.getDiametroMedidor4e()) != null && 
                !sTmp.equals("-1"))
                doRow.setPipeDiameter(Long.parseLong(sTmp));
            if ((sTmp = forma.getMaterialMedidor4e()) != null && 
                sTmp.length() != 0)
                doRow.setPipeMaterial(sTmp);
            if (Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR == 
                Long.parseLong(forma.getTipoOrden4e())) {
                if ((sTmp = forma.getDispositivoLimitador4e()) != null && 
                    sTmp.length() != 0)
                    doRow.setDevId(Long.parseLong(sTmp));
            }
        }
        else
            doRow.setWoDescription(Constants.WO_REZAGO_PAGO);
        
        if ((sTmp = forma.getComments4e()) != null && sTmp.length() != 0)
            doRow.setWoComments(sTmp);
        doRow.setWoStatus(Constants.TERMINADA);
        return doRow;
    }


    private AccountsDO buildRowForUpdateAccount(HttpServletRequest request, 
                                                long woType, 
                                                long devId) throws SCAException {
        AccountsDO doRow = new AccountsDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setLastUpdateDateTime(dNow);
        if (woType == Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR)
            doRow.setDevId(devId);
        if (woType == Constants.TIPO_ORDEN_CORTE)
            doRow.setPipeStatus(Constants.STATUS_DISPOSITIVO_CORTADO);
        else {
            if (woType == Constants.TIPO_ORDEN_RECONEXION)
                doRow.setPipeStatus(Constants.STATUS_DISPOSITIVO_LIMITADOR_NORMAL);
        }
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            WorkOrderDO doFilter = new WorkOrderDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        AdmonRezagoForm forma = (AdmonRezagoForm)form;
        WorkOrderVO doRow = new WorkOrderVO();

        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getNorInicial()) != null && sTmp.length() != 0)
            doRow.setWoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getNorFinal()) != null && sTmp.length() != 0)
            doRow.setNorFinal(Long.parseLong(sTmp));
        try {
            if ((sTmp = forma.getFechaImpInicial()) != null && 
                sTmp.length() != 0) {

                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setPritingDate(fdateComp);
            }
            if ((sTmp = forma.getFechaImpFinal()) != null && 
                sTmp.length() != 0) {

                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setFechaImpFinal(fdateComp);
            }
            if ((sTmp = forma.getFechaRealizacionInicial()) != null && 
                sTmp.length() != 0) {

                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setRealizationDate(fdateComp);
            }
            if ((sTmp = forma.getFechaRealizacionFinal()) != null && 
                sTmp.length() != 0) {

                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setFechaRealizacionFinal(fdateComp);
            }
        } catch (ParseException e) {
            log.error("Error al obtener las fechas", e);
        }
        if ((sTmp = forma.getMesesAdeudoInicial()) != null && 
            sTmp.length() != 0)
            doRow.setDueMonths(Long.parseLong(sTmp));
        if ((sTmp = forma.getMesesAdeudoFinal()) != null && sTmp.length() != 0)
            doRow.setMesesAdeudoFinal(Long.parseLong(sTmp));
        if ((sTmp = forma.getSucursalId()) != null && sTmp.length() != 0)
            doRow.setWoOrigin(Long.parseLong(sTmp));
        if ((sTmp = forma.getColonia()) != null && sTmp.length() != 0)
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setWoStatus(sTmp);
        if ((sTmp = forma.getTarifa()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRteId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDevId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setDevId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTipoOrden()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setWoType(Long.parseLong(sTmp));
        return doRow;
    }
    
    
    

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        WorkOrderVO doRow = new WorkOrderVO();
        doRow.setWoId(Long.parseLong(((AdmonRezagoForm)form).getNOrden4e()));

        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        WorkOrderVO doRow = (WorkOrderVO)sourceDO;
        AdmonRezagoForm forma = (AdmonRezagoForm)form;

        forma.setUbicacionToma4e("");
        forma.setAtendio4e("");
        forma.setLectura4e("");
        forma.setEstadoMedidor4e("");
        forma.setDiametroMedidor4e("");
        forma.setMaterialMedidor4e("");
        forma.setDispositivoLimitador4e("");
        forma.setNOrden4e("");
        forma.setTipoOrden4e("");
        forma.setAccId4e("");
        forma.setComments4e("");
        if (doRow != null) {
            if (doRow.getWoId() > 0)
                forma.setNOrden4e(Long.toString(doRow.getWoId()));
            if (doRow.getPipeLocation() > 0) {
                if (doRow.getPipeLocation() == 1)
                    forma.setUbicacionToma4e(Constants.INTERIOR);
                if (doRow.getPipeLocation() == 2)
                    forma.setUbicacionToma4e(Constants.EXTERIOR);
            }
            if (doRow.getWoApplicant() != null)
                forma.setAtendio4e(doRow.getWoApplicant());
            if (doRow.getLecture() > 0)
                forma.setLectura4e(Double.toString(doRow.getLecture()));
            if (doRow.getPipeStatus() > 0) {
                if (doRow.getPipeStatus() == 1)
                    forma.setEstadoMedidor4e(Constants.COMPLETO);
                if (doRow.getPipeStatus() == 2)
                    forma.setEstadoMedidor4e(Constants.INCOMPLETO);
            }
            if (doRow.getPipeDiameter() > 0)
                forma.setDiametroMedidor4e(Long.toString(doRow.getPipeDiameter()));
            if (doRow.getPipeMaterial() != null)
                forma.setMaterialMedidor4e(doRow.getPipeMaterial());
            if (doRow.getDevId() > 0)
                forma.setDispositivoLimitador4e(Long.toString(doRow.getDevId()));
            if (doRow.getWoComments() != null)
                forma.setComments4e(doRow.getWoComments());
            if (doRow.getRealizationDate() != null)
                forma.setFechaRealizacion4e(Constants.DATE_FORMAT.format(doRow.getRealizationDate()));
            else
                forma.setFechaRealizacion4e(Constants.DATE_FORMAT.format(new Date()));
            if (doRow.getWoType() > 0)
                forma.setTipoOrden4e(Long.toString(doRow.getWoType()));
            forma.setAccId4e(Long.toString(doRow.getAccId()));
        }
    }

    private int updateOrder(String tipoOrden, DataObject doRow, 
                            DataObject doFilter, Connection conGlobal, 
                            HttpServletRequest request) throws SCAException, 
                                                               SQLException {
        Connection con = conGlobal;
        int iRet = 0;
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
WorkOrderDAO.update(RezagoMngr.buildRowForUpdateOrder(doRow, Long.parseLong(tipoOrden)), 
                    (WorkOrderDO)doFilter, con);
            //if(Long.parseLong(tipoOrden)==Constants.TIPO_ORDEN_CORTE || Long.parseLong(tipoOrden)==Constants.TIPO_ORDEN_RECONEXION){//es una orden de corte o reconexion
            AccountsDO doRowAcc = new AccountsDO();
            doRowAcc = 
                    buildRowForUpdateAccount(request, Long.parseLong(tipoOrden), 
                                             ((WorkOrderDO)doRow).getDevId());
            AccountsDO doFilterAcc = new AccountsDO();
            doFilterAcc.setAccId(((WorkOrderDO)doRow).getAccId());
            if (doRowAcc != null)
                AccountsDAO.update(doRowAcc, doFilterAcc, con);
            //}
            if (Long.parseLong(tipoOrden) == 
                Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR) { //hacemos el cargo por el dispositivo limitador
                long devId = ((WorkOrderVO)doRow).getDevId();
                long conId = 
                    RezagoMngr.getConIdLimiterDevices(Long.toString(devId));

                if (conId > 
                    0) { //buscamos periodo en el que nos encontramos y tarifa de la cuenta
                    long accId = ((WorkOrderDO)doRow).getAccId();
                    long ranId = Constants.RANGO_UNICO_CAT_RANGES;
                    List lTmp = null;
                    List lRet = new ArrayList();
                    lTmp = ServiciosMngr.getConcepto(conId, ranId, accId);
                    if (lTmp.size() > 0) {
                        for (Iterator i = lTmp.iterator(); i.hasNext(); )
                            lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
                        ServiciosVO servRow = (ServiciosVO)lRet.get(0);
                        MovementsDAO.insert(buildRowForInsertMovement(accId, 
                                                                      servRow, 
                                                                      request), 
                                            con);
                    } else //el concepto requerido no existe en cat_concept_price, se manda una exepcion
                        throw new SQLException("ERROR, CONCEPTO NO ENCONTRADO");
                } else //el concepto requerido no existe en cat_limiter_devices, se manda exepcion
                    throw new SQLException("ERROR, CONCEPTO NO ENCONTRADO");
            }
            //Genera cargo por haber cortado
            if (Long.parseLong(tipoOrden) == Constants.TIPO_ORDEN_CORTE) {
                MovementsDO doMov = new MovementsDO();
                doMov.setAccId(((WorkOrderDO)doRow).getAccId());
                doMov.setConId(Constants.CON_CORTE);
                MovementsMngr.buildMovement(doMov, false);
                MovementsDAO.insert(doMov, con);
            }
            //Genera cargo por haber reconectado
            if (Long.parseLong(tipoOrden) == Constants.TIPO_ORDEN_RECONEXION) {
                MovementsDO doMov = new MovementsDO();
                doMov.setAccId(((WorkOrderDO)doRow).getAccId());
                doMov.setConId(Constants.CON_RECONEXION);
                MovementsMngr.buildMovement(doMov, false);
                MovementsDAO.insert(doMov, con);
            }
            con.commit();
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
        return iRet;
    }

    private int updateOrderTerm(String tipoOrden, DataObject doRow, 
                                DataObject doFilter, Connection conGlobal, 
                                HttpServletRequest request) throws SCAException, 
                                                                   SQLException {
        Connection con = conGlobal;
        int iRet = 0;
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
WorkOrderDAO.update(RezagoMngr.buildRowForUpdateOrder(doRow, Long.parseLong(tipoOrden)), 
                    (WorkOrderDO)doFilter, con);
            //if(Long.parseLong(tipoOrden)==Constants.TIPO_ORDEN_CORTE || Long.parseLong(tipoOrden)==Constants.TIPO_ORDEN_RECONEXION){//es una orden de corte o reconexion
            AccountsDO doRowAcc = new AccountsDO();
            doRowAcc = 
                    buildRowForUpdateAccount(request, Long.parseLong(tipoOrden), 
                                             ((WorkOrderDO)doRow).getDevId());
            AccountsDO doFilterAcc = new AccountsDO();
            doFilterAcc.setAccId(((WorkOrderDO)doRow).getAccId());
            if (doRowAcc != null)
                AccountsDAO.update(doRowAcc, doFilterAcc, con);
            //}
            if (Long.parseLong(tipoOrden) == 
                Constants.TIPO_ORDEN_DISPOSITIVO_LIMITADOR) { //hacemos el cargo por el dispositivo limitador
                long devId = ((WorkOrderVO)doRow).getDevId();
                long conId = 
                    RezagoMngr.getConIdLimiterDevices(Long.toString(devId));

                if (conId > 
                    0) { //buscamos periodo en el que nos encontramos y tarifa de la cuenta
                    long accId = ((WorkOrderDO)doRow).getAccId();
                    long ranId = Constants.RANGO_UNICO_CAT_RANGES;
                    List lTmp = null;
                    List lRet = new ArrayList();
                    lTmp = ServiciosMngr.getConcepto(conId, ranId, accId);
                    if (lTmp.size() > 0) {
                        for (Iterator i = lTmp.iterator(); i.hasNext(); )
                            lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
                        ServiciosVO servRow = (ServiciosVO)lRet.get(0);
                        MovementsDAO.insert(buildRowForInsertMovement(accId, 
                                                                      servRow, 
                                                                      request), 
                                            con);
                    } else //el concepto requerido no existe en cat_concept_price, se manda una exepcion
                        throw new SQLException("ERROR, CONCEPTO NO ENCONTRADO");
                } else //el concepto requerido no existe en cat_limiter_devices, se manda exepcion
                    throw new SQLException("ERROR, CONCEPTO NO ENCONTRADO");
            }
            //Genera cargo por haber cortado
            if (Long.parseLong(tipoOrden) == Constants.TIPO_ORDEN_CORTE) {
                MovementsDO doMov = new MovementsDO();
                doMov.setAccId(((WorkOrderDO)doRow).getAccId());
                doMov.setConId(Constants.CON_CORTE);
                MovementsMngr.buildMovement(doMov, false);
                MovementsDAO.insert(doMov, con);
            }
            //Genera cargo por haber reconectado
            if (Long.parseLong(tipoOrden) == Constants.TIPO_ORDEN_RECONEXION) {
                MovementsDO doMov = new MovementsDO();
                doMov.setAccId(((WorkOrderDO)doRow).getAccId());
                doMov.setConId(Constants.CON_RECONEXION);
                MovementsMngr.buildMovement(doMov, false);
                MovementsDAO.insert(doMov, con);
            }
            con.commit();
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
        return iRet;
    }

    private MovementsDO buildRowForInsertMovement(long accId, 
                                                  ServiciosVO voTmp, 
                                                  HttpServletRequest request) throws SCAException, 
                                                                                     SQLException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        MovementsDO movRow = new MovementsDO();
        movRow.setMovId(MovementsDAO.getMovementID());
        movRow.setAccId(accId);
        movRow.setConId(voTmp.getConId());
        movRow.setMovDate(dNow);
        String periodo = MovementsDAO.getPrimerPeriodoOtrosCargos(accId);
        movRow.setMovApplyPeriod(periodo);
        movRow.setMovQuantity(1);
        movRow.setMovPrice(Math.rint(((voTmp.getPrice())) * 100) / 100);
        movRow.setMovSubtotal(Math.rint((movRow.getMovPrice()) * 100) / 100);
        movRow.setMovAmountPaid(0);
        movRow.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
        double amountTax1 = (movRow.getMovSubtotal());
        double divisoramountTax1 = voTmp.getPercentTax1();
        divisoramountTax1 = divisoramountTax1 / 100;
        amountTax1 = amountTax1 * divisoramountTax1;

        double amountTax2 = (movRow.getMovSubtotal());
        double divisoramountTax2 = voTmp.getPercentTax2();
        divisoramountTax2 = divisoramountTax2 / 100;
        amountTax2 = amountTax2 * divisoramountTax2;

        double amountTax3 = movRow.getMovSubtotal();
        double divisoramountTax3 = voTmp.getPercentTax3();
        divisoramountTax3 = divisoramountTax3 / 100;
        amountTax3 = amountTax3 * divisoramountTax3;

        movRow.setMovAmountTax1(Math.rint(amountTax1 * 100) / 100);
        movRow.setMovAmountTax2(Math.rint(amountTax2 * 100) / 100);
        movRow.setMovAmountTax3(Math.rint(amountTax3 * 100) / 100);
        movRow.setMovPercentTax1(voTmp.getPercentTax1());
        movRow.setMovPercentTax2(voTmp.getPercentTax2());
        movRow.setMovPercentTax3(voTmp.getPercentTax3());
        movRow.setMovAmountDiscount(0);
        double total = 
            movRow.getMovSubtotal() + (amountTax1 + amountTax2 + amountTax3);
        movRow.setMovTotal(Math.rint(total * 100) / 100);
        movRow.setLastUpdateDateTime(dNow);
        movRow.setCreatedDateTime(dNow);
        movRow.setCreatedUser(user.getUserId());
        movRow.setLastUpdateUser(user.getUserId());

        return movRow;
    }

    protected WorkOrderVO findOrder(DataObject doFilter) throws SCAException {
        WorkOrderVO voRet = null;

        try {
            voRet = RezagoMngr.getOrderRow((WorkOrderVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return voRet;
    }

    protected List buildRowsForPrint(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            String sTmp = ids[i];
            sTmp = sTmp.substring(7, sTmp.length() - 1);
            lRet.add(new Long(Long.parseLong(sTmp)));
        }
        return lRet;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("REZAGO.EstatusUbicacionToma") == null) {
                sesion.setAttribute("REZAGO.EstatusUbicacionToma", 
                                    (Object)Constants.getEstadoUbicacionToma());
            }
            if (sesion.getAttribute("REZAGO.EstadoMedidor") == null) {
                sesion.setAttribute("REZAGO.EstadoMedidor", 
                                    (Object)Constants.getEstadoMedidor());
            }

            if (sesion.getAttribute("REZAGO.DEVID") == null) {
                CatLimiterDevicesDO doOrder = new CatLimiterDevicesDO();
                CatLimiterDevicesDO doFilter = new CatLimiterDevicesDO();
                doFilter.setDevEstatus(Constants.ACTIV);
                doOrder.setDevId(0);
                List lTmp = 
                    CatLimiterDevicesDAO.select(doFilter, doOrder, null);
                sesion.setAttribute("REZAGO.DEVID", (Object)lTmp);
            }
            if (sesion.getAttribute("REZAGO.DMTID") == null) {
                CatDiameterDO doOrder = new CatDiameterDO();
                CatDiameterDO doFilter = new CatDiameterDO();
                doFilter.setDmtStatus(Constants.ACTIV);
                doOrder.setDmtValue(0);
                List lTmp = CatDiameterDAO.select(doFilter, doOrder, null);
                sesion.setAttribute("REZAGO.DMTID", (Object)lTmp);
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
            if (sesion.getAttribute("tarifas.TRFID") == null) {
                CatTarifasDO doOrder = new CatTarifasDO();
                doOrder.setRteDescription("");
                CatTarifasDO doFilter = new CatTarifasDO();
                doFilter.setRteStatus(Constants.ACTIV);
                List lTmp = CatTarifasDAO.select(doFilter, doOrder, null);
                CatTarifasDO dotmp = new CatTarifasDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tarifas.TRFID", (Object)lTmp);
            }
            if (sesion.getAttribute("colonia.COLID") == null) {
                CatResidentialZoneDO doOrder = new CatResidentialZoneDO();
                CatResidentialZoneDO doFilter = new CatResidentialZoneDO();
                doFilter.setRznStatus(Constants.ACTIV);
                doOrder.setRznId(0);
                List lTmp = 
                    CatResidentialZoneDAO.select(doFilter, doOrder, null);
                CatResidentialZoneDO dotmp = new CatResidentialZoneDO();
                dotmp.setRznId(-1);
                dotmp.setRznName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("colonia.COLID", (Object)lTmp);
            }
            if (sesion.getAttribute("sucursal.PAYLOCID") == null) {
                PayLocalizationsDO doOrder = new PayLocalizationsDO();
                PayLocalizationsDO doFilter = new PayLocalizationsDO();
                doFilter.setPaylocStatus(Constants.ACTIV);
                doOrder.setPaylocId(0);
                List lTmp = 
                    PayLocalizationsDAO.select(doFilter, doOrder, null);
                PayLocalizationsDO dotmp = new PayLocalizationsDO();
                dotmp.setPaylocId(-1);
                dotmp.setPaylocDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sucursal.PAYLOCID", (Object)lTmp);
            }
            if (sesion.getAttribute("admonRezago.DEVID") == null) {
                CatLimiterDevicesDO doOrder = new CatLimiterDevicesDO();
                CatLimiterDevicesDO doFilter = new CatLimiterDevicesDO();
                doFilter.setDevEstatus(Constants.ACTIV);
                doOrder.setDevId(0);
                List lTmp = 
                    CatLimiterDevicesDAO.select(doFilter, doOrder, null);
                CatLimiterDevicesDO doRow = new CatLimiterDevicesDO();
                doRow.setDevId(-1);
                doRow.setDevDescription("");
                lTmp.add(0, doRow);
                sesion.setAttribute("admonRezago.DEVID", (Object)lTmp);
            }
            if (sesion.getAttribute("rezago.status") == null) {
                sesion.setAttribute("rezago.status", 
                                    (Object)Constants.getEstatusOrdenRezago());
            }
            if (sesion.getAttribute("rezago.tipoOrden") == null) {
                sesion.setAttribute("rezago.tipoOrden", 
                                    (Object)Constants.getTipoOrdenesTrabajo());
            }
            if (sesion.getAttribute("rezago.cancelacion") == null) { 
                List lTmp = 
                    RezagoMngr.reasonCancellationWO();
                ReasonCancellationWODO doRow = new ReasonCancellationWODO();
                doRow.setRcanWOId(-1);
                doRow.setRcanWOName("");
                lTmp.add(0, doRow);
                sesion.setAttribute("rezago.cancelacion", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }


    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}

package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatAnomaliasDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatGirosDO;
import com.tecmty.db.bean.CatMeterTypesDO;
import com.tecmty.db.bean.CatMetersBrandsDO;
import com.tecmty.db.bean.CatTarifasDO;
import com.tecmty.db.bean.CatTrabajoDO;
import com.tecmty.db.bean.HistoriasAutomaticasVO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.CatAnomaliasDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatGirosDAO;
import com.tecmty.db.dao.CatMeterTypesDAO;
import com.tecmty.db.dao.CatMetersBrandDAO;
import com.tecmty.db.dao.CatTarifasDAO;
import com.tecmty.db.dao.CatTrabajoDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.GeneracionMicromedMngr;
import com.tecmty.mngr.HistoriasAutomaticasMngr;
import com.tecmty.mngr.MicromedicionMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.HistoriasAutomaticasForm;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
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


public class HistoriasAutomaticasAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(HistoriasAutomaticasAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";

        FormBase forma = (FormBase)form;
        String axn = forma.getAxn();
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        if ("first".equals(axn) || "last".equals(axn) || "jump".equals(axn) || 
            "prev".equals(axn) || "next".equals(axn) || "setPg".equals(axn)) {
            forma.setAxn("pager." + axn);
            sRet = navigate(pager, forma, sesion, request, us);
        }
        /* if (HistoriasAutomaticasMngr.getDepartment(us.getUserId()).equals(Constants.DEPT_MICROMEDICION)) {
            request.setAttribute(Constants.DEPT_MICROMEDICION, "true");
        } else {
            request.setAttribute(Constants.DEPT_MICROMEDICION, "false");
        }*/
        int pgSize = us.getPageSize();
        if ("findHistory".equals(forma.getAxn())) { // la accion por defecto es hacer una busqueda
            List lRegs = new ArrayList();
            try {

                lRegs = find(buildFilterForFind(forma, request), null);
            } catch (SCAException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            }
            pager.setPager(lRegs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        if ("otmMasivas".equals(forma.getAxn())) {
            try {
                List lTmp = new ArrayList();
                lTmp = 
buildRowsForInsertOTM(forma, request); //lista de cuentas seleccionadas
                List lMicroMedNoTerminadas = 
                    GeneracionMicromedMngr.getMicroMedNoTerminada(lTmp);
                long fail = 0;


                for (int j = lTmp.size() - 1; j >= 0; j--) {
                    MicromedicionDO doTmp = (MicromedicionDO)lTmp.get(j);
                    for (int i = 0; i < lMicroMedNoTerminadas.size(); i++) {
                        MicromedicionDO doTmp2 = 
                            (MicromedicionDO)lMicroMedNoTerminadas.get(i);
                        if (doTmp.getAccId() == doTmp2.getAccId()) {
                            lTmp.remove(j);
                            fail++;
                        }
                    }
                }

                //Aqui le agregamos al registro de micromedicion los datos referentes a la cuenta(tarifa,tipo cuenta,etc)
                HistoriasAutomaticasMngr.getHistAccounts(lTmp);
                ////////////////////////////////////////////////////////////////////////////////////////////////////////

                HistoriasAutomaticasMngr.insertManyOTM(lTmp, null);
                if (fail == 0)
                    request.setAttribute("finalizado", 
                                         Constants.OTMS_GENERADAS + 
                                         lTmp.size());
                else
                    request.setAttribute("finalizado", 
                                         Constants.OTMS_GENERADAS + 
                                         lTmp.size() + " / " + 
                                         Constants.OTMS_NO_GENERADAS + fail);
                pager.setPager(null);
                pager.setPageSize(1);

            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            } catch (SCAException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            } finally {
                /* try {
                    List regs = find(buildFilterForFind(forma, request), null);
                    pager.setPager(regs);
                    pager.setPageSize(pgSize);
					
                } catch (SCAException e) {
                    log.error(e.getMessage());
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error"));
                    saveErrors(request, aes);
                }*/
            }
        }
        if ("imprimeReporte".equals(forma.getAxn())) {
            Connection con = null;
            try {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                String sTmp = 
                    HistoriasAutomaticasMngr.imprimeReporte(HistoriasAutomaticasMngr.buildAccIdReports(forma), 
                                                            us, con);
                con.commit();
                
                ReportCaller rc = new ReportCaller("REP08_HIST_USUARIOS.rdf", "CACHE", "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                request.setAttribute(FORWARD_RET,
                    rc.runReport(Long.parseLong(sTmp)));
                sRet = null;
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    log.error(ex.getMessage());
                }
            } finally {
                try {
                    con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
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

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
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
        List lRet = new ArrayList();
        lRet = 
HistoriasAutomaticasMngr.getHistoriasAutomaticas((HistoriasAutomaticasVO)doFilter);
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        return lRet;
    }

    private List buildRowsForInsertOTM(FormBase form, 
                                       HttpServletRequest request) throws SCAException {
        HistoriasAutomaticasForm hForm = (HistoriasAutomaticasForm)form;
        int ok = 0;
        int fail = 0;
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            String sTmp = ids[i];
            if (i == 0 || Long.parseLong(sTmp) != Long.parseLong(ids[i - 1])) {
                try {
                    MicromedicionDO doRow = new MicromedicionDO();
                    UserSession user = getUser(request);

                    Date dNow = new Date();
                    doRow.setCreatedUser(user.getUserId());
                    doRow.setOriginDep(user.getDepartment());
                    doRow.setLastUpdateUser(user.getUserId());
                    doRow.setInsertDate(dNow);
                    doRow.setLastUpdateDateTime(dNow);
                    doRow.setCreatedDatetime(dNow);
                    doRow.setStatus(Constants.ACLARACIONES);
                    doRow.setAccId(Long.parseLong(sTmp));
                    doRow.setAnomaly(Constants.NORMAL_ANM_ID);
                    doRow.setJobId(Long.parseLong(hForm.getTrabajo()));
                    /*if (!MicromedicionMngr.micromedicionStatusValidate(doRow.getAccId())) {
                        try {
                            doRow.setMicId(MicromedicionDAO.getMicId());
                            ok++;

                        } catch (SQLException e) {
                            throw new SCAException(e);
                        }
                        lRet.add(doRow);
                    } else {
                        fail++;
                    }*/
                    lRet.add(doRow);
                    log.debug("CUENTA: " + doRow.getAccId());
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new SCAException("NO_ROW_SELECTED");
                }
            }
        }
        /*if (fail == 0)
            request.setAttribute("finalizado", Constants.OTMS_GENERADAS + ok);
        else
            request.setAttribute("finalizado",
                                 Constants.OTMS_GENERADAS + ok + " y " + fail +
                                 Constants.OTMS_NO_GENERADAS);*/
        form.setCbId(null);
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }


    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        return null;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        HistoriasAutomaticasForm forma = (HistoriasAutomaticasForm)form;
        HistoriasAutomaticasVO doRow = new HistoriasAutomaticasVO();
        String sTmp = null;
        if ((sTmp = forma.getCuenta()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        /*if ((sTmp = forma.getCuentaFinal()) != null && sTmp.length() != 0)
            doRow.setCuentaFinal(Long.parseLong(sTmp));*/
        if ((sTmp = forma.getColonia()) != null && sTmp.length() != 0)
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getColoniaFinal()) != null && sTmp.length() != 0)
            doRow.setColoniaFinal(Long.parseLong(sTmp));
        if ((sTmp = forma.getMesesAdeudo()) != null && sTmp.length() != 0)
            doRow.setDueMonths(Long.parseLong(sTmp));
        if ((sTmp = forma.getMesesAdeudoFinal()) != null && sTmp.length() != 0)
            doRow.setMesesAdeudoFinal(Long.parseLong(sTmp));
        if ((sTmp = forma.getConsumo()) != null && sTmp.length() != 0)
            doRow.setTotalEnergy(Double.parseDouble(sTmp));
        if ((sTmp = forma.getConsumoFinal()) != null && sTmp.length() != 0)
            doRow.setConsumoFinal(Double.parseDouble(sTmp));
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
        if ((sTmp = forma.getMedidor()) != null && sTmp.length() != 0)
            doRow.setMetId(sTmp);
        if ((sTmp = forma.getMarcaMedidor()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setMbrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDiametroToma()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAccDiameter(Long.parseLong(sTmp));
        if ((sTmp = forma.getTipoMedidor()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTarifa()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRteId(Long.parseLong(sTmp));
        if ((sTmp = forma.getGiro()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setIndId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAgrupacion()) != null && sTmp.length() != 0)
            doRow.setAccIdDeliveryAddress(Long.parseLong(sTmp));
        if ((sTmp = forma.getImporte()) != null && sTmp.length() != 0)
            doRow.setImporte(Long.parseLong(sTmp));
        if ((sTmp = forma.getImporteFinal()) != null && sTmp.length() != 0)
            doRow.setImporteFinal(Double.parseDouble(sTmp));
        if ((sTmp = forma.getTipoUsuario()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setEmpTypeId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClaseUsuario()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setCacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnomalia()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAnmId(Long.parseLong(sTmp));
        /*if ((sTmp = forma.getServicios()) != null && sTmp.length() != 0 &&
            !sTmp.equals("-1"))
            doRow.setConId(Long.parseLong(sTmp));*/

        return doRow;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        try {
            if (sesion.getAttribute("coloniasCombo") == null) {
                sesion.setAttribute("coloniasCombo", 
                                    (Object)HistoriasAutomaticasMngr.getRznName());
            }
            if (sesion.getAttribute("tipoUsuario") == null) {
                sesion.setAttribute("tipoUsuario", 
                                    (Object)HistoriasAutomaticasMngr.getTypeEmp());
            }
            if (sesion.getAttribute("claseUsuario") == null) {
                sesion.setAttribute("claseUsuario", 
                                    (Object)HistoriasAutomaticasMngr.getClassAccount());
            }
            if (sesion.getAttribute("servicios") == null) {
                sesion.setAttribute("servicios", 
                                    (Object)HistoriasAutomaticasMngr.getServicesConcepts());
            }
            if (sesion.getAttribute("marcaMedidor") == null) {
                CatMetersBrandsDO doOrder = new CatMetersBrandsDO();
                CatMetersBrandsDO doFilter = new CatMetersBrandsDO();
                doOrder.setMbrDescription("");
                doFilter.setMbrStatus(Constants.ACTIV);
                List lTmp = CatMetersBrandDAO.select(doFilter, doOrder, null);
                CatMetersBrandsDO dotmp = new CatMetersBrandsDO();
                dotmp.setMbrId(-1);
                dotmp.setMbrDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("marcaMedidor", (Object)lTmp);
            }
            if (sesion.getAttribute("diametroMedidor") == null) {
                CatDiameterDO doOrder = new CatDiameterDO();
                CatDiameterDO doFilter = new CatDiameterDO();
                doOrder.setDmtValue(0);
                doFilter.setDmtStatus(Constants.ACTIV);
                List lTmp = CatDiameterDAO.select(doFilter, doOrder, null);
                CatDiameterDO dotmp = new CatDiameterDO();
                dotmp.setDmtId(-1);
                dotmp.setDmtDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("diametroMedidor", (Object)lTmp);
            }
            if (sesion.getAttribute("tipoMedidor") == null) {
                CatMeterTypesDO doOrder = new CatMeterTypesDO();
                CatMeterTypesDO doFilter = new CatMeterTypesDO();
                doOrder.setMtypDescription("");
                List lTmp = CatMeterTypesDAO.select(doFilter, doOrder, null);
                CatMeterTypesDO dotmp = new CatMeterTypesDO();
                dotmp.setMtypId(-1);
                dotmp.setMtypDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tipoMedidor", (Object)lTmp);
            }
            if (sesion.getAttribute("subsistemaHA") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("subsistemaHA", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresHA") == null) {

                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sectoresHA", (Object)lTmp);
            }
            if (sesion.getAttribute("girosHA") == null) {
                CatGirosDO doOrder = new CatGirosDO();
                doOrder.setIndDescription("");
                List lTmp = 
                    CatGirosDAO.select((CatGirosDO)null, doOrder, null);
                CatGirosDO dotmp = new CatGirosDO();
                dotmp.setIndId(-1);
                dotmp.setIndDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("girosHA", (Object)lTmp);
            }
            if (sesion.getAttribute("tarifasHA") == null) {
                CatTarifasDO doOrder = new CatTarifasDO();
                doOrder.setRteDescription("");
                List lTmp = 
                    CatTarifasDAO.select((CatTarifasDO)null, doOrder, null);
                CatTarifasDO dotmp = new CatTarifasDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tarifasHA", (Object)lTmp);
            }
            if (sesion.getAttribute("trabajoHA") == null) {
                CatTrabajoDO doOrder = new CatTrabajoDO();
                doOrder.setJobDescription("");
                List lTmp = 
                    CatTrabajoDAO.select((CatTrabajoDO)null, doOrder, null);
                sesion.setAttribute("trabajoHA", (Object)lTmp);
            }
            if (sesion.getAttribute("anomalias.HA") == null) {
                CatAnomaliasDO doOrder = new CatAnomaliasDO();
                doOrder.setAnmId(0);
                CatAnomaliasDO doTmp = new CatAnomaliasDO();
                doTmp.setModId(MicromedicionMngr.buildFilterForFindModulo());
                List lTmp = 
                    CatAnomaliasDAO.select((CatAnomaliasDO)doTmp, doOrder, 
                                           null);
                doTmp.setAnmId(-1);
                doTmp.setAnmDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("anomalias.HA", (Object)lTmp);
            }

        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

}

package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCommercialCalendarDO;
import com.tecmty.db.bean.CatCommercialCalendarVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.bean.TypePermissionsDO;
import com.tecmty.db.dao.CatCommercialCalendarDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.db.dao.TypePermissionsDAO;
import com.tecmty.struts.form.CatComercialCalendarForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CatComercialCalendarAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        CatComercialCalendarForm fCalendario = (CatComercialCalendarForm)form;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }

        if ("self.insert".equals(forma.getAxn())) {
            fCalendario.setDomicializacion4e("");
            fCalendario.setEmision4e("");
            fCalendario.setEntrega4e("");
            fCalendario.setFacturacion4e("");
            fCalendario.setLectura4e("");
            fCalendario.setPeriodo4e("");
            fCalendario.setSector4e("");
            fCalendario.setSubsistema4e("");
            fCalendario.setSuspension4e("");
            fCalendario.setValidacion4e("");
            fCalendario.setVencimiento4e("");
            request.setAttribute("calendarioPopup", new Long(0));
            sRet = "calComercialPopUp";

        }
        if ("insertCalendario".equals(forma.getAxn())) {

            CatCommercialCalendarDO doTmp = 
                (CatCommercialCalendarDO)buildRowForInsert(forma, request);
            CatComercialCalendarForm cForm = (CatComercialCalendarForm)forma;
            long lValida = 0;
            long lValidaPeriodoBase = 0;
            try {
                //AQUI VALIDAMOS QUE EL SB, SEC, Y PERIODO INGRESADO NO EXISTA EN CAT_COMMERCIAL_CALENDAR
                lValida = 
                        CatCommercialCalendarDAO.getValidaCalendario(doTmp.getSubId(), 
                                                                     doTmp.getSecId(), 
                                                                     doTmp.getCccPeriod());
                lValidaPeriodoBase = 
                        CatCommercialCalendarDAO.getValidaCalendario(doTmp.getSubId(), 
                                                                     doTmp.getSecId(), 
                                                                     cForm.getPeriodo24e());

            } catch (SQLException e) {
                log.error(e.getMessage());
            }

            if (lValida == 1) {
                // AQUI VALIDAMOS QUE EL PERIODO SEA VALIDO
                if (lValidaPeriodoBase == 0) {


                    //

                    try {
                        insert(doTmp, null);
                        request.setAttribute("calcomercialdatoscorrectos", 
                                             Constants.CALENDARIO_COMERCIAL_DATOS_CORRECTOS);
                        request.setAttribute("calendarioPopup", new Long(0));
                    } catch (SCAException e) {
                        log.error(e.getMessage());
                    }
                } else {
                    request.setAttribute("calcomercialperiodoinvalido", 
                                         Constants.CALENDARIO_COMERCIAL_PERIODO_INVALIDO);
                    request.setAttribute("calendarioPopup", new Long(0));
                }
            } else {
                request.setAttribute("calcomercialdatosexistentes", 
                                     Constants.CALENDARIO_COMERCIAL_DATOS_EXISTENTES);
                request.setAttribute("calendarioPopup", new Long(0));


            }

            sRet = "calComercialPopUp";
        }

        if ("self.edit".equals(forma.getAxn())) {
            String[] sTmp = forma.getCbId();
            String cad = sTmp[0];
            CatCommercialCalendarDO doTmp = new CatCommercialCalendarDO();
            //doTmp.buildPk(cad);
            doTmp.setSubId(Long.parseLong(cad.split("_")[0]));
            doTmp.setSecId(Long.parseLong(cad.split("_")[1]));
            doTmp.setCccPeriod(cad.split("_")[2]);
            HashMap hmFilter = new HashMap();
            if (doTmp.getSubId() > 0)
                hmFilter.put("SUB_ID", new Long(doTmp.getSubId()));
            if (doTmp.getSecId() > 0)
                hmFilter.put("SEC_ID", new Long(doTmp.getSecId()));
            if (doTmp.getCccPeriod() != null)
                hmFilter.put("CCC_PERIOD", new String(doTmp.getCccPeriod()));

            try {
                CatCommercialCalendarDO doTmpEdit = 
                    CatCommercialCalendarDAO.getCalendarioRow(hmFilter);
                do2form4edit(doTmpEdit, forma);
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
            request.setAttribute("calendarioPopup", new Long(1));
            sRet = "calComercialPopUp";
        }

        if ("self.update".equals(forma.getAxn())) {
            try {
                CatCommercialCalendarDO doFilter = 
                    (CatCommercialCalendarDO)buildFilterForUpdate(forma, 
                                                                  request);
                CatCommercialCalendarDO doRow = 
                    (CatCommercialCalendarDO)buildRowForUpdate(forma, request);
                update(doRow, doFilter, null);
                List regs = find(buildFilterForFind(forma, request), null);
                HttpSession sesion = request.getSession();
                UserSession us = 
                    (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
            } catch (SCAException e) {
                log.error(e.getMessage());
            }
            // request.setAttribute("calendarioPopup", new Long (1));

            sRet = "success";

        }
        return sRet;


    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatCommercialCalendarDAO.insert((CatCommercialCalendarDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = TypePermissionsDAO.deleteMany(doList, conGlobal);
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
CatCommercialCalendarDAO.update((CatCommercialCalendarDO)doRow, 
                                (CatCommercialCalendarDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)TypePermissionsDAO.select((TypePermissionsDO)doFilter, 
                                                          (TypePermissionsDO)null, 
                                                          conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = 
CatCommercialCalendarDAO.getCalendarioComercial(doFilter, "cc.ccc_period DESC, s.sec_name, ss.sub_name");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatComercialCalendarForm forma = (CatComercialCalendarForm)form;
        CatCommercialCalendarDO doRow = new CatCommercialCalendarDO();


        String sTmp = null;
        if ((sTmp = forma.getSubsistema4e()) != null && sTmp.length() != 0 && 
            !"-1".equals(sTmp))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector4e()) != null && sTmp.length() != 0 && 
            !"-1".equals(sTmp))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPeriodo4e()) != null && sTmp.length() != 0)
            doRow.setCccPeriod(sTmp);
        if ((sTmp = forma.getDomicializacion4e()) != null && 
            sTmp.length() != 0)
            try {
                doRow.setCccDomiciliationDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        if ((sTmp = forma.getLectura4e()) != null && sTmp.length() != 0)
            try {
                doRow.setCccRead(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        if ((sTmp = forma.getValidacion4e()) != null && sTmp.length() != 0)
            try {
                doRow.setCccValidation(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        if ((sTmp = forma.getVencimiento4e()) != null && sTmp.length() != 0)
            try {
                doRow.setCccDueDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        if ((sTmp = forma.getEmision4e()) != null && sTmp.length() != 0)
            try {
                doRow.setCccPrintInvoice(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        if ((sTmp = forma.getEntrega4e()) != null && sTmp.length() != 0)
            try {
                doRow.setCccDelivery(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        if ((sTmp = forma.getFacturacion4e()) != null && sTmp.length() != 0)
            try {
                doRow.setCccInvoice(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        if ((sTmp = forma.getSuspension4e()) != null && sTmp.length() != 0)
            try {
                doRow.setCccCutDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        doRow.setCccStatus(Constants.ACTIV);

        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatComercialCalendarForm forma = (CatComercialCalendarForm)form;
        CatCommercialCalendarDO doRow = new CatCommercialCalendarDO();

        String sTmp = null;
        try {
            if ((sTmp = forma.getLectura4e()) != null && sTmp.length() != 0)
                doRow.setCccRead(Constants.DATE_FORMAT.parse(sTmp));
            if ((sTmp = forma.getValidacion4e()) != null && sTmp.length() != 0)
                doRow.setCccValidation(Constants.DATE_FORMAT.parse(sTmp));
            if ((sTmp = forma.getFacturacion4e()) != null && 
                sTmp.length() != 0)
                doRow.setCccInvoice(Constants.DATE_FORMAT.parse(sTmp));
            if ((sTmp = forma.getEmision4e()) != null && sTmp.length() != 0)
                doRow.setCccPrintInvoice(Constants.DATE_FORMAT.parse(sTmp));
            if ((sTmp = forma.getEntrega4e()) != null && sTmp.length() != 0)
                doRow.setCccDelivery(Constants.DATE_FORMAT.parse(sTmp));
            if ((sTmp = forma.getVencimiento4e()) != null && 
                sTmp.length() != 0)
                doRow.setCccDueDate(Constants.DATE_FORMAT.parse(sTmp));
            if ((sTmp = forma.getSuspension4e()) != null && sTmp.length() != 0)
                doRow.setCccCutDate(Constants.DATE_FORMAT.parse(sTmp));
            if ((sTmp = forma.getDomicializacion4e()) != null && 
                sTmp.length() != 0)
                doRow.setCccDomiciliationDate(Constants.DATE_FORMAT.parse(sTmp));
            if ((sTmp = forma.getEstatus4e()) != null && sTmp.length() != 0)
                doRow.setCccStatus((sTmp));
        } catch (ParseException e) {
            log.error(e.getMessage());
        }
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            TypePermissionsDO doFilter = new TypePermissionsDO();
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
        CatComercialCalendarForm forma = (CatComercialCalendarForm)form;
        CatCommercialCalendarVO doRow = new CatCommercialCalendarVO();

        String sTmp = null;

        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && 
            !"-1".equals(sTmp))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && 
            !"-1".equals(sTmp))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPeriodo()) != null && sTmp.length() != 0)
            doRow.setCccPeriod(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        TypePermissionsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new TypePermissionsDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatCommercialCalendarDO doRow = new CatCommercialCalendarDO();
        CatComercialCalendarForm forma = (CatComercialCalendarForm)form;
        doRow.setSubId(Long.parseLong(forma.getSubsistema4e()));
        doRow.setSecId(Long.parseLong(forma.getSector4e()));
        doRow.setCccPeriod(forma.getPeriodo4e());
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatCommercialCalendarDO doRow = (CatCommercialCalendarDO)sourceDO;
        CatComercialCalendarForm forma = (CatComercialCalendarForm)form;
        forma.setSubsistema4e(Long.toString(doRow.getSubId()));
        forma.setSector4e(Long.toString(doRow.getSecId()));
        forma.setPeriodo4e(doRow.getCccPeriod());
        forma.setLectura4e(Constants.DATE_FORMAT.format(doRow.getCccRead()));
        forma.setValidacion4e(Constants.DATE_FORMAT.format(doRow.getCccValidation()));
        forma.setFacturacion4e(Constants.DATE_FORMAT.format(doRow.getCccInvoice()));
        forma.setEmision4e(Constants.DATE_FORMAT.format(doRow.getCccPrintInvoice()));
        forma.setEntrega4e(Constants.DATE_FORMAT.format(doRow.getCccDelivery()));
        forma.setVencimiento4e(Constants.DATE_FORMAT.format(doRow.getCccDueDate()));
        forma.setSuspension4e(Constants.DATE_FORMAT.format(doRow.getCccCutDate()));
        forma.setEstatus4e(doRow.getCccStatus());
        forma.setDomicializacion4e(Constants.DATE_FORMAT.format(doRow.getCccDomiciliationDate()));
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {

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
                dotmp.setSecId(-1); //esto genera un vacio dentro del combo
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sectores.SECID", (Object)lTmp);
            }
            if (sesion.getAttribute("subsistema.SUBIDEDIT") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistema.SUBIDEDIT", (Object)lTmp);
            }
            if (sesion.getAttribute("sectores.SECIDEDIT") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectores.SECIDEDIT", (Object)lTmp);
            }
            if (sesion.getAttribute("estatus.ESTATUSALTA") == null) {
                sesion.setAttribute("estatus.ESTATUSALTA", 
                                    (Object)Constants.getEstadosACIN());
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

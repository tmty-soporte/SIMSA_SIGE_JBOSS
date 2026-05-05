package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatTarifasDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.NotificadorDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.CatTarifasDAO;
import com.tecmty.db.dao.NotificadorDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.struts.form.AclaracionesForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.RegistroEntregaForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.text.ParseException;

import java.util.ArrayList;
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


public class RegistroEntregaAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(RegistroEntregaAction.class);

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
        int pgSize = us.getPageSize();
        if ("find".equals(forma.getAxn())) { // la accion por defecto es hacer una busqueda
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
        if ("ubicacion".equals(forma.getAxn())) {
               
           try {
               RegistroEntregaForm mForm = (RegistroEntregaForm) forma;
               System.out.println(mForm.getDeliveryLatitud());
               System.out.println(mForm.getDeliveryLongitud());
           } catch(Exception ex) {
               ex.printStackTrace();
           }
           sRet = "ubicacionMap"; 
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
        lRet = AclaracionesMngr.getRegistroEntregaRecibos((LotesVO)doFilter);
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
        RegistroEntregaForm forma = (RegistroEntregaForm)form;
        LotesVO doRow = new LotesVO();
        String sTmp = null;
        if ((sTmp = forma.getCuenta()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTarifa()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRteId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPeriodoEntrega()) != null && sTmp.length() != 0 && 
            !sTmp.equals(""))
            doRow.setInvoicePeriod(Long.parseLong(sTmp));
        if ((sTmp = forma.getUsuarioEntrega()) != null && !sTmp.equals(""))
            doRow.setUserId(sTmp);
        if ((sTmp = forma.getFechaEntregaInicial()) != null && !sTmp.equals(""))
                try {
                    doRow.setFechaEntregaInicial(Constants.DATE_FORMAT.parse(sTmp));
                } catch (ParseException e) {
                    throw new SCAException(e);
                }
        if ((sTmp = forma.getFechaEntregaFinal()) != null && !sTmp.equals(""))
                try {
                    doRow.setFechaEntregaFinal(Constants.DATE_FORMAT.parse(sTmp));
                } catch (ParseException e) {
                    throw new SCAException(e);
                }
        if ((sTmp = forma.getEstatusEntrega()) != null && !sTmp.equals(""))
            doRow.setEstatusEntrega(sTmp);

        return doRow;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        try {
            if (sesion.getAttribute("subsistemaRegistroEntrega") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("subsistemaRegistroEntrega", (Object)lTmp);
            }
            if (sesion.getAttribute("sectorRegistroEntrega") == null) {

                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sectorRegistroEntrega", (Object)lTmp);
            }
            if (sesion.getAttribute("tarifasRegistroEntrega") == null) {
                CatTarifasDO doOrder = new CatTarifasDO();
                doOrder.setRteDescription("");
                List lTmp = 
                    CatTarifasDAO.select((CatTarifasDO)null, doOrder, null);
                CatTarifasDO dotmp = new CatTarifasDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tarifasRegistroEntrega", (Object)lTmp);
            }
            if (sesion.getAttribute("usuarioEntrega") == null) {
                NotificadorDO doOrder = new NotificadorDO();
                doOrder.setDlvId(0);
                List lTmp = NotificadorDAO.select((NotificadorDO)null, doOrder, null);
                NotificadorDO dotmp = new NotificadorDO();
                dotmp.setDlvId(-1);
                lTmp.add(0, dotmp);
                sesion.setAttribute("usuarioEntrega", (Object)lTmp);
            }
            if (sesion.getAttribute("periodoEntrega") == null) {
                List lTmp = new ArrayList();
                    for (Iterator i = 
                         DataAccessObject.select("SELECT ccc_period FROM CAT_COMMERCIAL_CALENDAR GROUP BY ccc_period  ORDER BY ccc_period DESC", 
                                                 null, null, null, new ConnectorVO()).iterator(); i.hasNext(); ) {
                        String periodno = (String)((HashMap)i.next()).get("CCC_PERIOD");
                        lTmp.add(new ComboBean(periodno, periodno));
                    }
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("periodoEntrega", (Object)lTmp);
            }
            if (sesion.getAttribute("estatusEntrega") == null){
                sesion.setAttribute("estatusEntrega",(Object)Constants.getEstatusEntrega());
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

}

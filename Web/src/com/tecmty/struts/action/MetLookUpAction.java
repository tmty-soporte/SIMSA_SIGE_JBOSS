package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatMeterTypesDO;
import com.tecmty.db.bean.CatMetersBrandsDO;
import com.tecmty.db.bean.MetersVO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatMeterTypesDAO;
import com.tecmty.db.dao.CatMetersBrandDAO;
import com.tecmty.db.dao.MetersDAO;
import com.tecmty.mngr.MicromedicionMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.MetLookUpForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class MetLookUpAction extends ActionBase {
    private static Log log = LogFactory.getLog(AccLookUpAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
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
        List lRet = null;
        lRet = MetersDAO.selectMetersVOLupa((MetersVO)doFilter, "met_id");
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

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        try {
            if (sesion.getAttribute("diametrosInsert.DMTID") == null) {
                CatDiameterDO doOrder = new CatDiameterDO();
                CatDiameterDO doFilter = new CatDiameterDO();
                doOrder.setDmtValue(0);
                doFilter.setDmtStatus(Constants.ACTIV);
                List lTmp = CatDiameterDAO.select(doFilter, doOrder, null);
                CatDiameterDO dotmp = new CatDiameterDO();
                dotmp.setDmtId(-1);
                dotmp.setDmtDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("diametrosInsert.DMTID", (Object)lTmp);
            }
            if (sesion.getAttribute("marcasInsert.MBRID") == null) {
                CatMetersBrandsDO doOrder = new CatMetersBrandsDO();
                CatMetersBrandsDO doFilter = new CatMetersBrandsDO();
                doOrder.setMbrDescription("");
                doFilter.setMbrStatus(Constants.ACTIV);
                List lTmp = CatMetersBrandDAO.select(doFilter, doOrder, null);
                CatMetersBrandsDO dotmp = new CatMetersBrandsDO();
                dotmp.setMbrId(-1);
                dotmp.setMbrDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("marcasInsert.MBRID", (Object)lTmp);
            }
            if (sesion.getAttribute("tiposInsert.MTYPID") == null) {
                CatMeterTypesDO doOrder = new CatMeterTypesDO();
                CatMeterTypesDO doFilter = new CatMeterTypesDO();
                doOrder.setMtypDescription("");
                List lTmp = CatMeterTypesDAO.select(doFilter, doOrder, null);
                CatMeterTypesDO dotmp = new CatMeterTypesDO();
                dotmp.setMtypId(-1);
                dotmp.setMtypDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tiposInsert.MTYPID", (Object)lTmp);
            }
            if (sesion.getAttribute("estatusMedidores") == null) {
                List lTmp = MicromedicionMngr.getEstatusMedidores();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("estatusMedidores", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        MetLookUpForm forma = (MetLookUpForm)form;
        MetersVO doRow = new MetersVO();
        String sTmp = null;
        if (forma.getMetId4e() == null)
            forma.setMetId4e("");
        doRow.setMetId(forma.getMetId4e());
        doRow.setInicialId(forma.getMetId4e());
        doRow.setFinalId("");
        doRow.setMetInvoice("");
        if ((sTmp = forma.getMbrId4e()) != null)
            doRow.setMbrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId4e()) != null)
            doRow.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypId4e()) != null)
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getEstatus4e()) != null)
            doRow.setMtsId(Long.parseLong(sTmp));
        doRow.setMetPO(0);
        doRow.setMetInvoiceDate(null);
        //doRow.setMtsId(-2);
        return doRow;
    }
}

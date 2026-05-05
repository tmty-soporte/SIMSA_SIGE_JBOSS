package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.dao.PayLocalizationsDAO;
import com.tecmty.struts.form.CatPaymentLocalizationForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CatPaymentLocalizationAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatPaymentLocalizationAction.class);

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
        int iRet = 0;
        try {
            iRet = PayLocalizationsDAO.insert((PayLocalizationsDO)doRow, conGlobal);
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
                PayLocalizationsDO doRow = new PayLocalizationsDO();
                PayLocalizationsDO doFilter = (PayLocalizationsDO)it.next();
                doRow.setPaylocStatus("INACTIVO");
                iRet = PayLocalizationsDAO.update(doRow, doFilter, conGlobal);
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
PayLocalizationsDAO.update((PayLocalizationsDO)doRow, (PayLocalizationsDO)doFilter, conGlobal);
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
                    (DataObject)PayLocalizationsDAO.select((PayLocalizationsDO)doFilter, (PayLocalizationsDO)null, 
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
            PayLocalizationsDO doOrder = new PayLocalizationsDO();
            doOrder.setPaylocDescription("");
            lRet = PayLocalizationsDAO.select((PayLocalizationsDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatPaymentLocalizationForm forma = (CatPaymentLocalizationForm)form;
        PayLocalizationsDO doRow = new PayLocalizationsDO();

        String sTmp = null;
        if ((sTmp = forma.getPaymentLocId4e()) != null && sTmp.length() != 0)
            doRow.setPaylocId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPaymentLocDescription4e()) != null && sTmp.length() != 0)
            doRow.setPaylocDescription(sTmp);
        if ((sTmp = forma.getPaymentLocSubnet4e()) != null && sTmp.length() != 0)
            doRow.setPaylocSubnet(sTmp);
        if ((sTmp = forma.getPaymentLocSubnetMask4e()) != null && sTmp.length() != 0)
            doRow.setPaylocSubnetMask(sTmp);
        if ((sTmp = forma.getPaymentLocStatus4e()) != null && sTmp.length() != 0)
            doRow.setPaylocStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId(); 
        for (int i = 0; i < ids.length; i++) {
            PayLocalizationsDO doFilter = new PayLocalizationsDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatPaymentLocalizationForm forma = (CatPaymentLocalizationForm)form;
        PayLocalizationsDO doRow = new PayLocalizationsDO();

        String sTmp = null;
        if ((sTmp = forma.getPaymentLocId4e()) != null && sTmp.length() != 0)
            doRow.setPaylocId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPaymentLocDescription4e()) != null && sTmp.length() != 0)
            doRow.setPaylocDescription(sTmp);
        if ((sTmp = forma.getPaymentLocSubnet4e()) != null && sTmp.length() != 0)
            doRow.setPaylocSubnet(sTmp);
        if ((sTmp = forma.getPaymentLocSubnetMask4e()) != null && sTmp.length() != 0)
            doRow.setPaylocSubnetMask(sTmp);
        if ((sTmp = forma.getPaymentLocStatus4e()) != null && sTmp.length() != 0)
            doRow.setPaylocStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        PayLocalizationsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new PayLocalizationsDO();
            try {
                //String id = form.getCbId()[0];
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        PayLocalizationsDO doRow = new PayLocalizationsDO();
        CatPaymentLocalizationForm forma = (CatPaymentLocalizationForm)form;
        doRow.setPaylocId(Long.parseLong(forma.getPaymentLocId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        PayLocalizationsDO doRow = (PayLocalizationsDO)sourceDO;
        CatPaymentLocalizationForm forma = (CatPaymentLocalizationForm)form;
        forma.setPaymentLocId4e("" + doRow.getPaylocId());
        forma.setPaymentLocDescription4e(doRow.getPaylocDescription());
        forma.setPaymentLocSubnet4e(doRow.getPaylocSubnet());
        forma.setPaymentLocSubnetMask4e(doRow.getPaylocSubnetMask());
        forma.setPaymentLocStatus4e(doRow.getPaylocStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("catPayLoc.tipoStatus") == null)
            sesion.setAttribute("catPayLoc.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("catPayLoc.tipoStatusEdit") == null)
            sesion.setAttribute("catPayLoc.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatPaymentLocalizationForm forma = (CatPaymentLocalizationForm)form;
        PayLocalizationsDO doRow = new PayLocalizationsDO();

        String sTmp = null;
        if ((sTmp = forma.getPaymentLocId()) != null && sTmp.length() != 0)
            doRow.setPaylocId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPaymentLocDescription()) != null && sTmp.length() != 0)
            doRow.setPaylocDescription(sTmp);
        if ((sTmp = forma.getPaymentLocSubnet()) != null && sTmp.length() != 0)
            doRow.setPaylocSubnet(sTmp);
        if ((sTmp = forma.getPaymentLocSubnetMask()) != null && sTmp.length() != 0)
            doRow.setPaylocSubnetMask(sTmp);
        if ((sTmp = forma.getPaymentLocStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setPaylocStatus(sTmp);
        return doRow;
    }
}

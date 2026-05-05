package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatPleaDiscountsDO;
import com.tecmty.db.dao.CatPleaDiscountsDAO;
import com.tecmty.struts.form.CatPleaDiscountsForm;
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

public class CatPleaDiscountsAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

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

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatPleaDiscountsDAO.insert((CatPleaDiscountsDO)doRow, conGlobal);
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
                CatPleaDiscountsDO doRow = new CatPleaDiscountsDO();
                CatPleaDiscountsDO doFilter = (CatPleaDiscountsDO)it.next();
                doRow.setPdiscStatus(Constants.INACTIV);
                iRet = CatPleaDiscountsDAO.update(doRow, doFilter, null);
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
            iRet = CatPleaDiscountsDAO.update((CatPleaDiscountsDO )doRow, (CatPleaDiscountsDO )doFilter, 
                       conGlobal);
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
                    (DataObject)CatPleaDiscountsDAO.select((CatPleaDiscountsDO )doFilter, 
                                                       (CatPleaDiscountsDO )null, 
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
            lRet = CatPleaDiscountsDAO.getPdiscDescription((CatPleaDiscountsDO)doFilter, "CPD.PDISC_ID, CPD.PDISC_DESCRIPTION");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, HttpServletRequest request) {
        
        CatPleaDiscountsForm forma = (CatPleaDiscountsForm)form;        
        CatPleaDiscountsDO doRow = new CatPleaDiscountsDO ();

        
        String sTmp = null;
        if ((sTmp = forma.getPdiscId4e()) != null && sTmp.length() != 0)
            doRow.setPdiscId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPdiscEquiv4e()) != null && sTmp.length() != 0)
            doRow.setPdiscEquiv(sTmp);
        if ((sTmp = forma.getPdiscDescription4e ()) != null && sTmp.length() != 0)
            doRow.setPdiscDescription(sTmp);
        if ((sTmp = forma.getPdiscStatus4e()) != null && sTmp.length() != 0)
            doRow.setPdiscStatus(sTmp);
    
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatPleaDiscountsForm forma = (CatPleaDiscountsForm)form;
        CatPleaDiscountsDO doRow = new CatPleaDiscountsDO ();
        

        String sTmp = null;
        if ((sTmp = forma.getPdiscId4e()) != null && sTmp.length() != 0)
            doRow.setPdiscId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPdiscEquiv4e()) != null && sTmp.length() != 0)
            doRow.setPdiscEquiv(sTmp);
        if ((sTmp = forma.getPdiscDescription4e ()) != null && sTmp.length() != 0)
            doRow.setPdiscDescription(sTmp);
        if ((sTmp = forma.getPdiscStatus4e()) != null && sTmp.length() != 0)
            doRow.setPdiscStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatPleaDiscountsDO doFilter = new CatPleaDiscountsDO ();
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
                                            HttpServletRequest request) { //buildfilter->buildfilterforfind
         CatPleaDiscountsForm forma = (CatPleaDiscountsForm)form;
         CatPleaDiscountsDO doRow = new CatPleaDiscountsDO ();

         String sTmp = null;

         if ((sTmp = forma.getPdiscId()) != null && sTmp.length() != 0)
             doRow.setPdiscId(Long.parseLong(sTmp));
         if ((sTmp = forma.getPdiscEquiv()) != null && sTmp.length() != 0)
             doRow.setPdiscEquiv(sTmp);
         if ((sTmp = forma.getPdiscDescription()) != null && sTmp.length() != 0)
             doRow.setPdiscDescription(sTmp);
         if ((sTmp = forma.getPdiscStatus()) != null && sTmp.length() != 0 && 
             !Constants.TODO.equals(sTmp))
             doRow.setPdiscStatus(sTmp);
         return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatPleaDiscountsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatPleaDiscountsDO ();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        request.setAttribute("edit.complaintType", "edit.complaintType" );
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatPleaDiscountsDO doRow = new CatPleaDiscountsDO ();
        CatPleaDiscountsForm forma = (CatPleaDiscountsForm)form;
        doRow.setPdiscId(Long.parseLong(forma.getPdiscId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatPleaDiscountsDO doRow = (CatPleaDiscountsDO )sourceDO;
        CatPleaDiscountsForm forma = (CatPleaDiscountsForm)form;
        forma.setPdiscEquiv4e("" + doRow.getPdiscEquiv());
        forma.setPdiscId4e("" + doRow.getPdiscId());
        forma.setPdiscDescription4e(doRow.getPdiscDescription());
        forma.setPdiscStatus4e(doRow.getPdiscStatus());
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("pleatype.Status") == null)
            sesion.setAttribute("pleatype.Status", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("pleatype.StatusEdit") == null)
            sesion.setAttribute("pleatype.StatusEdit", 
                                (Object)Constants.getEstadosACIN());
        
    }
}

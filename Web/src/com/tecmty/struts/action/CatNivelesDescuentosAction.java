package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatLevelsDiscountsDO;
import com.tecmty.db.dao.CatLevelsDiscountsDAO;
import com.tecmty.struts.form.CatNivelesDescuentosForm;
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


public class CatNivelesDescuentosAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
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
            iRet = 
CatLevelsDiscountsDAO.insert((CatLevelsDiscountsDO)doRow, conGlobal);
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
                CatLevelsDiscountsDO doRow = new CatLevelsDiscountsDO();
                CatLevelsDiscountsDO doFilter = 
                    (CatLevelsDiscountsDO)it.next();
                doRow.setLdiscStatus(Constants.INACTIV);
                iRet = 
CatLevelsDiscountsDAO.update(doRow, doFilter, conGlobal);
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
CatLevelsDiscountsDAO.update((CatLevelsDiscountsDO)doRow, (CatLevelsDiscountsDO)doFilter, 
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
                    (DataObject)CatLevelsDiscountsDAO.select((CatLevelsDiscountsDO)doFilter, 
                                                             null, 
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
CatLevelsDiscountsDAO.select((CatLevelsDiscountsDO)doFilter, "ldisc_id", null);

        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {

        CatLevelsDiscountsDO doRow = new CatLevelsDiscountsDO();
        CatNivelesDescuentosForm forma = (CatNivelesDescuentosForm)form;

        String sTmp = null;
        if ((sTmp = forma.getLdiscDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscDescription((sTmp));
        if ((sTmp = forma.getLdiscCondMonths4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscCondMonths(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscFreeAll4e()) != null && sTmp.length() != 0)
            doRow.setLdiscFreeAll(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscMaximumPartial4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscMaximumPartial(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscMwd4e()) != null && sTmp.length() != 0)
            doRow.setLdiscMWD(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscPercentPartial4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscPercentPartial(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscPermittedAmount4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscPermittedAmount(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscPermittedPercent4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscPermittedPercent(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscStatus4e()) != null && sTmp.length() != 0)
            doRow.setLdiscStatus(sTmp);
        return doRow;


    }


    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {

        CatLevelsDiscountsDO doRow = new CatLevelsDiscountsDO();
        CatNivelesDescuentosForm forma = (CatNivelesDescuentosForm)form;

        String sTmp = null;

        if ((sTmp = forma.getLdiscDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscDescription((sTmp));
        if ((sTmp = forma.getLdiscCondMonths4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscCondMonths(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscFreeAll4e()) != null && sTmp.length() != 0)
            doRow.setLdiscFreeAll(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscMaximumPartial4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscMaximumPartial(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscMwd4e()) != null && sTmp.length() != 0)
            doRow.setLdiscMWD(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscPercentPartial4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscPercentPartial(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscPermittedAmount4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscPermittedAmount(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscPermittedPercent4e()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscPermittedPercent(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscStatus4e()) != null && sTmp.length() != 0)
            doRow.setLdiscStatus(sTmp);
        return doRow;

    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatLevelsDiscountsDO doFilter = new CatLevelsDiscountsDO();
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

        CatLevelsDiscountsDO doRow = new CatLevelsDiscountsDO();
        CatNivelesDescuentosForm forma = (CatNivelesDescuentosForm)form;

        String sTmp = null;

        if ((sTmp = forma.getLdiscDescription()) != null && sTmp.length() != 0)
            doRow.setLdiscDescription((sTmp));
        if ((sTmp = forma.getLdiscCondMonths()) != null && sTmp.length() != 0)
            doRow.setLdiscCondMonths(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscFreeAll()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setLdiscFreeAll(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscMaximumPartial()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscMaximumPartial(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscMwd()) != null && sTmp.length() != 0)
            doRow.setLdiscMWD(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscPercentPartial()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscPercentPartial(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscPermittedAmount()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscPermittedAmount(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscPermittedPercent()) != null && 
            sTmp.length() != 0)
            doRow.setLdiscPermittedPercent(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdiscStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setLdiscStatus(sTmp);
        return doRow;


    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {

        String[] ids = form.getCbId();
        CatLevelsDiscountsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatLevelsDiscountsDO();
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

        CatLevelsDiscountsDO doRow = new CatLevelsDiscountsDO();
        CatNivelesDescuentosForm forma = (CatNivelesDescuentosForm)form;


        doRow.setLdiscId(Long.parseLong(forma.getLdiscId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatLevelsDiscountsDO doTmp = (CatLevelsDiscountsDO)sourceDO;
        CatNivelesDescuentosForm forma = (CatNivelesDescuentosForm)form;

        forma.setLdiscId4e(Long.toString(doTmp.getLdiscId()));
        forma.setLdiscDescription4e(doTmp.getLdiscDescription());
        forma.setLdiscCondMonths4e(Long.toString(doTmp.getLdiscCondMonths()));
        forma.setLdiscFreeAll4e(Long.toString(doTmp.getLdiscFreeAll()));
        forma.setLdiscMaximumPartial4e(Long.toString(doTmp.getLdiscMaximumPartial()));
        forma.setLdiscMwd4e(Long.toString(doTmp.getLdiscMWD()));
        forma.setLdiscPercentPartial4e(Long.toString(doTmp.getLdiscPercentPartial()));
        forma.setLdiscPermittedAmount4e(Long.toString(doTmp.getLdiscPermittedAmount()));
        forma.setLdiscPermittedPercent4e(Long.toString(doTmp.getLdiscPermittedPercent()));
        forma.setLdiscStatus4e(doTmp.getLdiscStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("niveles.descuentos") == null)
            sesion.setAttribute("niveles.descuentos", 
                                (Object)Constants.getEstadosTACIN());

        if (sesion.getAttribute("truth.FIND") == null) {
            sesion.setAttribute("truth.FIND", 
                                (Object)Constants.getDescuentos());
        }


    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}

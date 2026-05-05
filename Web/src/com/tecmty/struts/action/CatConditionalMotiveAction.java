package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatConditionalMotiveDO;
import com.tecmty.db.dao.CatConditionalMotiveDAO;
import com.tecmty.struts.form.CatConditionalMotiveForm;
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


public class CatConditionalMotiveAction extends ActionBase {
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
            iRet = CatConditionalMotiveDAO.insert((CatConditionalMotiveDO)doRow, conGlobal);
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
                CatConditionalMotiveDO doRow = new CatConditionalMotiveDO();
                CatConditionalMotiveDO doFilter = (CatConditionalMotiveDO)it.next();
                doRow.setCcmStatus(Constants.INACTIV);
                iRet = CatConditionalMotiveDAO.update(doRow, doFilter, conGlobal);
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
    CatConditionalMotiveDAO.update((CatConditionalMotiveDO)doRow, (CatConditionalMotiveDO)doFilter,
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
                    (DataObject)CatConditionalMotiveDAO.select((CatConditionalMotiveDO)doFilter, 
                                                       (CatConditionalMotiveDO)null, 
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
    CatConditionalMotiveDAO.select((CatConditionalMotiveDO)doFilter, "ccm_id", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatConditionalMotiveForm forma = (CatConditionalMotiveForm)form;
        CatConditionalMotiveDO doRow = new CatConditionalMotiveDO();


        String sTmp = null;
        if ((sTmp = forma.getCcmId4e()) != null && sTmp.length() != 0)
            doRow.setCcmId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCcmDescription4e()) != null && sTmp.length() != 0)
            doRow.setCcmDescription(sTmp);
        doRow.setCcmStatus(forma.getCcmStatus4e());   
        return doRow;
    }
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatConditionalMotiveForm forma = (CatConditionalMotiveForm)form;
        CatConditionalMotiveDO doRow = new CatConditionalMotiveDO();


        String sTmp = null;
        if ((sTmp = forma.getCcmId4e()) != null && sTmp.length() != 0)
            doRow.setCcmId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCcmDescription4e()) != null && sTmp.length() != 0)
            doRow.setCcmDescription(sTmp);
         if ((sTmp = forma.getCcmStatus4e()) != null && sTmp.length() !=0)
           doRow.setCcmStatus(sTmp);
        return doRow;
    }
    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatConditionalMotiveDO doFilter = new CatConditionalMotiveDO();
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
        CatConditionalMotiveForm forma = (CatConditionalMotiveForm)form;
        CatConditionalMotiveDO doRow = new CatConditionalMotiveDO();

        String sTmp = null;

        if ((sTmp = forma.getCcmId()) != null && sTmp.length() != 0)
            doRow.setCcmId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCcmDescription()) != null && sTmp.length() != 0)
            doRow.setCcmDescription(sTmp);
        if ((sTmp =forma.getCcmStatus()) != null && sTmp.length() !=0 &&
            !Constants.TODO.equals(sTmp))
            doRow.setCcmStatus(sTmp);
        return doRow;
    }
    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatConditionalMotiveDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatConditionalMotiveDO();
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
        CatConditionalMotiveDO doRow = new CatConditionalMotiveDO();
        CatConditionalMotiveForm forma = (CatConditionalMotiveForm)form;
        doRow.setCcmId(Long.parseLong(forma.getCcmId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatConditionalMotiveDO doRow = (CatConditionalMotiveDO)sourceDO;
        CatConditionalMotiveForm forma = (CatConditionalMotiveForm)form;
        forma.setCcmId4e("" + doRow.getCcmId());
        forma.setCcmDescription4e(doRow.getCcmDescription());
        forma.setCcmStatus4e(doRow.getCcmStatus());
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("ccmStatus.FIND") == null)
            sesion.setAttribute("ccmStatus.FIND", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("ccmStatus.EDIT") == null)
            sesion.setAttribute("ccmStatus.EDIT", 
                                (Object)Constants.getEstadosACIN());
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}

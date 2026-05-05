package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCallTypeDO;
import com.tecmty.db.bean.CatComplaintTypeDO;
import com.tecmty.db.dao.CatCallTypeDAO;
import com.tecmty.db.dao.CatComplaintTypeDAO;
import com.tecmty.struts.form.CatComplaintTypeForm;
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


public class CatComplaintTypeAction extends ActionBase {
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
CatComplaintTypeDAO.insert((CatComplaintTypeDO)doRow, conGlobal);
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
                CatComplaintTypeDO doRow = new CatComplaintTypeDO();
                CatComplaintTypeDO doFilter = (CatComplaintTypeDO)it.next();
                doRow.setCmptStatus("INACTIVO");
                iRet = CatComplaintTypeDAO.update(doRow, doFilter, conGlobal);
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
CatComplaintTypeDAO.update((CatComplaintTypeDO)doRow, (CatComplaintTypeDO)doFilter, 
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
                    (DataObject)CatComplaintTypeDAO.select((CatComplaintTypeDO)doFilter, 
                                                           (CatComplaintTypeDO)null, 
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
CatComplaintTypeDAO.getCmptDescription((CatComplaintTypeDO)doFilter, 
                                       "cmpt.ct_id , cmpt.cmpt_description");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatComplaintTypeForm forma = (CatComplaintTypeForm)form;
        CatComplaintTypeDO doRow = new CatComplaintTypeDO();


        String sTmp = null;
        if ((sTmp = forma.getCmptId4e()) != null && sTmp.length() != 0)
            doRow.setCmptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCtId4e()) != null && sTmp.length() != 0)
            doRow.setCtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription4e()) != null && sTmp.length() != 0)
            doRow.setCmptDescription(sTmp);
        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0)
            doRow.setCmptStatus(sTmp);

        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatComplaintTypeForm forma = (CatComplaintTypeForm)form;
        CatComplaintTypeDO doRow = new CatComplaintTypeDO();


        String sTmp = null;
        if ((sTmp = forma.getCmptId4e()) != null && sTmp.length() != 0)
            doRow.setCmptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCtId4e()) != null && sTmp.length() != 0)
            doRow.setCtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription4e()) != null && sTmp.length() != 0)
            doRow.setCmptDescription(sTmp);
        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0)
            doRow.setCmptStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatComplaintTypeDO doFilter = new CatComplaintTypeDO();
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
        CatComplaintTypeForm forma = (CatComplaintTypeForm)form;
        CatComplaintTypeDO doRow = new CatComplaintTypeDO();

        String sTmp = null;

        if ((sTmp = forma.getCtId()) != null && sTmp.length() != 0)
            doRow.setCtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCmptId()) != null && sTmp.length() != 0)
            doRow.setCmptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription()) != null && sTmp.length() != 0)
            doRow.setCmptDescription(sTmp);
        if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setCmptStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatComplaintTypeDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatComplaintTypeDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        request.setAttribute("edit.complaintType", "edit.complaintType");
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatComplaintTypeDO doRow = new CatComplaintTypeDO();
        CatComplaintTypeForm forma = (CatComplaintTypeForm)form;
        doRow.setCmptId(Long.parseLong(forma.getCmptId4e()));
        doRow.setCtId(Long.parseLong(forma.getCtId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatComplaintTypeDO doRow = (CatComplaintTypeDO)sourceDO;
        CatComplaintTypeForm forma = (CatComplaintTypeForm)form;
        forma.setCmptId4e("" + doRow.getCmptId());
        forma.setCtId4e("" + doRow.getCtId());
        forma.setDescription4e(doRow.getCmptDescription());
        forma.setStatus4e(doRow.getCmptStatus());
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("quejastype.Status") == null)
            sesion.setAttribute("quejastype.Status", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("quejastype.StatusEdit") == null)
            sesion.setAttribute("quejastype.StatusEdit", 
                                (Object)Constants.getEstadosACIN());
        try {

            if (sesion.getAttribute("ctId.INS") == null) {
                CatCallTypeDO doOrder = new CatCallTypeDO();
                doOrder.setCtId(0);
                List lTmp = null;

                lTmp = 
CatCallTypeDAO.select((CatCallTypeDO)null, doOrder, null);


                CatCallTypeDO dotmp = new CatCallTypeDO();
                dotmp.setCtId(-1);
                lTmp.add(0, dotmp);
                sesion.setAttribute("ctId.INS", (Object)lTmp);
            }
            if (sesion.getAttribute("ctId.EDIT") == null) {
                CatCallTypeDO doOrder = new CatCallTypeDO();
                doOrder.setCtId(0);
                List lTmp = null;

                lTmp = 
CatCallTypeDAO.select((CatCallTypeDO)null, doOrder, null);


                sesion.setAttribute("ctId.EDIT", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("error al cargar los combos: " + e.getMessage());
        }
    }
}

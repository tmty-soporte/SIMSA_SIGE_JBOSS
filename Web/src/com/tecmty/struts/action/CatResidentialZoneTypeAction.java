package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatResidentialZoneTypeDO;
import com.tecmty.db.dao.CatResidentialZoneTypeDAO;
import com.tecmty.struts.form.CatResidentialZoneTypeForm;
import com.tecmty.struts.form.FormBase;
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


public class CatResidentialZoneTypeAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException,SCAException {
        String sRet = "success";

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        
        CatResidentialZoneTypeForm formas = (CatResidentialZoneTypeForm)form;
        FormBase forma = (FormBase)form;
        
        if ("validaDescripcion".equals(forma.getAxn())) {
            List regs = new ArrayList();
            try {
                deleteMany(buildRowsForDelete(formas,request),null);
            }
            catch (SCAException e) {
                log.error("ERROR FK UTILIZADA");
                request.setAttribute("errorDescripcion","Imposible Eliminar, el tipo de zona residencial esta siendo utilizada");
            }
            regs = find(buildFilterForFind(forma, request), null);
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
        }
        
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatResidentialZoneTypeDAO.insert((CatResidentialZoneTypeDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatResidentialZoneTypeDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatResidentialZoneTypeDAO.update((CatResidentialZoneTypeDO )doRow, (CatResidentialZoneTypeDO )doFilter, 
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
                    (DataObject)CatResidentialZoneTypeDAO.select((CatResidentialZoneTypeDO )doFilter, 
                                                       (CatResidentialZoneTypeDO )null, 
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
            lRet = CatResidentialZoneTypeDAO.getRznDescription((CatResidentialZoneTypeDO)doFilter, "RZN_TYPE_ID, RZN_TYPE_DESCRIPTION");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, HttpServletRequest request) {
        
        CatResidentialZoneTypeForm forma = (CatResidentialZoneTypeForm)form;        
        CatResidentialZoneTypeDO doRow = new CatResidentialZoneTypeDO ();

        
        String sTmp = null;
        if ((sTmp = forma.getRznId4e()) != null && sTmp.length() != 0)
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRznDescription4e ()) != null && sTmp.length() != 0)
            doRow.setRznDescription(sTmp);
        
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatResidentialZoneTypeForm forma = (CatResidentialZoneTypeForm)form;
        CatResidentialZoneTypeDO doRow = new CatResidentialZoneTypeDO ();
        

        String sTmp = null;
        if ((sTmp = forma.getRznId4e()) != null && sTmp.length() != 0)
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRznDescription4e ()) != null && sTmp.length() != 0)
            doRow.setRznDescription(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatResidentialZoneTypeDO doFilter = new CatResidentialZoneTypeDO ();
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
         CatResidentialZoneTypeForm forma = (CatResidentialZoneTypeForm)form;
         CatResidentialZoneTypeDO doRow = new CatResidentialZoneTypeDO ();

         String sTmp = null;

         if ((sTmp = forma.getRznId()) != null && sTmp.length() != 0)
             doRow.setRznId(Long.parseLong(sTmp));
         if ((sTmp = forma.getRznDescription()) != null && sTmp.length() != 0)
             doRow.setRznDescription(sTmp);
         return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatResidentialZoneTypeDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatResidentialZoneTypeDO ();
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
        CatResidentialZoneTypeDO doRow = new CatResidentialZoneTypeDO ();
        CatResidentialZoneTypeForm forma = (CatResidentialZoneTypeForm)form;
        doRow.setRznId(Long.parseLong(forma.getRznId4e()));        
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatResidentialZoneTypeDO doRow = (CatResidentialZoneTypeDO )sourceDO;
        CatResidentialZoneTypeForm forma = (CatResidentialZoneTypeForm)form;
        forma.setRznId4e("" + doRow.getRznId());
        forma.setRznDescription4e(doRow.getRznDescription());        
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {    
    }
}


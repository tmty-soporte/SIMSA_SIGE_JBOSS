package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatMeterTypesDO;
import com.tecmty.db.dao.CatMeterTypesDAO;
import com.tecmty.struts.form.CatMeterTypesForm;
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


public class CatMeterTypesAction extends ActionBase{
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);
   
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException,SCAException {
        String sRet = "success";
        CatMeterTypesForm formas = (CatMeterTypesForm)form;
        FormBase forma = (FormBase)form;
        if ("borra".equals(forma.getAxn())) {
                       Connection con = null;
                        try {
                            con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                                                           Constants.PASSWORD, 
                                                                           Constants.DATASOURCE_NAME, 
                                                                           Constants.DATA_SOURCE_CONNECTION, 
                                                                           Constants.DRIVER
                                                                        );
                            deleteMany(buildRowsForDelete(formas,request),con);
                            con.commit();
                    }catch(SQLException e){
                        try {
                            con.rollback();
                        } catch (SQLException e1) {
                            throw new SCAException(e1);
                        }
                        if (e.getMessage().indexOf("ORA-02292") != -1) {
                                request.setAttribute("errorElimina","Imposible elimnarregistro,se esta utilizado en otra tabla.");
                        } else {
                                throw new SCAException(e);
                        }
                           
                    }finally {
                        con = null;
                    }
            sRet = "find";
        }
            if ("find".equals(sRet)) {
                List regs = find(buildFilterForFind(forma, request), null);
                HttpSession sesion = request.getSession();
                UserSession us = (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                sRet = "success";
        }
        return sRet;
    }
    
    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatMeterTypesDAO.insert((CatMeterTypesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }
    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatMeterTypesDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }
    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatMeterTypesDAO.update((CatMeterTypesDO)doRow, (CatMeterTypesDO)doFilter, 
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
                    (DataObject)CatMeterTypesDAO.select((CatMeterTypesDO)doFilter, 
                                                       (CatMeterTypesDO)null, 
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
    CatMeterTypesDAO.select((CatMeterTypesDO)doFilter, "mtyp_description", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatMeterTypesForm forma = (CatMeterTypesForm)form;
        CatMeterTypesDO doRow = new CatMeterTypesDO();


        String sTmp = null;
        if ((sTmp = forma.getMtypId4e()) != null && sTmp.length() != 0)
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypDescription4e()) != null && sTmp.length() != 0)
            doRow.setMtypDescription(sTmp);
        return doRow;
    }
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatMeterTypesForm forma = (CatMeterTypesForm)form;
        CatMeterTypesDO doRow = new CatMeterTypesDO();


        String sTmp = null;
        if ((sTmp = forma.getMtypId4e()) != null && sTmp.length() != 0)
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypDescription4e()) != null && sTmp.length() != 0)
            doRow.setMtypDescription(sTmp);
        return doRow;
    }
    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatMeterTypesDO doFilter = new CatMeterTypesDO();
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
        CatMeterTypesForm forma = (CatMeterTypesForm)form;
        CatMeterTypesDO doRow = new CatMeterTypesDO();

        String sTmp = null;

        if ((sTmp = forma.getMtypId()) != null && sTmp.length() != 0)
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypDescription()) != null && sTmp.length() != 0)
            doRow.setMtypDescription(sTmp);
        return doRow;
    }
    
    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatMeterTypesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatMeterTypesDO();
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
        CatMeterTypesDO doRow = new CatMeterTypesDO();
        CatMeterTypesForm forma = (CatMeterTypesForm)form;
        doRow.setMtypId(Long.parseLong(forma.getMtypId4e()));
        return doRow;
    }
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatMeterTypesDO doRow = (CatMeterTypesDO)sourceDO;
        CatMeterTypesForm forma = (CatMeterTypesForm)form;
        forma.setMtypId4e("" + doRow.getMtypId());
        forma.setMtypDescription4e(doRow.getMtypDescription());
    }
    protected boolean tieneAcceso(UserSession user) {
       user.getPermisos("");
       return true;
    }
}
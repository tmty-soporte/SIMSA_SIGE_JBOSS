package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatDepartmentsDO;
import com.tecmty.db.dao.CatDepartmentsDAO;
import com.tecmty.struts.form.CatDepartamentosForm;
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


public class CatDepartamentosAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";

        CatDepartamentosForm forma = (CatDepartamentosForm)form;
        
        if ("self.insert".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            sRet = "insertRow";
        }
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
       
        

        if ("insertDepartamento".equals(forma.getAxn())) {
            long iRet = 0;
            CatDepartmentsDO doTmp = 
                (CatDepartmentsDO)buildRowForInsert(forma, request);
            if (doTmp != null) {
                if (CatDepartmentsDAO.getValidacionDepartamentos(doTmp.getDeptName())) {
                    request.setAttribute("altaDepartamento", 
                                         Constants.DEPARTAMENTO_EXISTENTE);
                    sRet = "insertRow";
                    return sRet;

                } else {
                    iRet = insert(doTmp, null);
                    request.setAttribute("buscarDepartamento", "OK");
                    sRet = "insertRow";
                }
            }
        }

        if ("editDepartamento".equals(forma.getAxn())) {
            long iRet = 0;
            CatDepartmentsDO doRow = 
                (CatDepartmentsDO)buildRowForUpdate(forma, request);
            if (doRow != null) {
                if (CatDepartmentsDAO.getValidacionDepartamentos(doRow.getDeptName())) {
                    request.setAttribute("altaDepartamento", 
                                         Constants.DEPARTAMENTO_EXISTENTE);
                    sRet = "insertRow";
                    return sRet;

                } else {
                    CatDepartmentsDO doFilter = 
                        (CatDepartmentsDO)buildFilterForUpdate(forma, request);
                    iRet = update(doRow, doFilter, null);
                    request.setAttribute("buscarDepartamento", "OK");
                    sRet = "insertRow";
                }
            }
        }


        if ("deleteDepartamento".equals(forma.getAxn())) {

            try {
              deleteMany(buildRowsForDelete(forma, request), null);
             
            } catch (SCAException e) {
                if (e.getMessage().indexOf("ORA-02292") != -1) {
                    request.setAttribute("errorElimina", 
                                         "Imposible Eliminar este registro esta utilizado en otra tabla.");
                                         
                   
                } else {
                    throw new SCAException(e);


                }

            }  List regs = find(buildFilterForFind(forma, request), null);
            HttpSession sesion = request.getSession();
            UserSession us = 
                (UserSession)sesion.getAttribute("session.user");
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
            iRet = 
CatDepartmentsDAO.insert((CatDepartmentsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatDepartmentsDAO.deleteMany(doList, conGlobal);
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
CatDepartmentsDAO.update((CatDepartmentsDO)doRow, (CatDepartmentsDO)doFilter, 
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
                    (DataObject)CatDepartmentsDAO.select((CatDepartmentsDO)doFilter, 
                                                         (CatDepartmentsDO)null, 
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
CatDepartmentsDAO.select((CatDepartmentsDO)doFilter, "dept_id", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatDepartamentosForm forma = (CatDepartamentosForm)form;
        CatDepartmentsDO doRow = new CatDepartmentsDO();


        String sTmp = null;

        if ((sTmp = forma.getDeptName4e()) != null && sTmp.length() != 0)
            doRow.setDeptName(sTmp);


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatDepartamentosForm forma = (CatDepartamentosForm)form;
        CatDepartmentsDO doRow = new CatDepartmentsDO();


        String sTmp = null;
        if ((sTmp = forma.getDeptName4e()) != null && sTmp.length() != 0)
            doRow.setDeptName(sTmp);

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatDepartmentsDO doFilter = new CatDepartmentsDO();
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
        CatDepartamentosForm forma = (CatDepartamentosForm)form;
        CatDepartmentsDO doRow = new CatDepartmentsDO();

        String sTmp = null;


        if ((sTmp = forma.getDeptName()) != null && sTmp.length() != 0)
            doRow.setDeptName(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatDepartmentsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatDepartmentsDO();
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
        CatDepartmentsDO doRow = new CatDepartmentsDO();
        CatDepartamentosForm forma = (CatDepartamentosForm)form;
        doRow.setDeptId(Long.parseLong(forma.getDeptId()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatDepartmentsDO doRow = (CatDepartmentsDO)sourceDO;
        CatDepartamentosForm forma = (CatDepartamentosForm)form;

        forma.setDeptName4e(doRow.getDeptName());
        forma.setDeptId(Long.toString(doRow.getDeptId()));
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}

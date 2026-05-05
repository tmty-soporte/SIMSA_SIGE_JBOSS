package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatJobTitleDO;
import com.tecmty.db.dao.CatJobTitleDAO;
import com.tecmty.struts.form.CatTituloTrabajoForm;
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


public class CatTituloTrabajoAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";

        CatTituloTrabajoForm forma = (CatTituloTrabajoForm)form;
        
        if ("self.insert".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            sRet = "insertRow";
        }
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
       
        

        if ("insertTrabajo".equals(forma.getAxn())) {
            long iRet = 0;
            CatJobTitleDO doTmp = 
                (CatJobTitleDO)buildRowForInsert(forma, request);
            if (doTmp != null) {
                if (CatJobTitleDAO.getValidationJob(doTmp.getJobTitleName())) {
                    request.setAttribute("altaTrabajo", 
                                         Constants.TRABAJO_EXISTENTE);
                    sRet = "insertRow";
                    return sRet;

                } else {
                    iRet = insert(doTmp, null);
                    request.setAttribute("buscarTrabajo", "OK");
                    sRet = "insertRow";
                }
            }
        }

        if ("editTrabajo".equals(forma.getAxn())) {
            long iRet = 0;
            CatJobTitleDO doRow = 
                (CatJobTitleDO)buildRowForUpdate(forma, request);
            if (doRow != null) {
                if (CatJobTitleDAO.getValidationJob(doRow.getJobTitleName())) {
                    request.setAttribute("altaTrabajo", 
                                         Constants.TRABAJO_EXISTENTE);
                    sRet = "insertRow";
                    return sRet;

                } else {
                    CatJobTitleDO doFilter = 
                        (CatJobTitleDO)buildFilterForUpdate(forma, request);
                    iRet = update(doRow, doFilter, null);
                    request.setAttribute("buscarTrabajo", "OK");
                    sRet = "insertRow";
                }
            }
        }


        if ("deleteTrabajo".equals(forma.getAxn())) {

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
CatJobTitleDAO.insert((CatJobTitleDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatJobTitleDAO.deleteMany(doList, conGlobal);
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
CatJobTitleDAO.update((CatJobTitleDO)doRow, (CatJobTitleDO)doFilter, 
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
                    (DataObject)CatJobTitleDAO.select((CatJobTitleDO)doFilter, 
                                                         (CatJobTitleDO)null, 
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
CatJobTitleDAO.select((CatJobTitleDO)doFilter, "jobtitle_id", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatTituloTrabajoForm forma = (CatTituloTrabajoForm)form;
        CatJobTitleDO doRow = new CatJobTitleDO();


        String sTmp = null;

        if ((sTmp = forma.getJobTitleName4e()) != null && sTmp.length() != 0)
            doRow.setJobTitleName(sTmp);


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatTituloTrabajoForm forma = (CatTituloTrabajoForm)form;
        CatJobTitleDO doRow = new CatJobTitleDO();


        String sTmp = null;
        if ((sTmp = forma.getJobTitleName4e()) != null && sTmp.length() != 0)
            doRow.setJobTitleName(sTmp);

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatJobTitleDO doFilter = new CatJobTitleDO();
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
        CatTituloTrabajoForm forma = (CatTituloTrabajoForm)form;
        CatJobTitleDO doRow = new CatJobTitleDO();

        String sTmp = null;


        if ((sTmp = forma.getJobTitleName()) != null && sTmp.length() != 0)
            doRow.setJobTitleName(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatJobTitleDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatJobTitleDO();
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
        CatJobTitleDO doRow = new CatJobTitleDO();
        CatTituloTrabajoForm forma = (CatTituloTrabajoForm)form;
        doRow.setJobTitleId(Long.parseLong(forma.getJobTitleId()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatJobTitleDO doRow = (CatJobTitleDO)sourceDO;
        CatTituloTrabajoForm forma = (CatTituloTrabajoForm)form;

        forma.setJobTitleName4e(doRow.getJobTitleName());
        forma.setJobTitleId(Long.toString(doRow.getJobTitleId()));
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

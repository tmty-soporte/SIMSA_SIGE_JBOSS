package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatInteriorTypesDO;
import com.tecmty.db.dao.CatInteriorTypesDAO;
import com.tecmty.struts.form.CatTipoInterioresForm;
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


public class CatTipoInterioresAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";

        CatTipoInterioresForm forma = (CatTipoInterioresForm)form;
        
        if ("self.insert".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            sRet = "insertRow";
        }
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
       
        

        if ("insertInterior".equals(forma.getAxn())) {
            long iRet = 0;
            CatInteriorTypesDO doTmp = 
                (CatInteriorTypesDO)buildRowForInsert(forma, request);
            if (doTmp != null) {
                if (CatInteriorTypesDAO.getValidacionInteriores(doTmp.getCitName())) {
                    request.setAttribute("altaInterior", 
                                         Constants.INTERIOR_EXISTENTE);
                    sRet = "insertRow";
                    return sRet;

                } else {
                    iRet = insert(doTmp, null);
                    request.setAttribute("buscarInterior", "OK");
                    sRet = "insertRow";
                }
            }
        }

        if ("editInterior".equals(forma.getAxn())) {
            long iRet = 0;
            CatInteriorTypesDO doRow = 
                (CatInteriorTypesDO)buildRowForUpdate(forma, request);
            if (doRow != null) {
                if (CatInteriorTypesDAO.getValidacionInteriores(doRow.getCitName())) {
                    request.setAttribute("altaInterior", 
                                         Constants.INTERIOR_EXISTENTE);
                    sRet = "insertRow";
                    return sRet;

                } else {
                    CatInteriorTypesDO doFilter = 
                        (CatInteriorTypesDO)buildFilterForUpdate(forma, request);
                    iRet = update(doRow, doFilter, null);
                    request.setAttribute("buscarInterior", "OK");
                    sRet = "insertRow";
                }
            }
        }


        if ("deleteInterior".equals(forma.getAxn())) {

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
CatInteriorTypesDAO.insert((CatInteriorTypesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatInteriorTypesDAO.deleteMany(doList, conGlobal);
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
CatInteriorTypesDAO.update((CatInteriorTypesDO)doRow, (CatInteriorTypesDO)doFilter, 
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
                    (DataObject)CatInteriorTypesDAO.select((CatInteriorTypesDO)doFilter, 
                                                         (CatInteriorTypesDO)null, 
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
CatInteriorTypesDAO.select((CatInteriorTypesDO)doFilter, "cit_id", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatTipoInterioresForm forma = (CatTipoInterioresForm)form;
        CatInteriorTypesDO doRow = new CatInteriorTypesDO();


        String sTmp = null;

        if ((sTmp = forma.getCitName4e()) != null && sTmp.length() != 0)
            doRow.setCitName(sTmp);


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatTipoInterioresForm forma = (CatTipoInterioresForm)form;
        CatInteriorTypesDO doRow = new CatInteriorTypesDO();


        String sTmp = null;
        if ((sTmp = forma.getCitName4e()) != null && sTmp.length() != 0)
            doRow.setCitName(sTmp);

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatInteriorTypesDO doFilter = new CatInteriorTypesDO();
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
        CatTipoInterioresForm forma = (CatTipoInterioresForm)form;
        CatInteriorTypesDO doRow = new CatInteriorTypesDO();

        String sTmp = null;


        if ((sTmp = forma.getCitName()) != null && sTmp.length() != 0)
            doRow.setCitName(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatInteriorTypesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatInteriorTypesDO();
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
        CatInteriorTypesDO doRow = new CatInteriorTypesDO();
        CatTipoInterioresForm forma = (CatTipoInterioresForm)form;
        doRow.setCitId(Long.parseLong(forma.getCitId()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatInteriorTypesDO doRow = (CatInteriorTypesDO)sourceDO;
        CatTipoInterioresForm forma = (CatTipoInterioresForm)form;

        forma.setCitName4e(doRow.getCitName());
        forma.setCitId(Long.toString(doRow.getCitId()));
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

package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatStreetTypesDO;
import com.tecmty.db.dao.CatStreetTypesDAO;
import com.tecmty.struts.form.CatTipoCalleForm;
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


public class CatTipoCalleAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";

        CatTipoCalleForm forma = (CatTipoCalleForm)form;

        if ("self.insert".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            sRet = "insertRow";
        }
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }


        if ("insertCalle".equals(forma.getAxn())) {
            long iRet = 0;
            CatStreetTypesDO doTmp = 
                (CatStreetTypesDO)buildRowForInsert(forma, request);
            if (doTmp != null) {
                iRet = insert(doTmp, null);
                request.setAttribute("buscarCalle", "OK");
                sRet = "insertRow";


            }

        }

        if ("editCalle".equals(forma.getAxn())) {
            long iRet = 0;
            CatStreetTypesDO doRow = 
                (CatStreetTypesDO)buildRowForUpdate(forma, request);
            if (doRow != null) {
                CatStreetTypesDO doFilter = 
                    (CatStreetTypesDO)buildFilterForUpdate(forma, request);
                iRet = update(doRow, doFilter, null);
                request.setAttribute("buscarCalle", "OK");
                sRet = "insertRow";

           

            
        }
    }


    {
        if ("deleteCalle".equals(forma.getAxn())) {

            try {
                deleteMany(buildRowsForDelete(forma, request), null);

            } catch (SCAException e) {
                if (e.getMessage().indexOf("ORA-02292") != -1) {
                    request.setAttribute("errorElimina", 
                                         "Imposible Eliminar este registro esta utilizado en otra tabla.");


                } else {
                    throw new SCAException(e);


                }

            }
            List regs = find(buildFilterForFind(forma, request), null);
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);


        }
    }
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatStreetTypesDAO.insert((CatStreetTypesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatStreetTypesDAO.deleteMany(doList, conGlobal);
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
CatStreetTypesDAO.update((CatStreetTypesDO)doRow, (CatStreetTypesDO)doFilter, 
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
                    (DataObject)CatStreetTypesDAO.select((CatStreetTypesDO)doFilter, 
                                                         (CatStreetTypesDO)null, 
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
CatStreetTypesDAO.select((CatStreetTypesDO)doFilter, "stt_id", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatTipoCalleForm forma = (CatTipoCalleForm)form;
        CatStreetTypesDO doRow = new CatStreetTypesDO();


        String sTmp = null;

        if ((sTmp = forma.getSttDescription4e()) != null && sTmp.length() != 0)
            doRow.setSttDescription(sTmp);
        if ((sTmp = forma.getSttEquiv4e()) != null && sTmp.length() != 0)
            doRow.setSttEquiv(sTmp);

        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatTipoCalleForm forma = (CatTipoCalleForm)form;
        CatStreetTypesDO doRow = new CatStreetTypesDO();


        String sTmp = null;
        if ((sTmp = forma.getSttDescription4e()) != null && sTmp.length() != 0)
            doRow.setSttDescription(sTmp);
        if ((sTmp = forma.getSttEquiv4e()) != null && sTmp.length() != 0)
            doRow.setSttEquiv(sTmp);

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatStreetTypesDO doFilter = new CatStreetTypesDO();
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
        CatTipoCalleForm forma = (CatTipoCalleForm)form;
        CatStreetTypesDO doRow = new CatStreetTypesDO();

        String sTmp = null;


        if ((sTmp = forma.getSttDescription()) != null && sTmp.length() != 0)
            doRow.setSttDescription(sTmp);
        if ((sTmp = forma.getSttEquiv()) != null && sTmp.length() != 0)
            doRow.setSttEquiv(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatStreetTypesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatStreetTypesDO();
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
        CatStreetTypesDO doRow = new CatStreetTypesDO();
        CatTipoCalleForm forma = (CatTipoCalleForm)form;
        doRow.setSttId(Long.parseLong(forma.getSttId()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatStreetTypesDO doRow = (CatStreetTypesDO)sourceDO;
        CatTipoCalleForm forma = (CatTipoCalleForm)form;

        forma.setSttDescription4e(doRow.getSttDescription());
        forma.setSttEquiv4e(doRow.getSttEquiv());
        forma.setSttId(Long.toString(doRow.getSttId()));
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

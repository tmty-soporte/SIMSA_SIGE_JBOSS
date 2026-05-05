package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatConceptsGroupsDO;
import com.tecmty.db.dao.CatConceptsGroupsDAO;
import com.tecmty.struts.form.CatConceptosGruposForm;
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

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CatConceptosGruposAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatConceptosGruposAction.class);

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

    /* protected boolean tieneAcceso(List permisos) {
        permisos = null;
        return true;
    }*/

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatConceptsGroupsDAO.insert((CatConceptsGroupsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatConceptsGroupsDAO.deleteMany(doList, conGlobal);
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
CatConceptsGroupsDAO.update((CatConceptsGroupsDO)doRow, (CatConceptsGroupsDO)doFilter, 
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
                    (DataObject)CatConceptsGroupsDAO.select((CatConceptsGroupsDO)doFilter, 
                                                            (CatConceptsGroupsDO)null, 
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
CatConceptsGroupsDAO.select((CatConceptsGroupsDO)doFilter, "cong_Priority,cong_Description", 
                            null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatConceptosGruposForm forma = (CatConceptosGruposForm)form;
        CatConceptsGroupsDO doRow = new CatConceptsGroupsDO();


        String sTmp = null;
        if ((sTmp = forma.getGruposConceptosId4e()) != null && 
            sTmp.length() != 0)
            doRow.setCongId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPrioridad4e()) != null && sTmp.length() != 0)
            doRow.setCongPriority(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setCongDescription(sTmp);
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatConceptosGruposForm forma = (CatConceptosGruposForm)form;
        CatConceptsGroupsDO doRow = new CatConceptsGroupsDO();


        String sTmp = null;
        if ((sTmp = forma.getGruposConceptosId4e()) != null && 
            sTmp.length() != 0)
            doRow.setCongId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPrioridad4e()) != null && sTmp.length() != 0)
            doRow.setCongPriority(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setCongDescription(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatConceptsGroupsDO doFilter = new CatConceptsGroupsDO();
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
                                            HttpServletRequest request) throws SCAException { //buildfilter->buildfilterforfind
        CatConceptosGruposForm forma = (CatConceptosGruposForm)form;
        CatConceptsGroupsDO doRow = new CatConceptsGroupsDO();

        String sTmp = null;

        if ((sTmp = forma.getGruposConceptosId4e()) != null && 
            sTmp.length() != 0)
            doRow.setCongId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPrioridad4e()) != null && sTmp.length() != 0)
            doRow.setCongPriority(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setCongDescription(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatConceptsGroupsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatConceptsGroupsDO();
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
        CatConceptsGroupsDO doRow = new CatConceptsGroupsDO();
        CatConceptosGruposForm forma = (CatConceptosGruposForm)form;
        doRow.setCongId(Long.parseLong(forma.getGruposConceptosId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatConceptsGroupsDO doRow = (CatConceptsGroupsDO)sourceDO;
        CatConceptosGruposForm forma = (CatConceptosGruposForm)form;
        forma.setGruposConceptosId4e("" + doRow.getCongId());
        forma.setPrioridad4e(Long.toString(doRow.getCongPriority()));
        forma.setDescripcion4e(doRow.getCongDescription());
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}

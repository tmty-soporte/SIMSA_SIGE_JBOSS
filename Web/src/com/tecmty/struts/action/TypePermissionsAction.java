package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.TypePermissionsDO;
import com.tecmty.db.dao.TypePermissionsDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.TypePermissionsForm;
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


public class TypePermissionsAction extends ActionBase {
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

    /* protected boolean tieneAcceso(List permisos) {
        permisos = null;
        return true;
    }*/

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
TypePermissionsDAO.insert((TypePermissionsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = TypePermissionsDAO.deleteMany(doList, conGlobal);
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
TypePermissionsDAO.update((TypePermissionsDO)doRow, (TypePermissionsDO)doFilter, 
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
                    (DataObject)TypePermissionsDAO.select((TypePermissionsDO)doFilter, 
                                                          (TypePermissionsDO)null, 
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
TypePermissionsDAO.select((TypePermissionsDO)doFilter, "tper_Name,tper_Description", 
                          null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        TypePermissionsForm forma = (TypePermissionsForm)form;
        TypePermissionsDO doRow = new TypePermissionsDO();


        String sTmp = null;
        if ((sTmp = forma.getPermisoId4e()) != null && sTmp.length() != 0)
            doRow.setTperId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPermisoName4e()) != null && sTmp.length() != 0)
            doRow.seTperName(sTmp);
        if ((sTmp = forma.getPermisoDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setTperDescription(sTmp);
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        TypePermissionsForm forma = (TypePermissionsForm)form;
        TypePermissionsDO doRow = new TypePermissionsDO();


        String sTmp = null;
        if ((sTmp = forma.getPermisoId4e()) != null && sTmp.length() != 0)
            doRow.setTperId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPermisoName4e()) != null && sTmp.length() != 0)
            doRow.seTperName(sTmp);
        if ((sTmp = forma.getPermisoDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setTperDescription(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            TypePermissionsDO doFilter = new TypePermissionsDO();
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
        TypePermissionsForm forma = (TypePermissionsForm)form;
        TypePermissionsDO doRow = new TypePermissionsDO();

        String sTmp = null;

        if ((sTmp = forma.getPermisoId()) != null && sTmp.length() != 0)
            doRow.setTperId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPermisoName()) != null && sTmp.length() != 0)
            doRow.seTperName(sTmp);
        if ((sTmp = forma.getPermisoDescription()) != null && 
            sTmp.length() != 0)
            doRow.setTperDescription(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        TypePermissionsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new TypePermissionsDO();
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
        TypePermissionsDO doRow = new TypePermissionsDO();
        TypePermissionsForm forma = (TypePermissionsForm)form;
        doRow.setTperId(Long.parseLong(forma.getPermisoId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        TypePermissionsDO doRow = (TypePermissionsDO)sourceDO;
        TypePermissionsForm forma = (TypePermissionsForm)form;
        forma.setPermisoId4e("" + doRow.getTperId());
        forma.setPermisoName4e(doRow.getTperName());
        forma.setPermisoDescription4e(doRow.getTperDescription());
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}

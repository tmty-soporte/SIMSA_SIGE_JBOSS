package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.FuncPermissionsDO;
import com.tecmty.db.bean.FunctionalitiesDO;
import com.tecmty.db.bean.TypePermissionsDO;
import com.tecmty.db.dao.FuncPermissionsDAO;
import com.tecmty.db.dao.FunctionalitiesDAO;
import com.tecmty.db.dao.TypePermissionsDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.FuncxPermissionsForm;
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


public class FuncxPermissionsAction extends ActionBase {
    private static Log log = LogFactory.getLog(FuncxPermissionsAction.class);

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
FuncPermissionsDAO.insert((FuncPermissionsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = FuncPermissionsDAO.deleteMany(doList, conGlobal);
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
FuncPermissionsDAO.update((FuncPermissionsDO)doRow, (FuncPermissionsDO)doFilter, 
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
                    (DataObject)FuncPermissionsDAO.select((FuncPermissionsDO)doFilter, 
                                                          (FuncPermissionsDO)null, 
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
FuncPermissionsDAO.getPerXFun(doFilter, "tper_description");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) { //Agregar buildRowForUpdate y modificarlo por buildRowForInsert
        FuncxPermissionsForm forma = (FuncxPermissionsForm)form;
        FuncPermissionsDO doRow = new FuncPermissionsDO();


        String sTmp = null;
        if ((sTmp = forma.getPermisoId4e()) != null && sTmp.length() != 0)
            doRow.setTperId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFuncId4e()) != null && sTmp.length() != 0)
            doRow.setFunId(Long.parseLong(sTmp));
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        FuncxPermissionsForm forma = (FuncxPermissionsForm)form;
        FuncPermissionsDO doRow = new FuncPermissionsDO();


        String sTmp = null;
        if ((sTmp = forma.getPermisoId4e()) != null && sTmp.length() != 0)
            doRow.setTperId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFuncId4e()) != null && sTmp.length() != 0)
            doRow.setFunId(Long.parseLong(sTmp));
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException { //buildRows ahora se llama buildRowsForDelete
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            FuncPermissionsDO doFilter = new FuncPermissionsDO();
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
        FuncxPermissionsForm forma = (FuncxPermissionsForm)form;
        FuncPermissionsDO doRow = new FuncPermissionsDO();

        String sTmp = null;

        if ((sTmp = forma.getPermisoId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setTperId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFuncId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setFunId(Long.parseLong(sTmp));
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        FuncPermissionsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new FuncPermissionsDO();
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
        FuncPermissionsDO doRow = new FuncPermissionsDO();
        FuncxPermissionsForm forma = (FuncxPermissionsForm)form;
        doRow.setTperId(Long.parseLong(forma.getPermisoId4e()));
        doRow.setFunId(Long.parseLong(forma.getFuncId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        FuncPermissionsDO doRow = (FuncPermissionsDO)sourceDO;
        FuncxPermissionsForm forma = (FuncxPermissionsForm)form;
        forma.setPermisoId4e("" + doRow.getTperId());
        forma.setFuncId4e("" + doRow.getFunId());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            FuncxPermissionsForm forma = (FuncxPermissionsForm)form;
            String axn = forma.getAxn();
            if ("popup.insert".equals(axn)) {
                if (sesion.getAttribute("funcxPermisoins.FUNCIONID") == null) {
                    FunctionalitiesDO doOrder = new FunctionalitiesDO();
                    doOrder.setFunName("");
                    List lTmp = 
                        FunctionalitiesDAO.select((FunctionalitiesDO)null, 
                                                  doOrder, null);
                    //FunctionalitiesDO dotmp = new FunctionalitiesDO();
                    sesion.setAttribute("funcxPermisoins.FUNCIONID", 
                                        (Object)lTmp);
                }
                if (sesion.getAttribute("funcxPermisoins.PERMISOID") == null) {
                    TypePermissionsDO doOrder = new TypePermissionsDO();
                    doOrder.setTperDescription("");
                    List lTmp = 
                        TypePermissionsDAO.select((TypePermissionsDO)null, 
                                                  doOrder, null);
                    //TypePermissionsDO dotmp = new TypePermissionsDO();
                    sesion.setAttribute("funcxPermisoins.PERMISOID", 
                                        (Object)lTmp);
                }
            } else {
                if (sesion.getAttribute("funcxPermiso.FUNCIONID") == null) {
                    FunctionalitiesDO doOrder = new FunctionalitiesDO();
                    doOrder.setFunName("");
                    List lTmp = 
                        FunctionalitiesDAO.select((FunctionalitiesDO)null, 
                                                  doOrder, null);
                    FunctionalitiesDO dotmp = new FunctionalitiesDO();
                    dotmp.setFunId(-1);
                    doOrder.setFunName("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("funcxPermiso.FUNCIONID", 
                                        (Object)lTmp);
                }
                if (sesion.getAttribute("funcxPermiso.PERMISOID") == null) {
                    TypePermissionsDO doOrder = new TypePermissionsDO();
                    doOrder.setTperDescription("");
                    List lTmp = 
                        TypePermissionsDAO.select((TypePermissionsDO)null, 
                                                  doOrder, null);
                    TypePermissionsDO dotmp = new TypePermissionsDO();
                    dotmp.setTperId(-1);
                    dotmp.setTperDescription("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("funcxPermiso.PERMISOID", 
                                        (Object)lTmp);
                }
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        form.getAxn();
        user.getPermisos("");
        return true;
    }
}

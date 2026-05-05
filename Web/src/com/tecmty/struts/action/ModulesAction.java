package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ApplicationsDO;
import com.tecmty.db.bean.ModulesDO;
import com.tecmty.db.dao.ApplicationsDAO;
import com.tecmty.db.dao.ModulesDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ModulesForm;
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


public class ModulesAction extends ActionBase {
    private static Log log = LogFactory.getLog(ModulesAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        return sRet;
    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = ModulesDAO.insert((ModulesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = ModulesDAO.deleteMany(doList, conGlobal);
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
ModulesDAO.update((ModulesDO)doRow, (ModulesDO)doFilter, conGlobal);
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
                    (DataObject)ModulesDAO.select((ModulesDO)doFilter, (ModulesDO)null, 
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
            lRet = ModulesDAO.getModulesVO(doFilter, "APP_NAME,MOD_NAME");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }


    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        ModulesForm forma = (ModulesForm)form;
        ModulesDO doRow = new ModulesDO();
        String sTmp = null;
        if ((sTmp = forma.getAppId4e()) != null && sTmp.length() != 0)
            doRow.setAppId(Long.parseLong(sTmp));
        if ((sTmp = forma.getModId4e()) != null && sTmp.length() != 0)
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getModName4e()) != null && sTmp.length() != 0)
            doRow.setModName(sTmp);
        if ((sTmp = forma.getModStatus4e()) != null && sTmp.length() != 0)
            doRow.setModStatus(sTmp);


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        ModulesForm forma = (ModulesForm)form;
        ModulesDO doRow = new ModulesDO();
        String sTmp = null;
        if ((sTmp = forma.getAppId4e()) != null && sTmp.length() != 0)
            doRow.setAppId(Long.parseLong(sTmp));
        if ((sTmp = forma.getModId4e()) != null && sTmp.length() != 0)
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getModName4e()) != null && sTmp.length() != 0)
            doRow.setModName(sTmp);
        if ((sTmp = forma.getModStatus4e()) != null && sTmp.length() != 0)
            doRow.setModStatus(sTmp);


        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            ModulesDO doFilter = new ModulesDO();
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
                                            HttpServletRequest request) {
        ModulesForm forma = (ModulesForm)form;
        ModulesDO doRow = new ModulesDO();

        String sTmp = null;
        if ((sTmp = forma.getAppId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAppId(Long.parseLong(sTmp));
        if ((sTmp = forma.getModId()) != null && sTmp.length() != 0)
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getModName()) != null && sTmp.length() != 0)
            doRow.setModName(sTmp);
        if ((sTmp = forma.getModStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setModStatus(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        ModulesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new ModulesDO();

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
        ModulesDO doRow = new ModulesDO();
        ModulesForm forma = (ModulesForm)form;
        doRow.setModId(Long.parseLong(forma.getModId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        ModulesDO doRow = (ModulesDO)sourceDO;
        ModulesForm forma = (ModulesForm)form;
        forma.setAppId4e("" + doRow.getAppId());
        forma.setModId4e("" + doRow.getModId());
        forma.setModName4e(doRow.getModName());
        forma.setModStatus4e(doRow.getModStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            ModulesForm forma = (ModulesForm)form;
            String axn = forma.getAxn();
            if ("popup.insert".equals(axn) || "popup.edit".equals(axn)) {
                if (sesion.getAttribute("aplicacionesEdicion.APPID") == null) {
                    ApplicationsDO doOrder = new ApplicationsDO();
                    doOrder.setAppName("");
                    List lTmp = 
                        ApplicationsDAO.select((ApplicationsDO)null, doOrder, 
                                               null);
                    sesion.setAttribute("aplicacionesEdicion.APPID", 
                                        (Object)lTmp);
                }
                if (sesion.getAttribute("modulosEdicion.tipoStatus") == null) {
                    sesion.setAttribute("modulosEdicion.tipoStatus", 
                                        (Object)Constants.getEstadosACIN());
                }
            }

            else {
                if (sesion.getAttribute("aplicaciones.APPID") == null) {
                    ApplicationsDO doOrder = new ApplicationsDO();
                    doOrder.setAppName("");
                    List lTmp = 
                        ApplicationsDAO.select((ApplicationsDO)null, doOrder, 
                                               null);
                    ApplicationsDO dotmp = new ApplicationsDO();
                    dotmp.setAppId(-1);
                    dotmp.setAppName("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("aplicaciones.APPID", (Object)lTmp);
                }
                if (sesion.getAttribute("modulos.tipoStatus") == null) {
                    sesion.setAttribute("modulos.tipoStatus", 
                                        (Object)Constants.getEstadosTACIN());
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

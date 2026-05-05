package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ModulesDO;
import com.tecmty.db.bean.ScreensDO;
import com.tecmty.db.dao.ModulesDAO;
import com.tecmty.db.dao.ScreensDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ScreensForm;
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


public class ScreensAction extends ActionBase {
    private static Log log = LogFactory.getLog(ScreensAction.class);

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
            iRet = ScreensDAO.insert((ScreensDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = ScreensDAO.deleteMany(doList, conGlobal);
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
ScreensDAO.update((ScreensDO)doRow, (ScreensDO)doFilter, conGlobal);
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
                    (DataObject)ScreensDAO.select((ScreensDO)doFilter, (ScreensDO)null, 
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
ScreensDAO.getScreensVO(doFilter, "MOD_NAME,SCR_NAME,SCR_TITLE");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        ScreensForm forma = (ScreensForm)form;
        ScreensDO doRow = new ScreensDO();
        String sTmp = null;
        if ((sTmp = forma.getPanId4e()) != null && sTmp.length() != 0)
            doRow.setScrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getModId4e()) != null && sTmp.length() != 0)
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPanName4e()) != null && sTmp.length() != 0)
            doRow.setScrName(sTmp);
        if ((sTmp = forma.getPanStatus4e()) != null && sTmp.length() != 0)
            doRow.setScrStatus(sTmp);
        if ((sTmp = forma.getPanTitle4e()) != null && sTmp.length() != 0)
            doRow.setScrTitle(sTmp);


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        ScreensForm forma = (ScreensForm)form;
        ScreensDO doRow = new ScreensDO();
        String sTmp = null;
        if ((sTmp = forma.getPanId4e()) != null && sTmp.length() != 0)
            doRow.setScrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getModId4e()) != null && sTmp.length() != 0)
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPanName4e()) != null && sTmp.length() != 0)
            doRow.setScrName(sTmp);
        if ((sTmp = forma.getPanStatus4e()) != null && sTmp.length() != 0)
            doRow.setScrStatus(sTmp);
        if ((sTmp = forma.getPanTitle4e()) != null && sTmp.length() != 0)
            doRow.setScrTitle(sTmp);


        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            ScreensDO doFilter = new ScreensDO();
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
        ScreensForm forma = (ScreensForm)form;
        ScreensDO doRow = new ScreensDO();

        String sTmp = null;
        if ((sTmp = forma.getPanId()) != null && sTmp.length() != 0)
            doRow.setScrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getModId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPanName()) != null && sTmp.length() != 0)
            doRow.setScrName(sTmp);
        if ((sTmp = forma.getPanStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setScrStatus(sTmp);
        if ((sTmp = forma.getPanTitle()) != null && sTmp.length() != 0)
            doRow.setScrTitle(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        ScreensDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new ScreensDO();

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
        ScreensDO doRow = new ScreensDO();
        ScreensForm forma = (ScreensForm)form;
        doRow.setScrId(Long.parseLong(forma.getPanId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        ScreensDO doRow = (ScreensDO)sourceDO;
        ScreensForm forma = (ScreensForm)form;
        forma.setPanId4e("" + doRow.getScrId());
        forma.setModId4e("" + doRow.getModId());
        forma.setPanName4e(doRow.getScrName());
        forma.setPanStatus4e(doRow.getScrStatus());
        forma.setPanTitle4e(doRow.getScrTitle());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            ScreensForm forma = (ScreensForm)form;
            String axn = forma.getAxn();
            if ("popup.insert".equals(axn) || "popup.edit".equals(axn)) {
                if (sesion.getAttribute("modulosEdicion.MODID") == null) {
                    ModulesDO doOrder = new ModulesDO();
                    doOrder.setModName("");
                    List lTmp = 
                        ModulesDAO.select((ModulesDO)null, doOrder, null);
                    sesion.setAttribute("modulosEdicion.MODID", lTmp);
                }
                if (sesion.getAttribute("screensEdicion.tipoStatus") == null) {
                    sesion.setAttribute("screensEdicion.tipoStatus", 
                                        Constants.getEstadosACIN());
                }
            }

            else {
                if (sesion.getAttribute("modulos.MODID") == null) {

                    ModulesDO doOrder = new ModulesDO();
                    doOrder.setModName("");
                    List lTmp = 
                        ModulesDAO.select((ModulesDO)null, doOrder, null);
                    ModulesDO dotmp = new ModulesDO();
                    dotmp.setModId(-1);
                    dotmp.setModName("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("modulos.MODID", lTmp);
                }
                if (sesion.getAttribute("screens.tipoStatus") == null) {
                    sesion.setAttribute("screens.tipoStatus", 
                                        Constants.getEstadosTACIN());
                }
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}

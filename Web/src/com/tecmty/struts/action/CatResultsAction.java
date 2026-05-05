package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatResultsDO;
import com.tecmty.db.bean.ModulesDO;
import com.tecmty.db.dao.CatResultsDAO;
import com.tecmty.db.dao.ModulesDAO;
import com.tecmty.struts.form.CatResultsForm;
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


public class CatResultsAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatResultsAction.class);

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


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatResultsDAO.insert((CatResultsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatResultsDAO.deleteMany(doList, conGlobal);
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
CatResultsDAO.update((CatResultsDO)doRow, (CatResultsDO)doFilter, conGlobal);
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
                    (DataObject)CatResultsDAO.select((CatResultsDO)doFilter, (CatResultsDO)null, 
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
CatResultsDAO.getCatResultsVO(doFilter, "MOD_NAME,RES_EQUIV,RES_DESCRIPTION");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatResultsForm forma = (CatResultsForm)form;
        CatResultsDO doRow = new CatResultsDO();
        String sTmp = null;
        if ((sTmp = forma.getModId4e()) != null && sTmp.length() != 0)
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getResId4e()) != null && sTmp.length() != 0)
            doRow.setResId(Long.parseLong(sTmp));
        if ((sTmp = forma.getResDescription4e()) != null && sTmp.length() != 0)
            doRow.setResDescription(sTmp);
        if ((sTmp = forma.getResStatus4e()) != null && sTmp.length() != 0)
            doRow.setResStatus(sTmp);
        if ((sTmp = forma.getResEquiv4e()) != null && sTmp.length() != 0)
            doRow.setResEquiv(sTmp);


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatResultsForm forma = (CatResultsForm)form;
        CatResultsDO doRow = new CatResultsDO();
        String sTmp = null;
        if ((sTmp = forma.getModId4e()) != null && sTmp.length() != 0)
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getResId4e()) != null && sTmp.length() != 0)
            doRow.setResId(Long.parseLong(sTmp));
        if ((sTmp = forma.getResDescription4e()) != null && sTmp.length() != 0)
            doRow.setResDescription(sTmp);
        if ((sTmp = forma.getResStatus4e()) != null && sTmp.length() != 0)
            doRow.setResStatus(sTmp);
        if ((sTmp = forma.getResEquiv4e()) != null && sTmp.length() != 0)
            doRow.setResEquiv(sTmp);


        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatResultsDO doFilter = new CatResultsDO();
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
        CatResultsForm forma = (CatResultsForm)form;
        CatResultsDO doRow = new CatResultsDO();

        String sTmp = null;
        if ((sTmp = forma.getResId()) != null && sTmp.length() != 0)
            doRow.setResId(Long.parseLong(sTmp));
        if ((sTmp = forma.getModId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getResDescription()) != null && sTmp.length() != 0)
            doRow.setResDescription(sTmp);
        if ((sTmp = forma.getResStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setResStatus(sTmp);
        if ((sTmp = forma.getResEquiv()) != null && sTmp.length() != 0)
            doRow.setResEquiv(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatResultsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatResultsDO();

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
        CatResultsDO doRow = new CatResultsDO();
        CatResultsForm forma = (CatResultsForm)form;
        doRow.setResId(Long.parseLong(forma.getResId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatResultsDO doRow = (CatResultsDO)sourceDO;
        CatResultsForm forma = (CatResultsForm)form;
        forma.setModId4e("" + doRow.getModId());
        forma.setResId4e("" + doRow.getResId());
        forma.setResDescription4e(doRow.getResDescription());
        forma.setResStatus4e(doRow.getResStatus());
        forma.setResEquiv4e(doRow.getResEquiv());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        CatResultsForm forma = (CatResultsForm)form;
        String axn = forma.getAxn();
        try {
            if ("popup.insert".equals(axn) || "popup.edit".equals(axn)) {
                if (sesion.getAttribute("modulosEdicion.MODID") == null) {
                    ModulesDO doOrder = new ModulesDO();
                    doOrder.setModName("");
                    List lTmp = 
                        ModulesDAO.select((ModulesDO)null, doOrder, null);
                    sesion.setAttribute("modulosEdicion.MODID", lTmp);
                }
                if (sesion.getAttribute("catresultsEdicion.tipoStatus") == 
                    null) {
                    sesion.setAttribute("catresultsEdicion.tipoStatus", 
                                        Constants.getEstadosACIN());
                }
            } else {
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
                if (sesion.getAttribute("catresults.tipoStatus") == null) {
                    sesion.setAttribute("catresults.tipoStatus", 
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

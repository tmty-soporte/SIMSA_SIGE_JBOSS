package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ApplicationsDO;
import com.tecmty.db.dao.ApplicationsDAO;
import com.tecmty.struts.form.ApplicationsForm;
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


public class ApplicationsAction extends ActionBase {
    private static Log log = LogFactory.getLog(ApplicationsAction.class);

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
            iRet = ApplicationsDAO.insert((ApplicationsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = ApplicationsDAO.deleteMany(doList, conGlobal);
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
ApplicationsDAO.update((ApplicationsDO)doRow, (ApplicationsDO)doFilter, 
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
                    (DataObject)ApplicationsDAO.select((ApplicationsDO)doFilter, 
                                                       (ApplicationsDO)null, 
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
            ApplicationsDO doOrder = new ApplicationsDO();
            doOrder.setAppName("");
            lRet = 
ApplicationsDAO.select((ApplicationsDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        ApplicationsForm forma = (ApplicationsForm)form;
        ApplicationsDO doRow = new ApplicationsDO();
        String sTmp = null;
        if ((sTmp = forma.getAppId4e()) != null && sTmp.length() != 0)
            doRow.setAppId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAppName4e()) != null && sTmp.length() != 0)
            doRow.setAppName(sTmp);
        if ((sTmp = forma.getAppStatus4e()) != null && sTmp.length() != 0)
            doRow.setAppStatus(sTmp);


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        ApplicationsForm forma = (ApplicationsForm)form;
        ApplicationsDO doRow = new ApplicationsDO();
        String sTmp = null;
        if ((sTmp = forma.getAppId4e()) != null && sTmp.length() != 0)
            doRow.setAppId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAppName4e()) != null && sTmp.length() != 0)
            doRow.setAppName(sTmp);
        if ((sTmp = forma.getAppStatus4e()) != null && sTmp.length() != 0)
            doRow.setAppStatus(sTmp);


        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            ApplicationsDO doFilter = new ApplicationsDO();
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
        ApplicationsForm forma = (ApplicationsForm)form;
        ApplicationsDO doRow = new ApplicationsDO();

        String sTmp = null;
        if ((sTmp = forma.getAppId()) != null && sTmp.length() != 0)
            doRow.setAppId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAppName()) != null && sTmp.length() != 0)
            doRow.setAppName(sTmp);
        if ((sTmp = forma.getAppStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setAppStatus(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        ApplicationsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new ApplicationsDO();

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
        ApplicationsDO doRow = new ApplicationsDO();
        ApplicationsForm forma = (ApplicationsForm)form;
        doRow.setAppId(Long.parseLong(forma.getAppId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        ApplicationsDO doRow = (ApplicationsDO)sourceDO;
        ApplicationsForm forma = (ApplicationsForm)form;
        forma.setAppId4e("" + doRow.getAppId());
        forma.setAppName4e(doRow.getAppName());
        forma.setAppStatus4e(doRow.getAppStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("aplicacionesEdicion.tipoStatus") == null) {
            sesion.setAttribute("aplicacionesEdicion.tipoStatus", 
                                Constants.getEstadosACIN());
        }
        if (sesion.getAttribute("aplicaciones.tipoStatus") == null) {
            sesion.setAttribute("aplicaciones.tipoStatus", 
                                Constants.getEstadosTACIN());
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

}

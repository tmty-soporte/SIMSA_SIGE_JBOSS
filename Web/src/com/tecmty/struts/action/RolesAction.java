package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.RolesDO;
import com.tecmty.db.dao.RolesDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.RolesForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class RolesAction extends ActionBase {
    private static Log log = LogFactory.getLog(RolesAction.class);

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

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = RolesDAO.insert((RolesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                RolesDO doRow = new RolesDO();
                RolesDO doFilter = (RolesDO)it.next();
                doRow.setRolStatus("INACTIVO");
                iRet = RolesDAO.update(doRow, doFilter, conGlobal);
            }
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
RolesDAO.update((RolesDO)doRow, (RolesDO)doFilter, conGlobal);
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
                    (DataObject)RolesDAO.select((RolesDO)doFilter, (RolesDO)null, 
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
            RolesDO doOrder = new RolesDO();
            doOrder.setRolName("");
            lRet = RolesDAO.select((RolesDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        RolesForm forma = (RolesForm)form;
        RolesDO doRow = new RolesDO();

        String sTmp = null;
        if ((sTmp = forma.getRolId4e()) != null && sTmp.length() != 0)
            doRow.setRolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRolName4e()) != null && sTmp.length() != 0)
            doRow.setRolName(sTmp);
        if ((sTmp = forma.getRolStatus4e()) != null && sTmp.length() != 0)
            doRow.setRolStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            RolesDO doFilter = new RolesDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        RolesForm forma = (RolesForm)form;
        RolesDO doRow = new RolesDO();

        String sTmp = null;
        if ((sTmp = forma.getRolId4e()) != null && sTmp.length() != 0)
            doRow.setRolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRolName4e()) != null && sTmp.length() != 0)
            doRow.setRolName(sTmp);
        if ((sTmp = forma.getRolStatus4e()) != null && sTmp.length() != 0)
            doRow.setRolStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        RolesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new RolesDO();
            try {
                //String id = form.getCbId()[0];
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        RolesDO doRow = new RolesDO();
        RolesForm forma = (RolesForm)form;
        doRow.setRolId(Long.parseLong(forma.getRolId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        RolesDO doRow = (RolesDO)sourceDO;
        RolesForm forma = (RolesForm)form;
        forma.setRolId4e("" + doRow.getRolId());
        forma.setRolName4e(doRow.getRolName());
        forma.setRolStatus4e(doRow.getRolStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("roles.tipoStatus") == null)
            sesion.setAttribute("roles.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("roles.tipoStatusEdit") == null)
            sesion.setAttribute("roles.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        RolesForm forma = (RolesForm)form;
        RolesDO doRow = new RolesDO();

        String sTmp = null;
        if ((sTmp = forma.getRolId()) != null && sTmp.length() != 0)
            doRow.setRolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRolName()) != null && sTmp.length() != 0)
            doRow.setRolName(sTmp);
        if ((sTmp = forma.getRolStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setRolStatus(sTmp);
        return doRow;
    }
}

package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ReasonCancellationDO;
import com.tecmty.db.dao.ReasonCancellationDAO;
import com.tecmty.struts.form.CatMotivoCancelacionForm;
import com.tecmty.struts.form.FormBase;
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


public class CatMotivoCancelacionAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatMotivoCancelacionAction.class);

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
            iRet = ReasonCancellationDAO.insert((ReasonCancellationDO)doRow, conGlobal);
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
                ReasonCancellationDO doRow = new ReasonCancellationDO();
                ReasonCancellationDO doFilter = (ReasonCancellationDO)it.next();
                doRow.setRcanStatus("INACTIVO");
                iRet = ReasonCancellationDAO.update(doRow, doFilter, conGlobal);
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
ReasonCancellationDAO.update((ReasonCancellationDO)doRow, (ReasonCancellationDO)doFilter, conGlobal);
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
                    (DataObject)ReasonCancellationDAO.select((ReasonCancellationDO)doFilter, (ReasonCancellationDO)null, 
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
            ReasonCancellationDO doOrder = new ReasonCancellationDO();
            doOrder.setRcanName("");
            lRet = ReasonCancellationDAO.select((ReasonCancellationDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatMotivoCancelacionForm forma = (CatMotivoCancelacionForm)form;
        ReasonCancellationDO doRow = new ReasonCancellationDO();

        String sTmp = null;
        if ((sTmp = forma.getRcanId4e()) != null && sTmp.length() != 0)
            doRow.setRcanId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRcanName4e()) != null && sTmp.length() != 0)
            doRow.setRcanName(sTmp);
        if ((sTmp = forma.getRcanStatus4e()) != null && sTmp.length() != 0)
            doRow.setRcanStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            ReasonCancellationDO doFilter = new ReasonCancellationDO();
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
        CatMotivoCancelacionForm forma = (CatMotivoCancelacionForm)form;
        ReasonCancellationDO doRow = new ReasonCancellationDO();

        String sTmp = null;
        if ((sTmp = forma.getRcanId4e()) != null && sTmp.length() != 0)
            doRow.setRcanId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRcanName4e()) != null && sTmp.length() != 0)
            doRow.setRcanName(sTmp);
        if ((sTmp = forma.getRcanStatus4e()) != null && sTmp.length() != 0)
            doRow.setRcanStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        ReasonCancellationDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new ReasonCancellationDO();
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
        ReasonCancellationDO doRow = new ReasonCancellationDO();
        CatMotivoCancelacionForm forma = (CatMotivoCancelacionForm)form;
        doRow.setRcanId(Long.parseLong(forma.getRcanId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        ReasonCancellationDO doRow = (ReasonCancellationDO)sourceDO;
        CatMotivoCancelacionForm forma = (CatMotivoCancelacionForm)form;
        forma.setRcanId4e("" + doRow.getRcanId());
        forma.setRcanName4e(doRow.getRcanName());
        forma.setRcanStatus4e(doRow.getRcanStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("motivosCan.tipoStatus") == null)
            sesion.setAttribute("motivosCan.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("motivosCan.tipoStatusEdit") == null)
            sesion.setAttribute("motivosCan.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatMotivoCancelacionForm forma = (CatMotivoCancelacionForm)form;
        ReasonCancellationDO doRow = new ReasonCancellationDO();

        String sTmp = null;
        if ((sTmp = forma.getRcanId()) != null && sTmp.length() != 0)
            doRow.setRcanId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRcanName()) != null && sTmp.length() != 0)
            doRow.setRcanName(sTmp);
        if ((sTmp = forma.getRcanStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setRcanStatus(sTmp);
        return doRow;
    }
}

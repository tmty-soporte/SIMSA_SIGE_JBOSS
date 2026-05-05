package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatClaseClientesDO;
import com.tecmty.db.dao.CatClaseClientesDAO;
import com.tecmty.struts.form.CatClaseClientesForm;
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


public class CatClaseClientesAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatClaseClientesAction.class);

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
            iRet = 
CatClaseClientesDAO.insert((CatClaseClientesDO)doRow, conGlobal);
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
                CatClaseClientesDO doRow = new CatClaseClientesDO();
                CatClaseClientesDO doFilter = (CatClaseClientesDO)it.next();
                doRow.setCacStatus("INACTIVO");
                iRet = CatClaseClientesDAO.update(doRow, doFilter, conGlobal);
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
CatClaseClientesDAO.update((CatClaseClientesDO)doRow, (CatClaseClientesDO)doFilter, 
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
                    (DataObject)CatClaseClientesDAO.select((CatClaseClientesDO)doFilter, 
                                                           (CatClaseClientesDO)null, 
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
            CatClaseClientesDO doOrder = new CatClaseClientesDO();
            doOrder.setCacDescription("");
            lRet = 
CatClaseClientesDAO.select((CatClaseClientesDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatClaseClientesForm forma = (CatClaseClientesForm)form;
        CatClaseClientesDO doRow = new CatClaseClientesDO();

        String sTmp = null;
        if ((sTmp = forma.getCacId4e()) != null && sTmp.length() != 0)
            doRow.setCacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCacDescription4e()) != null && sTmp.length() != 0)
            doRow.setCacDescription(sTmp);
        if ((sTmp = forma.getCacStatus4e()) != null && sTmp.length() != 0)
            doRow.setCacStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatClaseClientesDO doFilter = new CatClaseClientesDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            //doFilter.setClnId(Long.parseLong(ids[i])); Esta linea se omitió
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatClaseClientesForm forma = (CatClaseClientesForm)form;
        CatClaseClientesDO doRow = new CatClaseClientesDO();

        String sTmp = null;
        if ((sTmp = forma.getCacId4e()) != null && sTmp.length() != 0)
            doRow.setCacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCacDescription4e()) != null && sTmp.length() != 0)
            doRow.setCacDescription(sTmp);
        if ((sTmp = forma.getCacStatus4e()) != null && sTmp.length() != 0)
            doRow.setCacStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatClaseClientesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatClaseClientesDO();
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
        CatClaseClientesDO doRow = new CatClaseClientesDO();
        CatClaseClientesForm forma = (CatClaseClientesForm)form;
        doRow.setCacId(Long.parseLong(forma.getCacId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatClaseClientesDO doRow = (CatClaseClientesDO)sourceDO;
        CatClaseClientesForm forma = (CatClaseClientesForm)form;
        forma.setCacId4e("" + doRow.getCacId());
        forma.setCacDescription4e(doRow.getCacDescription());
        forma.setCacStatus4e(doRow.getCacStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("claseclientes.tipoStatus") == null)
            sesion.setAttribute("claseclientes.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("claseclientes.tipoStatusEdit") == null)
            sesion.setAttribute("claseclientes.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatClaseClientesForm forma = (CatClaseClientesForm)form;
        CatClaseClientesDO doRow = new CatClaseClientesDO();

        String sTmp = null;
        if ((sTmp = forma.getCacId()) != null && sTmp.length() != 0)
            doRow.setCacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCacDescription()) != null && sTmp.length() != 0)
            doRow.setCacDescription(sTmp);
        if ((sTmp = forma.getCacStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setCacStatus(sTmp);
        return doRow;
    }
}

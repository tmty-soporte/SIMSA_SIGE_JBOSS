package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatTipoClientesDO;
import com.tecmty.db.dao.CatTipoClientesDAO;
import com.tecmty.struts.form.CatTipoClientesForm;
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


public class CatTipoClientesAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatTipoClientesAction.class);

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
CatTipoClientesDAO.insert((CatTipoClientesDO)doRow, conGlobal);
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
                CatTipoClientesDO doRow = new CatTipoClientesDO();
                CatTipoClientesDO doFilter = (CatTipoClientesDO)it.next();
                doRow.setTacStatus("INACTIVO");
                iRet = CatTipoClientesDAO.update(doRow, doFilter, conGlobal);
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
CatTipoClientesDAO.update((CatTipoClientesDO)doRow, (CatTipoClientesDO)doFilter, 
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
                    (DataObject)CatTipoClientesDAO.select((CatTipoClientesDO)doFilter, 
                                                          (CatTipoClientesDO)null, 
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
            CatTipoClientesDO doOrder = new CatTipoClientesDO();
            doOrder.setTacDescription("");
            lRet = 
CatTipoClientesDAO.select((CatTipoClientesDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatTipoClientesForm forma = (CatTipoClientesForm)form;
        CatTipoClientesDO doRow = new CatTipoClientesDO();
        String sTmp = null;
        if ((sTmp = forma.getTacId4e()) != null && sTmp.length() != 0)
            doRow.setTacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTacDescription4e()) != null && sTmp.length() != 0)
            doRow.setTacDescription(sTmp);
        if ((sTmp = forma.getTacStatus4e()) != null && sTmp.length() != 0)
            doRow.setTacStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatTipoClientesDO doFilter = new CatTipoClientesDO();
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
        CatTipoClientesForm forma = (CatTipoClientesForm)form;
        CatTipoClientesDO doRow = new CatTipoClientesDO();
        String sTmp = null;
        if ((sTmp = forma.getTacId4e()) != null && sTmp.length() != 0)
            doRow.setTacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTacDescription4e()) != null && sTmp.length() != 0)
            doRow.setTacDescription(sTmp);
        if ((sTmp = forma.getTacStatus4e()) != null && sTmp.length() != 0)
            doRow.setTacStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatTipoClientesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatTipoClientesDO();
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
        CatTipoClientesDO doRow = new CatTipoClientesDO();
        CatTipoClientesForm forma = (CatTipoClientesForm)form;
        doRow.setTacId(Long.parseLong(forma.getTacId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatTipoClientesDO doRow = (CatTipoClientesDO)sourceDO;
        CatTipoClientesForm forma = (CatTipoClientesForm)form;
        forma.setTacId4e("" + doRow.getTacId());
        forma.setTacDescription4e(doRow.getTacDescription());
        forma.setTacStatus4e(doRow.getTacStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("tipoclientes.tipoStatus") == null)
            sesion.setAttribute("tipoclientes.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("tipoclientes.tipoStatusEdit") == null)
            sesion.setAttribute("tipoclientes.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatTipoClientesForm forma = (CatTipoClientesForm)form;
        CatTipoClientesDO doRow = new CatTipoClientesDO();
        String sTmp = null;
        if ((sTmp = forma.getTacId()) != null && sTmp.length() != 0)
            doRow.setTacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTacDescription()) != null && sTmp.length() != 0)
            doRow.setTacDescription(sTmp);
        if ((sTmp = forma.getTacStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setTacStatus(sTmp);
        return doRow;
    }
}

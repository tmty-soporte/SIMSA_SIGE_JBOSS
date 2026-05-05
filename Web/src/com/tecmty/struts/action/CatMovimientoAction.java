package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatMovementDO;
import com.tecmty.db.dao.CatMovementDAO;
import com.tecmty.struts.form.CatMovimientoForm;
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


public class CatMovimientoAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatMovimientoAction.class);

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
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatMovementDAO.insert((CatMovementDO)doRow, conGlobal);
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
                CatMovementDO doRow = new CatMovementDO();
                CatMovementDO doFilter = (CatMovementDO)it.next();
                doRow.setMovStatus("INACTIVO");
                iRet = CatMovementDAO.update(doRow, doFilter, conGlobal);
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
CatMovementDAO.update((CatMovementDO)doRow, (CatMovementDO)doFilter, 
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
                    (DataObject)CatMovementDAO.select((CatMovementDO)doFilter, (CatMovementDO)null, 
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
            CatMovementDO doOrder = new CatMovementDO();
            doOrder.setMovDescription("");
            lRet = 
CatMovementDAO.select((CatMovementDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatMovimientoForm forma = (CatMovimientoForm)form;
        CatMovementDO doRow = new CatMovementDO();

        String sTmp = null;
        if ((sTmp = forma.getMovId4e()) != null && sTmp.length() != 0)
            doRow.setMovId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMovDescription4e()) != null && sTmp.length() != 0)
            doRow.setMovDescription(sTmp);
        if ((sTmp = forma.getMovStatus4e()) != null && sTmp.length() != 0)
            doRow.setMovStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatMovementDO doFilter = new CatMovementDO();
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
        CatMovimientoForm forma = (CatMovimientoForm)form;
        CatMovementDO doRow = new CatMovementDO();

        String sTmp = null;
        if ((sTmp = forma.getMovId4e()) != null && sTmp.length() != 0)
            doRow.setMovId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMovDescription4e()) != null && sTmp.length() != 0)
            doRow.setMovDescription(sTmp);
        if ((sTmp = forma.getMovStatus4e()) != null && sTmp.length() != 0)
            doRow.setMovStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatMovementDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatMovementDO();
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
        CatMovementDO doRow = new CatMovementDO();
        CatMovimientoForm forma = (CatMovimientoForm)form;
        doRow.setMovId(Long.parseLong(forma.getMovId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatMovementDO doRow = (CatMovementDO)sourceDO;
        CatMovimientoForm forma = (CatMovimientoForm)form;
        forma.setMovId4e("" + doRow.getMovId());
        forma.setMovDescription4e(doRow.getMovDescription());
        forma.setMovStatus4e(doRow.getMovStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("movimiento.tipoStatus") == null)
            sesion.setAttribute("movimiento.tipoStatus", 
                                Constants.getEstadosTACIN());
        if (sesion.getAttribute("movimiento.tipoStatusEdit") == null)
            sesion.setAttribute("movimiento.tipoStatusEdit", 
                                Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatMovimientoForm forma = (CatMovimientoForm)form;
        CatMovementDO doRow = new CatMovementDO();

        String sTmp = null;
        if ((sTmp = forma.getMovId()) != null && sTmp.length() != 0)
            doRow.setMovId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMovDescription()) != null && sTmp.length() != 0)
            doRow.setMovDescription(sTmp);
        if ((sTmp = forma.getMovStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setMovStatus(sTmp);
        return doRow;
    }
}

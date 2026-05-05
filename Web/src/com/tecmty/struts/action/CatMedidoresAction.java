package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatMedidoresDO;
import com.tecmty.db.dao.CatMedidoresDAO;
import com.tecmty.struts.form.CatMedidoresForm;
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


public class CatMedidoresAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatMedidoresAction.class);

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
            iRet = CatMedidoresDAO.insert((CatMedidoresDO)doRow, conGlobal);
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
                CatMedidoresDO doRow = new CatMedidoresDO();
                CatMedidoresDO doFilter = (CatMedidoresDO)it.next();
                doRow.setMedStatus("INACTIVO");
                iRet = CatMedidoresDAO.update(doRow, doFilter, conGlobal);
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
CatMedidoresDAO.update((CatMedidoresDO)doRow, (CatMedidoresDO)doFilter, 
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
                    (DataObject)CatMedidoresDAO.select((CatMedidoresDO)doFilter, 
                                                       (CatMedidoresDO)null, 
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
            CatMedidoresDO doOrder = new CatMedidoresDO();
            doOrder.setMedDescription("");
            lRet = 
CatMedidoresDAO.select((CatMedidoresDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatMedidoresForm forma = (CatMedidoresForm)form;
        CatMedidoresDO doRow = new CatMedidoresDO();

        String sTmp = null;
        if ((sTmp = forma.getMedId4e()) != null && sTmp.length() != 0)
            doRow.setMedId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMedDescription4e()) != null && sTmp.length() != 0)
            doRow.setMedDescription(sTmp);
        if ((sTmp = forma.getMedStatus4e()) != null && sTmp.length() != 0)
            doRow.setMedStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatMedidoresDO doFilter = new CatMedidoresDO();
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
        CatMedidoresForm forma = (CatMedidoresForm)form;
        CatMedidoresDO doRow = new CatMedidoresDO();

        String sTmp = null;
        if ((sTmp = forma.getMedId4e()) != null && sTmp.length() != 0)
            doRow.setMedId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMedDescription4e()) != null && sTmp.length() != 0)
            doRow.setMedDescription(sTmp);
        if ((sTmp = forma.getMedStatus4e()) != null && sTmp.length() != 0)
            doRow.setMedStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatMedidoresDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatMedidoresDO();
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
        CatMedidoresDO doRow = new CatMedidoresDO();
        CatMedidoresForm forma = (CatMedidoresForm)form;
        doRow.setMedId(Long.parseLong(forma.getMedId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatMedidoresDO doRow = (CatMedidoresDO)sourceDO;
        CatMedidoresForm forma = (CatMedidoresForm)form;
        forma.setMedId4e("" + doRow.getMedId());
        forma.setMedDescription4e(doRow.getMedDescription());
        forma.setMedStatus4e(doRow.getMedStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("medidores.tipoStatus") == null)
            sesion.setAttribute("medidores.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("medidores.tipoStatusEdit") == null)
            sesion.setAttribute("medidores.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatMedidoresForm forma = (CatMedidoresForm)form;
        CatMedidoresDO doRow = new CatMedidoresDO();

        String sTmp = null;
        if ((sTmp = forma.getMedId()) != null && sTmp.length() != 0)
            doRow.setMedId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMedDescription()) != null && sTmp.length() != 0)
            doRow.setMedDescription(sTmp);
        if ((sTmp = forma.getMedStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setMedStatus(sTmp);
        return doRow;
    }
}

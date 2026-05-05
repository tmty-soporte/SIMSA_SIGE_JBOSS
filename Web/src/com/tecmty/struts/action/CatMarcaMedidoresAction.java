package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatMetersBrandsDO;
import com.tecmty.db.dao.CatMetersBrandDAO;
import com.tecmty.struts.form.CatMarcaMedidoresForm;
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


public class CatMarcaMedidoresAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatMarcaMedidoresAction.class);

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
CatMetersBrandDAO.insert((CatMetersBrandsDO)doRow, conGlobal);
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
                CatMetersBrandsDO doRow = new CatMetersBrandsDO();
                CatMetersBrandsDO doFilter = (CatMetersBrandsDO)it.next();
                doRow.setMbrStatus("INACTIVO");
                iRet = CatMetersBrandDAO.update(doRow, doFilter, conGlobal);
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
CatMetersBrandDAO.update((CatMetersBrandsDO)doRow, (CatMetersBrandsDO)doFilter, 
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
                    (DataObject)CatMetersBrandDAO.select((CatMetersBrandsDO)doFilter, 
                                                         (CatMetersBrandsDO)null, 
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
            CatMetersBrandsDO doOrder = new CatMetersBrandsDO();
            doOrder.setMbrDescription("");
            lRet = 
CatMetersBrandDAO.select((CatMetersBrandsDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatMarcaMedidoresForm forma = (CatMarcaMedidoresForm)form;
        CatMetersBrandsDO doRow = new CatMetersBrandsDO();

        String sTmp = null;
        if ((sTmp = forma.getMbrId4e()) != null && sTmp.length() != 0)
            doRow.setMbrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMbrDescription4e()) != null && sTmp.length() != 0)
            doRow.setMbrDescription(sTmp);
        if ((sTmp = forma.getMbrStatus4e()) != null && sTmp.length() != 0)
            doRow.setMbrStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatMetersBrandsDO doFilter = new CatMetersBrandsDO();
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
        CatMarcaMedidoresForm forma = (CatMarcaMedidoresForm)form;
        CatMetersBrandsDO doRow = new CatMetersBrandsDO();

        String sTmp = null;
        if ((sTmp = forma.getMbrId4e()) != null && sTmp.length() != 0)
            doRow.setMbrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMbrDescription4e()) != null && sTmp.length() != 0)
            doRow.setMbrDescription(sTmp);
        if ((sTmp = forma.getMbrStatus4e()) != null && sTmp.length() != 0)
            doRow.setMbrStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatMetersBrandsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatMetersBrandsDO();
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
        CatMetersBrandsDO doRow = new CatMetersBrandsDO();
        CatMarcaMedidoresForm forma = (CatMarcaMedidoresForm)form;
        doRow.setMbrId(Long.parseLong(forma.getMbrId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatMetersBrandsDO doRow = (CatMetersBrandsDO)sourceDO;
        CatMarcaMedidoresForm forma = (CatMarcaMedidoresForm)form;
        forma.setMbrId4e("" + doRow.getMbrId());
        forma.setMbrDescription4e(doRow.getMbrDescription());
        forma.setMbrStatus4e(doRow.getMbrStatus());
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
        CatMarcaMedidoresForm forma = (CatMarcaMedidoresForm)form;
        CatMetersBrandsDO doRow = new CatMetersBrandsDO();

        String sTmp = null;
        if ((sTmp = forma.getMbrId()) != null && sTmp.length() != 0)
            doRow.setMbrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMbrDescription()) != null && sTmp.length() != 0)
            doRow.setMbrDescription(sTmp);
        if ((sTmp = forma.getMbrStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setMbrStatus(sTmp);
        return doRow;
    }
}

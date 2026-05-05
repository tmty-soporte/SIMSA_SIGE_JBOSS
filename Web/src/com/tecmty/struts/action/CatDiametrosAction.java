package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.struts.form.CatDiametrosForm;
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


public class CatDiametrosAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatDiametrosAction.class);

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
            iRet = CatDiameterDAO.insert((CatDiameterDO)doRow, conGlobal);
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
                CatDiameterDO doRow = new CatDiameterDO();
                CatDiameterDO doFilter = (CatDiameterDO)it.next();
                doRow.setDmtStatus("INACTIVO");
                iRet = CatDiameterDAO.update(doRow, doFilter, conGlobal);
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
CatDiameterDAO.update((CatDiameterDO)doRow, (CatDiameterDO)doFilter, 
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
                    (DataObject)CatDiameterDAO.select((CatDiameterDO)doFilter, (CatDiameterDO)null, 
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
            CatDiameterDO doOrder = new CatDiameterDO();
            doOrder.setDmtValue(0);
            lRet = 
CatDiameterDAO.select((CatDiameterDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatDiametrosForm forma = (CatDiametrosForm)form;
        CatDiameterDO doRow = new CatDiameterDO();
        String sTmp = null;
        if ((sTmp = forma.getDmtId4e()) != null && sTmp.length() != 0)
            doRow.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtDescription4e()) != null && sTmp.length() != 0)
            doRow.setDmtDescription(sTmp);
        if ((sTmp = forma.getDmtDes24e()) != null && sTmp.length() != 0)
            doRow.setDmtDes2(sTmp);
        if ((sTmp = forma.getDmtDes24e()) != null && sTmp.length() != 0)
            doRow.setDmtDes3(sTmp);
        if ((sTmp = forma.getDmtStatus4e()) != null && sTmp.length() != 0)
            doRow.setDmtStatus(sTmp);
        if ((sTmp = forma.getDmtValue4e()) != null && sTmp.length() != 0)
            doRow.setDmtValue(Double.parseDouble(sTmp));

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatDiameterDO doFilter = new CatDiameterDO();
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
        CatDiametrosForm forma = (CatDiametrosForm)form;
        CatDiameterDO doRow = new CatDiameterDO();

        String sTmp = null;
        if ((sTmp = forma.getDmtId4e()) != null && sTmp.length() != 0)
            doRow.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtDescription4e()) != null && sTmp.length() != 0)
            doRow.setDmtDescription(sTmp);
        if ((sTmp = forma.getDmtDes24e()) != null && sTmp.length() != 0)
            doRow.setDmtDes2(sTmp);
        if ((sTmp = forma.getDmtDes24e()) != null && sTmp.length() != 0)
            doRow.setDmtDes3(sTmp);
        if ((sTmp = forma.getDmtValue4e()) != null && sTmp.length() != 0)
            doRow.setDmtValue(Double.parseDouble(sTmp));
        if ((sTmp = forma.getDmtStatus4e()) != null && sTmp.length() != 0)
            doRow.setDmtStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatDiameterDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatDiameterDO();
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
        CatDiameterDO doRow = new CatDiameterDO();
        CatDiametrosForm forma = (CatDiametrosForm)form;
        doRow.setDmtId(Long.parseLong(forma.getDmtId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatDiameterDO doRow = (CatDiameterDO)sourceDO;
        CatDiametrosForm forma = (CatDiametrosForm)form;
        forma.setDmtId4e("" + doRow.getDmtId());
        forma.setDmtValue4e("" + doRow.getDmtValue());
        forma.setDmtDescription4e(doRow.getDmtDescription());
        forma.setDmtDes24e(doRow.getDmtDes2());
        forma.setDmtStatus4e(doRow.getDmtStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("diametros.tipoStatus") == null)
            sesion.setAttribute("diametros.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("diametros.tipoStatusEdit") == null)
            sesion.setAttribute("diametros.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatDiametrosForm forma = (CatDiametrosForm)form;
        CatDiameterDO doRow = new CatDiameterDO();

        String sTmp = null;
        if ((sTmp = forma.getDmtId()) != null && sTmp.length() != 0)
            doRow.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtDescription()) != null && sTmp.length() != 0)
            doRow.setDmtDescription(sTmp);
        if ((sTmp = forma.getDmtDes2()) != null && sTmp.length() != 0)
            doRow.setDmtDes2(sTmp);
        if ((sTmp = forma.getDmtDes3()) != null && sTmp.length() != 0)
            doRow.setDmtDes3(sTmp);
        if ((sTmp = forma.getDmtStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setDmtStatus(sTmp);
        if ((sTmp = forma.getDmtId()) != null && sTmp.length() != 0)
            doRow.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtValue()) != null && sTmp.length() != 0)
            doRow.setDmtValue(Long.parseLong(sTmp));
        return doRow;
    }
}

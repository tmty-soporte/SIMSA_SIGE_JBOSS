package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.struts.form.CatSubsistemaForm;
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


public class CatSubsistemaAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatSubsistemaAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        List regs = null;
        //CatSubsistemaForm fSub = (CatSubsistemaForm)forma;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        if ("borra".equals(forma.getAxn())) { // elimina los registros especificados
            try {
                deleteMany(buildRowsForDelete(forma, request), null);
            } catch (SCAException e) {
                request.setAttribute("error","OK");
            }
            forma.reset(mapping, request);
            forma.setAxn("find");
            sRet = "find";
        }
        if ("find".equals(forma.getAxn())) { // la accion por defecto es hacer una busqueda
            try {
                regs = find(buildFilterForFind(forma, request), null);
            } catch (SCAException e) {
                request.setAttribute("error","OK");
            }
            sRet = "find";
        }
         if ("find".equals(sRet)) {
             HttpSession sesion = request.getSession();
             UserSession us = (UserSession)sesion.getAttribute("session.user");
             int pgSize = us.getPageSize();
             pager.setPager(regs);
             pager.setPageSize(pgSize);
             sRet = "success";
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
            iRet = SubsystemDAO.insert((SubsystemDO)doRow, conGlobal);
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
                SubsystemDO doFilter = (SubsystemDO)it.next();
                iRet = SubsystemDAO.delete(doFilter, conGlobal);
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
SubsystemDAO.update((SubsystemDO)doRow, (SubsystemDO)doFilter, conGlobal);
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
                    (DataObject)SubsystemDAO.select((SubsystemDO)doFilter, (SubsystemDO)null, 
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
            SubsystemDO doOrder = new SubsystemDO();
            doOrder.setSubName("");
            lRet = SubsystemDAO.select((SubsystemDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatSubsistemaForm forma = (CatSubsistemaForm)form;
        SubsystemDO doRow = new SubsystemDO();

        String sTmp = null;
        if ((sTmp = forma.getSubId4e()) != null && sTmp.length() != 0)
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubName4e()) != null && sTmp.length() != 0)
            doRow.setSubName(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            SubsystemDO doFilter = new SubsystemDO();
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
        CatSubsistemaForm forma = (CatSubsistemaForm)form;
        SubsystemDO doRow = new SubsystemDO();

        String sTmp = null;
        if ((sTmp = forma.getSubId4e()) != null && sTmp.length() != 0)
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubName4e()) != null && sTmp.length() != 0)
            doRow.setSubName(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        SubsystemDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new SubsystemDO();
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
        SubsystemDO doRow = new SubsystemDO();
        CatSubsistemaForm forma = (CatSubsistemaForm)form;
        doRow.setSubId(Long.parseLong(forma.getSubId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        SubsystemDO doRow = (SubsystemDO)sourceDO;
        CatSubsistemaForm forma = (CatSubsistemaForm)form;
        forma.setSubId4e("" + doRow.getSubId());
        forma.setSubName4e(doRow.getSubName());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("Subsistema.tipoStatus") == null)
            sesion.setAttribute("Subsistema.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("Subsistema.tipoStatusEdit") == null)
            sesion.setAttribute("Subsistema.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatSubsistemaForm forma = (CatSubsistemaForm)form;
        SubsystemDO doRow = new SubsystemDO();

        String sTmp = null;
        if ((sTmp = forma.getSubId()) != null && sTmp.length() != 0)
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubName()) != null && sTmp.length() != 0)
            doRow.setSubName(sTmp);
        return doRow;
    }
}
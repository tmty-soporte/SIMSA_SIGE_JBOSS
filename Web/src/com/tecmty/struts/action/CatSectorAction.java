package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.struts.form.CatSectorForm;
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


public class CatSectorAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatSectorAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        List regs = null;
        //CatSectorForm fSec = (CatSectorForm)forma;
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
            iRet = SectorsDAO.insert((SectorsDO)doRow, conGlobal);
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
                SectorsDO doFilter = (SectorsDO)it.next();
                iRet = SectorsDAO.delete(doFilter, conGlobal);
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
SectorsDAO.update((SectorsDO)doRow, (SectorsDO)doFilter, conGlobal);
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
                    (DataObject)SectorsDAO.select((SectorsDO)doFilter, (SectorsDO)null, 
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
            SectorsDO doOrder = new SectorsDO();
            doOrder.setSecName("");
            lRet = SectorsDAO.select((SectorsDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatSectorForm forma = (CatSectorForm)form;
        SectorsDO doRow = new SectorsDO();

        String sTmp = null;
        if ((sTmp = forma.getSecId4e()) != null && sTmp.length() != 0)
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSecName4e()) != null && sTmp.length() != 0)
            doRow.setSecName(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            SectorsDO doFilter = new SectorsDO();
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
        CatSectorForm forma = (CatSectorForm)form;
        SectorsDO doRow = new SectorsDO();

        String sTmp = null;
        if ((sTmp = forma.getSecId4e()) != null && sTmp.length() != 0)
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSecName4e()) != null && sTmp.length() != 0)
            doRow.setSecName(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        SectorsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new SectorsDO();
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
        SectorsDO doRow = new SectorsDO();
        CatSectorForm forma = (CatSectorForm)form;
        doRow.setSecId(Long.parseLong(forma.getSecId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        SectorsDO doRow = (SectorsDO)sourceDO;
        CatSectorForm forma = (CatSectorForm)form;
        forma.setSecId4e("" + doRow.getSecId());
        forma.setSecName4e(doRow.getSecName());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("Sector.tipoStatus") == null)
            sesion.setAttribute("Sector.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("Sector.tipoStatusEdit") == null)
            sesion.setAttribute("Sector.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatSectorForm forma = (CatSectorForm)form;
        SectorsDO doRow = new SectorsDO();

        String sTmp = null;
        if ((sTmp = forma.getSecId()) != null && sTmp.length() != 0)
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSecName()) != null && sTmp.length() != 0)
            doRow.setSecName(sTmp);
        return doRow;
    }
}
package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatTrabajoDO;
import com.tecmty.db.dao.CatTrabajoDAO;
import com.tecmty.struts.form.CatTrabajoForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CatTrabajoAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatTrabajoAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        return sRet;
    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatTrabajoDAO.insert((CatTrabajoDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatTrabajoDAO.deleteMany(doList, conGlobal);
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
CatTrabajoDAO.update((CatTrabajoDO)doRow, (CatTrabajoDO)doFilter, conGlobal);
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
                    (DataObject)CatTrabajoDAO.select((CatTrabajoDO)doFilter, (CatTrabajoDO)null, 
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

            lRet = 
CatTrabajoDAO.select((CatTrabajoDO)doFilter, "JOB_DESCRIPTION", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatTrabajoForm forma = (CatTrabajoForm)form;
        CatTrabajoDO doRow = new CatTrabajoDO();
        String sTmp = null;
        if ((sTmp = forma.getTrbId4e()) != null && sTmp.length() != 0)
            doRow.setJobId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTrbDescription4e()) != null && sTmp.length() != 0)
            doRow.setJobDescription(sTmp);
        if ((sTmp = forma.getTrbStatus4e()) != null && sTmp.length() != 0)
            doRow.setJobStatus(sTmp);
        //Se agrega siempre la bandera 2 al trabajo
        //Con esto solo se podran dar de alta trabajos informativos
        doRow.setJobFlag(2);

        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatTrabajoForm forma = (CatTrabajoForm)form;
        CatTrabajoDO doRow = new CatTrabajoDO();
        String sTmp = null;
        if ((sTmp = forma.getTrbId4e()) != null && sTmp.length() != 0)
            doRow.setJobId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTrbDescription4e()) != null && sTmp.length() != 0)
            doRow.setJobDescription(sTmp);
        if ((sTmp = forma.getTrbStatus4e()) != null && sTmp.length() != 0)
            doRow.setJobStatus(sTmp);


        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatTrabajoDO doFilter = new CatTrabajoDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        CatTrabajoForm forma = (CatTrabajoForm)form;
        CatTrabajoDO doRow = new CatTrabajoDO();

        String sTmp = null;
        if ((sTmp = forma.getTrbId()) != null && sTmp.length() != 0)
            doRow.setJobId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTrbDescription()) != null && sTmp.length() != 0)
            doRow.setJobDescription(sTmp);
        if ((sTmp = forma.getTrbStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setJobStatus(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatTrabajoDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatTrabajoDO();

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
        CatTrabajoDO doRow = new CatTrabajoDO();
        CatTrabajoForm forma = (CatTrabajoForm)form;
        doRow.setJobId(Long.parseLong(forma.getTrbId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatTrabajoDO doRow = (CatTrabajoDO)sourceDO;
        CatTrabajoForm forma = (CatTrabajoForm)form;
        forma.setTrbId4e("" + doRow.getJobId());
        forma.setTrbDescription4e(doRow.getJobDescription());
        forma.setTrbStatus4e(doRow.getJobStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        CatTrabajoForm forma = (CatTrabajoForm)form;
        String axn = forma.getAxn();
        if ("popup.insert".equals(axn) || "popup.edit".equals(axn)) {
            if (sesion.getAttribute("cattrabajoEdicion.tipoStatus") == null) {
                sesion.setAttribute("cattrabajoEdicion.tipoStatus", 
                                    Constants.getEstadosACIN());
            }

        }

        else {
            if (sesion.getAttribute("cattrabajo.tipoStatus") == null) {
                sesion.setAttribute("cattrabajo.tipoStatus", 
                                    Constants.getEstadosTACIN());
            }
        }


    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

}

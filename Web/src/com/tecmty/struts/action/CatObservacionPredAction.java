package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatObservacionPredDO;
import com.tecmty.db.dao.CatObservacionPredDAO;
import com.tecmty.struts.form.CatObservacionPredForm;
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


public class CatObservacionPredAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatObservacionPredAction.class);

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


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatObservacionPredDAO.insert((CatObservacionPredDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatObservacionPredDAO.deleteMany(doList, conGlobal);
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
CatObservacionPredDAO.update((CatObservacionPredDO)doRow, (CatObservacionPredDO)doFilter, 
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
                    (DataObject)CatObservacionPredDAO.select((CatObservacionPredDO)doFilter, 
                                                             (CatObservacionPredDO)null, 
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
CatObservacionPredDAO.select((CatObservacionPredDO)doFilter, "obs_Equiv,obs_Description", 
                             null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatObservacionPredForm forma = (CatObservacionPredForm)form;
        CatObservacionPredDO doRow = new CatObservacionPredDO();
        String sTmp = null;
        if ((sTmp = forma.getObsId4e()) != null && sTmp.length() != 0)
            doRow.setObsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getObsDescription4e()) != null && sTmp.length() != 0)
            doRow.setObsDescription(sTmp);
        if ((sTmp = forma.getObsStatus4e()) != null && sTmp.length() != 0)
            doRow.setObsStatus(sTmp);
        if ((sTmp = forma.getObsEquiv4e()) != null && sTmp.length() != 0)
            doRow.setObsEquiv(sTmp);


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatObservacionPredForm forma = (CatObservacionPredForm)form;
        CatObservacionPredDO doRow = new CatObservacionPredDO();
        String sTmp = null;
        if ((sTmp = forma.getObsId4e()) != null && sTmp.length() != 0)
            doRow.setObsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getObsDescription4e()) != null && sTmp.length() != 0)
            doRow.setObsDescription(sTmp);
        if ((sTmp = forma.getObsStatus4e()) != null && sTmp.length() != 0)
            doRow.setObsStatus(sTmp);
        if ((sTmp = forma.getObsEquiv4e()) != null && sTmp.length() != 0)
            doRow.setObsEquiv(sTmp);


        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatObservacionPredDO doFilter = new CatObservacionPredDO();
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
        CatObservacionPredForm forma = (CatObservacionPredForm)form;
        CatObservacionPredDO doRow = new CatObservacionPredDO();

        String sTmp = null;
        if ((sTmp = forma.getObsId()) != null && sTmp.length() != 0)
            doRow.setObsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getObsDescription()) != null && sTmp.length() != 0)
            doRow.setObsDescription(sTmp);
        if ((sTmp = forma.getObsStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setObsStatus(sTmp);
        if ((sTmp = forma.getObsEquiv()) != null && sTmp.length() != 0)
            doRow.setObsEquiv(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatObservacionPredDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatObservacionPredDO();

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
        CatObservacionPredDO doRow = new CatObservacionPredDO();
        CatObservacionPredForm forma = (CatObservacionPredForm)form;
        doRow.setObsId(Long.parseLong(forma.getObsId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatObservacionPredDO doRow = (CatObservacionPredDO)sourceDO;
        CatObservacionPredForm forma = (CatObservacionPredForm)form;
        forma.setObsId4e("" + doRow.getObsId());
        forma.setObsDescription4e(doRow.getObsDescription());
        forma.setObsStatus4e(doRow.getObsStatus());
        forma.setObsEquiv4e(doRow.getObsEquiv());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("catobspredEdicion.tipoStatus") == null) {
            sesion.setAttribute("catobspredEdicion.tipoStatus", 
                                Constants.getEstadosACIN());
        }
        if (sesion.getAttribute("catobspred.tipoStatus") == null) {
            sesion.setAttribute("catobspred.tipoStatus", 
                                Constants.getEstadosTACIN());
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

}

package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.CatDescuentosDO;
import com.tecmty.db.bean.DescuentosxConceptosDO;
import com.tecmty.db.dao.CatConceptsDAO;
import com.tecmty.db.dao.CatDescuentosDAO;
import com.tecmty.db.dao.DescuentosxConceptosDAO;
import com.tecmty.struts.form.DescuentosxConceptosForm;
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


public class DescuentosxConceptosAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(DescuentosxConceptosAction.class);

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
            iRet = 
DescuentosxConceptosDAO.insert((DescuentosxConceptosDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);

        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = DescuentosxConceptosDAO.deleteMany(doList, conGlobal);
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
DescuentosxConceptosDAO.update((DescuentosxConceptosDO)doRow, 
                               (DescuentosxConceptosDO)doFilter, conGlobal);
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
                    (DataObject)DescuentosxConceptosDAO.select((DescuentosxConceptosDO)doFilter, 
                                                               (DescuentosxConceptosDO)null, 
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
DescuentosxConceptosDAO.getConDiscDescription(doFilter, "disc_description,con_Description");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        DescuentosxConceptosForm forma = (DescuentosxConceptosForm)form;
        DescuentosxConceptosDO doRow = new DescuentosxConceptosDO();

        String sTmp = null;
        if ((sTmp = forma.getDiscId4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setDiscId(Long.parseLong(sTmp));
        if ((sTmp = forma.getConId4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setConId(Long.parseLong(sTmp));

        return doRow;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        DescuentosxConceptosForm forma = (DescuentosxConceptosForm)form;
        DescuentosxConceptosDO doRow = new DescuentosxConceptosDO();

        String sTmp = null;
        if ((sTmp = forma.getConId4e()) != null && sTmp.length() != 0)
            doRow.setConId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDiscId4e()) != null && sTmp.length() != 0)
            doRow.setDiscId(Long.parseLong(sTmp));
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            DescuentosxConceptosDO doFilter = new DescuentosxConceptosDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        DescuentosxConceptosDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new DescuentosxConceptosDO();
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
        DescuentosxConceptosDO doRow = new DescuentosxConceptosDO();
        DescuentosxConceptosForm forma = (DescuentosxConceptosForm)form;
        doRow.setDiscId(Long.parseLong(forma.getDiscId4e()));
        doRow.setConId(Long.parseLong(forma.getConId4e()));

        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        DescuentosxConceptosDO doRow = (DescuentosxConceptosDO)sourceDO;
        DescuentosxConceptosForm forma = (DescuentosxConceptosForm)form;
        forma.setConId4e("" + doRow.getConId());
        forma.setDiscId4e("" + doRow.getDiscId());

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("conId.INS") == null) {
                CatConceptsDO doOrder = new CatConceptsDO();
                doOrder.setConId(0);
                List lTmp = 
                    CatConceptsDAO.select((CatConceptsDO)null, doOrder, null);
                CatConceptsDO dotmp = new CatConceptsDO();
                dotmp.setConId(-1);
                dotmp.setCongId(-1);
                dotmp.setConDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("conId.INS", lTmp);
            }
            if (sesion.getAttribute("conId.EDIT") == null) {
                CatConceptsDO doOrder = new CatConceptsDO();
                doOrder.setConId(0);
                List lTmp = 
                    CatConceptsDAO.select((CatConceptsDO)null, doOrder, null);
                sesion.setAttribute("conId.EDIT", lTmp);
            }
            if (sesion.getAttribute("discId.INS") == null) {
                CatDescuentosDO doOrder = new CatDescuentosDO();
                doOrder.setDiscId(0);
                List lTmp = 
                    CatDescuentosDAO.select((CatDescuentosDO)null, doOrder, 
                                            null);
                CatDescuentosDO dotmp = new CatDescuentosDO();
                dotmp.setDiscId(-1);
                dotmp.setDiscDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("discId.INS", lTmp);
            }
            if (sesion.getAttribute("discId.EDIT") == null) {
                CatDescuentosDO doOrder = new CatDescuentosDO();
                doOrder.setDiscId(0);
                List lTmp = 
                    CatDescuentosDAO.select((CatDescuentosDO)null, doOrder, 
                                            null);
                sesion.setAttribute("discId.EDIT", lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        DescuentosxConceptosForm forma = (DescuentosxConceptosForm)form;
        DescuentosxConceptosDO doRow = new DescuentosxConceptosDO();

        String sTmp = null;
        if ((sTmp = forma.getConId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setConId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDiscId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setDiscId(Long.parseLong(sTmp));
        return doRow;
    }
}

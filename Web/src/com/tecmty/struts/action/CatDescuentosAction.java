package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatDescuentosDO;
import com.tecmty.db.dao.CatDescuentosDAO;
import com.tecmty.struts.form.CatDescuentosForm;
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

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CatDescuentosAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatDescuentosAction.class);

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
            iRet = CatDescuentosDAO.insert((CatDescuentosDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatDescuentosDAO.deleteMany(doList, conGlobal);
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
CatDescuentosDAO.update((CatDescuentosDO)doRow, (CatDescuentosDO)doFilter, 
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
                    (DataObject)CatDescuentosDAO.select((CatDescuentosDO)doFilter, 
                                                        (CatDescuentosDO)null, 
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
CatDescuentosDAO.select((CatDescuentosDO)doFilter, "disc_Description", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatDescuentosForm forma = (CatDescuentosForm)form;
        CatDescuentosDO doRow = new CatDescuentosDO();


        String sTmp = null;
        if ((sTmp = forma.getDescuentoId4e()) != null && sTmp.length() != 0)
            doRow.setDiscId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setDiscDescription(sTmp);
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatDescuentosForm forma = (CatDescuentosForm)form;
        CatDescuentosDO doRow = new CatDescuentosDO();


        String sTmp = null;
        if ((sTmp = forma.getDescuentoId4e()) != null && sTmp.length() != 0)
            doRow.setDiscId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setDiscDescription(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatDescuentosDO doFilter = new CatDescuentosDO();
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
                                            HttpServletRequest request) { //buildfilter->buildfilterforfind
        CatDescuentosForm forma = (CatDescuentosForm)form;
        CatDescuentosDO doRow = new CatDescuentosDO();

        String sTmp = null;

        if ((sTmp = forma.getDescuentoId()) != null && sTmp.length() != 0)
            doRow.setDiscId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescripcion()) != null && sTmp.length() != 0)
            doRow.setDiscDescription(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatDescuentosDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatDescuentosDO();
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
        CatDescuentosDO doRow = new CatDescuentosDO();
        CatDescuentosForm forma = (CatDescuentosForm)form;
        doRow.setDiscId(Long.parseLong(forma.getDescuentoId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatDescuentosDO doRow = (CatDescuentosDO)sourceDO;
        CatDescuentosForm forma = (CatDescuentosForm)form;
        forma.setDescuentoId4e("" + doRow.getDiscId());
        forma.setDescripcion4e(doRow.getDiscDescription());
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}

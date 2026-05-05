package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatOrigenFugaDO;
import com.tecmty.db.dao.CatOrigenFugaDAO;
import com.tecmty.struts.form.CatOrigenFugaForm;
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


public class CatOrigenFugaAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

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
            iRet = CatOrigenFugaDAO.insert((CatOrigenFugaDO)doRow, conGlobal);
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
                CatOrigenFugaDO doRow = new CatOrigenFugaDO();
                CatOrigenFugaDO doFilter = (CatOrigenFugaDO)it.next();
                doRow.setLoStatus(Constants.INACTIV);
                iRet = CatOrigenFugaDAO.update(doRow, doFilter, conGlobal);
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
CatOrigenFugaDAO.update((CatOrigenFugaDO)doRow, (CatOrigenFugaDO)doFilter, 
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
                    (DataObject)CatOrigenFugaDAO.select((CatOrigenFugaDO)doFilter, 
                                                       (CatOrigenFugaDO)null, 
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
CatOrigenFugaDAO.select((CatOrigenFugaDO)doFilter, "lo_description", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatOrigenFugaForm forma = (CatOrigenFugaForm)form;
        CatOrigenFugaDO doRow = new CatOrigenFugaDO();


        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setLoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription4e()) != null && sTmp.length() != 0)
            doRow.setLoDescription(sTmp);
        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0)
            doRow.setLoStatus(forma.getStatus4e());      
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatOrigenFugaForm forma = (CatOrigenFugaForm)form;
        CatOrigenFugaDO doRow = new CatOrigenFugaDO();


        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setLoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription4e()) != null && sTmp.length() != 0)
            doRow.setLoDescription(sTmp);
         if ((sTmp = forma.getStatus4e()) != null && sTmp.length() !=0)
           doRow.setLoStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatOrigenFugaDO doFilter = new CatOrigenFugaDO();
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
        CatOrigenFugaForm forma = (CatOrigenFugaForm)form;
        CatOrigenFugaDO doRow = new CatOrigenFugaDO();

        String sTmp = null;

        if ((sTmp = forma.getId()) != null && sTmp.length() != 0)
            doRow.setLoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription()) != null && sTmp.length() != 0)
            doRow.setLoDescription(sTmp);
        if ((sTmp =forma.getStatus()) != null && sTmp.length() !=0 &&
            !Constants.TODO.equals(sTmp))
            doRow.setLoStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatOrigenFugaDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatOrigenFugaDO();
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
        CatOrigenFugaDO doRow = new CatOrigenFugaDO();
        CatOrigenFugaForm forma = (CatOrigenFugaForm)form;
        doRow.setLoId(Long.parseLong(forma.getId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatOrigenFugaDO doRow = (CatOrigenFugaDO)sourceDO;
        CatOrigenFugaForm forma = (CatOrigenFugaForm)form;
        forma.setId4e("" + doRow.getLoId());
        forma.setDescription4e(doRow.getLoDescription());
        forma.setStatus4e(doRow.getLoStatus());
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("origenfuga.tipoStatus") == null)
            sesion.setAttribute("origenfuga.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("origenfuga.tipoStatusEdit") == null)
            sesion.setAttribute("origenfuga.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}

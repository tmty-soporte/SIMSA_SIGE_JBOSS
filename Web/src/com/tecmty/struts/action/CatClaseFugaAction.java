package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatClaseFugaDO;
import com.tecmty.db.dao.CatClaseFugaDAO;
import com.tecmty.struts.form.CatClaseFugaForm;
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


public class CatClaseFugaAction extends ActionBase {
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
            iRet = CatClaseFugaDAO.insert((CatClaseFugaDO)doRow, conGlobal);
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
                CatClaseFugaDO doRow = new CatClaseFugaDO();
                CatClaseFugaDO doFilter = (CatClaseFugaDO)it.next();
                doRow.setLcStatus(Constants.INACTIV);
                iRet = CatClaseFugaDAO.update(doRow, doFilter, conGlobal);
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
CatClaseFugaDAO.update((CatClaseFugaDO)doRow, (CatClaseFugaDO)doFilter, 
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
                    (DataObject)CatClaseFugaDAO.select((CatClaseFugaDO)doFilter, 
                                                       (CatClaseFugaDO)null, 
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
CatClaseFugaDAO.select((CatClaseFugaDO)doFilter, "lc_description", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatClaseFugaForm forma = (CatClaseFugaForm)form;
        CatClaseFugaDO doRow = new CatClaseFugaDO();


        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setLcId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription4e()) != null && sTmp.length() != 0)
            doRow.setLcDescription(sTmp);
        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0)
            doRow.setLcStatus(forma.getStatus4e());   
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatClaseFugaForm forma = (CatClaseFugaForm)form;
        CatClaseFugaDO doRow = new CatClaseFugaDO();


        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setLcId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription4e()) != null && sTmp.length() != 0)
            doRow.setLcDescription(sTmp);
         if ((sTmp = forma.getStatus4e()) != null && sTmp.length() !=0)
           doRow.setLcStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatClaseFugaDO doFilter = new CatClaseFugaDO();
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
        CatClaseFugaForm forma = (CatClaseFugaForm)form;
        CatClaseFugaDO doRow = new CatClaseFugaDO();

        String sTmp = null;

        if ((sTmp = forma.getId()) != null && sTmp.length() != 0)
            doRow.setLcId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription()) != null && sTmp.length() != 0)
            doRow.setLcDescription(sTmp);
        if ((sTmp =forma.getStatus()) != null && sTmp.length() !=0 &&
            !Constants.TODO.equals(sTmp))
            doRow.setLcStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatClaseFugaDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatClaseFugaDO();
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
        CatClaseFugaDO doRow = new CatClaseFugaDO();
        CatClaseFugaForm forma = (CatClaseFugaForm)form;
        doRow.setLcId(Long.parseLong(forma.getId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatClaseFugaDO doRow = (CatClaseFugaDO)sourceDO;
        CatClaseFugaForm forma = (CatClaseFugaForm)form;
        forma.setId4e("" + doRow.getLcId());
        forma.setDescription4e(doRow.getLcDescription());
        forma.setStatus4e(doRow.getLcStatus());
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("clasefuga.tipoStatus") == null)
            sesion.setAttribute("clasefuga.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("clasefuga.tipoStatusEdit") == null)
            sesion.setAttribute("clasefuga.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}

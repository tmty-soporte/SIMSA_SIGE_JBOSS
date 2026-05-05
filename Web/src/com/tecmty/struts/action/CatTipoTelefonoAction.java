package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatTipoTelefonoDO;
import com.tecmty.db.dao.CatTipoTelefonoDAO;
import com.tecmty.struts.form.CatTipoTelefonoForm;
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


public class CatTipoTelefonoAction extends ActionBase {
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
            iRet = CatTipoTelefonoDAO.insert((CatTipoTelefonoDO)doRow, conGlobal);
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
                CatTipoTelefonoDO doRow = new CatTipoTelefonoDO();
                CatTipoTelefonoDO doFilter = (CatTipoTelefonoDO)it.next();
                doRow.setPtStatus(Constants.INACTIV);
                iRet = CatTipoTelefonoDAO.update(doRow, doFilter, conGlobal);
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
CatTipoTelefonoDAO.update((CatTipoTelefonoDO)doRow, (CatTipoTelefonoDO)doFilter, 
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
                    (DataObject)CatTipoTelefonoDAO.select((CatTipoTelefonoDO)doFilter, 
                                                       (CatTipoTelefonoDO)null, 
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
CatTipoTelefonoDAO.select((CatTipoTelefonoDO)doFilter, "pt_description", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatTipoTelefonoForm forma = (CatTipoTelefonoForm)form;
        CatTipoTelefonoDO doRow = new CatTipoTelefonoDO();


        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setPtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription4e()) != null && sTmp.length() != 0)
            doRow.setPtDescription(sTmp);
           doRow.setPtStatus(Constants.ACTIV);   
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatTipoTelefonoForm forma = (CatTipoTelefonoForm)form;
        CatTipoTelefonoDO doRow = new CatTipoTelefonoDO();


        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setPtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription4e()) != null && sTmp.length() != 0)
            doRow.setPtDescription(sTmp);
         if ((sTmp = forma.getStatus4e()) != null && sTmp.length() !=0)
           doRow.setPtStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatTipoTelefonoDO doFilter = new CatTipoTelefonoDO();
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
        CatTipoTelefonoForm forma = (CatTipoTelefonoForm)form;
        CatTipoTelefonoDO doRow = new CatTipoTelefonoDO();

        String sTmp = null;

        if ((sTmp = forma.getId()) != null && sTmp.length() != 0)
            doRow.setPtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription()) != null && sTmp.length() != 0)
            doRow.setPtDescription(sTmp);
        if ((sTmp =forma.getStatus()) != null && sTmp.length() !=0 &&
            !Constants.TODO.equals(sTmp))
            doRow.setPtStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatTipoTelefonoDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatTipoTelefonoDO();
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
        CatTipoTelefonoDO doRow = new CatTipoTelefonoDO();
        CatTipoTelefonoForm forma = (CatTipoTelefonoForm)form;
        doRow.setPtId(Long.parseLong(forma.getId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatTipoTelefonoDO doRow = (CatTipoTelefonoDO)sourceDO;
        CatTipoTelefonoForm forma = (CatTipoTelefonoForm)form;
        forma.setId4e("" + doRow.getPtId());
        forma.setDescription4e(doRow.getPtDescription());
        forma.setStatus4e(doRow.getPtStatus());
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("tipotelefonoF.tipoStatus") == null)
            sesion.setAttribute("tipotelefono.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("tipotelefono.tipoStatusEdit") == null)
            sesion.setAttribute("tipotelefono.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}

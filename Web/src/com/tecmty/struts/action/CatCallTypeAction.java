package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCallTypeDO;
import com.tecmty.db.dao.CatCallTypeDAO;
import com.tecmty.struts.form.CatCallTypeForm;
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


public class CatCallTypeAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        CatCallTypeForm cCallTypeForm = (CatCallTypeForm) forma;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        
        if(forma.getAxn() == null){
            cCallTypeForm.setDescription("");
            cCallTypeForm.setStatus("-1");
        }
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatCallTypeDAO.insert((CatCallTypeDO)doRow, conGlobal);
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
                CatCallTypeDO doRow = new CatCallTypeDO();
                CatCallTypeDO doFilter = (CatCallTypeDO)it.next();
                doRow.setCtStatus("INACTIVO");
                iRet = CatCallTypeDAO.update(doRow, doFilter, conGlobal);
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
            iRet = CatCallTypeDAO.update((CatCallTypeDO)doRow, (CatCallTypeDO)doFilter, 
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
                    (DataObject)CatCallTypeDAO.select((CatCallTypeDO)doFilter, 
                                                       (CatCallTypeDO)null, 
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
            lRet = CatCallTypeDAO.select((CatCallTypeDO)doFilter, "ct_description", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatCallTypeForm forma = (CatCallTypeForm)form;
        CatCallTypeDO doRow = new CatCallTypeDO();


        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setCtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription4e()) != null && sTmp.length() != 0)
            doRow.setCtDescription(sTmp);
        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0)
           doRow.setCtStatus(sTmp);
            //doRow.setCtStatus(Constants.ACTIV);
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatCallTypeForm forma = (CatCallTypeForm)form;
        CatCallTypeDO doRow = new CatCallTypeDO();


        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setCtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription4e()) != null && sTmp.length() != 0)
            doRow.setCtDescription(sTmp);
        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0)
           doRow.setCtStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatCallTypeDO doFilter = new CatCallTypeDO();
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
        CatCallTypeForm forma = (CatCallTypeForm)form;
        CatCallTypeDO doRow = new CatCallTypeDO();

        String sTmp = null;

        if ((sTmp = forma.getId()) != null && sTmp.length() != 0)
            doRow.setCtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription()) != null && sTmp.length() != 0)
            doRow.setCtDescription(sTmp);
        if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setCtStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatCallTypeDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatCallTypeDO();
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
        CatCallTypeDO doRow = new CatCallTypeDO();
        CatCallTypeForm forma = (CatCallTypeForm)form;
        doRow.setCtId(Long.parseLong(forma.getId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatCallTypeDO doRow = (CatCallTypeDO)sourceDO;
        CatCallTypeForm forma = (CatCallTypeForm)form;
        forma.setId4e("" + doRow.getCtId());
        forma.setDescription4e(doRow.getCtDescription());
        forma.setStatus4e(doRow.getCtStatus());
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("tipollamada.tipoStatus") == null)
            sesion.setAttribute("tipollamada.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("tipollamada.tipoStatusEdit") == null)
            sesion.setAttribute("tipollamada.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }
}

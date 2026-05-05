package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatAlmacenesDO;
import com.tecmty.db.dao.CatAlmacenesDAO;
import com.tecmty.struts.form.CatAlmacenesForm;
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


public class CatAlmacenesAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatAlmacenesAction.class);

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
            iRet = CatAlmacenesDAO.insert((CatAlmacenesDO)doRow, conGlobal);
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
                CatAlmacenesDO doRow = new CatAlmacenesDO();
                CatAlmacenesDO doFilter = (CatAlmacenesDO)it.next();
                doRow.setWrhStatus("INACTIVO");
                iRet = CatAlmacenesDAO.update(doRow, doFilter, conGlobal);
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
CatAlmacenesDAO.update((CatAlmacenesDO)doRow, (CatAlmacenesDO)doFilter, 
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
                    (DataObject)CatAlmacenesDAO.select((CatAlmacenesDO)doFilter, 
                                                       (CatAlmacenesDO)null, 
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
            CatAlmacenesDO doOrder = new CatAlmacenesDO();
            doOrder.setWrhDescription("");
            lRet = 
CatAlmacenesDAO.select((CatAlmacenesDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatAlmacenesForm forma = (CatAlmacenesForm)form;
        CatAlmacenesDO doRow = new CatAlmacenesDO();

        String sTmp = null;
        if ((sTmp = forma.getWrhId4e()) != null && sTmp.length() != 0)
            doRow.setWrhId(Long.parseLong(sTmp));
        if ((sTmp = forma.getWrhDescription4e()) != null && sTmp.length() != 0)
            doRow.setWrhDescription(sTmp);
        if ((sTmp = forma.getWrhStatus4e()) != null && sTmp.length() != 0)
            doRow.setWrhStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatAlmacenesDO doFilter = new CatAlmacenesDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            //doFilter.setClnId(Long.parseLong(ids[i])); Esta linea se omitió
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatAlmacenesForm forma = (CatAlmacenesForm)form;
        CatAlmacenesDO doRow = new CatAlmacenesDO();

        String sTmp = null;
        if ((sTmp = forma.getWrhId4e()) != null && sTmp.length() != 0)
            doRow.setWrhId(Long.parseLong(sTmp));
        if ((sTmp = forma.getWrhDescription4e()) != null && sTmp.length() != 0)
            doRow.setWrhDescription(sTmp);
        if ((sTmp = forma.getWrhStatus4e()) != null && sTmp.length() != 0)
            doRow.setWrhStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatAlmacenesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatAlmacenesDO();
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
        CatAlmacenesDO doRow = new CatAlmacenesDO();
        CatAlmacenesForm forma = (CatAlmacenesForm)form;
        doRow.setWrhId(Long.parseLong(forma.getWrhId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatAlmacenesDO doRow = (CatAlmacenesDO)sourceDO;
        CatAlmacenesForm forma = (CatAlmacenesForm)form;
        forma.setWrhId4e("" + doRow.getWrhId());
        forma.setWrhDescription4e(doRow.getWrhDescription());
        forma.setWrhStatus4e(doRow.getWrhStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("almacenes.tipoStatus") == null)
            sesion.setAttribute("almacenes.tipoStatus", 
                                Constants.getEstadosTACIN());
        if (sesion.getAttribute("almacenes.tipoStatusEdit") == null)
            sesion.setAttribute("almacenes.tipoStatusEdit", 
                                Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatAlmacenesForm forma = (CatAlmacenesForm)form;
        CatAlmacenesDO doRow = new CatAlmacenesDO();

        String sTmp = null;
        if ((sTmp = forma.getWrhId()) != null && sTmp.length() != 0)
            doRow.setWrhId(Long.parseLong(sTmp));
        if ((sTmp = forma.getWrhDescription()) != null && sTmp.length() != 0)
            doRow.setWrhDescription(sTmp);
        if ((sTmp = forma.getWrhStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setWrhStatus(sTmp);
        return doRow;
    }
}

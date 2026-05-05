package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatActionDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.dao.CatActionDAO;
import com.tecmty.struts.form.CatAccionesForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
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


public class CatAccionesAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatAccionesAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }

        FormBase forma = (FormBase)form;
        if (forma.getAxn() == null || forma.getAxn().equals("")) {
            CatAccionesForm formAcciones = (CatAccionesForm)forma;
            formAcciones.setCactDescription("");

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
            iRet = CatActionDAO.insert((CatActionDO)doRow, conGlobal);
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
                CatActionDO doRow = new CatActionDO();
                CatActionDO doFilter = (CatActionDO)it.next();
                iRet = CatActionDAO.update(doRow, doFilter, conGlobal);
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
CatActionDAO.update((CatActionDO)doRow, (CatActionDO)doFilter, conGlobal);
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
                    (DataObject)CatActionDAO.select((CatActionDO)doFilter, (CatActionDO)null, 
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
            CatActionDO doOrder = new CatActionDO();
            doOrder.setCactSort(0);
            doOrder.setCactStatus("");
            lRet = CatActionDAO.select((CatActionDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatAccionesForm forma = (CatAccionesForm)form;
        CatActionDO doRow = new CatActionDO();

        String sTmp = null;
        try {
            if ((sTmp = forma.getCactSort4e()) != null && sTmp.length() != 0 && 
                !sTmp.equals("0")) {
                List lParams = new ArrayList();
                lParams.add(new Long(Long.parseLong(sTmp)));

                DataAccessObject.executeUpdate("UPDATE CAT_ACTION SET CACT_SORT = CACT_SORT + 1 WHERE CACT_SORT >= ?", 
                                               lParams, null, 
                                               new ConnectorVO());
                doRow.setCactSort(Long.parseLong(sTmp));

            } else {
                long sort = 0;

                List lTmp = 
                    DataAccessObject.select("SELECT MAX (CACT_SORT) CACT_SORT FROM CAT_ACTION WHERE CACT_STATUS = 'ACTIVO'", 
                                            null, new ConnectorVO());

                if (lTmp.size() > 0)
                    sort = 
((Double)((HashMap)lTmp.get(0)).get("CACT_SORT")).longValue();

                doRow.setCactSort(sort + 1);
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if ((sTmp = forma.getCactDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setCactDescription(sTmp);
        doRow.setCactStatus(Constants.ACTIV);

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatActionDO doFilter = new CatActionDO();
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
        CatAccionesForm forma = (CatAccionesForm)form;
        CatActionDO doRow = new CatActionDO();

        String sTmp = null;
        if ((sTmp = forma.getCactId4e()) != null && sTmp.length() != 0)
            doRow.setCactId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCactDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setCactDescription(sTmp);
        if ((sTmp = forma.getCactStatus4e()) != null && sTmp.length() != 0)
            doRow.setCactStatus(sTmp);
        if ((sTmp = forma.getCactSort4e()) != null && sTmp.length() != 0)
            doRow.setCactSort(Long.parseLong(sTmp));
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatActionDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatActionDO();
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
        CatActionDO doRow = new CatActionDO();
        CatAccionesForm forma = (CatAccionesForm)form;
        doRow.setCactId(Long.parseLong(forma.getCactId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatActionDO doRow = (CatActionDO)sourceDO;
        CatAccionesForm forma = (CatAccionesForm)form;
        forma.setCactId4e(Long.toString(doRow.getCactId()));
        forma.setCactDescription4e(doRow.getCactDescription());
        forma.setCactSort4e(Long.toString(doRow.getCactSort()));
        forma.setCactStatus4e(doRow.getCactStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            CatAccionesForm forma = (CatAccionesForm)form;
            String axn = forma.getAxn();
            List lRet = new ArrayList();
            if (!"popup.edit".equals(axn)) {
                CatActionDO doOrder = new CatActionDO();
                doOrder.setCactSort(0);
                List lTmp = 
                    CatActionDAO.select((CatActionDO)null, doOrder, null);
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    CatActionDO doTmp = (CatActionDO)i.next();
                    ComboBean cb = 
                        new ComboBean(Long.toString(doTmp.getCactSort()), 
                                      Long.toString(doTmp.getCactSort()));
                    lRet.add(cb);
                }
                ComboBean cb = new ComboBean("0", "ULTIMO");
                lRet.add(0, cb);
                request.setAttribute("ordenCronologico", (Object)lRet);
            }
            if ("popup.insert".equals(axn) || "popup.edit".equals(axn)) {
                if (sesion.getAttribute("catActionEdicion.tipoStatus") == 
                    null) {
                    sesion.setAttribute("catActionEdicion.tipoStatus", 
                                        Constants.getEstadosACIN());
                }
            }

            else {
                if (sesion.getAttribute("catAction.tipoStatus") == null) {
                    sesion.setAttribute("catAction.tipoStatus", 
                                        Constants.getEstadosTACIN());
                }
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatAccionesForm forma = (CatAccionesForm)form;
        CatActionDO doRow = new CatActionDO();

        String sTmp = null;
        if ((sTmp = forma.getCactId()) != null && sTmp.length() != 0)
            doRow.setCactId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCactDescription()) != null && sTmp.length() != 0)
            doRow.setCactDescription(sTmp);
        if ((sTmp = forma.getCactStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setCactStatus(sTmp);

        return doRow;
    }
}

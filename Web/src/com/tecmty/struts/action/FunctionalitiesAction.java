package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.FunctionalitiesDO;
import com.tecmty.db.bean.ScreensDO;
import com.tecmty.db.dao.FunctionalitiesDAO;
import com.tecmty.db.dao.ScreensDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.FunctionalitiesForm;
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


public class FunctionalitiesAction extends ActionBase {
    private static Log log = LogFactory.getLog(FunctionalitiesAction.class);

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
            iRet = 
FunctionalitiesDAO.insert((FunctionalitiesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = FunctionalitiesDAO.deleteMany(doList, conGlobal);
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
FunctionalitiesDAO.update((FunctionalitiesDO)doRow, (FunctionalitiesDO)doFilter, 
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
                    (DataObject)FunctionalitiesDAO.select((FunctionalitiesDO)doFilter, 
                                                          (FunctionalitiesDO)null, 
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
FunctionalitiesDAO.getFunctionalitiesVO(doFilter, "SCR_NAME,FUN_NAME");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        FunctionalitiesForm forma = (FunctionalitiesForm)form;
        FunctionalitiesDO doRow = new FunctionalitiesDO();
        String sTmp = null;
        if ((sTmp = forma.getPanId4e()) != null && sTmp.length() != 0)
            doRow.setScrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFunId4e()) != null && sTmp.length() != 0)
            doRow.setFunId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFunName4e()) != null && sTmp.length() != 0)
            doRow.setFunName(sTmp);
        if ((sTmp = forma.getFunStatus4e()) != null && sTmp.length() != 0)
            doRow.setFunStatus(sTmp);


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        FunctionalitiesForm forma = (FunctionalitiesForm)form;
        FunctionalitiesDO doRow = new FunctionalitiesDO();
        String sTmp = null;
        if ((sTmp = forma.getPanId4e()) != null && sTmp.length() != 0)
            doRow.setScrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFunId4e()) != null && sTmp.length() != 0)
            doRow.setFunId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFunName4e()) != null && sTmp.length() != 0)
            doRow.setFunName(sTmp);
        if ((sTmp = forma.getFunStatus4e()) != null && sTmp.length() != 0)
            doRow.setFunStatus(sTmp);


        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            FunctionalitiesDO doFilter = new FunctionalitiesDO();
            try {
                System.out.println(ids[i]);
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
        FunctionalitiesForm forma = (FunctionalitiesForm)form;
        FunctionalitiesDO doRow = new FunctionalitiesDO();

        String sTmp = null;
        if ((sTmp = forma.getPanId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setScrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFunId()) != null && sTmp.length() != 0)
            doRow.setFunId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFunName()) != null && sTmp.length() != 0)
            doRow.setFunName(sTmp);
        if ((sTmp = forma.getFunStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setFunStatus(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        FunctionalitiesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new FunctionalitiesDO();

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
        FunctionalitiesDO doRow = new FunctionalitiesDO();
        FunctionalitiesForm forma = (FunctionalitiesForm)form;
        doRow.setFunId(Long.parseLong(forma.getFunId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        FunctionalitiesDO doRow = (FunctionalitiesDO)sourceDO;
        FunctionalitiesForm forma = (FunctionalitiesForm)form;
        forma.setPanId4e("" + doRow.getScrId());
        forma.setFunId4e("" + doRow.getFunId());
        forma.setFunName4e(doRow.getFunName());
        forma.setFunStatus4e(doRow.getFunStatus());

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            FunctionalitiesForm forma = (FunctionalitiesForm)form;
            String axn = forma.getAxn();
            if ("popup.insert".equals(axn) || "popup.edit".equals(axn)) {
                if (sesion.getAttribute("pantallasEdicion.PANID") == null) {
                    ScreensDO doOrder = new ScreensDO();
                    doOrder.setScrName("");
                    List lTmp = 
                        ScreensDAO.select((ScreensDO)null, doOrder, null);
                    sesion.setAttribute("pantallasEdicion.PANID", lTmp);
                }
                if (sesion.getAttribute("functionalitiesEdicion.tipoStatus") == 
                    null) {
                    sesion.setAttribute("functionalitiesEdicion.tipoStatus", 
                                        Constants.getEstadosACIN());
                }
            }

            else {
                if (sesion.getAttribute("pantallas.PANID") == null) {
                    ScreensDO doOrder = new ScreensDO();
                    doOrder.setScrName("");
                    List lTmp = 
                        ScreensDAO.select((ScreensDO)null, doOrder, null);
                    ScreensDO dotmp = new ScreensDO();
                    dotmp.setScrId(-1);
                    dotmp.setScrName("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("pantallas.PANID", lTmp);
                }
                if (sesion.getAttribute("functionalities.tipoStatus") == 
                    null) {
                    sesion.setAttribute("functionalities.tipoStatus", 
                                        Constants.getEstadosTACIN());
                }
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}

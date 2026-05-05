package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatGirosDO;
import com.tecmty.db.bean.CatTarifasDO;
import com.tecmty.db.dao.CatGirosDAO;
import com.tecmty.db.dao.CatTarifasDAO;
import com.tecmty.struts.form.CatGirosForm;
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


public class CatGirosAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatGirosAction.class);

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
            iRet = CatGirosDAO.insert((CatGirosDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatGirosDAO.deleteMany(doList, conGlobal);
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
CatGirosDAO.update((CatGirosDO)doRow, (CatGirosDO)doFilter, conGlobal);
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
                    (DataObject)CatGirosDAO.select((CatGirosDO)doFilter, (CatGirosDO)null, 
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
CatGirosDAO.getCatGirosVO(doFilter, "RTE_DESCRIPTION,IND_DESCRIPTION");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatGirosForm forma = (CatGirosForm)form;
        CatGirosDO doRow = new CatGirosDO();
        String sTmp = null;
        if ((sTmp = forma.getTrfId4e()) != null && sTmp.length() != 0)
            doRow.setRteId(Long.parseLong(sTmp));
        if ((sTmp = forma.getGirId4e()) != null && sTmp.length() != 0)
            doRow.setIndId(Long.parseLong(sTmp));
        if ((sTmp = forma.getGirDescription4e()) != null && sTmp.length() != 0)
            doRow.setIndDescription(sTmp);
        if ((sTmp = forma.getGirStatus4e()) != null && sTmp.length() != 0)
            doRow.setIndStatus(sTmp);


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatGirosForm forma = (CatGirosForm)form;
        CatGirosDO doRow = new CatGirosDO();
        String sTmp = null;
        if ((sTmp = forma.getTrfId4e()) != null && sTmp.length() != 0)
            doRow.setRteId(Long.parseLong(sTmp));
        if ((sTmp = forma.getGirId4e()) != null && sTmp.length() != 0)
            doRow.setIndId(Long.parseLong(sTmp));
        if ((sTmp = forma.getGirDescription4e()) != null && sTmp.length() != 0)
            doRow.setIndDescription(sTmp);
        if ((sTmp = forma.getGirStatus4e()) != null && sTmp.length() != 0)
            doRow.setIndStatus(sTmp);


        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatGirosDO doFilter = new CatGirosDO();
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
        CatGirosForm forma = (CatGirosForm)form;
        CatGirosDO doRow = new CatGirosDO();

        String sTmp = null;
        if ((sTmp = forma.getTrfId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRteId(Long.parseLong(sTmp));
        if ((sTmp = forma.getGirId()) != null && sTmp.length() != 0)
            doRow.setIndId(Long.parseLong(sTmp));
        if ((sTmp = forma.getGirDescription()) != null && sTmp.length() != 0)
            doRow.setIndDescription(sTmp);
        if ((sTmp = forma.getGirStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setIndStatus(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatGirosDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatGirosDO();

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
        CatGirosDO doRow = new CatGirosDO();
        CatGirosForm forma = (CatGirosForm)form;
        doRow.setIndId(Long.parseLong(forma.getGirId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatGirosDO doRow = (CatGirosDO)sourceDO;
        CatGirosForm forma = (CatGirosForm)form;
        forma.setTrfId4e("" + doRow.getRteId());
        forma.setGirId4e("" + doRow.getIndId());
        forma.setGirDescription4e(doRow.getIndDescription());
        forma.setGirStatus4e(doRow.getIndStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            CatGirosForm forma = (CatGirosForm)form;
            String axn = forma.getAxn();
            if ("popup.insert".equals(axn) || "popup.edit".equals(axn)) {
                if (sesion.getAttribute("tarifasEdicion.TRFID") == null) {
                    CatTarifasDO doOrder = new CatTarifasDO();
                    doOrder.setRteDescription("");
                    List lTmp = 
                        CatTarifasDAO.select((CatTarifasDO)null, doOrder, 
                                             null);
                    sesion.setAttribute("tarifasEdicion.TRFID", lTmp);
                }
                if (sesion.getAttribute("catgirosEdicion.tipoStatus") == 
                    null) {
                    sesion.setAttribute("catgirosEdicion.tipoStatus", 
                                        Constants.getEstadosACIN());
                }

            }

            else {

                if (sesion.getAttribute("tarifas.TRFID") == null) {
                    CatTarifasDO doOrder = new CatTarifasDO();
                    doOrder.setRteDescription("");
                    List lTmp = 
                        CatTarifasDAO.select((CatTarifasDO)null, doOrder, 
                                             null);
                    CatTarifasDO dotmp = new CatTarifasDO();
                    dotmp.setRteId(-1);
                    dotmp.setRteDescription("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("tarifas.TRFID", lTmp);
                }
                if (sesion.getAttribute("catgiros.tipoStatus") == null) {
                    sesion.setAttribute("catgiros.tipoStatus", 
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

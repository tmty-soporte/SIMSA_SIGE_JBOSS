package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatMeterPriceDO;
import com.tecmty.db.bean.CatMeterTypesDO;
import com.tecmty.db.dao.CatConceptsDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatMeterPriceDAO;
import com.tecmty.db.dao.CatMeterTypesDAO;
import com.tecmty.struts.form.CatMeterPriceForm;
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


public class CatMeterPriceAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response,
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        CatMeterPriceForm formas = (CatMeterPriceForm)form;
        FormBase forma = (FormBase)form;

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        if ("add".equals(forma.getAxn())) {
            try {
                insert(buildRowForInsert(formas, request), null);

            }

            catch (SCAException e) {
                if (e.getMessage().indexOf("ORA-00001") != -1) {
                    request.setAttribute("errorInsercion", 
                                         "Existe un registro con esos datos.");
                    formas.setConId4e("-1");
                    formas.setDmtId4e("-1");
                    formas.setMtypId4e("-1");
                } else {
                    throw new SCAException(e);
                }
            }
            List regs = find(buildFilterForFind(forma, request), null);
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
        }
        if ("actu".equals(forma.getAxn())) {
            try {
                update(buildRowForUpdate(formas, request),buildFilterForUpdate(formas,request),null);
            }

            catch (SCAException e) {
                if (e.getMessage().indexOf("ORA-00001") != -1) {
                    request.setAttribute("errorActualizacion", 
                                         "Impsoble hacer la edicion, existe un registro con esos datos.");
                    formas.setConId4e("-1");
                    formas.setDmtId4e("-1");
                    formas.setMtypId4e("-1");
                } else {
                    throw new SCAException(e);
                }
            }
            formas.reset(mapping,request);
            List regs = find(buildFilterForFind(forma, request), null);
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
        }

        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatMeterPriceDAO.insert((CatMeterPriceDO)doRow, conGlobal);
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
                CatMeterPriceDO doFilter = (CatMeterPriceDO)it.next();
                iRet = CatMeterPriceDAO.delete(doFilter, conGlobal);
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
CatMeterPriceDAO.update((CatMeterPriceDO)doRow, (CatMeterPriceDO)doFilter, 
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
                    (DataObject)CatMeterPriceDAO.select((CatMeterPriceDO)doFilter, 
                                                        (CatMeterPriceDO)null, 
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
CatMeterPriceDAO.getCmpDescription((CatMeterPriceDO)doFilter, "cmp.con_id");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatMeterPriceForm forma = (CatMeterPriceForm)form;
        CatMeterPriceDO doRow = new CatMeterPriceDO();


        String sTmp = null;
        if ((sTmp = forma.getConId4e()) != null && sTmp.length() != 0)
            doRow.setConId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId4e()) != null && sTmp.length() != 0)
            doRow.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypId4e()) != null && sTmp.length() != 0)
            doRow.setMtypId(Long.parseLong(sTmp));


        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatMeterPriceForm forma = (CatMeterPriceForm)form;
        CatMeterPriceDO doRow = new CatMeterPriceDO();


        String sTmp = null;
        if ((sTmp = forma.getConId4e()) != null && sTmp.length() != 0)
            doRow.setConId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypId4e()) != null && sTmp.length() != 0)
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId4e()) != null && sTmp.length() != 0)
            doRow.setDmtId(Long.parseLong(sTmp));
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatMeterPriceDO doFilter = new CatMeterPriceDO();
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
        CatMeterPriceForm forma = (CatMeterPriceForm)form;
        CatMeterPriceDO doRow = new CatMeterPriceDO();

        String sTmp = null;

        if ((sTmp = forma.getConId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setConId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtypId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setDmtId(Long.parseLong(sTmp));
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatMeterPriceDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatMeterPriceDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        request.setAttribute("edit.meterPrice", "edit.meterPrice");
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatMeterPriceDO doRow = new CatMeterPriceDO();
        CatMeterPriceForm forma = (CatMeterPriceForm)form;
        doRow.setConId(Long.parseLong(forma.getConId()));
        doRow.setMtypId(Long.parseLong(forma.getMtypId()));
        doRow.setDmtId(Long.parseLong(forma.getDmtId()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatMeterPriceDO doRow = (CatMeterPriceDO)sourceDO;
        CatMeterPriceForm forma = (CatMeterPriceForm)form;
        forma.setConId(Long.toString(doRow.getConId()));
        forma.setMtypId(Long.toString(doRow.getMtypId()));
        forma.setDmtId(Long.toString(doRow.getDmtId()));
        forma.setConId4e("" + doRow.getConId());
        forma.setMtypId4e("" + doRow.getMtypId());
        forma.setDmtId4e("" + doRow.getDmtId());
    }


    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        try {

            if (sesion.getAttribute("dmtId.FIND") == null) {
                CatDiameterDO soOrder = new CatDiameterDO();
                soOrder.setDmtId(0);
                CatDiameterDO doFilter = new CatDiameterDO();
                doFilter.setDmtStatus(Constants.ACTIV);
                List lTmp = 
                    CatDiameterDAO.select((CatDiameterDO)doFilter, soOrder, 
                                          null);

                CatDiameterDO doTmp = new CatDiameterDO();
                doTmp.setDmtId(-1);
                doTmp.setDmtDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("dmtId.FIND", (Object)lTmp);
            }

            if (sesion.getAttribute("mtypId.FIND") == null) {
                CatMeterTypesDO soOrder = new CatMeterTypesDO();
                soOrder.setMtypId(0);
                CatMeterTypesDO doFilter = new CatMeterTypesDO();
                List lTmp = 
                    CatMeterTypesDAO.select((CatMeterTypesDO)doFilter, soOrder, 
                                            null);

                CatMeterTypesDO doTmp = new CatMeterTypesDO();
                doTmp.setMtypId(-1);
                doTmp.setMtypDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("mtypId.FIND", (Object)lTmp);
            }
            if (sesion.getAttribute("conId.FIND") == null) {
                CatConceptsDO soOrder = new CatConceptsDO();
                soOrder.setConId(0);
                CatConceptsDO doFilter = new CatConceptsDO();
                doFilter.setConStatus(Constants.ACTIV);
                doFilter.setConType(Constants.CON_TYPE_PRODUCT);
                List lTmp = 
                    CatConceptsDAO.select((CatConceptsDO)doFilter, soOrder, 
                                          null);

                CatConceptsDO doTmp = new CatConceptsDO();
                doTmp.setConId(-1);
                doTmp.setConDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("conId.FIND", (Object)lTmp);
            }

            if (sesion.getAttribute("dmtId.EDIT") == null) {
                CatDiameterDO soOrder = new CatDiameterDO();
                soOrder.setDmtId(0);
                CatDiameterDO doFilter = new CatDiameterDO();
                doFilter.setDmtStatus(Constants.ACTIV);
                List lTmp = 
                    CatDiameterDAO.select((CatDiameterDO)doFilter, soOrder, 
                                          null);
                sesion.setAttribute("dmtId.EDIT", (Object)lTmp);
            }

            if (sesion.getAttribute("mtypId.EDIT") == null) {
                CatMeterTypesDO soOrder = new CatMeterTypesDO();
                soOrder.setMtypId(0);
                CatMeterTypesDO doFilter = new CatMeterTypesDO();
                List lTmp = 
                    CatMeterTypesDAO.select((CatMeterTypesDO)doFilter, soOrder, 
                                            null);
                sesion.setAttribute("mtypId.EDIT", (Object)lTmp);
            }
            if (sesion.getAttribute("conId.EDIT") == null) {
                CatConceptsDO soOrder = new CatConceptsDO();
                soOrder.setConId(0);
                CatConceptsDO doFilter = new CatConceptsDO();
                doFilter.setConStatus(Constants.ACTIV);
                doFilter.setConType(Constants.CON_TYPE_PRODUCT);
                List lTmp = 
                    CatConceptsDAO.select((CatConceptsDO)doFilter, soOrder, 
                                          null);
                sesion.setAttribute("conId.EDIT", (Object)lTmp);
            }

        } catch (SQLException e) {
            log.error("error al cargar los combos: " + e.getMessage());
        }
    }

}

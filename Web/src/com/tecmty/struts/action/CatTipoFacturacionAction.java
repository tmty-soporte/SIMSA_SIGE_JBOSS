package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatActionDO;
import com.tecmty.db.bean.CatMetersBrandsDO;
import com.tecmty.db.bean.CatTipoFacturacionDO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.dao.CatActionDAO;
import com.tecmty.db.dao.CatGirosDAO;
import com.tecmty.db.dao.CatMetersBrandDAO;
import com.tecmty.db.dao.CatTipoFacturacionDAO;
import com.tecmty.db.dao.LotesDAO;
import com.tecmty.struts.form.CatAccionesForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.CatTipoFacturacionForm;
import com.tecmty.struts.form.LotesForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

public class CatTipoFacturacionAction extends ActionBase{
    private static Log log = LogFactory.getLog(CatTipoFacturacionAction.class);
    
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException{
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        return sRet;
    }
    
    protected void do2form4edit(DataObject sourceDO, FormBase form){
        CatTipoFacturacionDO doRow = (CatTipoFacturacionDO)sourceDO;
        CatTipoFacturacionForm forma = (CatTipoFacturacionForm)form;
        forma.setBillingTypeId4e(Long.toString(doRow.getBillingTypeId()));
        forma.setBillingTypeDescription4e(doRow.getBillingTypeDescription());
        forma.setBillingTypeStatus4e(doRow.getBillingTypeStatus());
    }
    
    protected DataObject edit(DataObject doFilter, Connection conGlobal) throws SCAException{
        DataObject doRet = null;
        try {
            doRet = (DataObject)CatTipoFacturacionDAO.select((CatTipoFacturacionDO)doFilter, (CatTipoFacturacionDO)null,conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);  
        }
        return doRet;
    }
    protected DataObject buildRowForEdit(FormBase form,HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatTipoFacturacionDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatTipoFacturacionDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }
    /*private int insertFacturacion(DataObject doRow, Connection conGlobal,HttpServletRequest request) throws SCAException {
        
        int iRet = 0;
        try {
            iRet = CatTipoFacturacionDAO.insert((CatTipoFacturacionDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }*/
    protected int insert(DataObject doRow,Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatTipoFacturacionDAO.insert((CatTipoFacturacionDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }
    
    protected DataObject buildRowForInsert(FormBase form,HttpServletRequest request) {
        CatTipoFacturacionForm forma = (CatTipoFacturacionForm)form;
        CatTipoFacturacionDO doRow = new CatTipoFacturacionDO();

        if(stringValidate(forma.getBillingTypeDescription4e())){
            doRow.setBillingTypeDescription(forma.getBillingTypeDescription4e());
        }
        if(stringValidate(forma.getBillingTypeStatus4e())){
            doRow.setBillingTypeStatus(forma.getBillingTypeStatus4e());
        }
        return doRow;
    }
    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatTipoFacturacionDAO.update((CatTipoFacturacionDO)doRow, (CatTipoFacturacionDO)doFilter, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatTipoFacturacionForm forma = (CatTipoFacturacionForm)form;
        CatTipoFacturacionDO doRow = new CatTipoFacturacionDO();

        if(stringValidate(forma.getBillingTypeDescription4e())){
            doRow.setBillingTypeDescription(forma.getBillingTypeDescription4e());
        }
        if(stringValidate(forma.getBillingTypeStatus4e())){
            doRow.setBillingTypeStatus(forma.getBillingTypeStatus4e());
        }

        return doRow;
    }
    protected DataObject buildFilterForUpdate(FormBase form,HttpServletRequest request) throws SCAException {
        
        CatTipoFacturacionDO doRow = new CatTipoFacturacionDO();
        CatTipoFacturacionForm forma = (CatTipoFacturacionForm)form;
        doRow.setBillingTypeId(Long.parseLong(forma.getBillingTypeId4e())); 
        
        return doRow;
    }
    protected int deleteMany(List doList,Connection conGlobal) throws SCAException {
        int iRet = 0;
        /**Eliminar de la base de datos*/
        /*try {
            iRet = CatTipoFacturacionDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }*/
        /**El campo de Estado cambia a "INACTIVO"*/
         try {
             for (Iterator it = doList.iterator(); it.hasNext(); ) {
                 CatTipoFacturacionDO doRow = new CatTipoFacturacionDO();
                 CatTipoFacturacionDO doFilter = (CatTipoFacturacionDO)it.next();
                 doRow.setBillingTypeStatus("INACTIVO");
                 iRet = CatTipoFacturacionDAO.update(doRow, doFilter, conGlobal);
             }
         } catch (SQLException e) {
             throw new SCAException(e);
         }
        return iRet;
    }
    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatTipoFacturacionDO doFilter = new CatTipoFacturacionDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }
    protected List find(DataObject doFilter,Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            CatTipoFacturacionDO doOrder = new CatTipoFacturacionDO();
            doOrder.setBillingTypeDescription("");
            lRet = CatTipoFacturacionDAO.select((CatTipoFacturacionDO)doFilter,doOrder,null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        CatTipoFacturacionForm forma = (CatTipoFacturacionForm)form;
        CatTipoFacturacionDO doRow = new CatTipoFacturacionDO();

        if(stringValidate(forma.getBillingTypeDescription())){
            doRow.setBillingTypeDescription(forma.getBillingTypeDescription());
        }
        if(stringValidate(forma.getBillingTypeStatus())){
            doRow.setBillingTypeStatus(forma.getBillingTypeStatus());
        }
            
        return doRow;
    }
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("CatTipoFacturacion.tipoStatus.edit") == null) {
            sesion.setAttribute("CatTipoFacturacion.tipoStatus.edit",Constants.getEstadosACIN());
        }
        if (sesion.getAttribute("CatTipoFacturacion.tipoStatus.find") == null) {
            sesion.setAttribute("CatTipoFacturacion.tipoStatus.find",Constants.getEstadosTACIN());
        }
    }
    
    private boolean stringValidate(String string){
        if(string != null && string.length() != 0 && !string.equals("-1") && !string.trim().equals(""))
            return true;
        else
            return false;
    }
}

package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatPayTypeDO;
import com.tecmty.db.dao.CatPayTypeDAO;
import com.tecmty.struts.form.CatPayTypeForm;
import com.tecmty.struts.form.FormBase;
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

public class CatPayTypeAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatPayTypeAction.class);

 
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
       HttpSession sesion = request.getSession();

      
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());

        }
        
        FormBase forma = (FormBase)form;
        if(forma.getAxn() == null || forma.getAxn().equals("")){
            CatPayTypeForm formccu = (CatPayTypeForm)forma;
            formccu.reset(mapping,request);
            if(request.getAttribute("tabla")!=null){
                request.removeAttribute("tabla");
            }
        }
         
        return sRet;
    }
    
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatPayTypeDO doRow = (CatPayTypeDO)sourceDO;
        CatPayTypeForm forma = (CatPayTypeForm)form;
        forma.setPayTypeId4e(Long.toString(doRow.getPayTypeId()));
        forma.setPayTypeDescription4e(doRow.getPayTypeDescription());
        forma.setPayTypeStatus4e(doRow.getPayTypeStatus());
    }
    
    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
                try {
                    doRet = (DataObject)CatPayTypeDAO.select((CatPayTypeDO)doFilter, (CatPayTypeDO)null,conGlobal).get(0);
                } catch (SQLException e) {
                    throw new SCAException(e);  
                }
                return doRet;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
       
        String[] ids = form.getCbId();
        CatPayTypeDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatPayTypeDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }
    
    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        
        int iRet = 0;
                try {
                    iRet = CatPayTypeDAO.insert((CatPayTypeDO)doRow, conGlobal);
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
                return iRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatPayTypeForm forma = (CatPayTypeForm)form;
                CatPayTypeDO doRow = new CatPayTypeDO();

                if(stringValidate(forma.getPayTypeDescription4e())){
                    doRow.setPayTypeDescription(forma.getPayTypeDescription4e());
                }
                if(stringValidate(forma.getPayTypeStatus4e())){
                    doRow.setPayTypeStatus(forma.getPayTypeStatus4e());
                }
                return doRow;
    }
    
    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
                try {
                    iRet = CatPayTypeDAO.update((CatPayTypeDO)doRow, (CatPayTypeDO)doFilter, conGlobal);
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
                return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
       CatPayTypeForm forma = (CatPayTypeForm)form;
        CatPayTypeDO doRow = new CatPayTypeDO();

            if(stringValidate(forma.getPayTypeDescription4e())){
                    doRow.setPayTypeDescription(forma.getPayTypeDescription4e());
                }
             if(stringValidate(forma.getPayTypeStatus4e())){
                    doRow.setPayTypeStatus(forma.getPayTypeStatus4e());
                }

                return doRow;
    }
    
    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatPayTypeDO doRow = new CatPayTypeDO();
        CatPayTypeForm forma = (CatPayTypeForm)form;
        doRow.setPayTypeId(Long.parseLong(forma.getPayTypeId4e()));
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
                     CatPayTypeDO doRow = new CatPayTypeDO();
                     CatPayTypeDO doFilter = (CatPayTypeDO)it.next();
                     doRow.setPayTypeStatus("INACTIVO");
                     iRet = CatPayTypeDAO.update(doRow, doFilter, conGlobal);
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
           CatPayTypeDO doFilter = new CatPayTypeDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }
        
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
       

        try {
            CatPayTypeDO doOrder = new CatPayTypeDO();
            doOrder.setPayTypeDescription("");
            lRet = CatPayTypeDAO.select((CatPayTypeDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
 
    protected DataObject buildFilterForFind(FormBase form, 
                                                HttpServletRequest request) {
            CatPayTypeForm forma = (CatPayTypeForm)form;
            CatPayTypeDO doRow = new CatPayTypeDO();

            if(stringValidate(forma.getPayTypeDescription())){
                doRow.setPayTypeDescription(forma.getPayTypeDescription());
            }
            if(stringValidate(forma.getPayTypeStatus())){
                doRow.setPayTypeStatus(forma.getPayTypeStatus());
            }
                
            return doRow;
        }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                               FormBase form) {
          super.setCombos(sesion, request, form);
          try {
              CatPayTypeForm forma = (CatPayTypeForm)form;
              String axn = forma.getAxn();
              List lRet = new ArrayList();
              if ("popup.edit".equals(axn)) {
                  CatPayTypeDO doOrder = new CatPayTypeDO();
                  doOrder.setPayTypeDescription("");
                  List lTmp = 
                      CatPayTypeDAO.select((CatPayTypeDO)null, doOrder, null);
              }
              if ("popup.insert".equals(axn) || "popup.edit".equals(axn)) {
                  if("popup.insert".equals(axn))
                      forma.reset4e();
                  sesion.setAttribute("CatPayType.tipoStatus",(Object)Constants.getEstadosACIN()); //nombre de collection 
              }

              else {
                  sesion.setAttribute("CatPayType.tipoStatus",(Object)Constants.getEstadosTACIN());
              }
          } catch (SQLException e) {
              log.error(e.getMessage());
          }
       
      }

    private boolean stringValidate(String string){
            if(string != null && string.length() != 0 && !string.equals("-1") && !string.trim().equals(""))
                return true;
            else
                return false;
        }
     
    
     
}
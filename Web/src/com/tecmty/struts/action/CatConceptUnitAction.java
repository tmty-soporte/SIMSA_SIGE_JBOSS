package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatConceptUnitDO;
import com.tecmty.db.bean.CatTipoFacturacionDO;
import com.tecmty.db.dao.CatConceptUnitDAO;
import com.tecmty.db.dao.CatTipoFacturacionDAO;
import com.tecmty.struts.form.CatConceptUnitForm;
import com.tecmty.struts.form.CatTipoFacturacionForm;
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


public class CatConceptUnitAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatConceptUnitAction.class);

 
   public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        HttpSession sesion = request.getSession();

        List regs = null;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());

        }
        FormBase forma = (FormBase)form;
        if(forma.getAxn() == null || forma.getAxn().equals("")){
            CatConceptUnitForm formctf = (CatConceptUnitForm)forma;
            formctf.reset(mapping,request);
            if(request.getAttribute("tabla")!=null){
                request.removeAttribute("tabla");
            }
        }
        

         
        return sRet;
    }
    
    protected void do2form4edit(DataObject sourceDO, FormBase form){
        CatConceptUnitDO doRow = (CatConceptUnitDO)sourceDO;
        CatConceptUnitForm forma = (CatConceptUnitForm)form;
        
        forma.setUnitId4e(Long.toString(doRow.getUnitId()));
        forma.setUnitDescription4e(doRow.getUnitDescription());
        forma.setUnitStatus4e(doRow.getUnitStatus());
    }
    
    
    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;

        try {
            CatConceptUnitDO doOrder = new CatConceptUnitDO();
            doOrder.setUnitDescription("");
            lRet = CatConceptUnitDAO.select((CatConceptUnitDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
                                            
        CatConceptUnitForm forma = (CatConceptUnitForm)form;
        CatConceptUnitDO doRow = new CatConceptUnitDO();
        
        if(stringValidate(forma.getUnitDescription())){
            doRow.setUnitDescription(forma.getUnitDescription());
        }
        if(stringValidate(forma.getUnitStatus())){
            doRow.setUnitStatus(forma.getUnitStatus());
        }
       
        return doRow;
    }
    

    
    
   
  
    protected int insert(DataObject doRow,Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatConceptUnitDAO.insert((CatConceptUnitDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }


    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
      
      CatConceptUnitForm forma = (CatConceptUnitForm)form;
      CatConceptUnitDO doRow = new CatConceptUnitDO();
      
      if(stringValidate(forma.getUnitDescription4e())){
        doRow.setUnitDescription(forma.getUnitDescription4e());
      }
      
        if(stringValidate(forma.getUnitStatus4e())){
          doRow.setUnitStatus(forma.getUnitStatus4e());  
        }
        return doRow;
    }
    
    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
       
       CatConceptUnitForm forma = (CatConceptUnitForm)form;
       CatConceptUnitDO doRow = new CatConceptUnitDO();
       
        if(stringValidate(forma.getUnitDescription4e())){
            doRow.setUnitDescription(forma.getUnitDescription4e());
        }
        if(stringValidate(forma.getUnitStatus4e())){
            doRow.setUnitStatus(forma.getUnitStatus4e());
        }
       
       
        return doRow;
    }
    
    
    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {

        CatConceptUnitDO doRow = new CatConceptUnitDO();
        CatConceptUnitForm forma = (CatConceptUnitForm)form;
        doRow.setUnitId(Long.parseLong(forma.getUnitId4e()));
        return doRow;
    }
    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
       
       int iRet = 0;
        try {
            iRet = CatConceptUnitDAO.update((CatConceptUnitDO)doRow, (CatConceptUnitDO)doFilter, conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
       
        return iRet;
    }

  
   

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = (DataObject)CatConceptUnitDAO.select((CatConceptUnitDO)doFilter, (CatConceptUnitDO)null,conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);  
        }                      
                            
        
      
        return doRet;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
       
        String[] ids = form.getCbId();
        CatConceptUnitDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatConceptUnitDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
       
        
        return doRow;
    }



    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
     
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatConceptUnitDO doFilter = new CatConceptUnitDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        
        return lRet;
    }

   
    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
       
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
                 CatConceptUnitDO doRow = new CatConceptUnitDO();
                 CatConceptUnitDO doFilter = (CatConceptUnitDO)it.next();
                 doRow.setUnitStatus("INACTIVO");
                 iRet = CatConceptUnitDAO.update(doRow, doFilter, conGlobal);
             }
         } catch (SQLException e) {
             throw new SCAException(e);
         }
       
       
        return iRet;
    }


  



    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            CatConceptUnitForm forma = (CatConceptUnitForm)form;
            String axn = forma.getAxn();
            List lRet = new ArrayList();
            if ("popup.edit".equals(axn)) {
                CatConceptUnitDO doOrder = new CatConceptUnitDO();
                doOrder.setUnitDescription("");
                List lTmp = 
                    CatConceptUnitDAO.select((CatConceptUnitDO)null, doOrder, null);
            }
            if ("popup.insert".equals(axn) || "popup.edit".equals(axn)) {
                if("popup.insert".equals(axn))
                    forma.reset4e();
                sesion.setAttribute("CatConceptUnit.tipoStatus",(Object)Constants.getEstadosACIN());
            }

            else {
                sesion.setAttribute("CatConceptUnit.tipoStatus",(Object)Constants.getEstadosTACIN());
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

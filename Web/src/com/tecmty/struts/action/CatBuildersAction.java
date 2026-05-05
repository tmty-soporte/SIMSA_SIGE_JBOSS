package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.CatBuildersDO;
import com.tecmty.db.dao.CatBuildersDAO;
import com.tecmty.struts.form.CatBuildersForm;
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

public class CatBuildersAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatBuildersAction.class);
    
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("Mi mensaje de debugeo: " + pager.getCurrentPage());
        }

        FormBase forma = (FormBase)form;
        if (forma.getAxn() == null || forma.getAxn().equals("")) {
            CatBuildersForm formBuilder = (CatBuildersForm)forma;
            formBuilder.setBldDescription("");
        }
        return sRet;
    }    

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
    }  
  
  protected int insert(DataObject doRow,
                        Connection conGlobal) throws SCAException{
      int iRet = 0;
      try{
          iRet = CatBuildersDAO.insert((CatBuildersDO)doRow, conGlobal); 
      } catch (SQLException e){
          throw new SCAException(e);
      }
    return iRet;
  }
  
  protected int deleteMany(List doList,
                            Connection conGlobal) throws SCAException{
        int iRet = 0;
        try{    
                    iRet = CatBuildersDAO.deleteMany(doList,conGlobal);     
        }catch (SQLException e) {
             throw new SCAException(e);
          }
        
    return iRet;
  }
  
    protected int update(DataObject doRow,DataObject doFilter,
                        Connection conGlobal) throws SCAException {
    int iRet = 0;
    try{
        iRet = CatBuildersDAO.update((CatBuildersDO)doRow, (CatBuildersDO)doFilter, conGlobal);
     } catch (SQLException e){
        throw new SCAException(e);
    }
        return iRet;            
    }
    
    protected DataObject edit(DataObject doFilter, Connection conGlobal) throws SCAException {
        
        DataObject doRet= null;
        try{
            doRet = (DataObject)CatBuildersDAO.select((CatBuildersDO)doFilter, (CatBuildersDO)null, conGlobal).get(0); //Hacer DAO y DO
        } catch(SQLException e){
            throw new SCAException(e);
        }
        return doRet;
    }
  
  protected List find(DataObject doFilter, Connection conGlobal) throws SCAException {
      
      List lRet = null;
      try{
          CatBuildersDO doOrder = new CatBuildersDO();
          doOrder.setBldStatus("");
        lRet = CatBuildersDAO.select((CatBuildersDO)doFilter, doOrder, null);      
      }catch(SQLException e){
          throw new SCAException(e);
      }
      return lRet;
  }
  protected DataObject buildRowForInsert(FormBase form,
                                        HttpServletRequest request){
    CatBuildersForm forma = (CatBuildersForm)form;
    CatBuildersDO doRow = new CatBuildersDO();
    
    String sTmp = null;
    try{
        if((sTmp = forma.getBldId4e()) != null && sTmp.length() != 0 &&
            !sTmp.equals("0")){
                List lParms = new ArrayList();
                lParms.add(new Long(Long.parseLong(sTmp)));
                
                DataAccessObject.executeUpdate("UPDATE CAT_BUILDERS SET BLD_ID = BLD_ID + 1 WHERE BLD_ID >= ?",
                                                lParms,null,new ConnectorVO());
                doRow.setBldId(Long.parseLong(sTmp));
                
            }else{
                long id = 0;
                
                List lTmp = 
                     DataAccessObject.select("SELECT MAX (BLD_ID) BLD_ID FROM CAT_BUILDERS WHERE BLD_STATUS = 'ACTIVO'",
                                            null, new ConnectorVO());
                if(lTmp.size() > 0){
                    id =
                    ((Double)((HashMap)lTmp.get(0)).get("BLD_ID")).longValue();
                    
                    doRow.setBldId(id+1);
                }
            }
    }catch (SQLException e){
        log.error(e.getMessage());
    }
        if((sTmp = forma.getBldDescription4e()) != null && sTmp.length() != 0) {
                doRow.setBldDescription(sTmp);
                doRow.setBldStatus(Constants.ACTIV);
            }
            return doRow;
    }
        
    protected List buildRowsForDelete(FormBase form, 
                            HttpServletRequest request) throws SCAException {
      List lRet = new ArrayList();
      String[] ids = form.getCbId();
      for(int i = 0; i< ids.length; i++){
          CatBuildersDO doFilter = new CatBuildersDO();
          try{
              doFilter.buildPk(ids[i]);
          }catch(ArrayIndexOutOfBoundsException e){
              throw new SCAException("NO_ROW_SELECTED");
          }
          lRet.add(doFilter);
      }
        return lRet;                
    }

    protected DataObject buildRowForUpdate(FormBase form,
                                            HttpServletRequest request) throws SCAException {
        CatBuildersForm forma = (CatBuildersForm)form;
        CatBuildersDO doRow = new CatBuildersDO();
    
      String sTmp = null;
       if((sTmp = forma.getBldId4e()) != null && sTmp.length() != 0)
             doRow.setBldId(Long.parseLong(sTmp));
       if((sTmp = forma.getBldDescription4e()) != null && sTmp.length() != 0)
             doRow.setBldDescription(sTmp);
       if((sTmp = forma.getBldStatus4e()) != null && sTmp.length() != 0)
             doRow.setBldStatus(sTmp);
     return doRow;                               
    }

    protected DataObject buildRowForEdit(FormBase form,
                                        HttpServletRequest request) throws SCAException{
        String[] ids = form.getCbId();
        CatBuildersDO doRow = null;
        for( int i = 0; i < ids.length; i++ ){
            doRow = new CatBuildersDO();
            try{
                doRow.buildPk(ids[i]);
            } catch(ArrayIndexOutOfBoundsException e){
                throw new SCAException("No_ROW_SELECTED");
            }
        }
       return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form,
                                             HttpServletRequest request) throws SCAException{
        CatBuildersDO doRow = new CatBuildersDO();
         CatBuildersForm forma = (CatBuildersForm)form;
         doRow.setBldId(Long.parseLong(forma.getBldId4e()));
      return doRow;                                        
    }
    
    protected void do2form4edit(DataObject sourceDO, FormBase form){
        CatBuildersDO doRow = (CatBuildersDO)sourceDO;
        CatBuildersForm forma = (CatBuildersForm)form;
        forma.setBldId4e(Long.toString(doRow.getBldId()));
        forma.setBldDescription4e(doRow.getBldDescription());
        forma.setBldStatus4e(doRow.getBldStatus());
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request,
                            FormBase form){
    
        super.setCombos(sesion,request,form);                            
        try{
            CatBuildersForm forma = (CatBuildersForm)form;
            String axn = forma.getAxn();
            List lRet = new ArrayList();
            if(!"popup.edit".equals(axn)){
                CatBuildersDO doOrder = new CatBuildersDO();
                doOrder.setBldId(0);
                List lTmp = 
                    CatBuildersDAO.select((CatBuildersDO)null, doOrder, null);
                for( Iterator i = lTmp.iterator(); i.hasNext(); ){
                    CatBuildersDO doTmp = (CatBuildersDO)i.next();
                    ComboBean cb =
                        new ComboBean(Long.toString(doTmp.getBldId()),
                                    Long.toString(doTmp.getBldId()));
                    lRet.add(cb);
                }
                ComboBean cb = new ComboBean("0","ULTIMO");
                lRet.add(0,cb);
                request.setAttribute("ordenCronologico",(Object)lRet);
            }
            if("popup.insert".equals(axn) || "popup.edit".equals(axn)){
                if(sesion.getAttribute("catBuildersEdicion.tipoStatus") ==
                        null) {
                            sesion.setAttribute("catBuildersEdicion.tipoStatus",
                                    Constants.getEstadosACIN());
                        }
            }
            else {
                if(sesion.getAttribute("catBuilders.tipoStatus") == null) {
                    sesion.setAttribute("catBuilders.tipoStatus",
                                        Constants.getEstadosTACIN());
                }
            }
        }catch(SQLException e){
            log.error(e.getMessage());
        }
    }

    protected DataObject buildFilterForFind(FormBase form,
                                            HttpServletRequest request) throws SCAException{
                                                
    CatBuildersForm forma = (CatBuildersForm)form;
    CatBuildersDO doRow = new CatBuildersDO();
    
    String sTmp = null;
    if((sTmp = forma.getBldId()) != null && sTmp.length() != 0)
        doRow.setBldId(Long.parseLong(sTmp));
    if((sTmp = forma.getBldDescription()) != null && sTmp.length() != 0)
        doRow.setBldDescription(sTmp);
    if((sTmp = forma.getBldStatus()) != null && sTmp.length() != 0 )
        doRow.setBldStatus(sTmp);
    
    return doRow;
      }
}                   

  


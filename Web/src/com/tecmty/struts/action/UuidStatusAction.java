package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;

import com.tecmty.db.dao.UuidStatusDAO;

import com.tecmty.struts.form.UuidStatusForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

public class UuidStatusAction extends ActionBase{
    private static Log log = LogFactory.getLog(UuidStatusAction.class);
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        UuidStatusForm forma = (UuidStatusForm)form;
        System.out.println(forma.getAxn());
        int pgSize = us.getPageSize();
                if (pager != null) {
                    pager.setPager(null);
                    log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
                }
              
                if("findUUID".equals(forma.getAxn())) {
                    Connection con = null;
                    try{
                        con = DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                                  Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                                  Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                                  
                        HashMap mRet = new HashMap();
                        List lRet  = new ArrayList();
                        mRet = findUUID(forma) ;
                        lRet = UuidStatusDAO.getSelectUuidStatus(mRet);
                        pager.setPager(lRet);
                        pager.setPageSize(pgSize);
                        forma.setAxn(null);               
                    } catch (Exception e) {
                        log.error(e.getMessage());
                        ActionErrors aes = getErrors(request);                
                        aes.add("errorBD", new ActionMessage("BD.error"));
                        saveErrors(request, aes);
                        try {
                            con.rollback();
                        } catch (SQLException ex) {
                            log.error(ex.getMessage());
                        }
                    }
                }
                   
            return sRet;
            }
            
    
    protected boolean tieneAcceso(UserSession user, FormBase form) {
        form.getAxn();
        user.getPermisos("");
        return true;
    }
   
    protected void do2form4edit(DataObject sourceDO, FormBase targetForm) {
        }

        protected DataObject edit(DataObject doFilter, Connection conGlobal) {
            return null;
        }

        protected DataObject buildRowForEdit(FormBase form, 
                                             HttpServletRequest request) {
            return null;
        }

        protected int insert(DataObject doRow, Connection conGlobal) {
            return 0;
        }

        protected DataObject buildRowForInsert(FormBase form, 
                                               HttpServletRequest request) {
            return null;
        }

        protected int update(DataObject doRow, DataObject doFilter, 
                             Connection conGlobal) {
            return 0;
        }

        protected DataObject buildRowForUpdate(FormBase form, 
                                               HttpServletRequest request) {
            return null;
        }

        protected DataObject buildFilterForUpdate(FormBase form, 
                                                  HttpServletRequest request) {
            return null;
        }

        protected int deleteMany(List doList, Connection conGlobal) {
            return 0;
        }

        protected List buildRowsForDelete(FormBase form, 
                                          HttpServletRequest request) {
            return Collections.EMPTY_LIST;
        }

        protected List find(DataObject doFilter, Connection conGlobal) {
            return Collections.EMPTY_LIST;
        }

        protected DataObject buildFilterForFind(FormBase form, 
                                                HttpServletRequest request) {
            return null;
        }
   
       
     
    public HashMap findUUID(FormBase form) throws SCAException{
        UuidStatusForm forma = (UuidStatusForm)form;
        String sTmp = null;
        List lRet = new ArrayList();
        HashMap mRet = new HashMap();
        if ((sTmp = forma.getUuId()) != null && sTmp.length() != 0)
            mRet.put("UUID", sTmp);
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            mRet.put("ACC_ID", sTmp);
        if ((sTmp = forma.getFolioId()) != null && sTmp.length() != 0)
            mRet.put("FOL_ID", sTmp);
        if ((sTmp = forma.getCancelledStatus()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            mRet.put("CANCELLED_STATUS", sTmp);
        if ((sTmp = forma.getPaymentId()) != null && sTmp.length() != 0)
            mRet.put("PAYMENT_ID", sTmp);
        if ((sTmp = forma.getInvoiceId()) != null && sTmp.length() != 0)
            mRet.put("INVOICE_ID", sTmp);
        if ((sTmp = forma.getNoteId()) != null && sTmp.length() != 0)
            mRet.put("CNOTE_ID", sTmp);
        if ((sTmp = forma.getTipo()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            mRet.put("TIPO", sTmp);
        if ((sTmp = forma.getResponseDateI()) != null && sTmp.length() != 0) {
            lRet.add(sTmp);
            mRet.put("RC_RESPONSE_DATE_I", sTmp);
        }
        if ((sTmp = forma.getResponseDateF()) != null && sTmp.length() != 0) {
            lRet.add(sTmp);
            mRet.put("RC_RESPONSE_DATE_F", sTmp);
        }
       
         
        return mRet;
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        
            if (sesion.getAttribute("cancelledStatus") == null) {
                        List lTmp = Constants.getCancelledStatus();
                        sesion.setAttribute("cancelledStatus", (Object)lTmp);
     
            }
            if (sesion.getAttribute("tipo") == null) {
                            List lTmp = Constants.getTipo();
                            sesion.setAttribute("tipo", (Object)lTmp);
            
            }
    
        }
}

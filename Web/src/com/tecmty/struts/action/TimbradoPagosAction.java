package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CFDIPaymentsStatusDO;
import com.tecmty.db.bean.CFDIPaymentsStatusVO;
import com.tecmty.db.bean.HisErrorDO;
import com.tecmty.db.bean.SubSecDO;
import com.tecmty.db.dao.CFDIPaymentsStatusDAO;
import com.tecmty.db.dao.HisErrorDAO;
import com.tecmty.db.dao.SubSecDAO;
import com.tecmty.mngr.CFDI2013Mngr;
import com.tecmty.mngr.CFDI33Mngr;
import com.tecmty.mngr.CFDI33PaymentsMngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.mngr.ParcializarMngr;
import com.tecmty.struts.form.FormBase;

import com.tecmty.struts.form.TimbradoPagosForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;

import java.sql.SQLException;
import java.sql.Timestamp;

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
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class TimbradoPagosAction extends ActionBase {
    private static Log log = LogFactory.getLog(TimbradoPagosAction.class);  
    
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException,SCAException{
        String sRet = "success";
        boolean isAjax = false;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        TimbradoPagosForm forma = (TimbradoPagosForm)form;
        Date dNow = new Timestamp(System.currentTimeMillis());
        int pgSize = us.getPageSize();
        HashMap hmCFDI=new HashMap();
        if (pager != null) {
            pager.setPager(null);
     
        }
        if("axnajax".equals(forma.getAxn())) {
            sRet = "ajax" ;
            forma.setAxn("buscar");
            isAjax = true;
        }
        if("buscar".equals(forma.getAxn())) {
            
            try { 
                
                JSONObject resultJSON = new JSONObject();
                List CfdiPaymentsStatus = CFDI33PaymentsMngr.getCfdiPaymentsStatus();
                
                CFDIPaymentsStatusVO paymentStatus = (CFDIPaymentsStatusVO)CfdiPaymentsStatus.get(0);
                HashMap doTmp = new HashMap(); 
                //CFDIPaymentsStatusVO voTmp = new CFDIPaymentsStatusVO();
 
                //Se compara para ver si hay un proceso corriendo
                if(paymentStatus.getPaymentStatus().equals(Constants.EN_PROCESO_DE_TIMBRADO)) {
                
                    //FIXME PROCESO DE TIMBRADO
                    request.setAttribute("Proceso","Proceso");
                    doTmp = (HashMap)CFDI33PaymentsMngr.getCfdiPaymentsStatusHash().get(0);
                    if(isAjax){
                    
                         //doTmp = (HashMap) CfdiPaymentsStatus.get(0);
                         List lCfdiError = CFDI33PaymentsMngr.regresarErrorHash(null);
                         
                        // CFDI33PaymentsMngr.getCfdiPaymentsStatusHash(null);
                    
                         
                         if(!lCfdiError.isEmpty()) {
                             resultJSON.put("hashError",lCfdiError );
                         }
                             resultJSON.put( "result", "true" );
                             resultJSON.put( "msj", "Mensaje" );
                             resultJSON.put( "hashMap", doTmp);
                         
                         //resultJSON.put( "hashMapList", CfdiPaymentsStatus); 
    
                         request.setAttribute( "resultado" , resultJSON.toJSONString() );
                    }
                }
                else{
                    //List lRegs = CFDI33PaymentsMngr.getPaymentsToCFDI(); 
                    List lReg = CFDI33PaymentsMngr.getCfdiPaymentsStatusFinalizado();
                    
                    request.setAttribute("status", paymentStatus);
                    //Regresamos errores si es que los hay
                    List lCfdiError = CFDI33PaymentsMngr.regresarPrint(null);
                    if(!lCfdiError.isEmpty()) {
                        request.setAttribute("lCfdiError", lCfdiError);
                    }
                        
                    if (CFDI33PaymentsMngr.getHowMuchPayments())
                        request.setAttribute("Timbrar","Timbrar");
                    else
                        request.setAttribute("NoTimbrar", "NoTimbrar");
 
                     if(isAjax){
                         List CfdiPaymentsStatusF = CFDI33PaymentsMngr.getCfdiPaymentsStatusFinal();
                         List lCfdiErrors = CFDI33PaymentsMngr.regresarErrorHash(null);
                         doTmp = (HashMap) CfdiPaymentsStatusF.get(0);
                        
                         if(!lCfdiErrors.isEmpty()) {
                            resultJSON.put("hashError",lCfdiErrors );
                         }
                          
                          resultJSON.put( "result", "true" );
                          resultJSON.put( "msj", "Mensaje" );
                          resultJSON.put( "hashMap", doTmp);
                          //resultJSON.put( "hashMapList", CfdiPaymentsStatus); 
                          
                          request.setAttribute( "resultado" , resultJSON.toJSONString() );
                     }
                }
                
            }
            catch (Exception e) {
            /*
                if(isAjax) {
                    resultJSON.put( "result", "false" );
                    resultJSON.put( "msj", "Error: "+e.getMessage() );
                    request.setAttribute( "resultado" , resultJSON.toJSONString());
                    //log.debug("Error: " + e.getMessage());
                }*/
                
                log.debug("Error: " + e.getMessage());
            }
        
        }
        if("integraPrn".equals(forma.getAxn())){
            forma.setAxn("");
            forma.setAxn("integrar");
        }
        
        if("integrar".equals(forma.getAxn())) {
            try {
               
                List CfdiPaymentsStatus = CFDI33PaymentsMngr.getCfdiPaymentsStatus();

                CFDIPaymentsStatusVO paymentStatus = (CFDIPaymentsStatusVO)CfdiPaymentsStatus.get(0);
                
                if(paymentStatus.getPaymentStatus().equals(Constants.EN_PROCESO_DE_TIMBRADO)) {
                    request.setAttribute("Proceso","Proceso");
                }
                else{
                
                    if (!CFDI33PaymentsMngr.getHowMuchPayments()){//Valida si hay pagos pendientes por timbrar, si no hay lanza mensaje, Si hay realiza proceso de timbrado.
                        request.setAttribute("NoTimbrar", "NoTimbrar");
                        
                    }else{
                    
                        List lRegs = CFDI33PaymentsMngr.getPaymentsToCFDI();
                        
                        CFDIPaymentsStatusDO doRow = new CFDIPaymentsStatusDO();
                        long lNumberProcess = CFDI33PaymentsMngr.getProcessPayment(null);
                        
                        doRow.setPaymentStatus(Constants.EN_PROCESO_DE_TIMBRADO);
                        doRow.setProcessPaymentNum(lNumberProcess);
                        doRow.setStartedDateTime(dNow);
                        doRow.setStartedUser(us.getUserId());
                        doRow.setPaymentsFailed(0);
                        doRow.setPaymentsProcesed(0);
                        doRow.setTotalProcess(CFDI33PaymentsMngr.numberPaymentCFDI(lRegs));
                        
                        CFDIPaymentsStatusDAO.insert(doRow, null);
                        
                        hmCFDI = CFDI33PaymentsMngr.generatePaymentCFDI(lRegs,lNumberProcess, dNow, us.getUserId() , null);
                        
                        if(hmCFDI.get("error")!=null){
                            throw new Exception("ERROR CFDI: " + hmCFDI.get("error"));
                        }
                        if(hmCFDI.get("timbrados")!=null){
                            long timbradosInv = ((Long)hmCFDI.get("timbrados")).longValue();
                            if(timbradosInv <= 0L){ //Significa que no se timbro el XML
                                throw new Exception("ERROR CFDI: Imposible realizar el timbrado de pagos CFDI. "+timbradosInv+" pagos timbrados, Vuelva a intentar nuevamente.");
                            }
                        }else{
                            throw new Exception("ERROR CFDI: imposible realizar el timbrado de pagos CFDI, Vuelva a intentar nuevamente.");
                        }
                        log.debug("-------------------TERMINA TIMBRADO DE PAGOS---------------------");
                    }
                }     
            }
            catch (Exception e) {
                log.error(">>>>>>> E R R O R : " + e.getMessage());
                request.setAttribute("errorStatus",e.getMessage() );
            }
            
         }       
            return sRet;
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
}

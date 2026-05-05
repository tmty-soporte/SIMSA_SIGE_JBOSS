package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.CatBanksDO;
import com.tecmty.db.bean.DomiciliacionGenVO;
import com.tecmty.db.bean.DomiciliacionReactivarVO;
import com.tecmty.db.bean.HisDomiciliationCanceledDO;
import com.tecmty.db.bean.HisDomiciliationDO;
import com.tecmty.db.bean.HisTDCDO;
import com.tecmty.db.bean.HisTdcCanceledDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.bean.TDCGenVO;
import com.tecmty.db.dao.BankDomiciliationDAO;
import com.tecmty.db.dao.CatBanksDAO;
import com.tecmty.db.dao.HisDomiciliationCanceledDAO;
import com.tecmty.db.dao.HisDomiciliationDAO;
import com.tecmty.db.dao.HisTDCDAO;
import com.tecmty.db.dao.HisTdcCanceledDAO;
import com.tecmty.db.dao.Payments2DAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.CajaExternaMngr;
import com.tecmty.mngr.DomiciliacionMngr;
import com.tecmty.mngr.TDCMngr;
import com.tecmty.struts.form.DomiciliacionForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.TDCTarjetaCreditoForm;
import com.tecmty.util.Pager;

import com.tecmty.util.StringUtil;

import java.io.File;
import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Collections;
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


public class TDCTarjetaCreditoAction extends ActionBase {
    private static Log log = LogFactory.getLog(TDCTarjetaCreditoAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws SCAException, IOException, 
                                               ServletException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        ActionErrors aes = getErrors(request);
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        if (pager != null){
            pager.setPager(new ArrayList());
            pager.setPageSize(1);
        }
        List regs = new ArrayList(); //Lista  para los registros de busquedas CAMBIO MC
        String pathRead = ""; // Para almacenar path de archivos a procesar
        String pathReaded = ""; // Path de archivos renonbrados
        //--------------------------------------------------------------------------------------------------
        //---------------------------------AXN QUE LIMPIA MI SESION AL ENTRAR--------------------------------
        //--------------------------------------------------------------------------------------------------
        if ("".equals(forma.getAxn())) { //Limpiamos la sesion de atributos
            sesion.removeAttribute("regsImprimir");
            sesion.removeAttribute("banco");
            sesion.removeAttribute("sector");
            sesion.removeAttribute("subsistema");
            sesion.removeAttribute("lista");
        }
        //--------------------------------------------------------------------------------------------------
        //----------------------------------AXN QUE ME LLEVA AL FLUJO DE REPORTE----------------------------
        //--------------------------------------------------------------------------------------------------
        if ("reporte".equals(forma.getAxn())) { //Opcion del menu principal
            sRet = "reporte";
            pager.setSRet(sRet);
        }
        //--------------------------------------------------------------------------------------------------
        //-----------------------------------AXN QUE ME LLEVA AL FLUJO DE RENOMBRAR-------------------------
        //--------------------------------------------------------------------------------------------------
        if ("renombrar".equals(forma.getAxn())) { //Opcion del menu principal
            sRet = "renombrar";
            pager.setSRet(sRet);
        }
        //--------------------------------------------------------------------------------------------------
        //-----------------------------------AXN QUE ME LLEVA AL FLUJO DE APLICAR---------------------------
        //--------------------------------------------------------------------------------------------------
        if ("aplicar".equals(forma.getAxn())) { //Opcion del menu principal
            sRet = "aplicar";
            pager.setSRet(sRet);
        }
        //--------------------------------------------------------------------------------------------------
        //------------------AXN PARA BUSCAR EN FLUJO REPORTE FILTRADO POR SECTOR SUBSISTEMA-----------------
        //--------------------------------------------------------------------------------------------------
        if ("findReporte".equals(forma.getAxn())) {
            TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;

            try {
                regs = 
        BankDomiciliationDAO.getBankDomiSubSecTDC(Long.parseLong(tdcForm.getSubId()),
                                       Long.parseLong(tdcForm.getSecId()));
                if (regs.size() != 0)
                    sesion.setAttribute("regsImprimir", (Object)regs);
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                sRet = "reporte";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        //--------------------------------------------------------------------------------------------------
        //-----------------------AXN PARA BUSCAR EN FLUJO REPORTE SIN FILTROS-------------------------------
        //--------------------------------------------------------------------------------------------------
        if ("findReporteNoF".equals(forma.getAxn())) {
            try {
                regs = BankDomiciliationDAO.getBankDomiTodoTDC();
                if (regs.size() != 0)
                    sesion.setAttribute("regsImprimir", (Object)regs);
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                sRet = "reporte";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        //--------------------------------------------------------------------------------------------------
        //-----------------------AXN PARA BUSCAR EN FLUJO REPORTE CON FILTRO SECTOR-------------------------
        //--------------------------------------------------------------------------------------------------
        if ("findReporteSector".equals(forma.getAxn())) {
            TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
            try {
                regs = 
        BankDomiciliationDAO.getBankDomiSecTDC(Long.parseLong(tdcForm.getSecId()));
                if (regs.size() != 0)
                    sesion.setAttribute("regsImprimir", (Object)regs);

                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                sRet = "reporte";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        //--------------------------------------------------------------------------------------------------
        //-----------------------AXN PARA BUSCAR EN FLUJO REPORTE CON FILTRO SUBSISTEMA---------------------
        //--------------------------------------------------------------------------------------------------
        if ("findReporteSubsis".equals(forma.getAxn())) {
            try {
                TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
                regs = BankDomiciliationDAO.getBankDomiSubTDC(Long.parseLong(tdcForm.getSubId()));
                if (regs.size() != 0)
                    sesion.setAttribute("regsImprimir", (Object)regs);
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                sRet = "reporte";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        //--------------------------------------------------------------------------------------------------
        //-----------------------AXN PARA ABRIR VERSION IMPRIMIBLE EN POPUP---------------------------------
        //--------------------------------------------------------------------------------------------------
        if ("imprimeReporte.popup".equals(forma.getAxn())) {
            request.setAttribute("regsImprimir", 
                                 sesion.getAttribute("regsImprimir"));
            sRet = "editRow";
        }
        ////////////////////////////////////////////////////////////////////////////////////////////////////
        //-----------------------------------AXNS PARA GENERACION DE TEXTO----------------------------------
        ////////////////////////////////////////////////////////////////////////////////////////////////////


        //--------------------------------------------------------------------------------------------------
        //-----------------------AXN PARA ABRIR VERSION IMPRIMIBLE EN POPUP---------------------------------
        //--------------------------------------------------------------------------------------------------
        if ("findGeneracion".equals(forma.getAxn())) {              // TODO CAMBIO MCS
            try {
                TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma; //TODO
                regs = TDCMngr.getTdcGenVO(Long.parseLong(tdcForm.getBankId()),  
                                           Long.parseLong(tdcForm.getSubId()),
                                           Long.parseLong(tdcForm.getSecId()));
                
                
                   sesion.removeAttribute("bankIdServiceGeneration");
                sesion.setAttribute("bankIdServiceGeneration",tdcForm.getBankId());
                 /* CatBanksDO doOrder = new CatBanksDO();
                doOrder.setBankId(0);
                CatBanksDO doFilter = new CatBanksDO();
                doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                doFilter.setBankId(Long.valueOf(tdcForm.getBankId()).longValue());
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);*/
                 List lTmp = new ArrayList();
                 if(tdcForm.getBankId().equals("-1")){
                     CatBanksDO doTmp = new CatBanksDO();
                     doTmp.setBankDescription("TODOS");
                     lTmp.add(doTmp);
                 }
                 else{
                     CatBanksDO doOrder = new CatBanksDO();
                     doOrder.setBankId(0);
                     CatBanksDO doFilter = new CatBanksDO();
                     doFilter.setBankTdcCreditFlag(Constants.DOMI_FLAG);
                     doFilter.setBankId(Long.valueOf(tdcForm.getBankId()).longValue());
                     lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                 }
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                   //EN CASO QUE SEA -1 PINTAR "TODOS"          
                 if (tdcForm.getSecId().equals("-1"))
                     sesion.setAttribute("sector", "TODOS");
                 else
                sesion.setAttribute("sector", tdcForm.getSecId());
                
                if (tdcForm.getSubId().equals("-1"))
                    sesion.setAttribute("subsistema", "TODOS");
                else
                sesion.setAttribute("subsistema", tdcForm.getSubId());
                
                
                List regsListos = new ArrayList();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    TDCGenVO tdcGenVO = (TDCGenVO)i.next();
                    if (tdcGenVO.getConsumo() > tdcGenVO.getTope())
                        tdcGenVO.setIncidenciadomiciliar("ARRIBA DEL LIMITE");
                    else
                        tdcGenVO.setIncidenciadomiciliar("NORMAL");
                    regsListos.add(tdcGenVO);
                }
                if (regsListos.size() > 0)
                    sesion.setAttribute("generacionFace", "Generar");
                else
                    sesion.setAttribute("generacionFace", "");
                sesion.setAttribute("lista", (Object)regsListos);
                int pgSize = us.getPageSize();
                pager.setPager(regsListos);
                pager.setPageSize(pgSize);
                sRet = "generacion";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        ////////////////////////////////////////////////////////////////////////////////////////////////////
        //-----------------------------------AXNS PARA REACTIVAR CUENTAS----------------------------------
        ////////////////////////////////////////////////////////////////////////////////////////////////////
        if ("findReactivarCta".equals(forma.getAxn())) {
            try {
                TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
                regs = 
            //    DomiciliacionMngr.getDomiciliacionGenTodoVO( Long.parseLong(tdcForm.getBankIdr()),
                TDCMngr.getTdcReactivarCtas( Long.parseLong(tdcForm.getBankId()),
                                             Long.parseLong(tdcForm.getSubId()),
                                             Long.parseLong(tdcForm.getSecId()) );

                /*CatBanksDO doOrder = new CatBanksDO();
                doOrder.setBankId(0);
                CatBanksDO doFilter = new CatBanksDO();
                doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                doFilter.setBankId(Long.valueOf(tdcForm.getBankId()).longValue());
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);*/
                List lTmp = new ArrayList();
                List TmpR = new ArrayList(); 

                 if(tdcForm.getBankId().equals("-1")){
                     CatBanksDO doTmp = new CatBanksDO();
                     doTmp.setBankDescription("TODOS");
                     lTmp.add(doTmp);
                 }
                 else{
                     CatBanksDO doOrder = new CatBanksDO();
                     doOrder.setBankId(0);
                     CatBanksDO doFilter = new CatBanksDO();
                     doFilter.setDomServiceDebitFlag(Constants.DOMI_FLAG);
                     doFilter.setBankId(Long.valueOf(tdcForm.getBankId()).longValue());
                     lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                 }
                /*if(tdcForm.getBankIdr().equals("0")){
                    CatBanksDO doTmp = new CatBanksDO();
                    doTmp.setBankDescription("TODOS");
                    TmpR.add(doTmp);
                }
                else{
                    CatBanksDO doOrder = new CatBanksDO();
                    doOrder.setBankId(0);
                    CatBanksDO doFilter = new CatBanksDO();
                    //doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                    doFilter.setBankId(Long.valueOf(tdcForm.getBankIdr()).longValue());
                    TmpR = CatBanksDAO.select(doFilter, doOrder, null);
                }*/
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                                                                                                      
                /*sesion.setAttribute("bancoR", 
                                    ((CatBanksDO)TmpR.get(0)).getBankDescription());*/
                
                //Pasar id del banco
                sesion.setAttribute("bancoId", 
                                      String.valueOf(   ((CatBanksDO)lTmp.get(0)).getBankId()  )      );
                //EN CASO QUE SEA -1 PINTAR "TODOS" 
                if (tdcForm.getSecId().equals("-1"))
                  sesion.setAttribute("sector", "TODOS");
                else
                sesion.setAttribute("sector", tdcForm.getSecId());
                
                if (tdcForm.getSubId().equals("-1"))
                 sesion.setAttribute("subsistema", "TODOS");
                else
                sesion.setAttribute("subsistema", tdcForm.getSubId());
               
                List regsListos = new ArrayList();
                sesion.setAttribute("lista", (Object)regs);
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                forma.reset(mapping,request);
                sRet = "reactivar";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        if ("ReactivaCuentas".equals(forma.getAxn())) {
            TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
            List lInsertReactivar  =new ArrayList();
            List lRegs =new ArrayList();
            Connection con = null;
            try {
                con = 
            DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                //Realiamos el delete a His_Domiciliation
                //deleteManyCtas(buildRowsForDeleteCtas(tdcForm, request), con);
                
                List Delete = buildRowsForDeleteCtas(tdcForm, request);
                
                long AccId =0;
                long AccIdHis =0;
                for (Iterator i =Delete.iterator();i.hasNext(); ) {
                    HisTDCDO domTmp = 
                        (HisTDCDO)i.next();
                     AccIdHis =domTmp.getAccId();
                    for(Iterator it= ((ArrayList)sesion.getAttribute("lista")).iterator(); it.hasNext();){
                        DomiciliacionReactivarVO domiTmp = 
                            (DomiciliacionReactivarVO)it.next();
                             AccId =domiTmp.getAccId();
                             
                        if(AccId == AccIdHis){
                            lRegs.add(domiTmp);
                        }
                        
                    }
                   
                        
                }
                
                //Realiamos el delete a His_Domiciliation
                deleteManyCtas(buildRowsForDeleteCtas(tdcForm, request), con);
                
                Date dNowMillis = 
                    new Timestamp(System.currentTimeMillis());
                
                for(Iterator i= lRegs.iterator(); i.hasNext();){
                    DomiciliacionReactivarVO doTmp = (DomiciliacionReactivarVO)i.next();
                    
                    HisTdcCanceledDO doRow = new HisTdcCanceledDO();
                    doRow.setAccId(doTmp.getAccId());
                    doRow.setSubId(doTmp.getSubId());
                    doRow.setSecId(doTmp.getSecId());
                    doRow.setApplyPeriodMonth(doTmp.getApplyPeriodMonth());
                    doRow.setApplyPeriodYear(doTmp.getApplyPeriodYear());
                    doRow.setWriteFileDate(doTmp.getWriteFileDate());
                    doRow.setPaymentDueDate(doTmp.getPaymentDueDate());
                    doRow.setBankReceptionDate(doTmp.getBankReceptionDate());
                    doRow.setBankSentFlag(doTmp.getBankSentFlag());
                    doRow.setPaidByBankFlag(doTmp.getPaidByBankFlag());
                    doRow.setSentToBankDate(doTmp.getSentToBankDate());
                    doRow.setBankReceivedFlag(doTmp.getBankReceivedFlag());
                    doRow.setPaidByBankDate(doTmp.getPaidByBankDate());
                    doRow.setClousureDate(doTmp.getClousureDate());
                    doRow.setFileName(doTmp.getFileName());
                    doRow.setValidated(doTmp.getValidated());
                    doRow.setTotalAmount(doTmp.getTotalAmount());
                    doRow.setLiquidationDate(doTmp.getLiquidationDate());
                    doRow.setBlockClousure(doTmp.getBlockClousure());
                    doRow.setReturnedFlag(doTmp.getReturnedFlag());
                    doRow.setReturnedDate(doTmp.getReturnedDate());
                    doRow.setReturnedMotive(doTmp.getReturnedMotive());
                    doRow.setPayment(doTmp.getPayment());
                    doRow.setCreatedDatetime(doTmp.getCreatedDatetime());
                    doRow.setCreatedUser(doTmp.getCreatedUser());
                    doRow.setLastUpdateDatetime(doTmp.getLastUpdateDatetime());
                    doRow.setLastUpdateUser(doTmp.getLastUpdateUser());
                    doRow.setCanceledDatetime(dNowMillis);
                    doRow.setCanceledUser(us.getUserId());
                    doRow.setBankId(doTmp.getBankId());
                    doRow.setBankIdService(doTmp.getBankIdService());
                    lInsertReactivar.add(doRow);
                }
                InsertTdcCanceled(lInsertReactivar,con);//Insertamos en HIS_TDC_CANCELED
                con.commit();
                forma.setCbId(null);
            } catch (SCAException e) {
                log.error(e.getMessage());
                ActionErrors aes1 = getErrors(request);
                aes1.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes1);
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes2 = getErrors(request);
                aes2.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes2);
            try {
                con.rollback();
            } catch (SQLException ex) {
                log.error(e.getMessage());
            }
            } finally {
                try {
                    con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
             sRet = "reactivar";
             pager.setSRet(sRet);
        }
     /*   if ("findGeneracionNoF".equals(forma.getAxn())) {       // 1
            try {
                TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
                regs = TDCMngr.getTdcGenTodoVO(Long.parseLong(tdcForm.getBankId()));
                sesion.removeAttribute("bankIdServiceGeneration");
                sesion.setAttribute("bankIdServiceGeneration",tdcForm.getBankId());
                List lTmp = new ArrayList();
                if(tdcForm.getBankId().equals("-1")){
                    CatBanksDO doTmp = new CatBanksDO();
                    doTmp.setBankDescription("TODOS");
                    lTmp.add(doTmp);
                }
                else{
                    CatBanksDO doOrder = new CatBanksDO();
                    doOrder.setBankId(0);
                    CatBanksDO doFilter = new CatBanksDO();
                    doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                    doFilter.setBankId(Long.valueOf(tdcForm.getBankId()).longValue());
                    lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                }
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                sesion.setAttribute("sector", "TODOS");
                sesion.setAttribute("subsistema", "TODOS");
                List regsListos = new ArrayList();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    TDCGenVO tdcGenVO = (TDCGenVO)i.next();
                    if (tdcGenVO.getConsumo() > tdcGenVO.getTope())
                        tdcGenVO.setIncidenciadomiciliar("ARRIBA DEL LIMITE");
                    else
                        tdcGenVO.setIncidenciadomiciliar("NORMAL");
                    regsListos.add(tdcGenVO);
                }
                if (regsListos.size() > 0)
                    sesion.setAttribute("generacionFace", "Generar");
                else
                    sesion.setAttribute("generacionFace", "");
                sesion.setAttribute("lista", (Object)regsListos);
                int pgSize = us.getPageSize();
                pager.setPager(regsListos);
                pager.setPageSize(pgSize);
                sRet = "generacion";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        if ("findGeneracionSubsis".equals(forma.getAxn())) {        // 2
            try {
                TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
                regs = 
        TDCMngr.getTdcGenSubVO((tdcForm.getBankId()),
                                           (tdcForm.getSubId()));
                sesion.removeAttribute("bankIdServiceGeneration");
                sesion.setAttribute("bankIdServiceGeneration",tdcForm.getBankId());
                
                List lTmp = new ArrayList();
                /*   CatBanksDO doOrder = new CatBanksDO();
                    doOrder.setBankId(0);
                  CatBanksDO doFilter = new CatBanksDO();
                doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                if(!tdcForm.getBankId().equals("-1"))
                    doFilter.setBankId(Long.valueOf(tdcForm.getBankId()).longValue());
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                 if(tdcForm.getBankId().equals("-1")){
                     CatBanksDO doTmp = new CatBanksDO();
                     doTmp.setBankDescription("TODOS");
                     lTmp.add(doTmp);
                 }
                 else{
                     CatBanksDO doOrder = new CatBanksDO();
                     doOrder.setBankId(0);
                     CatBanksDO doFilter = new CatBanksDO();
                     doFilter.setBankDomiciliationFlag(Constants.TDC_FLAG);
                     doFilter.setBankId(Long.valueOf(tdcForm.getBankId()).longValue());
                     lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                 }
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                sesion.setAttribute("sector", "TODOS");
                sesion.setAttribute("subsistema", tdcForm.getSubId());
                List regsListos = new ArrayList();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    TDCGenVO tdcGenVO = (TDCGenVO)i.next();
                    if (tdcGenVO.getConsumo() > tdcGenVO.getTope())
                        tdcGenVO.setIncidenciadomiciliar("ARRIBA DEL LIMITE");
                    else
                        tdcGenVO.setIncidenciadomiciliar("NORMAL");
                    regsListos.add(tdcGenVO);
                }
                if (regsListos.size() > 0)
                    sesion.setAttribute("generacionFace", "Generar");
                else
                    sesion.setAttribute("generacionFace", "");
                sesion.setAttribute("lista", (Object)regsListos);
                int pgSize = us.getPageSize();
                pager.setPager(regsListos);
                pager.setPageSize(pgSize);
                sRet = "generacion";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        if ("findGeneracionSector".equals(forma.getAxn())) {        // 3
            try {
                TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
                regs = 
        TDCMngr.getTDCGenSecVO(tdcForm.getBankId(),
                                           tdcForm.getSecId());
                sesion.removeAttribute("bankIdServiceGeneration");
                sesion.setAttribute("bankIdServiceGeneration",tdcForm.getBankId());
                                           
                /*CatBanksDO doOrder = new CatBanksDO();
                doOrder.setBankId(0);
                CatBanksDO doFilter = new CatBanksDO();
                doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                doFilter.setBankId(Long.valueOf(tdcForm.getBankId()).longValue());
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                 List lTmp = new ArrayList();
                 if(tdcForm.getBankId().equals("-1")){
                     CatBanksDO doTmp = new CatBanksDO();
                     doTmp.setBankDescription("TODOS");
                     lTmp.add(doTmp);
                 }
                 else{
                     CatBanksDO doOrder = new CatBanksDO();
                     doOrder.setBankId(0);
                     CatBanksDO doFilter = new CatBanksDO();
                     doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                     doFilter.setBankId(Long.valueOf(tdcForm.getBankId()).longValue());
                     lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                 }
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                sesion.setAttribute("sector", tdcForm.getSecId());
                sesion.setAttribute("subsistema", "TODOS");
                List regsListos = new ArrayList();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    TDCGenVO tdcGenVO = (TDCGenVO)i.next();
                    if (tdcGenVO.getConsumo() > tdcGenVO.getTope())
                        tdcGenVO.setIncidenciadomiciliar("ARRIBA DEL LIMITE");
                    else
                        tdcGenVO.setIncidenciadomiciliar("NORMAL");
                    regsListos.add(tdcGenVO);
                }
                if (regsListos.size() > 0)
                    sesion.setAttribute("generacionFace", "Generar");
                else
                    sesion.setAttribute("generacionFace", "");
                sesion.setAttribute("lista", (Object)regsListos);
                int pgSize = us.getPageSize();
                pager.setPager(regsListos);
                pager.setPageSize(pgSize);
                sRet = "generacion";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }*/
        //
        if ("delete".equals(forma.getAxn())) {                  
            TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
            TDCGenVO voTmp = new TDCGenVO();
            voTmp.buildPk(tdcForm.getCuenta());
            ArrayList orList = (ArrayList)sesion.getAttribute("lista");
            ArrayList newList = new ArrayList();
            if (orList != null) {
                for (Iterator i = orList.iterator(); i.hasNext(); ) {
                    TDCGenVO domiVO = (TDCGenVO)i.next();
                    if (domiVO.getCuenta() != voTmp.getCuenta())
                        newList.add(domiVO);
                }
            } else {
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.Generado"));
                saveErrors(request, aes);
            }
            if (newList.size() > 0)
                sesion.setAttribute("generacionFace", "Generar");
            else
                sesion.setAttribute("generacionFace", "");
            sesion.setAttribute("lista", (Object)newList);
            int pgSize = us.getPageSize();
            pager.setPager(newList);
            pager.setPageSize(pgSize);
            sRet = "generacion";
            pager.setSRet(sRet);
        }

        if ("generaArchivo".equals(forma.getAxn())) {         
            String bankIdService = String.valueOf(sesion.getAttribute("bankIdServiceGeneration"));            
            log.error("bankIdService= " + bankIdService);
            try {
                if (!((String)sesion.getAttribute("generacionFace")).equals("Resultado")) {
                    regs = TDCMngr.getDomiciGenPath(); //obtego ruta para guardar archivos
                    if (regs.size() != 0) { //verifico que exista registro de la ruta
                        HashMap map = (HashMap)regs.get(0);
                        String ruta = (String)map.get("VALUE");
                        Date dNow = new Date();
                        Date dNowMillis = new Timestamp(System.currentTimeMillis());

                        try {
                            Connection con;
                            con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                            Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                            Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                            try {
                                ArrayList hDomiDOList = new ArrayList();
                    
                                String fileName = "";
                                String sConsecDia = "";
                                if(Long.parseLong(bankIdService) == Constants.ID_BANCOMER_DOM){
                                    sConsecDia = TDCMngr.getTdcConsecDia();
                                    fileName = "1e"+Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(2,4) +
                                                              Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(4,6) +
                                                              Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(6,8)+
                                                         "." + sConsecDia;
                                }else if(Long.parseLong(bankIdService) == Constants.ID_AFIRME_DOM){
                                    sConsecDia = TDCMngr.getTdcConsecDia();
                                    fileName = getFileNameTDCAfirme(sConsecDia,dNow);
                                    /*fileName = "1a"+Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(2,4) +
                                                            Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(4,6) +
                                                              Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(6,8)+
                                                              Constants.EXTENSION_AFIRME_ENVIO;*/
                                }else if(Long.parseLong(bankIdService) == Constants.ID_HSBC_DOM){//TODO
                                    sConsecDia = TDCMngr.getTdcConsecDiaHSBC();
                                    String banco = Constants.HSBC_C_NAME;
                                    fileName = banco + Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow) + "." + Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(6,8) + 
                                                  sConsecDia;
                                    
                                    
                                }
                                
                                List lListaNumRef = new ArrayList();
                                for (Iterator i = ((ArrayList)sesion.getAttribute("lista")).iterator(); i.hasNext(); ) {
                                    TDCGenVO tdcTmp = (TDCGenVO)i.next();
                                    
                                    //Cierra el bloque de cuenta anterior que no estén marcados como cerrados
                                    HisTDCDO doLastFil = new HisTDCDO();
                                    doLastFil.setAccId(tdcTmp.getCuenta());
                                    doLastFil.setBlockClousure(Constants.FILTER_IS_NULL);
                                    HisTDCDO doLastRow = new HisTDCDO();
                                    doLastRow.setBlockClousure(Constants.VERDADERO);
                                    doLastRow.setClousureDate(dNowMillis);
                                    doLastRow.setLastUpdateDatetime(dNowMillis);
                                    doLastRow.setLastUpdateUser(us.getUserId());
                                    HisTDCDAO.update(doLastRow, doLastFil, con);
                                    
                                    HisTDCDO hTDCDO = new HisTDCDO();
                                    hTDCDO.setAccId(tdcTmp.getCuenta());
                                    hTDCDO.setApplyPeriodMonth((tdcTmp.getPeriodoActual()).substring(4));
                                    hTDCDO.setApplyPeriodYear((tdcTmp.getPeriodoActual()).substring(0, 4));
                                    hTDCDO.setBankReceivedFlag(Constants.FALSO);
                                    hTDCDO.setBankSentFlag(Constants.VERDADERO);
                                    hTDCDO.setCreatedDatetime(dNowMillis);
                                    hTDCDO.setCreatedUser(us.getUserId());
                                    hTDCDO.setFileName(fileName);
                                    hTDCDO.setLastUpdateDatetime(dNowMillis);
                                    hTDCDO.setLastUpdateUser(us.getUserId());
                                    hTDCDO.setPaidByBankFlag(Constants.UNKNOW);
                                    hTDCDO.setPaymentDueDate(tdcTmp.getFechaLimite());
                                    hTDCDO.setSecId(tdcTmp.getSector());
                                    hTDCDO.setSentToBankDate(dNowMillis);
                                    hTDCDO.setSubId(tdcTmp.getSubsistema());
                                    hTDCDO.setTotalAmount(tdcTmp.getImporte());
                                    hTDCDO.setValidated(Constants.VERDADERO);
                                    hTDCDO.setWriteFileDate(dNowMillis);
                                    hTDCDO.setBankId(tdcTmp.getBankId());
                                    hTDCDO.setBankIdService(tdcTmp.getBankIdService());
                                    HisTDCDAO.insert(hTDCDO, con);
                                    tdcTmp.setNumReferencia(AclaracionesMngr.calcReferencia(String.valueOf(tdcTmp.getCuenta()), 
                                                                                            tdcTmp.getLotBlock(), 
                                                                                            tdcTmp.getLotLot()));
                                
                                    hDomiDOList.add(hTDCDO);
                                    lListaNumRef.add(tdcTmp);
                                    
                                    
                               
                                } 
                                sesion.removeAttribute("lista");
                                sesion.setAttribute("lista",lListaNumRef);
                                                             
                                //log.info("tdcForm.getBankId()= " + tdcForm.getBankId());
                                //long bankIdService = Long.parseLong(tdcForm.getBankId());
                                if(Long.parseLong(bankIdService) == Constants.ID_BANCOMER_DOM){
                                    log.info("Generando archivo BANCOMER");
                                    TDCMngr.generaArchivoCobranza(ruta, fileName, 
                                                                            (ArrayList)sesion.getAttribute("lista"), 
                                                                            dNowMillis,
                                                                            request); //Genero el archivo
                                }else if(Long.parseLong(bankIdService) == Constants.ID_AFIRME_DOM){
                                    log.info("Generando archivo AFIRME");
                                    
                                    TDCMngr.generaArchivoCobranzaAfirme(ruta, fileName, 
                                                                            (ArrayList)sesion.getAttribute("lista"), 
                                                                            dNowMillis,
                                                                            request); //Genero el archivo
                                }else if(Long.parseLong(bankIdService) == Constants.ID_HSBC_DOM){
                                    log.info("Generando archivo HSBC");
                                    
                                    TDCMngr.generaArchivoCobranzaHSBC(ruta, fileName, sConsecDia,
                                                                            (ArrayList)sesion.getAttribute("lista"), 
                                                                            dNowMillis,
                                                                            request); //Genero el archivo
                                }
                                request.setAttribute("nombrearchivo", fileName);
                                request.setAttribute("fechageneracion", 
                                                     Constants.DATE_FORMAT.format(dNow));
                                sesion.setAttribute("generacionFace", 
                                                    "Resultado");
                                sesion.removeAttribute("lista");
                                con.commit();
                                //con.rollback();
                            } catch (Exception e) {
                                e.printStackTrace();
                                aes.add("mensajeDeError", 
                                        new ActionMessage("domiciliacion.errorDB"));
                                saveErrors(request, aes);
                                log.error(e.getMessage());
                                sesion.setAttribute("generacionFace", 
                                                    "Resultado");
                                con.rollback();
                            } finally {
                                if (con != null)
                                    con.close();
                            }
                        } catch (SQLException e) {
                            throw new SCAException(e);
                        }
                    } else { //si no encontre ruta aviso al usuario
                        aes.add("mensajeDeError", 
                                new ActionMessage("cajaexterna.NoPath"));
                        saveErrors(request, aes);
                    }
                } else {
                    sesion.setAttribute("generacionFace", "");
                    aes.add("mensajeDeError", 
                            new ActionMessage("domiciliacion.Generado"));
                    saveErrors(request, aes);
                }
            } catch (SQLException e) { // si tenemos problemas de sql aviso que no pude obtener ruta
                aes.add("mensajeDeError", 
                        new ActionMessage("cajaexterna.NoPath"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
            sRet = "generacion";
            pager.setSRet(sRet);
        }
        if ("generacion".equals(forma.getAxn())) { //Opcion del menu principal
            sRet = "generacion";
            sesion.setAttribute("generacionFace", "");
            pager.setSRet(sRet);
        }
        if ("reactivar".equals(forma.getAxn())) { //Opcion del menu principal
            sRet = "reactivar";
            sesion.setAttribute("generacionFace", "");
            pager.setSRet(sRet);
        }

        //-----------------------------------AXNs PARA RENOMBRAR ARCHIVOS--------------------------------------
        String axntmp = null;
        if ("".equals(forma.getAxn()) || forma.getAxn() == null)
            axntmp = "   ";
        else
            axntmp = forma.getAxn();
        if (axntmp.startsWith("renombrar")) {
            HashMap map;
            //**ACA OBTENEMOS EL PATH Y NOMBRE DEL ARCHIVO A PROCESAR DE LA TABLA DE PARAMETROS GENERALES**
            try {
                regs = TDCMngr.getTdcRenamePath();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    map = (HashMap)i.next();
                    if (Constants.TDC_RECEPTION_PATH.equals(map.get("NAME")))
                        pathRead = (String)map.get("VALUE");
                    else
                        pathReaded = (String)map.get("VALUE");
                }
            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("cajaexterna.NoPath"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
        }

        if ("renombrar.aceptar".equals(forma.getAxn())) {
            TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
            String fileName = tdcForm.getArchivo();
            int bandera = 0;
            String newFileName = 
                tdcForm.getNewArchivo(); // Nombre del archivo a renombrar
            try { // con esto valido que el archivo no exista
                DomiciliacionMngr.getRegistros(pathReaded + newFileName + 
                                               ".txt");
                bandera = 1;
            } catch (Exception e) {
                log.error(e);
                bandera = 0;
            }
            if (bandera == 0) {
                try {
                    CajaExternaMngr.filesCopyDelete(pathRead + fileName, 
                                                    pathReaded + newFileName + 
                                                    ".txt");
                    forma.setAxn("renombrar.find");
                } catch (IOException e) {
                    aes.add("mensajeDeError", 
                            new ActionMessage("domiciliacion.invalidname"));
                    saveErrors(request, aes);
                    log.error(e.getMessage());
                    forma.setAxn("renombrar.find");
                }
            } else {
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.nombreexiste"));
                saveErrors(request, aes);
                forma.setAxn("renombrar.find");
            }

        }
        /*
        if ("renombrar.changeName".equals(forma.getAxn())) {
            TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
            String fileName = 
                tdcForm.getArchivo(); // Nombre del archivo a renombrar

            try {
                String newFileName = 
                    DomiciliacionMngr.getNombreSugerido(pathRead, pathReaded, 
                                                        fileName);
                if (!newFileName.equals("Formato no conocido")) {
                    tdcForm.setNewArchivo(newFileName);
                    tdcForm.setArchivo(fileName);
                    request.setAttribute("archivo", fileName);
                    sRet = "renombrarEdit";
                } else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("domiciliacion.formaterror"));
                    saveErrors(request, aes);
                    forma.setAxn("renombrar.find");
                }
            } catch (IOException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.Generado"));
                saveErrors(request, aes);
                log.error(e.getMessage());
                forma.setAxn("renombrar.find");
            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                log.error(e.getMessage());
                forma.setAxn("renombrar.find");
            }
        }
        */
        // Este axn findArchivo, nos regresa en el pager una lista con los nombre de los
        //archivos que encontró en el path que tomamos de la tabla de Parametros Generales
        if ("renombrar.find".equals(forma.getAxn())) {
            File dir = new File(pathRead);
            String[] list = dir.list();
            int j = 0;
            ArrayList sList = new ArrayList();
            while (j < (list==null?0:list.length)) {
                sList.add(list[j]);
                j++;
            }
            int pgSize = us.getPageSize();
            pager.setPager(sList);
            pager.setPageSize(pgSize);
            sRet = "renombrar";
            pager.setSRet(sRet);
        }
        //-----------------------------------AXNs PARA APLICAR ARCHIVOS--------------------------------------
        if (axntmp.startsWith("aplicar")) {
            HashMap map;
            //**ACA OBTENEMOS EL PATH Y NOMBRE DEL ARCHIVO A PROCESAR DE LA TABLA DE PARAMETROS GENERALES**
            try {
                regs = TDCMngr.getTdcProcesedPath();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    map = (HashMap)i.next();
                    if (Constants.TDC_RECEPTION_PATH.equals(map.get("NAME")))
                        pathRead = (String)map.get("VALUE");
                    else
                        pathReaded = (String)map.get("VALUE");
                }
            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("cajaexterna.NoPath"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
        }
        if ("aplicar.findtype".equals(forma.getAxn())) {
            TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
            String fileName = 
                tdcForm.getArchivo(); // Nombre del archivo a aplicar
            if (fileName.startsWith("1r") || fileName.startsWith("1R") || fileName.endsWith(Constants.EXTENSION_AFIRME_RESPUESTA) || fileName.endsWith(Constants.EXTENSION_AFIRME_RESPUESTA.toUpperCase()) || fileName.toUpperCase().startsWith("MEXICO-LOCAL-ACH")|| fileName.toUpperCase().startsWith("MÉXICO-LOCAL-ACH"))
                forma.setAxn("aplicar.respcobro");
            //else if (fileName.startsWith("rl") || fileName.startsWith("RL"))
            //    forma.setAxn("aplicar.respliquida");fileName
            else {
                aes.add("mensajeDeError", 
                        new ActionMessage("tdcPagAut.invalidname"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            }
        }
        //-----------------AXN PARA APLICAR UN ARCHIVO DE RESPUESTA DE COBRO------------------------
        if ("aplicar.respcobro".equals(forma.getAxn())) {
            try {
                TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
                Date dNow = new Date();
                String fileName = tdcForm.getArchivo(); // Nombre archivo a aplicar
                //if (TDCMngr.getNombreSugerido(pathRead, pathReaded, fileName).startsWith("1r")) {
                if(fileName.startsWith("1r") || fileName.toUpperCase().startsWith("MEX") || fileName.toUpperCase().startsWith("MÉX")|| fileName.endsWith(Constants.EXTENSION_AFIRME_RESPUESTA) || fileName.endsWith(Constants.EXTENSION_AFIRME_RESPUESTA.toUpperCase())) {
                    List lTmp = TDCMngr.getRegistros(pathRead, fileName);
                    Connection con;
                    con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                                       
                    try {
                        List rList = new ArrayList();
                        List regCobrado = null;
                        List regNoCobrado = null;
                        List lCobradoAccount = new ArrayList();
                        List lNoCobradoAccount = new ArrayList();
                        String CreditoValue = "";
                        
                        if(fileName.startsWith("1r")){
                            CreditoValue = "PA";
                            rList = TDCMngr.putReasonRejection(fileName, lTmp, lCobradoAccount, lNoCobradoAccount,  us, con);   
                        }
                        if(fileName.toUpperCase().startsWith("MEX") || fileName.toUpperCase().startsWith("MÉX")) {
                            CreditoValue = "HSBC-C-E.";
                            rList = TDCMngr.putReasonRejectionHSBC(fileName, lTmp, lCobradoAccount, lNoCobradoAccount,  us, con);  
                        }
                        if(fileName.endsWith(Constants.EXTENSION_AFIRME_RESPUESTA) || fileName.endsWith(Constants.EXTENSION_AFIRME_RESPUESTA.toUpperCase())) {
                            CreditoValue = "AFIRME_CREDITO";
                            rList = TDCMngr.putReasonRejectionAfirme(fileName, lTmp, lCobradoAccount, lNoCobradoAccount,  us, con);  
                        }
                        
                         
                        //rList = TDCMngr.putReasonRejection(fileName, lTmp, lCobradoAccount, lNoCobradoAccount,  us, con);
                        regCobrado = (List)rList.get(0); //registros cobrados
                        regNoCobrado = (List)rList.get(1); //registros no cobrados
                        File directorio = new File(pathReaded + Constants.DOMICILIACION_DATE_FORMAT.format(dNow));
                        directorio.mkdir();
                        CajaExternaMngr.filesCopyNotDelete(pathRead+fileName,pathReaded+Constants.DOMICILIACION_DATE_FORMAT.format(dNow)+"/" + fileName);
                        ///generamos archivo en caja externa de los registros que fueron aceptados
                         long filenoCobrado = 0;
                         long fileCobrado = 0;
                         long cuentaCobrado = Long.parseLong(lCobradoAccount.get(0).toString());
                         long cuentaNoCobrado = Long.parseLong(lNoCobradoAccount.get(0).toString());
                         if (regNoCobrado.size() > 0 || !regNoCobrado.isEmpty())
                             filenoCobrado = regNoCobrado.size();
                         if (regCobrado.size() > 0 || !regCobrado.isEmpty())
                             fileCobrado = regCobrado.size();
                         long numArchivo = 1;
                         String pathCajaExterna = null;
                         String fileCajaExternaName;
                         fileCajaExternaName = CreditoValue + Constants.DOMICILIACION_DATE_FORMAT.format(dNow)+"_" + numArchivo+".txt";
                         String pathUp = DomiciliacionMngr.getPathUpExternaLeer();
                         File dir = new File(pathUp);
                         String[] list = dir.list();
                         for (int i = 0; i < list.length; i++) {
                             String nombreArchivo = list[i];
                             if (nombreArchivo.equals(fileCajaExternaName)) { //el archivo ya existe y ponemos un nuevo nombre
                                 numArchivo++;
                                 fileCajaExternaName = 
                                         CreditoValue + Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                         "_" + numArchivo + ".txt";
                                 i = -1;
                             }
                         }
                         fileCajaExternaName = fileCajaExternaName.substring(0, fileCajaExternaName.length() - 4);
                         HashMap map;
                         regs = Payments2DAO.getParameters();
                         for (Iterator i = regs.iterator(); i.hasNext(); ) {
                             map = (HashMap)i.next();
                             if ("FILE_TO_READ_PATH".equals(map.get("NAME")))
                                 pathCajaExterna = (String)map.get("VALUE");
                         }
                         TDCMngr.generaArchivoCajaExterna(pathCajaExterna, fileCajaExternaName, regCobrado);
                         File directorio2 = new File(pathReaded + Constants.DOMICILIACION_DATE_FORMAT.format(dNow));
                         directorio2.mkdir();
                         CajaExternaMngr.filesCopyDelete(pathRead + fileName, 
                                                         pathReaded + 
                                                         Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                                         "/" + fileName);
                        ///
                        request.setAttribute("archivo", fileCajaExternaName);
                        request.setAttribute("cuentaCobrado", 
                                             new Long(cuentaCobrado));
                        request.setAttribute("cuentaNoCobrado", 
                                             new Long(cuentaNoCobrado));
                        request.setAttribute("totalSistema", 
                                             new Long(cuentaCobrado + 
                                                      cuentaNoCobrado));
                        request.setAttribute("fileCobrado", 
                                             new Long(fileCobrado));
                        request.setAttribute("fileNoCobrado", 
                                             new Long(filenoCobrado));
                        request.setAttribute("totalArchivo", 
                                             new Long(fileCobrado + 
                                                      filenoCobrado));
                        request.setAttribute("archivoOrg",fileName);
                        sRet = "aplicarRespLq";
                        con.commit();
                    } catch (Exception e) {
                        log.error(e.getMessage());
                        aes.add("mensajeDeError", 
                                new ActionMessage("tdcPagAut.errorDB"));
                        saveErrors(request, aes);
                        forma.setAxn("aplicar.find");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                }  else{
                    aes.add("mensajeDeError", 
                            new ActionMessage("tdcPagAut.respvalerror"));
                    saveErrors(request, aes);
                    forma.setAxn("aplicar.find");
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("tdcPagAut.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (IOException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("tdcPagAut.Generado"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            }
        }
        //-----------------------------------AXN PARA APLICAR UN ARCHIVO DE RESP DE LIQUIDACION----------------
        if ("aplicar.respliquida".equals(forma.getAxn())) {
            try {
                TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
                Date dNow = new Date();
                String fileName = tdcForm.getArchivo(); // Nombre archivo a aplicar
                if (TDCMngr.getNombreSugerido(pathRead, pathReaded, 
                                                        fileName).startsWith("rl")) {
                    HisTDCDO dotmp = new HisTDCDO();
                    Connection con;
                    con = 
        DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                    List regCobrado = null;
                    List regNoCobrado = null;
                    List rList = 
                        TDCMngr.getCuentasUpdate(pathRead, fileName, 
                                                           us);

                    try {
                        regCobrado = (List)rList.get(0); //registros cobrados
                        regNoCobrado = 
                                (List)rList.get(1); //registros no cobrados
                        long filenoCobrado = 0;
                        long fileCobrado = 0;
                        long cuentaCobrado = 0;
                        long cuentaNoCobrado = 0;
                        if (regNoCobrado.size() > 0 || !regNoCobrado.isEmpty())
                            filenoCobrado = regNoCobrado.size();
                        if (regCobrado.size() > 0 || !regCobrado.isEmpty())
                            fileCobrado = regCobrado.size();
                        for (Iterator i = regCobrado.iterator(); i.hasNext();) {
                            dotmp = (HisTDCDO)i.next();
                            HisTDCDO doFilter = new HisTDCDO();
                            doFilter.setAccId(dotmp.getAccId());
                            doFilter.setPaidByBankFlag(Constants.UNKNOW);
                            int cobrado = HisTDCDAO.update(dotmp,doFilter,con);
                            cuentaCobrado = cuentaCobrado + cobrado;
                        }
                        for (Iterator i = regNoCobrado.iterator(); i.hasNext();){
                            dotmp = (HisTDCDO)i.next();
                            HisTDCDO doFilter = new HisTDCDO();
                            doFilter.setAccId(dotmp.getAccId());
                            doFilter.setPaidByBankFlag(Constants.UNKNOW);
                            int noCobrado = HisTDCDAO.update(dotmp,doFilter,con);
                            cuentaNoCobrado = cuentaNoCobrado + noCobrado;
                        }
                        String fileCajaExternaName;
                        String pathCajaExterna = null;
                        long numArchivo = 1;
                        //debo de verificar si me trae los archivos de ese directorio
                        fileCajaExternaName = "PA"+Constants.DOMICILIACION_DATE_FORMAT.format(dNow)+"_"+numArchivo+".txt";
                        String pathUp = TDCMngr.getPathUpExternaLeer();
                        File dir = new File(pathUp);
                        String[] list = dir.list();
                        for (int i = 0; i < list.length; i++) {
                            String nombreArchivo = list[i];
                            if (nombreArchivo.equals(fileCajaExternaName)) { //el archivo ya existe y ponemos un nuevo nombre
                                numArchivo++;
                                fileCajaExternaName = 
                                        "PA" + Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                        "_" + numArchivo + ".txt";
                                i = -1;
                            }
                        }
                        fileCajaExternaName = fileCajaExternaName.substring(0, fileCajaExternaName.length()-4);
                        HashMap map;
                        regs = Payments2DAO.getParameters();
                        for (Iterator i = regs.iterator(); i.hasNext(); ) {
                            map = (HashMap)i.next();
                            if ("FILE_TO_READ_PATH".equals(map.get("NAME")))
                                pathCajaExterna = (String)map.get("VALUE");
                        }
                        TDCMngr.generaArchivoCajaExterna(pathCajaExterna, 
                                                                   fileCajaExternaName, 
                                                                   regCobrado);
                        File directorio = 
                            new File(pathReaded + Constants.DOMICILIACION_DATE_FORMAT.format(dNow));
                        directorio.mkdir();
                        CajaExternaMngr.filesCopyDelete(pathRead + fileName, 
                                                        pathReaded + 
                                                        Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                                        "/" + fileName);

                        request.setAttribute("archivo", fileName);
                        request.setAttribute("cuentaCobrado", 
                                             new Long(cuentaCobrado));
                        request.setAttribute("cuentaNoCobrado", 
                                             new Long(cuentaNoCobrado));
                        request.setAttribute("totalSistema", 
                                             new Long(cuentaCobrado + 
                                                      cuentaNoCobrado));
                        request.setAttribute("fileCobrado", 
                                             new Long(fileCobrado));
                        request.setAttribute("fileNoCobrado", 
                                             new Long(filenoCobrado));
                        request.setAttribute("totalArchivo", 
                                             new Long(fileCobrado + 
                                                      filenoCobrado));
                        sRet = "aplicarRespLq";
                        con.commit();
                    } catch (Exception e) {
                        log.error(e.getMessage());
                        aes.add("mensajeDeError", 
                                new ActionMessage("tdcPagAut.errorDB"));
                        saveErrors(request, aes);
                        forma.setAxn("aplicar.find");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                } else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("tdcPagAut.respvalerror"));
                    saveErrors(request, aes);
                    forma.setAxn("aplicar.find");
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("tdcPagAut.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (ParseException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("tdcPagAut.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (IOException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("tdcPagAut.Generado"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            }

        }
        //----------------------------AXN PARA BUSCAR ARCHIVOS PARA APLICAR-------------------------
        if ("aplicar.find".equals(forma.getAxn())) {
            TDCTarjetaCreditoForm tdcForm = (TDCTarjetaCreditoForm)forma;
            log.error("tdcForm.getBankId() = " + tdcForm.getBankId());
            long bankIdService = Long.parseLong(tdcForm.getBankId());
            File dir = new File(pathRead);
            String[] list = dir.list();
            int j = 0;
            ArrayList sList = new ArrayList();
            while (j < (list==null?0:list.length)) {
                String idBank = list[j].substring(0,2);
                if(bankIdService == Constants.ID_BANCOMER_DOM){
                   if(list[j].startsWith("1r") || list[j].startsWith("1R"))
                       sList.add(list[j]);
                }
                else if(bankIdService == Constants.ID_AFIRME_DOM){
                    if(list[j].endsWith(Constants.EXTENSION_AFIRME_RESPUESTA) || 
                       list[j].endsWith(Constants.EXTENSION_AFIRME_RESPUESTA.toUpperCase()))
                        sList.add(list[j]);
                } 
                else if(bankIdService == Constants.ID_HSBC_DOM){
                            if(list[j].toUpperCase().startsWith("MEX")|| list[j].toUpperCase().startsWith("MÉX"))
                                sList.add(list[j]);
             }           
                j++;
            }
            int pgSize = us.getPageSize();
            pager.setPager(sList);
            pager.setPageSize(pgSize);
            sRet = "aplicar";
            pager.setSRet(sRet);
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

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        return null;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("tdc.subsistema.SUBID") == 
                null) { 
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp =
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("TODOS");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tdc.subsistema.SUBID", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("tdc.sectores.SECID") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("TODOS");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tdc.sectores.SECID", (Object)lTmp);
            }

            if (sesion.getAttribute("tdcGeneracion.BANKID") == null) {
                CatBanksDO doOrder = new CatBanksDO();
                doOrder.setBankDescription("");
                CatBanksDO doFilter = new CatBanksDO();
                doFilter.setBankTdcCreditFlag(Constants.DOMI_FLAG);
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                //CatBanksDO doTmp = new CatBanksDO();
                //doTmp.setBankId(-1);
                //doTmp.setBankDescription("TODOS");
                //lTmp.add(0, doTmp);
                sesion.setAttribute("tdcGeneracion.BANKID", (Object)lTmp);
            }
            if (sesion.getAttribute("sectores.SECIDN") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectores.SECIDN", (Object)lTmp);
            }
            if (sesion.getAttribute("subsistema.SUBIDN") == 
                null) { 
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp =
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistema.SUBIDN", 
                                    (Object)lTmp);
            }
            
         
            

        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }
    
    public String getFileNameTDCAfirme(String consec, Date dNow){
        String noAfiliacion = String.valueOf(TDCMngr.getNumeroAfiliacionAfirme(1));
        String prefijo = "SCAENT"; //Constante
        String idComercio = noAfiliacion.substring(noAfiliacion.length() - 4, noAfiliacion.length()); //Los ultimos 4 digitos del numero de afiliación
        String ConstanteD = "D"; //Constante
        String fecha = Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(2,4) +
                       Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(4,6) +
                       Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(6,8); // Formato de fecha AAMMDD año, mes, día
        String ConstanteER = "ER"; //Constante
        String nconsec = consec.substring(1,3); //Numero consecutivo 00
        String extension = Constants.EXTENSION_AFIRME_ENVIO; //Extensión .ftp
        
        return prefijo + idComercio + ConstanteD + fecha + ConstanteER +
                          nconsec + extension;
    }
    protected List buildRowsForDeleteCtas(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            HisTDCDO doFilter = new HisTDCDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }
    protected int deleteManyCtas(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = HisTDCDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }
    protected List buildRowsForInsertCtas(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            HisTdcCanceledDO doFilter = new HisTdcCanceledDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }
    public static int InsertTdcCanceled(List lRows, 
                                     Connection conGlobal) throws SQLException {
        int iRet = 0;
        HisTdcCanceledDO doRow = new HisTdcCanceledDO();

        for (Iterator i = lRows.iterator(); i.hasNext(); ) {
            try {
                doRow = new HisTdcCanceledDO();
                doRow = (HisTdcCanceledDO)i.next();
                /////

                /////
                iRet += HisTdcCanceledDAO.insert(doRow, conGlobal);

            }catch (SQLException ex) {
                throw new SQLException(ex.getMessage());
            } 
        }
        return iRet;
    }
}

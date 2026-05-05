package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.BankDomiciliationDO;
import com.tecmty.db.bean.CatBanksDO;
import com.tecmty.db.bean.DomiciliacionGenVO;
import com.tecmty.db.bean.DomiciliacionReactivarVO;
import com.tecmty.db.bean.HisDomiciliationCanceledDO;
import com.tecmty.db.bean.HisDomiciliationDO;
import com.tecmty.db.bean.RoutesRangeDO;
import com.tecmty.db.bean.RutasDO;
import com.tecmty.db.bean.RutasVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.BankDomiciliationDAO;
import com.tecmty.db.dao.CatBanksDAO;
import com.tecmty.db.dao.HisDomiciliationCanceledDAO;
import com.tecmty.db.dao.HisDomiciliationDAO;
import com.tecmty.db.dao.LotesDAO;
import com.tecmty.db.dao.Payments2DAO;
import com.tecmty.db.dao.RoutesRangeDAO;
import com.tecmty.db.dao.RutasDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.CajaExternaMngr;
import com.tecmty.mngr.DomiciliacionMngr;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.TDCMngr;
import com.tecmty.struts.form.DomiciliacionForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.DiasHabilesUtil;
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


public class DomiciliacionAction extends ActionBase {
    private static Log log = LogFactory.getLog(DomiciliacionAction.class);

    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws IOException, 
                                                  ServletException, 
                                                  SCAException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        ActionErrors aes = getErrors(request);
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        if (pager != null){
            pager.setPager(new ArrayList());
            pager.setPageSize(1);
        }
        List regs = null; //Lista  para los registros de busquedas
        String pathRead = ""; // Para almacenar path de archivos a procesar
        String pathReaded = ""; // Path de archivos renonbrados
        
        
        /* Filtro del banco al buscar */
        String queryBanco = "";
        DomiciliacionForm lol = (DomiciliacionForm)forma;       
        
        //--------------------------------------------------------------------------------------------------
        //---------------------------------AXN QUE LIMPIA MI SESION AL ENTRAR--------------------------------
        //--------------------------------------------------------------------------------------------------
        if ("".equals(forma.getAxn())) { //Limpiamos la sesion de atributos
            sesion.removeAttribute("regsImprimir");
            sesion.removeAttribute("banco");
            sesion.removeAttribute("bancoId");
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
        //--------------------------------------------------------------------------------------------------*
        if ("findReporte".equals(forma.getAxn())) {
            DomiciliacionForm domiForm = (DomiciliacionForm)forma; // TODO
            try {
                regs = BankDomiciliationDAO.getBankDomiSubSec(Long.parseLong(domiForm.getBankIdr()), 
                                             Long.parseLong(domiForm.getBankId()),  
                                             Long.parseLong(domiForm.getSubId()),
                                             Long.parseLong(domiForm.getSecId())
                                       );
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
    /*   //--------------------------------------------------------------------------------------------------
        //-----------------------AXN PARA BUSCAR EN FLUJO REPORTE SIN FILTROS-------------------------------
        //--------------------------------------------------------------------------------------------------
        if ("findReporteNoF".equals(forma.getAxn())) {
            try {
                regs = BankDomiciliationDAO.getBankDomiTodo(queryBanco);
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
            DomiciliacionForm domiForm = (DomiciliacionForm)forma;
            try {
                regs = 
                BankDomiciliationDAO.getBankDomiSec(Long.parseLong(domiForm.getSecId()), queryBanco);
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
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                regs = 
                BankDomiciliationDAO.getBankDomiSub(Long.parseLong(domiForm.getSubId()), queryBanco);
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
        }*/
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
        if ("findGeneracion".equals(forma.getAxn())) {
            try {
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                regs = 
            //    DomiciliacionMngr.getDomiciliacionGenTodoVO( Long.parseLong(domiForm.getBankIdr()),
                DomiciliacionMngr.getDomiciliacionGeneracion( Long.parseLong(domiForm.getBankIdr()),  //getDomiciliacionGenTodoVO

                                             Long.parseLong(domiForm.getBankId()),
                                             Long.parseLong(domiForm.getSubId()),
                                             Long.parseLong(domiForm.getSecId()) );

                /*CatBanksDO doOrder = new CatBanksDO();
                doOrder.setBankId(0);
                CatBanksDO doFilter = new CatBanksDO();
                doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                doFilter.setBankId(Long.valueOf(domiForm.getBankId()).longValue());
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);*/
                List lTmp = new ArrayList();
                List TmpR = new ArrayList(); 

                 if(domiForm.getBankId().equals("-1")){
                     CatBanksDO doTmp = new CatBanksDO();
                     doTmp.setBankDescription("TODOS");
                     lTmp.add(doTmp);
                 }
                 else{
                     CatBanksDO doOrder = new CatBanksDO();
                     doOrder.setBankId(0);
                     CatBanksDO doFilter = new CatBanksDO();
                     doFilter.setDomServiceDebitFlag(Constants.DOMI_FLAG);
                     doFilter.setBankId(Long.valueOf(domiForm.getBankId()).longValue());
                     lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                 }
                if(domiForm.getBankIdr().equals("0")){
                    CatBanksDO doTmp = new CatBanksDO();
                    doTmp.setBankDescription("TODOS");
                    TmpR.add(doTmp);
                }
                else{
                    CatBanksDO doOrder = new CatBanksDO();
                    doOrder.setBankId(0);
                    CatBanksDO doFilter = new CatBanksDO();
                    //doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                    doFilter.setBankId(Long.valueOf(domiForm.getBankIdr()).longValue());
                    TmpR = CatBanksDAO.select(doFilter, doOrder, null);
                }
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                                                                                                      
                sesion.setAttribute("bancoR", 
                                    ((CatBanksDO)TmpR.get(0)).getBankDescription());
                
                //Pasar id del banco
                sesion.setAttribute("bancoId", 
                                      String.valueOf(   ((CatBanksDO)lTmp.get(0)).getBankId()  )      );
                //EN CASO QUE SEA -1 PINTAR "TODOS" 
                if (domiForm.getSecId().equals("-1"))
                  sesion.setAttribute("sector", "TODOS");
                else
                sesion.setAttribute("sector", domiForm.getSecId());
                
                if (domiForm.getSubId().equals("-1"))
                 sesion.setAttribute("subsistema", "TODOS");
                else
                sesion.setAttribute("subsistema", domiForm.getSubId());
               
                List regsListos = new ArrayList();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    DomiciliacionGenVO domiVO = (DomiciliacionGenVO)i.next();
                    if (domiVO.getConsumo() > domiVO.getTope())
                        domiVO.setIncidenciadomiciliar("ARRIBA DEL LIMITE");
                    else
                        domiVO.setIncidenciadomiciliar("NORMAL");
                    regsListos.add(domiVO);
                }
                if (regsListos.size() > 0)
                    sesion.setAttribute("generacionFace", "Generar");
                else
                    sesion.setAttribute("generacionFace", "");
                sesion.setAttribute("lista", (Object)regsListos);
                int pgSize = us.getPageSize();
                pager.setPager(regsListos);
                pager.setPageSize(pgSize);
                forma.reset(mapping,request);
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
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                regs = 
            //    DomiciliacionMngr.getDomiciliacionGenTodoVO( Long.parseLong(domiForm.getBankIdr()),
                DomiciliacionMngr.getDomiciliacionReactivarCtas( Long.parseLong(domiForm.getBankIdr()),  //getDomiciliacionGenTodoVO

                                             Long.parseLong(domiForm.getBankId()),
                                             Long.parseLong(domiForm.getSubId()),
                                             Long.parseLong(domiForm.getSecId()) );

                /*CatBanksDO doOrder = new CatBanksDO();
                doOrder.setBankId(0);
                CatBanksDO doFilter = new CatBanksDO();
                doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                doFilter.setBankId(Long.valueOf(domiForm.getBankId()).longValue());
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);*/
                List lTmp = new ArrayList();
                List TmpR = new ArrayList(); 

                 if(domiForm.getBankId().equals("-1")){
                     CatBanksDO doTmp = new CatBanksDO();
                     doTmp.setBankDescription("TODOS");
                     lTmp.add(doTmp);
                 }
                 else{
                     CatBanksDO doOrder = new CatBanksDO();
                     doOrder.setBankId(0);
                     CatBanksDO doFilter = new CatBanksDO();
                     doFilter.setDomServiceDebitFlag(Constants.DOMI_FLAG);
                     doFilter.setBankId(Long.valueOf(domiForm.getBankId()).longValue());
                     lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                 }
                if(domiForm.getBankIdr().equals("0")){
                    CatBanksDO doTmp = new CatBanksDO();
                    doTmp.setBankDescription("TODOS");
                    TmpR.add(doTmp);
                }
                else{
                    CatBanksDO doOrder = new CatBanksDO();
                    doOrder.setBankId(0);
                    CatBanksDO doFilter = new CatBanksDO();
                    //doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                    doFilter.setBankId(Long.valueOf(domiForm.getBankIdr()).longValue());
                    TmpR = CatBanksDAO.select(doFilter, doOrder, null);
                }
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                                                                                                      
                sesion.setAttribute("bancoR", 
                                    ((CatBanksDO)TmpR.get(0)).getBankDescription());
                
                //Pasar id del banco
                sesion.setAttribute("bancoId", 
                                      String.valueOf(   ((CatBanksDO)lTmp.get(0)).getBankId()  )      );
                //EN CASO QUE SEA -1 PINTAR "TODOS" 
                if (domiForm.getSecId().equals("-1"))
                  sesion.setAttribute("sector", "TODOS");
                else
                sesion.setAttribute("sector", domiForm.getSecId());
                
                if (domiForm.getSubId().equals("-1"))
                 sesion.setAttribute("subsistema", "TODOS");
                else
                sesion.setAttribute("subsistema", domiForm.getSubId());
               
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
            DomiciliacionForm domiForm = (DomiciliacionForm)forma;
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
                
                List Delete = buildRowsForDeleteCtas(domiForm, request);
                
                long AccId =0;
                long AccIdHis =0;
                for (Iterator i =Delete.iterator();i.hasNext(); ) {
                    HisDomiciliationDO domTmp = 
                        (HisDomiciliationDO)i.next();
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
                deleteManyCtas(buildRowsForDeleteCtas(domiForm, request), con);
                
                
                Date dNowMillis = 
                    new Timestamp(System.currentTimeMillis());
                
                for(Iterator i= lRegs.iterator(); i.hasNext();){
                    DomiciliacionReactivarVO doTmp = (DomiciliacionReactivarVO)i.next();
                    
                    HisDomiciliationCanceledDO doRow = new HisDomiciliationCanceledDO();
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
                InsertDomiciliacionCanceled(lInsertReactivar,con);//Insertamos en HIS_DIMICILIATION_CANCELED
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
        if ("findGeneracionNoF".equals(forma.getAxn())) {
            try {
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                regs = 
                DomiciliacionMngr.getDomiciliacionGeneracion( Long.parseLong(domiForm.getBankIdr()),  //getDomiciliacionGenTodoVO
                                             Long.parseLong(domiForm.getBankId()),
                                             0,
                                             0 );
                List lTmp = new ArrayList();
                List TmpR = new ArrayList(); 
                if(domiForm.getBankId().equals("-1")){
                    CatBanksDO doTmp = new CatBanksDO();
                    doTmp.setBankDescription("TODOS");
                    lTmp.add(doTmp);
                }
                else{
                    CatBanksDO doOrder = new CatBanksDO();
                    doOrder.setBankId(0);
                    CatBanksDO doFilter = new CatBanksDO();
                    doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                    doFilter.setBankId(Long.valueOf(domiForm.getBankId()).longValue());
                    lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                }
                if(domiForm.getBankIdr().equals("0")){
                    CatBanksDO doTmp = new CatBanksDO();
                    doTmp.setBankDescription("TODOS");
                    TmpR.add(doTmp);
                }
                else{
                    CatBanksDO doOrder = new CatBanksDO();
                    doOrder.setBankId(0);
                    CatBanksDO doFilter = new CatBanksDO();
                    doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                    doFilter.setBankId(Long.valueOf(domiForm.getBankIdr()).longValue());
                    TmpR = CatBanksDAO.select(doFilter, doOrder, null);
                }
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                sesion.setAttribute("bancoR", 
                                    ((CatBanksDO)TmpR.get(0)).getBankDescription());
                                    
                //Pasar id del banco
                sesion.setAttribute("bancoId", 
                                       String.valueOf(   ((CatBanksDO)lTmp.get(0)).getBankId()  )      );
                
                sesion.setAttribute("sector", "TODOS");
                sesion.setAttribute("subsistema", "TODOS");
                List regsListos = new ArrayList();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    DomiciliacionGenVO domiVO = (DomiciliacionGenVO)i.next();
                    if (domiVO.getConsumo() > domiVO.getTope())
                        domiVO.setIncidenciadomiciliar("ARRIBA DEL LIMITE");
                    else
                        domiVO.setIncidenciadomiciliar("NORMAL");
                    regsListos.add(domiVO);
                }
                if (regsListos.size() > 0)
                    sesion.setAttribute("generacionFace", "Generar");
                else
                    sesion.setAttribute("generacionFace", "");
                sesion.setAttribute("lista", (Object)regsListos);
                int pgSize = us.getPageSize();
                pager.setPager(regsListos);
                pager.setPageSize(pgSize);
                forma.reset(mapping,request);
                sRet = "generacion";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        if ("findGeneracionSubsis".equals(forma.getAxn())) {
            try {
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                regs = 
//DomiciliacionMngr.getDomiciliacionGenTodoVO( Long.parseLong(domiForm.getBankIdr()),
                DomiciliacionMngr.getDomiciliacionGeneracion( Long.parseLong(domiForm.getBankIdr()),  //getDomiciliacionGenTodoVO

                                             Long.parseLong(domiForm.getBankId()),
                                             Long.parseLong(domiForm.getSubId()),
                                             0 );
                
                List lTmp = new ArrayList();
                List TmpR = new ArrayList();
                /*   CatBanksDO doOrder = new CatBanksDO();
                    doOrder.setBankId(0);
                  CatBanksDO doFilter = new CatBanksDO();
                doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                if(!domiForm.getBankId().equals("-1"))
                    doFilter.setBankId(Long.valueOf(domiForm.getBankId()).longValue());
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());*/
                 if(domiForm.getBankId().equals("-1")){
                     CatBanksDO doTmp = new CatBanksDO();
                     doTmp.setBankDescription("TODOS");
                     lTmp.add(doTmp);
                 }
                 else{
                     CatBanksDO doOrder = new CatBanksDO();
                     doOrder.setBankId(0);
                     CatBanksDO doFilter = new CatBanksDO();
                     doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                     doFilter.setBankId(Long.valueOf(domiForm.getBankId()).longValue());
                     lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                 }
                if(domiForm.getBankIdr().equals("0")){
                    CatBanksDO doTmp = new CatBanksDO();
                    doTmp.setBankDescription("TODOS");
                    TmpR.add(doTmp);
                }
                else{
                    CatBanksDO doOrder = new CatBanksDO();
                    doOrder.setBankId(0);
                    CatBanksDO doFilter = new CatBanksDO();
                    doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                    doFilter.setBankId(Long.valueOf(domiForm.getBankIdr()).longValue());
                    TmpR = CatBanksDAO.select(doFilter, doOrder, null);
                }
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                                    
                sesion.setAttribute("bancoR", 
                                    ((CatBanksDO)TmpR.get(0)).getBankDescription());
                                    
                 //Pasar id del banco
                 sesion.setAttribute("bancoId", 
                                       String.valueOf(   ((CatBanksDO)lTmp.get(0)).getBankId()  )      );
                                     
                sesion.setAttribute("sector", "TODOS");
                sesion.setAttribute("subsistema", domiForm.getSubId());
                List regsListos = new ArrayList();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    DomiciliacionGenVO domiVO = (DomiciliacionGenVO)i.next();
                    if (domiVO.getConsumo() > domiVO.getTope())
                        domiVO.setIncidenciadomiciliar("ARRIBA DEL LIMITE");
                    else
                        domiVO.setIncidenciadomiciliar("NORMAL");
                    regsListos.add(domiVO);
                }
                if (regsListos.size() > 0)
                    sesion.setAttribute("generacionFace", "Generar");
                else
                    sesion.setAttribute("generacionFace", "");
                sesion.setAttribute("lista", (Object)regsListos);
                int pgSize = us.getPageSize();
                pager.setPager(regsListos);
                pager.setPageSize(pgSize);
                forma.reset(mapping,request);
                sRet = "generacion";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        if ("findGeneracionSector".equals(forma.getAxn())) {
            try {
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                regs = 
            //    DomiciliacionMngr.getDomiciliacionGenTodoVO( Long.parseLong(domiForm.getBankIdr()),
                DomiciliacionMngr.getDomiciliacionGeneracion( Long.parseLong(domiForm.getBankIdr()),  //getDomiciliacionGenTodoVO

                                             Long.parseLong(domiForm.getBankId()),
                                             0,
                                             Long.parseLong(domiForm.getSecId()) );
                                           
                /*CatBanksDO doOrder = new CatBanksDO();
                doOrder.setBankId(0);
                CatBanksDO doFilter = new CatBanksDO();
                doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                doFilter.setBankId(Long.valueOf(domiForm.getBankId()).longValue());
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);*/
                 List lTmp = new ArrayList();
                 List TmpR = new ArrayList();
                 if(domiForm.getBankId().equals("-1")){
                     CatBanksDO doTmp = new CatBanksDO();
                     doTmp.setBankDescription("TODOS");
                     lTmp.add(doTmp);
                 }
                 else{
                     CatBanksDO doOrder = new CatBanksDO();
                     doOrder.setBankId(0);
                     CatBanksDO doFilter = new CatBanksDO();
                     doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                     doFilter.setBankId(Long.valueOf(domiForm.getBankId()).longValue());
                     lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                 }
                if(domiForm.getBankIdr().equals("0")){
                    CatBanksDO doTmp = new CatBanksDO();
                    doTmp.setBankDescription("TODOS");
                    TmpR.add(doTmp);
                }
                else{
                    CatBanksDO doOrder = new CatBanksDO();
                    doOrder.setBankId(0);
                    CatBanksDO doFilter = new CatBanksDO();
                    doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                    doFilter.setBankId(Long.valueOf(domiForm.getBankIdr()).longValue());
                    TmpR = CatBanksDAO.select(doFilter, doOrder, null);
                }
                sesion.setAttribute("banco", 
                                    ((CatBanksDO)lTmp.get(0)).getBankDescription());
                                    
                sesion.setAttribute("bancoR", 
                                    ((CatBanksDO)TmpR.get(0)).getBankDescription());
                                    
                 //Pasar id del banco
                 sesion.setAttribute("bancoId", 
                                       String.valueOf(   ((CatBanksDO)lTmp.get(0)).getBankId()  )      );
                                     
                sesion.setAttribute("sector", domiForm.getSecId());
                sesion.setAttribute("subsistema", "TODOS");
                List regsListos = new ArrayList();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    DomiciliacionGenVO domiVO = (DomiciliacionGenVO)i.next();
                    if (domiVO.getConsumo() > domiVO.getTope())
                        domiVO.setIncidenciadomiciliar("ARRIBA DEL LIMITE");
                    else
                        domiVO.setIncidenciadomiciliar("NORMAL");
                    regsListos.add(domiVO);
                }
                if (regsListos.size() > 0)
                    sesion.setAttribute("generacionFace", "Generar");
                else
                    sesion.setAttribute("generacionFace", "");
                sesion.setAttribute("lista", (Object)regsListos);
                int pgSize = us.getPageSize();
                pager.setPager(regsListos);
                pager.setPageSize(pgSize);
                forma.reset(mapping,request);
                sRet = "generacion";
                pager.setSRet(sRet);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        
        //
        if ("delete".equals(forma.getAxn())) {
            DomiciliacionForm domiForm = (DomiciliacionForm)forma;
            DomiciliacionGenVO voTmp = new DomiciliacionGenVO();
            voTmp.buildPk(domiForm.getCuenta());
            ArrayList orList = (ArrayList)sesion.getAttribute("lista");
            ArrayList newList = new ArrayList();
            if (orList != null) {
                for (Iterator i = orList.iterator(); i.hasNext(); ) {
                    DomiciliacionGenVO domiVO = (DomiciliacionGenVO)i.next();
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
            try {
                if (!((String)sesion.getAttribute("generacionFace")).equals("Resultado")) {
                    regs = 
DomiciliacionMngr.getDomiciGenPath(); //obtego ruta para guardar archivos
                    if (regs.size() != 
                        0) { //verifico que exista registro de la ruta
                        HashMap map = (HashMap)regs.get(0);
                        String ruta = (String)map.get("VALUE");
                        Date dNow = new Date();
                        Date dNowMillis = 
                            new Timestamp(System.currentTimeMillis());

                        try {
                            Connection con;
                            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                            try {
                                ArrayList hDomiDOList = new ArrayList();
                                /*
                                String fileName = "1e"+Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(2,4) +
                                                         Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(4,6) +
                                                         Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(6,8)+
                                                    ".001";*/
                                String sConsecDia = DomiciliacionMngr.getDomConsecDia();
                                String realFileName = Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(2,8) + 
                                                  sConsecDia +
                                                  ".001";
                                String fileName = Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(6,8) + 
                                                    sConsecDia +
                                                    ".001";
                                String fileNameIn = "";
                                
                                if (  Long.parseLong(sesion.getAttribute("bancoId").toString()) == Constants.ID_HSBC_DOM ){ 
                                    sConsecDia = TDCMngr.getTdcConsecDiaHSBC();
                                    
                                    String banco = Constants.HSBC_D_NAME;
                                    
                                    fileNameIn = fileName;  
                                    realFileName = banco + Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow) + "." + Constants.DOMICILIACION_DATE_FORMAT.format(dNow).substring(6,8) + 
                                                  sConsecDia;
                                           
                                                   
                                        fileName = realFileName;
                                }
                                                                                                                
                                for (Iterator i = 
                                     ((ArrayList)sesion.getAttribute("lista")).iterator(); 
                                     i.hasNext(); ) {
                                    DomiciliacionGenVO domiTmp = 
                                        (DomiciliacionGenVO)i.next();
                                    
                                    //Cierra el bloque de cuenta anterior que no estén marcados como cerrados
                                    HisDomiciliationDO doFilLastDO = new HisDomiciliationDO();
                                    doFilLastDO.setAccId( domiTmp.getCuenta() );
                                    doFilLastDO.setBlockClousure(Constants.FILTER_IS_NULL);
                                    HisDomiciliationDO doRowLastDO = new HisDomiciliationDO();
                                    doRowLastDO.setBlockClousure(Constants.VERDADERO);
                                    doRowLastDO.setClousureDate(dNowMillis);
                                    doRowLastDO.setLastUpdateDatetime(dNowMillis);
                                    doRowLastDO.setLastUpdateUser(us.getUserId());
                                    HisDomiciliationDAO.update(doRowLastDO, doFilLastDO, con);
                                    
                                    
                                    HisDomiciliationDO hDomiDO = 
                                        new HisDomiciliationDO();
                                    hDomiDO.setAccId(domiTmp.getCuenta());
                                    hDomiDO.setApplyPeriodMonth((domiTmp.getPeriodoActual()).substring(4));
                                    hDomiDO.setApplyPeriodYear((domiTmp.getPeriodoActual()).substring(0,4));
                                    hDomiDO.setBankReceivedFlag(Constants.FALSO);
                                    hDomiDO.setBankSentFlag(Constants.VERDADERO);
                                    hDomiDO.setCreatedDatetime(dNowMillis);
                                    hDomiDO.setCreatedUser(us.getUserId());
                                    hDomiDO.setFileName(fileName);
                                    hDomiDO.setLastUpdateDatetime(dNowMillis);
                                    hDomiDO.setLastUpdateUser(us.getUserId());
                                    hDomiDO.setPaidByBankFlag(Constants.UNKNOW);
                                    hDomiDO.setPaymentDueDate(domiTmp.getFechaLimite());
                                    hDomiDO.setSecId(domiTmp.getSector());
                                    hDomiDO.setSentToBankDate(dNowMillis);
                                    hDomiDO.setSubId(domiTmp.getSubsistema());
                                    hDomiDO.setTotalAmount(domiTmp.getImporte());
                                    hDomiDO.setValidated(Constants.VERDADERO);
                                    hDomiDO.setWriteFileDate(dNowMillis);
                                    hDomiDO.setBankId(domiTmp.getBankId());
                                    hDomiDO.setBankIdService(domiTmp.getBankIdService());
                                    HisDomiciliationDAO.insert(hDomiDO, con);
                                    hDomiDOList.add(hDomiDO);
                                    
                                    /*
                                    domiTmp.setNumReferencia(AclaracionesMngr.calcReferencia(String.valueOf(domiTmp.getCuenta()), 
                                                                                            tdcTmp.getLotBlock(), 
                                                                                            tdcTmp.getLotLot()));     */
                                }

                                /*SubSecDO doNewVal = new SubSecDO();
                                doNewVal.setBillPeriod(Constants.EMITIR_FACTURACION);
                                SubSecDO doFilter = new SubSecDO();
                                if (!((String)sesion.getAttribute("sector")).equals("TODOS"))
                                    doFilter.setSecId(Long.valueOf((String)sesion.getAttribute("sector")).longValue());
                                if (!((String)sesion.getAttribute("subsistema")).equals("TODOS"))
                                    doFilter.setSubId(Long.valueOf((String)sesion.getAttribute("subsistema")).longValue());
                                doFilter.setBillPeriod(Constants.GENERACION_DE_ARCHIVOS_A_DOMICILIAR);
                                SubSecDAO.update(doNewVal, doFilter, con);*/
                                HisDomiciliationDO doname = 
                                    (HisDomiciliationDO)hDomiDOList.get(0);
                                    
                                //
                                
                                // BANCOMER ARCHIVO
                                if ( Long.parseLong(sesion.getAttribute("bancoId").toString()) == Constants.ID_BANCOMER_DOM ){
                                
                                    DomiciliacionMngr.generaArchivoCobranza(ruta, realFileName, fileName, 
                                                                            (ArrayList)sesion.getAttribute("lista"), 
                                                                            dNowMillis,
                                                                            request); //Genero el archivo
                                                                            
                                }
                                else if (  Long.parseLong(sesion.getAttribute("bancoId").toString()) == Constants.ID_AFIRME_DOM ){
                                
                                    DomiciliacionMngr.generaArchivoAFIRME(ruta, realFileName, fileName, 
                                                                            (ArrayList)sesion.getAttribute("lista"), 
                                                                            dNowMillis,
                                                                            request); //Genero el archivo
                                }
                                else if (  Long.parseLong(sesion.getAttribute("bancoId").toString()) == Constants.ID_HSBC_DOM ){
                                    //realFileName = "HSBC-D." + Constants.DOMICILIACION_DATE_FORMAT.format(dNow)+"_"+ numArchivo;    
                                    DomiciliacionMngr.generaArchivoHSBC(ruta, realFileName, sConsecDia, 
                                                                            (ArrayList)sesion.getAttribute("lista"), 
                                                                            dNowMillis,
                                                                            request); //Genero el archivo
                                }

                                
                                
                              
                                //
                                
                                request.setAttribute("nombrearchivo", realFileName);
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
                regs = DomiciliacionMngr.getDomiciRenamePath();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    map = (HashMap)i.next();
                    if (Constants.DOMICILIATION_RECEPTION_PATH.equals(map.get("NAME")))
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
            DomiciliacionForm domiForm = (DomiciliacionForm)forma;
            String fileName = domiForm.getArchivo();
            int bandera = 0;
            String newFileName = 
                domiForm.getNewArchivo(); // Nombre del archivo a renombrar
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

        if ("renombrar.changeName".equals(forma.getAxn())) {
            DomiciliacionForm domiForm = (DomiciliacionForm)forma;
            String fileName = 
                domiForm.getArchivo(); // Nombre del archivo a renombrar

            try {
                String newFileName = 
                    DomiciliacionMngr.getNombreSugerido(pathRead, pathReaded, 
                                                        fileName);
                if (!newFileName.equals("Formato no conocido")) {
                    domiForm.setNewArchivo(newFileName);
                    domiForm.setArchivo(fileName);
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
                regs = DomiciliacionMngr.getDomiciProcesedPath();
                for (Iterator i = regs.iterator(); i.hasNext(); ) {
                    map = (HashMap)i.next();
                    if (Constants.DOMICILIATION_RENAMED_PATH.equals(map.get("NAME")))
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
            DomiciliacionForm domiForm = (DomiciliacionForm)forma;
            String fileName = 
                domiForm.getArchivo(); // Nombre del archivo a aplicar
            if (fileName.startsWith("bc") || fileName.startsWith("BC"))
                forma.setAxn("aplicar.basecliente");
            else if (fileName.startsWith("rv") || fileName.startsWith("RV"))
                forma.setAxn("aplicar.respvalida");
            else if (fileName.startsWith("rl") || fileName.startsWith("RL"))
                forma.setAxn("aplicar.respliquida");
            else if (fileName.startsWith("rc") || fileName.startsWith("RC"))
                forma.setAxn("aplicar.respcobro");
            else if (fileName.startsWith("afirme") || fileName.startsWith("AFIRME"))
                forma.setAxn("aplicar.respAfirme"); 
            else if (fileName.toUpperCase().startsWith("MEXICO-LOCAL-ACH") || fileName.toUpperCase().startsWith("MÉXICO-LOCAL-ACH")) {
                forma.setAxn("aplicar.respHSBC");
            }
            else {
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.invalidname"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            }
        }

        //---------------------AXN PARA APLICAR UN ARCHIVO BASE CLIENTES--------------------------
        if ("aplicar.basecliente".equals(forma.getAxn())) {
            try {
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                Date dNow = new Date();
                int cuentaUpdates = 0;
                int cuentaInsert = 0;
                String fileName = 
                    domiForm.getArchivo(); // Nombre archivo a aplicar

                if (DomiciliacionMngr.getNombreSugerido(pathRead, pathReaded, 
                                                        fileName).startsWith("bc")) {
                    BankDomiciliationDO dotmp = new BankDomiciliationDO();
                    Connection con;
                    con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                    List regValido = null;
                    List regInvalido = null;
                    List rList = 
                        DomiciliacionMngr.getCuentasValidas(pathRead, fileName, 
                                                            us);
                    try {
                        regValido = (List)rList.get(0); //registros validos
                        regInvalido = (List)rList.get(1); //registros invalidos
                        long reginvalidos = 0;
                        if (regInvalido.size() > 0 || !regInvalido.isEmpty())
                            reginvalidos = regInvalido.size();
                        for (Iterator i = regValido.iterator(); i.hasNext(); 
                        ) {
                            dotmp = (BankDomiciliationDO)i.next();
                            BankDomiciliationDO doFilter = 
                                new BankDomiciliationDO();
                            doFilter.setAccId(dotmp.getAccId());
                            AccountsDO doAccFilter = new AccountsDO();
                            doAccFilter.setAccId(dotmp.getAccId());
                            if (dotmp.getBdStatus().equals(Constants.ACTIV)) {
                                BankDomiciliationDO doUpdateAlta = 
                                    new BankDomiciliationDO();
                                AccountsDO doAccUpdateAlta = new AccountsDO();

                                doUpdateAlta.setBankId(dotmp.getBankId());
                                doUpdateAlta.setBatId(dotmp.getBatId());
                                doUpdateAlta.setBdAddedDate(dotmp.getBdAddedDate());
                                doUpdateAlta.setBdBankAccount(dotmp.getBdBankAccount());
                                doUpdateAlta.setBdBankAccOwner(dotmp.getBdBankAccOwner());
                                doUpdateAlta.setBdConsumptionLimit(dotmp.getBdConsumptionLimit());
                                doUpdateAlta.setBdOrigin(dotmp.getBdOrigin());
                                doUpdateAlta.setBdReferenceNum(dotmp.getBdReferenceNum());
                                doUpdateAlta.setBdStatus(dotmp.getBdStatus());
                                doUpdateAlta.setLastUpdateDatetime(dotmp.getLastUpdateDatetime());
                                doUpdateAlta.setLastUpdateUser(dotmp.getLastUpdateUser());
                                doAccUpdateAlta.setCacId(Constants.CAC_ID_NO_PASA_A_CORTES);
                                doAccUpdateAlta.setLastUpdateDateTime(dotmp.getLastUpdateDatetime());
                                doAccUpdateAlta.setLastUpdateUser(dotmp.getLastUpdateUser());

                                int update = 
                                    BankDomiciliationDAO.update(doUpdateAlta, 
                                                                doFilter, con);
                                if (update == 1)
                                    AccountsDAO.update(doAccUpdateAlta, 
                                                       doAccFilter, con);

                                cuentaUpdates = cuentaUpdates + update;
                                if (update == 0) //No update so Si insert
                                {
                                    BankDomiciliationDO doInsertAlta = 
                                        new BankDomiciliationDO();
                                    AccountsDO doAccInsertAlta = 
                                        new AccountsDO();
                                    doInsertAlta.setAccId(dotmp.getAccId());
                                    doInsertAlta.setBankId(dotmp.getBankId());
                                    doInsertAlta.setBatId(dotmp.getBatId());
                                    doInsertAlta.setBdAddedDate(dotmp.getBdAddedDate());
                                    doInsertAlta.setBdBankAccount(dotmp.getBdBankAccount());
                                    doInsertAlta.setBdBankAccOwner(dotmp.getBdBankAccOwner());
                                    doInsertAlta.setBdConsumptionLimit(dotmp.getBdConsumptionLimit());
                                    doInsertAlta.setBdOrigin(dotmp.getBdOrigin());
                                    doInsertAlta.setBdReferenceNum(dotmp.getBdReferenceNum());
                                    doInsertAlta.setBdStatus(dotmp.getBdStatus());
                                    doInsertAlta.setCreatedDatetime(dotmp.getCreatedDatetime());
                                    doInsertAlta.setCreatedUser(dotmp.getCreatedUser());
                                    doInsertAlta.setLastUpdateDatetime(dotmp.getLastUpdateDatetime());
                                    doInsertAlta.setLastUpdateUser(dotmp.getLastUpdateUser());
                                    doAccInsertAlta.setCacId(Constants.CAC_ID_NO_PASA_A_CORTES);
                                    doAccInsertAlta.setLastUpdateDateTime(dotmp.getLastUpdateDatetime());
                                    doAccInsertAlta.setLastUpdateUser(dotmp.getLastUpdateUser());
                                    int insert = 
                                        BankDomiciliationDAO.insert(doInsertAlta, 
                                                                    con);
                                    if (insert == 1)
                                        AccountsDAO.update(doAccInsertAlta, 
                                                           doAccFilter, con);
                                    cuentaInsert = cuentaInsert + insert;
                                }

                            } //cierro if de alta 
                            else { //Si no es ALTA entonces es BAJA
                                BankDomiciliationDO doUpdateBaja = 
                                    new BankDomiciliationDO();
                                AccountsDO doAccUpdateBaja = new AccountsDO();
                                doUpdateBaja.setBdOrigin(dotmp.getBdOrigin());
                                doUpdateBaja.setBdRemovedDate(dotmp.getBdRemovedDate());
                                doUpdateBaja.setBdStatus(dotmp.getBdStatus());
                                doUpdateBaja.setLastUpdateDatetime(dotmp.getLastUpdateDatetime());
                                doUpdateBaja.setLastUpdateUser(dotmp.getLastUpdateUser());
                                doAccUpdateBaja.setCacId(Constants.CAC_ID_NORMAL);
                                doAccUpdateBaja.setLastUpdateDateTime(dotmp.getLastUpdateDatetime());
                                doAccUpdateBaja.setLastUpdateUser(dotmp.getLastUpdateUser());
                                int update = 
                                    BankDomiciliationDAO.update(doUpdateBaja, 
                                                                doFilter, con);
                                if (update == 1)
                                    AccountsDAO.update(doAccUpdateBaja, 
                                                       doAccFilter, con);
                                cuentaUpdates = cuentaUpdates + update;
                                if (update == 
                                    0) //En teoria aca no debe de entrar pk no insertas una baja
                                {
                                    BankDomiciliationDO doInsertBaja = 
                                        new BankDomiciliationDO();
                                    AccountsDO doAccInsertBaja = 
                                        new AccountsDO();
                                    doInsertBaja.setAccId(dotmp.getAccId());
                                    doInsertBaja.setBankId(dotmp.getBankId());
                                    doInsertBaja.setBatId(dotmp.getBatId());
                                    doInsertBaja.setBdRemovedDate(dotmp.getBdRemovedDate());
                                    doInsertBaja.setBdAddedDate(dotmp.getBdAddedDate());
                                    doInsertBaja.setBdBankAccount(dotmp.getBdBankAccount());
                                    doInsertBaja.setBdBankAccOwner(dotmp.getBdBankAccOwner());
                                    doInsertBaja.setBdConsumptionLimit(dotmp.getBdConsumptionLimit());
                                    doInsertBaja.setBdOrigin(dotmp.getBdOrigin());
                                    doInsertBaja.setBdReferenceNum(dotmp.getBdReferenceNum());
                                    doInsertBaja.setBdStatus(dotmp.getBdStatus());
                                    doInsertBaja.setCreatedDatetime(dotmp.getCreatedDatetime());
                                    doInsertBaja.setCreatedUser(dotmp.getCreatedUser());
                                    doInsertBaja.setLastUpdateDatetime(dotmp.getLastUpdateDatetime());
                                    doInsertBaja.setLastUpdateUser(dotmp.getLastUpdateUser());
                                    doAccInsertBaja.setCacId(Constants.CAC_ID_NORMAL);
                                    doAccInsertBaja.setLastUpdateDateTime(dotmp.getLastUpdateDatetime());
                                    doAccInsertBaja.setLastUpdateUser(dotmp.getLastUpdateUser());

                                    int insert = 
                                        BankDomiciliationDAO.insert(doInsertBaja, 
                                                                    con);
                                    AccountsDAO.update(doAccInsertBaja, 
                                                       doAccFilter, con);
                                    cuentaInsert = cuentaInsert + insert;
                                }
                            }
                        }

                        File directorio = 
                            new File(pathReaded + Constants.DOMICILIACION_DATE_FORMAT.format(dNow));
                        directorio.mkdir();
                        CajaExternaMngr.filesCopyDelete(pathRead + fileName, 
                                                        pathReaded + 
                                                        Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                                        "/" + fileName);
                        request.setAttribute("cuentaupdate", 
                                             new Long(cuentaUpdates));
                        request.setAttribute("cuentainsert", 
                                             new Long(cuentaInsert));
                        request.setAttribute("cuentatotal", 
                                             new Long(cuentaUpdates + 
                                                      cuentaInsert + 
                                                      reginvalidos));
                        request.setAttribute("cuentainvalida", 
                                             new Long(reginvalidos));
                        request.setAttribute("archivo", fileName);
                        sRet = "aplicarRespBc";
                        con.commit();
                    } catch (Exception e) {
                        log.error(e.getMessage());
                        aes.add("mensajeDeError", 
                                new ActionMessage("domiciliacion.errorDB"));
                        saveErrors(request, aes);
                        forma.setAxn("aplicar.find");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                } else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("domiciliacion.respvalerror"));
                    saveErrors(request, aes);
                    forma.setAxn("aplicar.find");
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (ParseException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (IOException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.Generado"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            }

        }
        //-----------------AXN PARA APLICAR UN ARCHIVO DE RESPUESTA DE VALIDACION------------------
        if ("aplicar.respvalida".equals(forma.getAxn())) {
            try {
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                Date dNow = new Date();
                String fechainicial = Constants.DATE_FORMAT.format(dNow);
                DiasHabilesUtil da = new DiasHabilesUtil();
                String fileName = 
                    domiForm.getArchivo(); // Nombre archivo a aplicar
                if (DomiciliacionMngr.getNombreSugerido(pathRead, pathReaded, 
                                                        fileName).startsWith("rv")) {
                    Date date = 
                        Constants.DATE_FORMAT.parse(da.FechHabil(fechainicial, 
                                                                 1));
                    Connection con;
                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                    try {
                        int bandera = 0;
                        List ltmp = null;
                        int contemp = 0;
                        while (bandera == 0) {
                            contemp++;
                            ltmp = 
HisDomiciliationDAO.getRegistroArchivoGenerado(date, 
                                               DomiciliacionMngr.getSecAcc(pathRead, 
                                                                           fileName));
                            if (ltmp.size() > 0) {
                                bandera = 1;
                            } else {
                                fechainicial = 
                                        Constants.DATE_FORMAT.format(date);
                                date = 
Constants.DATE_FORMAT.parse(da.FechHabil(fechainicial, 1));
                            }
                            if (contemp == 
                                10) //días habiles máximos para retroceder
                                bandera = 2;
                        }
                        long contador = 0;
                        long total = 0;
                        if (bandera != 
                            2) { // verifico que haya encontrado registros
                            Date dNowUpdate = new Timestamp(System.currentTimeMillis());
                            for (Iterator i = ltmp.iterator(); i.hasNext(); ) {
                                HisDomiciliationDO doFilter = 
                                    (HisDomiciliationDO)i.next();
                                HisDomiciliationDO doTable = 
                                    new HisDomiciliationDO();
                                doTable.setBankReceptionDate(dNowUpdate);
                                doTable.setBankReceivedFlag(Constants.VERDADERO);
                                doTable.setLastUpdateDatetime(dNowUpdate);
                                doTable.setLastUpdateUser(us.getUserId());
                                contador = 
                                        contador + HisDomiciliationDAO.update(doTable, 
                                                                              doFilter, 
                                                                              con);
                                total++;
                            }
                            try {
                                File directorio = 
                                    new File(pathReaded + Constants.DOMICILIACION_DATE_FORMAT.format(dNow));
                                directorio.mkdir();
                                CajaExternaMngr.filesCopyDelete(pathRead + 
                                                                fileName, 
                                                                pathReaded + 
                                                                Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                                                "/" + 
                                                                fileName);

                                request.setAttribute("contador", 
                                                     new Long(contador));
                                request.setAttribute("total", new Long(total));
                                request.setAttribute("archivo", fileName);
                                sRet = "aplicarResp";
                                con.commit();
                                //con.rollback();
                            } catch (IOException e) {
                                aes.add("mensajeDeError", 
                                        new ActionMessage("domiciliacion.invalidname"));
                                saveErrors(request, aes);
                                log.error(e.getMessage());
                                forma.setAxn("aplicar.find");
                                con.rollback();
                            }
                        } else { //si no encontró registros entonces aviso que algo anda mal
                            aes.add("mensajeDeError", 
                                    new ActionMessage("domiciliacion.noregistros"));
                            saveErrors(request, aes);
                            forma.setAxn("aplicar.find");
                        }

                    } catch (Exception e) {
                        log.error(e.getMessage());
                        aes.add("mensajeDeError", 
                                new ActionMessage("domiciliacion.errorDB"));
                        saveErrors(request, aes);
                        forma.setAxn("aplicar.find");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                } else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("domiciliacion.respvalerror"));
                    saveErrors(request, aes);
                    forma.setAxn("aplicar.find");
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (ParseException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (IOException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.Generado"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            }

        }
        //-----------------------------------AXN PARA APLICAR UN ARCHIVO DE RESP DE LIQUIDACION----------------
        if ("aplicar.respliquida".equals(forma.getAxn())) {
            try {
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                Date dNow = new Date();
                String fileName = 
                    domiForm.getArchivo(); // Nombre archivo a aplicar
                if (DomiciliacionMngr.getNombreSugerido(pathRead, pathReaded, 
                                                        fileName).startsWith("rl")) {
                    HisDomiciliationDO dotmp = new HisDomiciliationDO();
                    Connection con;
                    con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                    List regCobrado = null;
                    List regNoCobrado = null;
                    List rList = 
                        DomiciliacionMngr.getCuentasUpdate(pathRead, fileName, 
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
                        for (Iterator i = regCobrado.iterator(); i.hasNext(); 
                        ) {
                            dotmp = (HisDomiciliationDO)i.next();
                            HisDomiciliationDO doFilter = 
                                new HisDomiciliationDO();
                            doFilter.setAccId(dotmp.getAccId());
                            doFilter.setPaidByBankFlag(Constants.UNKNOW);
                            doFilter.setBlockClousure(Constants.FILTER_IS_NULL);
                            int cobrado = 
                                HisDomiciliationDAO.update(dotmp, doFilter, 
                                                           con);
                            cuentaCobrado = cuentaCobrado + cobrado;
                        }

                        for (Iterator i = regNoCobrado.iterator(); i.hasNext(); 
                        ) {
                            dotmp = (HisDomiciliationDO)i.next();
                            HisDomiciliationDO doFilter = 
                                new HisDomiciliationDO();
                            doFilter.setAccId(dotmp.getAccId());
                            doFilter.setPaidByBankFlag(Constants.UNKNOW);
                            doFilter.setBlockClousure(Constants.FILTER_IS_NULL);
                            int noCobrado = 
                                HisDomiciliationDAO.update(dotmp, doFilter, 
                                                           con);
                            cuentaNoCobrado = cuentaNoCobrado + noCobrado;
                        }
                        String fileCajaExternaName;
                        String pathCajaExterna = null;
                        long numArchivo = 1;
                        //debo de verificar si me trae los archivos de ese directorio
                        fileCajaExternaName = 
                                "D" + Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                "_" + numArchivo + ".txt";
                        String pathUp = 
                            DomiciliacionMngr.getPathUpExternaLeer();
                        File dir = new File(pathUp);
                        String[] list = dir.list();
                        for (int i = 0; i < list.length; i++) {
                            String nombreArchivo = list[i];
                            if (nombreArchivo.equals(fileCajaExternaName)) { //el archivo ya existe y ponemos un nuevo nombre
                                numArchivo++;
                                fileCajaExternaName = 
                                        "D" + Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                        "_" + numArchivo + ".txt";
                                i = -1;
                            }
                        }

                        fileCajaExternaName = 
                                fileCajaExternaName.substring(0, fileCajaExternaName.length() - 
                                                              4);

                        HashMap map;
                        regs = Payments2DAO.getParameters();
                        for (Iterator i = regs.iterator(); i.hasNext(); ) {
                            map = (HashMap)i.next();
                            if ("FILE_TO_READ_PATH".equals(map.get("NAME")))
                                pathCajaExterna = (String)map.get("VALUE");
                        }
                        DomiciliacionMngr.generaArchivoCajaExterna(pathCajaExterna, 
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
                                new ActionMessage("domiciliacion.errorDB"));
                        saveErrors(request, aes);
                        forma.setAxn("aplicar.find");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                } else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("domiciliacion.respvalerror"));
                    saveErrors(request, aes);
                    forma.setAxn("aplicar.find");
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (ParseException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (IOException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.Generado"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            }

        }
        
        //-----------------------------------AXN PARA APLICAR UN ARCHIVO DE RESPUESTA DE AFIRME----------------
        if ("aplicar.respAfirme".equals(forma.getAxn())) {
            try {
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                Date dNow = new Date();
                String fileName = 
                    domiForm.getArchivo(); 
                if (DomiciliacionMngr.getNombreSugerido(pathRead, pathReaded, 
                                                        fileName).startsWith("af")) {
                    HisDomiciliationDO dotmp = new HisDomiciliationDO();
                    Connection con;
                    con = 
        DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                    List regCobrado = null;
                    List regNoCobrado = null;
                    List rList = //Obtiene las cuentas cobradas y las no cobradas
                        DomiciliacionMngr.getCuentasUpdateAfirme(pathRead, fileName, us);                                                       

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
                        for (Iterator i = regCobrado.iterator(); i.hasNext(); 
                        ) {
                            dotmp = (HisDomiciliationDO)i.next();
                            HisDomiciliationDO doFilter = 
                                new HisDomiciliationDO();
                            doFilter.setAccId(dotmp.getAccId());
                            doFilter.setPaidByBankFlag(Constants.UNKNOW);
                            doFilter.setBlockClousure(Constants.FILTER_IS_NULL);
                            int cobrado = 
                                HisDomiciliationDAO.update(dotmp, doFilter, 
                                                           con);
                            cuentaCobrado = cuentaCobrado + cobrado;
                        }

                        for (Iterator i = regNoCobrado.iterator(); i.hasNext(); 
                        ) {
                            dotmp = (HisDomiciliationDO)i.next();
                            HisDomiciliationDO doFilter = 
                                new HisDomiciliationDO();
                            doFilter.setAccId(dotmp.getAccId());
                            doFilter.setPaidByBankFlag(Constants.UNKNOW);
                            doFilter.setBlockClousure(Constants.FILTER_IS_NULL);
                            int noCobrado = 
                                HisDomiciliationDAO.update(dotmp, doFilter, 
                                                           con);
                            cuentaNoCobrado = cuentaNoCobrado + noCobrado;
                        }
                        String fileCajaExternaName;
                        String pathCajaExterna = null;
                        long numArchivo = 1;
                        //debo de verificar si me trae los archivos de ese directorio
                        fileCajaExternaName = 
                                "DAFIRME" + Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                "_" + numArchivo + ".txt";
                        String pathUp = 
                            DomiciliacionMngr.getPathUpExternaLeer();
                        File dir = new File(pathUp);
                        String[] list = dir.list();
                        for (int i = 0; i < list.length; i++) {
                            String nombreArchivo = list[i];
                            if (nombreArchivo.equals(fileCajaExternaName)) { //el archivo ya existe y ponemos un nuevo nombre
                                numArchivo++;
                                fileCajaExternaName = 
                                        "DAFIRME" + Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                        "_" + numArchivo + ".txt";
                                i = -1;
                            }
                        }
                       
                        fileCajaExternaName = 
                                fileCajaExternaName.substring(0, fileCajaExternaName.length() - 4);

                        HashMap map;
                        regs = Payments2DAO.getParameters();
                        for (Iterator i = regs.iterator(); i.hasNext(); ) {
                            map = (HashMap)i.next();
                            if ("FILE_TO_READ_PATH".equals(map.get("NAME")))
                                pathCajaExterna = (String)map.get("VALUE");
                        }
                        //Ecribe el archivo que se integrará en caja externa file
                        DomiciliacionMngr.generaArchivoCajaExterna(pathCajaExterna, 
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
                                new ActionMessage("domiciliacion.errorDB"));
                        saveErrors(request, aes);
                        forma.setAxn("aplicar.find");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                } else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("domiciliacion.respvalerror"));
                    saveErrors(request, aes);
                    forma.setAxn("aplicar.find");
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (ParseException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (IOException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.Generado"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            }

        }
       
        //-----------------------------------AXN PARA APLICAR UN ARCHIVO DE RESPUESTA DE HSBC----------------
        if ("aplicar.respHSBC".equals(forma.getAxn())) {
            try {
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                Date dNow = new Date();
                String fileName = domiForm.getArchivo(); 
                
                if (fileName.toUpperCase().startsWith("MEXICO-LOCAL-ACH") || fileName.toUpperCase().startsWith("MÉXICO-LOCAL-ACH"))  {
                    List lTmp = TDCMngr.getRegistros(pathRead, fileName);
                    
                    HisDomiciliationDO dotmp = new HisDomiciliationDO();
                    Connection con;
                    con = 
        DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                                                                           

                    try {
                        List rList = new ArrayList();
                        List regCobrado = null;
                        List regNoCobrado = null;
                        List lCobradoAccount = new ArrayList();
                        List lNoCobradoAccount = new ArrayList();
                        
                        rList = DomiciliacionMngr.aplyFileHSBC(fileName, lTmp, lCobradoAccount, lNoCobradoAccount,  us, con);
                        
                        regCobrado = (List)rList.get(0); //registros cobrados
                        regNoCobrado = (List)rList.get(1); //registros no cobrados
                         //805-807
                        long filenoCobrado = 0;
                        long fileCobrado = 0;
                        long cuentaCobrado = Long.parseLong(lCobradoAccount.get(0).toString());
                        long cuentaNoCobrado = Long.parseLong(lNoCobradoAccount.get(0).toString());
            
                        if (regNoCobrado.size() > 0 || !regNoCobrado.isEmpty())
                            filenoCobrado = regNoCobrado.size();
                        if (regCobrado.size() > 0 || !regCobrado.isEmpty())
                            fileCobrado = regCobrado.size();
                        
                        String fileCajaExternaName;
                        String pathCajaExterna = null;
                        
                        long numArchivo = 1;
                        //debo de verificar si me trae los archivos de ese directorio
                        fileCajaExternaName = 
                                "HSBC-D-E." + Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                "_" + numArchivo + ".txt";
                        String pathUp = 
                            DomiciliacionMngr.getPathUpExternaLeer();
                        File dir = new File(pathUp);
                        String[] list = dir.list();
                        for (int i = 0; i < list.length; i++) {
                            String nombreArchivo = list[i];
                            if (nombreArchivo.equals(fileCajaExternaName)) { //el archivo ya existe y ponemos un nuevo nombre
                                numArchivo++;
                                fileCajaExternaName = 
                                        "HSBC-D-E." + Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                        "_" + numArchivo + ".txt";
                                i = -1;
                            }
                        }
                       
                        fileCajaExternaName = 
                                fileCajaExternaName.substring(0, fileCajaExternaName.length() - 4);

                        HashMap map;
                        regs = Payments2DAO.getParameters();
                        for (Iterator i = regs.iterator(); i.hasNext(); ) {
                            map = (HashMap)i.next();
                            if ("FILE_TO_READ_PATH".equals(map.get("NAME")))
                                pathCajaExterna = (String)map.get("VALUE");
                        }
                        //Ecribe el archivo que se integrará en caja externa file
                        DomiciliacionMngr.generaArchivoCajaExterna(pathCajaExterna, 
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
                                new ActionMessage("domiciliacion.errorDB"));
                        saveErrors(request, aes);
                        forma.setAxn("aplicar.find");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                } else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("domiciliacion.respvalerror"));
                    saveErrors(request, aes);
                    forma.setAxn("aplicar.find");
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (IOException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.Generado"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            }

        }
        
        //-----------------AXN PARA APLICAR UN ARCHIVO DE RESPUESTA DE COBRO------------------------
        if ("aplicar.respcobro".equals(forma.getAxn())) {
            try {
                DomiciliacionForm domiForm = (DomiciliacionForm)forma;
                Date dNow = new Date();
                String fileName = 
                    domiForm.getArchivo(); // Nombre archivo a aplicar
                if (DomiciliacionMngr.getNombreSugerido(pathRead, pathReaded, 
                                                        fileName).startsWith("rc")) {
                    //HisDomiciliationDO dotmp = new HisDomiciliationDO();
                    //HisDomiciliationDO doFilter = new HisDomiciliationDO();
                    /*
                    HisDomiciliationDO updateFilter = new HisDomiciliationDO();
                    HisDomiciliationDO doVal = new HisDomiciliationDO();
                    doVal.setBlockClousure(Constants.VERDADERO);
                    doVal.setClousureDate(dNow);
                    doVal.setLastUpdateUser(us.getUserId());
                    doVal.setLastUpdateDatetime(dNow);*/
                    List lTmp = 
                        DomiciliacionMngr.getRegistros(pathRead, fileName);
                    String reg = (String)lTmp.get(0);
                    //updateFilter.setFileName(reg.substring(16, 23) + ".txt");
                    Connection con;
                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                    try {
                        //HisDomiciliationDAO.update(doVal, updateFilter, con);
                        //Realiza el update a los registros.
                        //Cierra los bloques y añade el motivo y la bandera de rechazo en caso de que lo requiera.
                        DomiciliacionMngr.putReasonRejection(lTmp, us, con);
                        File directorio = 
                            new File(pathReaded + Constants.DOMICILIACION_DATE_FORMAT.format(dNow));
                        directorio.mkdir();
                        CajaExternaMngr.filesCopyDelete(pathRead + fileName, 
                                                        pathReaded + 
                                                        Constants.DOMICILIACION_DATE_FORMAT.format(dNow) + 
                                                        "/" + fileName);

                        request.setAttribute("archivo", fileName);
                        request.setAttribute("archivoOrg", 
                                             reg.substring(16, 23) + ".txt");
                        sRet = "aplicarRespRc";
                        con.commit();
                    } catch (Exception e) {
                        log.error(e.getMessage());
                        aes.add("mensajeDeError", 
                                new ActionMessage("domiciliacion.errorDB"));
                        saveErrors(request, aes);
                        forma.setAxn("aplicar.find");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                } else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("domiciliacion.respvalerror"));
                    saveErrors(request, aes);
                    forma.setAxn("aplicar.find");
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            } catch (IOException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("domiciliacion.Generado"));
                saveErrors(request, aes);
                forma.setAxn("aplicar.find");
            }
        }
        //----------------------------AXN PARA BUSCAR ARCHIVOS PARA APLICAR-------------------------
        if ("aplicar.find".equals(forma.getAxn())) {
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
            if (sesion.getAttribute("domiciliacion.subsistema.SUBID") == 
                null) { 
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp =
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("TODOS");
                lTmp.add(0, dotmp);
                sesion.setAttribute("domiciliacion.subsistema.SUBID", 
                                    (Object)lTmp);
            }
            if (sesion.getAttribute("domiciliacion.sectores.SECID") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("TODOS");
                lTmp.add(0, dotmp);
                sesion.setAttribute("domiciliacion.sectores.SECID", (Object)lTmp);
            }

            if (sesion.getAttribute("bancos.BANKID") == null) {
                CatBanksDO doOrder = new CatBanksDO();
                doOrder.setBankDescription("");
                CatBanksDO doFilter = new CatBanksDO();
                doFilter.setBankDomiciliationFlag(Constants.DOMI_FLAG);
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                CatBanksDO doTmp = new CatBanksDO();
                doTmp.setBankId(-1);
                doTmp.setBankDescription("TODOS");
                lTmp.add(0, doTmp);
                sesion.setAttribute("bancos.BANKID", (Object)lTmp);                
            }
            if (sesion.getAttribute("bancosGenera.BANKID") == null) {
                CatBanksDO doOrder = new CatBanksDO();
                doOrder.setBankDescription("");
                CatBanksDO doFilter = new CatBanksDO();
                doFilter.setDomServiceDebitFlag(Constants.DOMI_FLAG);
                List lTmp = CatBanksDAO.select(doFilter, doOrder, null);
                CatBanksDO doTmp = new CatBanksDO();
                doTmp.setBankId(0);
                doTmp.setBankDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("bancosGenera.BANKID", (Object)lTmp);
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
            
            
            if (sesion.getAttribute("receptor") == null) {
                
                List lTmp = new ArrayList();
                CatBanksDO doTmp = new CatBanksDO();
                doTmp.setBankId(90);
                doTmp.setBankDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("receptor", (Object)lTmp);
            }
            
         
            

        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }
    protected List buildRowsForDeleteCtas(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            HisDomiciliationDO doFilter = new HisDomiciliationDO();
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
            iRet = HisDomiciliationDAO.deleteMany(doList, conGlobal);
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
            HisDomiciliationCanceledDO doFilter = new HisDomiciliationCanceledDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }
    public static int InsertDomiciliacionCanceled(List lRows, 
                                     Connection conGlobal) throws SQLException {
        int iRet = 0;
        HisDomiciliationCanceledDO doRow = new HisDomiciliationCanceledDO();

        for (Iterator i = lRows.iterator(); i.hasNext(); ) {
            try {
                doRow = new HisDomiciliationCanceledDO();
                doRow = (HisDomiciliationCanceledDO)i.next();
                /////

                /////
                iRet += HisDomiciliationCanceledDAO.insert(doRow, conGlobal);

            }catch (SQLException ex) {
                throw new SQLException(ex.getMessage());
            } 
        }
        return iRet;
    }
}

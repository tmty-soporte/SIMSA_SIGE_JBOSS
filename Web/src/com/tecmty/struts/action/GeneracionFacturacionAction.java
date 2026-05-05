package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.LecturesSummaryDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.LecturesSummaryDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LecturesForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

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


//import com.tecmty.db.bean.LimpiezaVO;


public class GeneracionFacturacionAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(GeneracionFacturacionAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        LecturesForm lForm = (LecturesForm)form;
        //HttpSession sesion = request.getSession(); //Obtenemos sesion del request
        if (forma.getAxn() == null) {
            lForm.setSector(GeneracionFacturacionMngr.getSectorCurrentPeriodInvoice());
        }
        boolean bandDomiciliadas = 
            GeneracionFacturacionMngr.bandDomiciliadas();
        boolean bandCondicionadas = 
            GeneracionFacturacionMngr.bandCondicionadas();
        UserSession user = getUser(request);
        if ("verificaPeriodo".equals(forma.getAxn())) {
            List lParams = new ArrayList();
            lParams.add(new Long(Long.parseLong(lForm.getSubsistema())));
            lParams.add(new Long(Long.parseLong(lForm.getSector())));
             try {
             String cccPeriod = (String)((HashMap)DataAccessObject.select(GET_CURRENT_PERIOD,lParams, null, 
                                                          new ConnectorVO()).get(0)).get("CCC_PERIOD");
                    request.setAttribute("alerta", "Desea generar los cargos para el Periodo "+ cccPeriod +
                                         Constants.SUBSISTEMA + lForm.getSubsistema() + 
                                         Constants.SECTOR + lForm.getSector() );                                   
                }
                catch (SQLException e) {
                    log.error(e.getMessage());
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error"));
                    saveErrors(request, aes);
                }
                                                          
        }
        if ("generaFact".equals(forma.getAxn())) {
            String status = LecturesMngr.getSubSecStatus(lForm.getSubsistema(),lForm.getSector());
            if (!status.equals(Constants.GENERACION_DE_CARGOS_DE_FACTURACION)) {
                forma.setAxn("");
                if(!status.equals("FACTURACION EN PROCESO")){
                    request.setAttribute("fueraPeriodo", 
                        Constants.SUBSISTEMA + lForm.getSubsistema() + 
                        Constants.SECTOR + lForm.getSector() + 
                        Constants.FUERA_PERIODO + 
                        Constants.GENERACION_DE_CARGOS_DE_FACTURACION);
                }
            } else {
                
                try {
                    long vacios=getTiposResidenciales(Long.parseLong(lForm.getSubsistema()),Long.parseLong(lForm.getSector()));
                    if(vacios > 0) {
                        forma.setAxn("");
                        request.setAttribute("rfcVacio", Constants.SINRFC);
                    }else{
                        //Setea el axn para realizar la facturacion
                        forma.setAxn("generaFact2");
                    } 
                }
                catch (SQLException e) {
                    forma.setAxn("");
                        log.error(e.getMessage());
                        request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                        ActionErrors aes = getErrors(request);
                        aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                        saveErrors(request, aes);
                } 
            }
        }
        if("generaFact2".equals(forma.getAxn())){
            List regs = new ArrayList();
            Date dNow = new Timestamp(System.currentTimeMillis());
            Connection conGlobal = null;
            //long lNumberProcess=0;
            long sub = Long.parseLong(lForm.getSubsistema());
            long sec = Long.parseLong(lForm.getSector());
            
            //TODO VALIDAR ANTICIPOS TIMBRADOS: NO SALDO A FAVOR CONTINUA CON EL PROCESO, SALDO A FAVOR Y TIMBRADO LANZA ERROR..
            try {
                    List lParamTimb = new ArrayList();
                    lParamTimb.add(new Long( sub ));
                    lParamTimb.add(new Long( sec ));
                    String cccPeriodTimb = (String)((HashMap)DataAccessObject.select(GET_CURRENT_PERIOD, lParamTimb, null, new ConnectorVO()).get(0)).get("CCC_PERIOD");
                    
                    //Banderas para validar anticipos no timbrados y movimientos pagados no timbrados.
                    boolean AntNoTimb = GeneracionFacturacionMngr.ValAnticiposNoTimbrados(sub,sec);
                    boolean MovPayNoTimb = GeneracionFacturacionMngr.valMovPagadosTimbrados(sub,sec,cccPeriodTimb);
                    
                /* Valida si hay anticipos pendientes de timbrar y movimientos con pagos pendientes de timbrar, si hay finaliza proceso y muestra mensaje*/  
                if(AntNoTimb == true || MovPayNoTimb ==true ){
                    String sError = 
                        "No se puede continuar con el proceso de Generación de Cargos de Facturación debido a que existen anticipos pendientes de timbrar.\\n\\nFavor de timbrar para continuar con el proceso.";
                    request.setAttribute("finalizado", sError);
                    return "success";
                }
                try {
                    GeneracionFacturacionMngr.insertRouteStatus(sub, sec);
                } catch(Exception e) {
                    log.error(e.getMessage());
                    try {
                        GeneracionFacturacionMngr.hisError(e.getMessage(), dNow, Constants.GENERACION_DE_CARGOS_DE_FACTURACION, "Accion de intentar insertar en la tabla de estatus", null);
                    } catch (SQLException ex) {
                        log.error(e.getMessage());
                    }
                    request.setAttribute("finalizado","Subsistema: "+sub+" Sector: "+sec+" ya se encuentra en FACTURACIÓN EN PROCESO");
                    return "success";
                }
                //Aqui se actualiza el periodo de Facturacion a un estado INTERMEDIO>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
                //Manda la conexion nula para que el estatus sea independiente de la transaccion
                GeneracionFacturacionMngr.setSubSecStatus(sub, sec, "FACTURACION EN PROCESO", null);
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
                GeneracionFacturacionMngr.saveAmount(String.valueOf(sub), String.valueOf(sec), 0,conGlobal);
                List lParam = new ArrayList();
                lParam.add(new Long( sub ));
                lParam.add(new Long( sec ));
                String cccPeriod = (String)((HashMap)DataAccessObject.select(GET_CURRENT_PERIOD, lParam, null, new ConnectorVO()).get(0)).get("CCC_PERIOD");
             
                //Aqui obtenemos todas las cuentas de un Subsistema-Sector con todos los servicios que se le cobraran
                //y sus caracteristicas p ej (SUBSIDIOS,TARIFA,ETC) 
                regs = GeneracionFacturacionMngr.getAccountsConsumptionList( String.valueOf(sub), String.valueOf(sec));
                                              
                List movRegs = new ArrayList();
                List hInvoiceRegs = new ArrayList();
                List cuentasJuridico = new ArrayList();
                List cuentasSinConsumo = new ArrayList();
                List actualizaCuentasJuridico = new ArrayList();
                //List juridicRegs = new ArrayList();
                long numCuentas = 0;
                String calComercial = "";
             
                for (int i = 0; i < regs.size(); i++) {
                    FacturacionVO voTmp = (FacturacionVO)regs.get(i);
                    MovementsVO movRow = new MovementsVO();
                    HisInvoiceDO hisRow = new HisInvoiceDO();
                    calComercial = voTmp.getCurrentPeriod();
                    
                    // Verifica si ya se le habia asignado un numero de facturacion a la cuenta, de no ser asi se le genera
                    if (i > 0) { 
                        if (voTmp.getAccId() == ((FacturacionVO)regs.get(i - 1)).getAccId())
                            movRow.setInvoiceId(((MovementsVO)movRegs.get(i - 1)).getInvoiceId());
                        else {
                            movRow.setInvoiceId(GeneracionFacturacionMngr.getInvoiceSeq());
                            numCuentas++;
                        }
                    } else {
                        movRow.setInvoiceId(GeneracionFacturacionMngr.getInvoiceSeq());
                        numCuentas++;
                    }

                    movRow.setHisRteId(voTmp.getRteId());
                 
                    //>>>>>>>>>>>Aqui se generaran los movimientos a ser cobrados
                    GeneracionFacturacionMngr.generateMovements(voTmp, movRow, user);
                    //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
                 
                    //>>>>>>>>>>Aqui se verifica si la cuenta pasa a Juridico según sus meses de adeudo y si aun no esta en juridico 
                    //>>>>>>>>>>se ingresa a la lista
                    if (voTmp.getDueMonths()+1 >= voTmp.getRteJuridicMonths() && 
                       (voTmp.getJuridico().equals("FALSE") || voTmp.getJuridico().equals(Constants.INACTIV))) {
                        //Verifica si las cuentas domiciliadas y condicionadas se tomaran en cuenta para ir Juridico
                        if ((voTmp.getDomiciliada().equals("FALSE") || bandDomiciliadas) && 
                         (voTmp.getCondicionada().equals("FALSE") || bandCondicionadas)){
                            if(voTmp.getJuridico().equals("FALSE")){
                                cuentasJuridico.add(new Long(movRow.getAccId()));
                                voTmp.setJuridico("TRUE");
                            }
                            if (voTmp.getJuridico().equals(Constants.INACTIV)){
                                actualizaCuentasJuridico.add(new Long(movRow.getAccId()));
                                voTmp.setJuridico("TRUE");
                            }
                        }

                    }
                    if(voTmp.getJuridico().equals(Constants.ACTIV)){
                        voTmp.setJuridico("TRUE");
                    }
                    if(voTmp.getJuridico().equals(Constants.INACTIV)){
                        voTmp.setJuridico("FALSE");
                    }
                    hisRow.setLegal(voTmp.getJuridico());
                    if("YES".equals(voTmp.getLabelConsumption()))//"YES"
                        cuentasSinConsumo.add(new Long(movRow.getAccId()));
                 
                    //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< 
                    //>>>>>>>>Se guardan las cuentas que estan siendo facturadas
                    hisRow.setAccId(movRow.getAccId());
                    hisRow.setPeriod(cccPeriod);
                    hisRow.setLocalization(voTmp.getLocalization());
                    hisRow.setSubId(voTmp.getSubId());
                    hisRow.setSecId(voTmp.getSecId());
                    hisRow.setCutDate(voTmp.getCutDate());
                    hisRow.setDueDate(voTmp.getDueDate());
                    hisRow.setProBalanceAmount(0);
                    hisRow.setProBalanceApplied(0);
                    hisRow.setClnId(voTmp.getClnId());
                    hisRow.setRteId(voTmp.getRteId());
                    hisRow.setTacId(voTmp.getTacId());
                    hisRow.setCacId(voTmp.getCacId());
                    hisRow.setLotId(voTmp.getLotId());
                    hisRow.setAccDiameter(voTmp.getAccDiameter());
                    hisRow.setMetId(voTmp.getMetId());
                    hisRow.setDomiciliation(voTmp.getDomiciliada());
                    hisRow.setDueMonths(voTmp.getDueMonths());
                    // Miguel Aguilar: Agrega el invoice_id al HIS_INVOICE
                    hisRow.setInvoiceId(movRow.getInvoiceId());
                    hInvoiceRegs.add(hisRow);
                    //(esto es necesario para la impresión de los recibos)<<<<<<<<<<
                    movRegs.add(movRow); //Se guardan los movimientos generados
                }

                //>>>>>>> Aqui se eliminan de la lista los movimientos que tengan un precio cero 
                for (int i = 0; i < movRegs.size(); i++) {
                    for (int j = movRegs.size() - 1; j >= 0; j--) {
                        if (((MovementsVO)movRegs.get(j)).getMovPrice() == 0 || ((MovementsVO)movRegs.get(j)).getMovQuantity() == 0 ) {
                            movRegs.remove(j);
                        }
                    }
                }
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< 

                //>>>>>>> Aqui se eliminan las cuentas repetidas para insertarlas en las tablas HIS_INVOICE 
                for (int i = 0; i < hInvoiceRegs.size(); i++) {
                    for (int j = hInvoiceRegs.size() - 1; j >= 0; j--) {
                        if (((HisInvoiceDO)hInvoiceRegs.get(i)).getAccId() == ((HisInvoiceDO)hInvoiceRegs.get(j)).getAccId()) {
                            if (i != j)
                                hInvoiceRegs.remove(j);
                        }
                    }
                }
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< 
                //Se validan que la cantidad de folios solitidados ante el SAT sean suficientes para generar la facturacion
                //Se cambio la obtencin de folios disponibles para hacerlo por subsistema-sector
                //long foliosDisponiblesSAT=GeneracionFacturacionMngr.getFoliosDisponibles();
                /* Se elimina la generacion de CFD
                long foliosDisponiblesSAT=GeneracionFacturacionMngr.getFoliosDisponiblesSubSec(sub, sec);             
                if(hInvoiceRegs.size()>foliosDisponiblesSAT)
                    throw new SQLException(
                        "FOLIOS VALIDADOS POR EL SAT INSUFICIENTES "+
                        "FOLIOS A FACTURAR: "+hInvoiceRegs.size()+
                        " FOLIOS DISPONIBLES: "+foliosDisponiblesSAT
                    );
                */
                //guardamos los folios iniciales del proceso de facturacion para que en caso de ocurrir una excepcion regresarlo a su estado inicial
             
                //lSeriesFoliosIniciales = GeneracionFacturacionMngr.getSeriesFoliosIniciales();
                
                conGlobal = DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                            Constants.DO_SCHEMA, 
                                                            Constants.PASSWORD, 
                                                            Constants.DATASOURCE_NAME, 
                                                            Constants.DATA_SOURCE_CONNECTION,Constants.DRIVER);
             
                //Aqui se insertan los movimientos>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>    
                GeneracionFacturacionMngr.insertManyMovements(movRegs, conGlobal);
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<

                //Aqui se insertan las cuentas en Juridico>>>>>>>>>>>>>>>>>>>>>>>
                if (cuentasJuridico.size() > 0)
                    GeneracionFacturacionMngr.insertManyLegal(GeneracionFacturacionMngr.getLegalVOList(cuentasJuridico, 
                                                                user, conGlobal), conGlobal);
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
                //Aqui se insertan las ordenes de retiro de medidor para aquellas cuentas
                //que tienen 6 meses sin consumo a excepcion si son cuentas de servicios
                //>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
                if (cuentasSinConsumo.size() > 0){
                    GeneracionFacturacionMngr.getCuentaSinConsumoList(cuentasSinConsumo,user,dNow,conGlobal);
                }
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
             
                //Aqui se actualizan las cuentas inactivas a activas en Juridico>>>>>>>>>>>>>>>>>>>>>>>
                if (actualizaCuentasJuridico.size() > 0)
                GeneracionFacturacionMngr.updateManyLegal(GeneracionFacturacionMngr.getLegalVOList(actualizaCuentasJuridico, 
                                                                                                     user, 
                                                                                                     conGlobal), 
                                                            conGlobal);
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
                
                //Aqui se inserta en el historico de Facturación>>>>>>>>>>>>>>>>>>>>>>>
                GeneracionFacturacionMngr.insertManyHisInvoice(hInvoiceRegs, conGlobal);
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
                
                //Aqui se colocan el numero de cuentas facturadas para este periodo>>>>>> 
                LecturesSummaryDO sumRow = new LecturesSummaryDO();
                LecturesSummaryDO sumFilter = new LecturesSummaryDO();
                sumRow.setLsInvoiced(numCuentas);
                sumFilter.setSubId(sub);
                sumFilter.setSecId(sec);
                sumFilter.setComercialCal(calComercial);
                LecturesSummaryDAO.update(sumRow, sumFilter, conGlobal);
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
                //Aqui se aplican los pagos adelantados>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
                List lPayments = GeneracionFacturacionMngr.getPaymentsToInvoice(String.valueOf(sub), String.valueOf(sec), 0, conGlobal);
                //PAGOS APLICADOS
                //List lPrePaymentsApp = GeneracionFacturacionMngr.getPrePaymentsApp(cccPeriod, String.valueOf(sub), String.valueOf(sec),0, conGlobal);
                if(lPayments.size()  > 0){
                    //Primero obtiene los pagos a ser aplicados (para no perderlos despues de los updates)
                    //GeneracionFacturacionMngr.insertAccsPayments(sub, sec, 0, conGlobal);
                    //Despues hace el update de movs, pays y los inserts de paydet
                    GeneracionFacturacionMngr.applyPayments(lPayments, user, conGlobal);
                    //Obtiene los pagos que fueron aplicados
                    //lPaymentsApplied = GeneracionFacturacionMngr.getPaymentsApplied(lPayments, conGlobal);
                    //List lPaymentsApplied = GeneracionFacturacionMngr.getPaymentsApplied(lPayments, conGlobal);
                }    
                //GeneracionFacturacionMngr.insertPaymentsHisInvoice(lPayments, lPaymentsApplied, cccPeriod, lPrePaymentsApp, conGlobal);
                int iMerge = GeneracionFacturacionMngr.mergeMontosAplicadosFacturas(String.valueOf(sub), String.valueOf(sec), 0, cccPeriod,conGlobal);
                log.debug( iMerge + " Facturas con montos aplicados");
                
                //Inserta las facturas de las cuentas que no tengan consumo, pero que si cuentan con Otros Cargos
                int iInvoicesOT = GeneracionFacturacionMngr.insertInvoicesOtherCharges( sub, sec, cccPeriod, conGlobal );
                if( iInvoicesOT > 0 )
                       log.debug( "Se insertaron " + iInvoicesOT + " facturas con otros cargos generados (anticipadamente) y que no tienen consumo." );
                
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<

                //Aqui se inserta en el Historico de Movimientos>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
                GeneracionFacturacionMngr.insertHisMovements(String.valueOf(sub), String.valueOf(sec), conGlobal);
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
                
                //Aqui se insertan los datos en his_invoice_x_xml, generacion comprobante fiscal digital
                //lNumberProcess = GeneracionFacturacionMngr.getProcessInvoice(conGlobal);
                /* Se elimina la generacion de CFD
                log.debug("-------------------COMIENZA FACTURACION ELECTRONICA---------------------");
                    //GeneracionFacturacionMngr.generateComprobanteFiscalDigital(hInvoiceRegs,lNumberProcess,conGlobal);
                    //GeneracionFacturacionMngr.generateComprobanteFiscalDigitalSubSec(hInvoiceRegs,lNumberProcess,dNow,conGlobal);
                    FE2012Mngr.generateComprobanteFiscalDigitalSubSec(hInvoiceRegs,lNumberProcess,dNow,conGlobal);
                log.debug("-------------------TERMINA FACTURACION ELECTRONICA---------------------");
                */

                //Aqui se actualiza el periodo de Facturacion>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
                //GeneracionFacturacionMngr.setSubSecStatus(sub,sec,Constants.GENERACION_DE_ARCHIVOS_A_DOMICILIAR, conGlobal);
                //GeneracionFacturacionMngr.setSubSecStatus(sub,sec,Constants.EMITIR_FACTURACION, conGlobal);
                GeneracionFacturacionMngr.setSubSecStatus(sub,sec,Constants.EMITIR_TIMBRADO_CFDI, conGlobal);
                //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
                //log.debug("numberProcess->"+lNumberProcess+"<-");
                //GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_PROCESADA,lNumberProcess,conGlobal);
                conGlobal.commit();
                //conGlobal.rollback();
             
                //Aqui actualiza en lectures_summary a cuantas cuentas se le generaron movimientos nuevos
                List lParams = new ArrayList();
                lParams.add(new Long(sub));
                lParams.add(new Long(sec));
                lParams.add(new String(calComercial));
                lParams.add(new String(user.getUserId()));
                try {
                    lParams.add(Constants.DATE_FORMAT.parse(Constants.DATE_FORMAT.format(new Date())));
                }
                catch (ParseException e) {
                    log.error(e.getMessage());
                }
                lParams.add(new Long(Constants.CONG_OTROS_CARGOS));
                lParams.add(new Long(Constants.CONG_OTROS_CARGOS_X_SISTEMA));
                lParams.add(new Long(Constants.CONG_OTROS_CARGOS_VENTANILLA));
                lParams.add(new Long(sub));
                lParams.add(new Long(sec));
                lParams.add(new String(calComercial));
             
                //FIXME duda de la conexion con Omar
                GeneracionFacturacionMngr.updateLecturesSummary(lParams);
                //////////////////////////////////////////////////////////////////////////////////////////////////
                GeneracionFacturacionMngr.deleteRouteStatus(sub, sec);
                request.setAttribute("finalizado", Constants.CUENTAS_FACTURADAS + numCuentas);
         
            }catch (Exception e) {
                /*try {
                    GeneracionFacturacionMngr.regresaStatusFoliosSeriesInicial(lSeriesFoliosIniciales);
                }
                catch (SQLException ex) {
                    log.error(ex.getMessage());
                    request.setAttribute("finalizado","Error de BD: "+ex.getMessage().trim());
                    ActionErrors aes = getErrors(request);
                    aes.add("errorBD", new ActionMessage("BD.error "+ex.getMessage().trim()));
                    saveErrors(request, aes);
                }*/
                
                log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                saveErrors(request, aes);
                try {
                    if (conGlobal != null)
                        conGlobal.rollback();
                    GeneracionFacturacionMngr.deleteRouteStatus(sub, sec);
                    //GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_CANCELADA,lNumberProcess,null);
                    //Aqui se actualiza el periodo de Facturacion al estado Inicial de Facturacion
                    GeneracionFacturacionMngr.setSubSecStatus(sub, sec, Constants.GENERACION_DE_CARGOS_DE_FACTURACION, null);
                    //Guarda el Error en HIS_ERROR
                    GeneracionFacturacionMngr.hisError(e.getMessage(), dNow, Constants.GENERACION_DE_CARGOS_DE_FACTURACION, "Accion de generar los cargos de Facturacion", null);
                    
                } catch (SQLException ex) {
                    log.error(e.getMessage());
                }
            } finally {
                forma.setAxn("");
                try {
                    if (conGlobal != null)
                        conGlobal.close();
                } catch (SQLException e) {
                log.error(e.getMessage());
                }
            }
        }
        /*
        if ("generaLimp".equals(forma.getAxn())) {
            Connection conGlobal = null;
            try {
                conGlobal = 
                        DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                               Constants.DO_SCHEMA, 
                                                               Constants.PASSWORD, 
                                                               Constants.DATASOURCE_NAME, 
                                                               Constants.DATA_SOURCE_CONNECTION,Constants.DRIVER);
                if (!LecturesMngr.getSubSecStatus(lForm.getSubsistema(), 
                                                  lForm.getSector()).equals(Constants.GENERACION_DE_CARGOS_DE_LIMPIEZA) || 
                    !LecturesMngr.getSubSecStatusLimpieza(lForm.getSubsistema(), 
                                                          lForm.getSector()).equals(Constants.ACTUALIZADO)) {
                    request.setAttribute("fueraPeriodo", 
                                         Constants.SUBSISTEMA + lForm.getSubsistema() + 
                                         Constants.SECTOR + lForm.getSector() + 
                                         Constants.FUERA_PERIODO + 
                                         Constants.GENERACION_DE_CARGOS_DE_LIMPIEZA);
                } else {

                    long sub = Long.parseLong(lForm.getSubsistema());
                    long sec = Long.parseLong(lForm.getSector());

                    List lRegs = new ArrayList();
                    lRegs = 
                            GeneracionFacturacionMngr.getLimpieza(lForm.getSubsistema(), 
                                                                  lForm.getSector());
                    long cuentasFacturadas = 
                        GeneracionFacturacionMngr.getInvoicedAccounts(sub, 
                                                                      sec);
                    long saldosActualizado = 0;
                    long diasActualizado = 
                        GeneracionFacturacionMngr.getMaxUpdateDays();
                    long maxNumCuentasSinSaldo = 
                        GeneracionFacturacionMngr.getMaxAccountsWithoutLimp();

                    for (Iterator i = lRegs.iterator(); i.hasNext(); ) {
                        LimpiezaVO doRow = (LimpiezaVO)i.next();
                        Date dNow = new Date();

                        try {
                            dNow = 
        Constants.DATE_FORMAT.parse(Constants.DATE_FORMAT.format(dNow));
                        } catch (ParseException e) {
                            log.error(e.getMessage());
                        }

                        long diaMilisegundos = 1000 * 60 * 60 * 24;

                        if ((dNow.getTime() - 
                             doRow.getAmountUpdatedDate().getTime()) / 
                            diaMilisegundos < diasActualizado)
                            saldosActualizado++;

                    }

                    if ((cuentasFacturadas - saldosActualizado) < 
                        maxNumCuentasSinSaldo) {

                        GeneracionFacturacionMngr.cancelaMovimientosLimpieza(lForm.getSubsistema(), 
                                                                             lForm.getSector());

                        List movRegs = new ArrayList();
                        for (Iterator i = lRegs.iterator(); i.hasNext(); ) {
                            LimpiezaVO voTmp = (LimpiezaVO)i.next();
                            MovementsVO movRow = new MovementsVO();
                            movRow.setAccId(voTmp.getAccId());
                            movRow.setMovApplyPeriod(voTmp.getCurrentPeriod());
                            movRow.setMovQuantity(1);
                            movRow.setConId(Constants.CON_ID_LIMPIEZA);
                            movRow.setMovPrice(voTmp.getAmountTotal());
                            movRow.setMovSubtotal(voTmp.getAmountTotal());
                            Date dNow = 
                                new Timestamp(System.currentTimeMillis());
                            movRow.setMovAmountDiscount(Constants.DEFAULT_0);
                            movRow.setCreatedUser(user.getUserId());
                            movRow.setLastUpdateUser(user.getUserId());
                            movRow.setMovDate(dNow);
                            movRow.setMovAmountPaid(Constants.DEFAULT_0);
                            movRow.setCreatedDateTime(dNow);
                            movRow.setLastUpdateDateTime(dNow);
                            movRow.setMovPercentTax1(Constants.DEFAULT_0);
                            movRow.setMovAmountTax1(Constants.DEFAULT_0);
                            movRow.setMovPercentTax2(Constants.DEFAULT_0);
                            movRow.setMovAmountTax2(Constants.DEFAULT_0);
                            movRow.setMovPercentTax3(Constants.DEFAULT_0);
                            movRow.setMovAmountTax3(Constants.DEFAULT_0);
                            movRow.setMovTotal(voTmp.getAmountTotal());
                            movRow.setInvoiceId(voTmp.getInvoiceId());
                            if (voTmp.getAmountTotal() == 0)
                                movRow.setMovsId(Constants.STATUS_PAGADO);
                            else
                                movRow.setMovsId(Constants.STATUS_SALDO_PENDIENTE);

                            movRegs.add(movRow);
                        }


                        GeneracionFacturacionMngr.insertManyMovements(movRegs, 
                                                                      conGlobal);

                        GeneracionFacturacionMngr.insertaHistoricoMovimientoLimpieza(lForm.getSubsistema(), 
                                                                                     lForm.getSector(), 
                                                                                     conGlobal);

                        List lTmp = 
                            BankDomiciliationDAO.getBankDomiSubSec(sub, sec); //Verifico si hay alguna cuenta domiciliada

                        SubSecDO ssRow = new SubSecDO();
                        SubSecDO ssFilter = new SubSecDO();
                        ssFilter.setSubId(sub);
                        ssFilter.setSecId(sec);
                        //Si se encontro alguna cuenta domiciliada se cambia el estatus a domiciliar en caso contrario a emitir facturacion    
                        if (lTmp.size() > 0)
                            ssRow.setBillPeriod(Constants.GENERACION_DE_ARCHIVOS_A_DOMICILIAR);
                        else
                            ssRow.setBillPeriod(Constants.EMITIR_FACTURACION);

                        SubSecDAO.update(ssRow, ssFilter, conGlobal);

                        conGlobal.commit();

                        request.setAttribute("finalizado", 
                                             Constants.CARGOS_LIMPIEZA_GENERADOS);

                    } else {
                        request.setAttribute("finalizado", 
                                             Constants.IMPOSIBLE_GENERAR_CL);
                    }
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                try {
                    if (conGlobal != null)
                        conGlobal.rollback();
                } catch (SQLException ex) {
                    log.error(e.getMessage());
                }
            } finally {
                try {
                    if (conGlobal != null)
                        conGlobal.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }

        }*/
        return sRet;
    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;

        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;

        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;

        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;

        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;

        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {


        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {

        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();

        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {

        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {

        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {

        return null;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("subsistemaGF") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistemaGF", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresGF") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectoresGF", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }

    private static final String GET_CURRENT_PERIOD = 
        "SELECT CCC_PERIOD FROM CURRENT_PERIOD WHERE SUB_ID = ? AND SEC_ID = ?";
    
    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
    
    public static long getTiposResidenciales(long sub_id, long sec_id) throws SQLException {
        long y=0;
        try {
            Connection conn = null;
            conn = 
                    DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                           Constants.DO_SCHEMA, 
                                                           Constants.PASSWORD, 
                                                           Constants.DATASOURCE_NAME, 
                                                           Constants.DATA_SOURCE_CONNECTION,Constants.DRIVER);
            String tipos=
            "select value from general_parameters where name= ?";
            
            PreparedStatement stmtNumTotal= null;
            ResultSet rsetNumTotal = null;
            stmtNumTotal = conn.prepareStatement(tipos);
            stmtNumTotal.setString(1,Constants.TIPO_RESIDENCIALES);
            rsetNumTotal = stmtNumTotal.executeQuery();
            String x="";
            while(rsetNumTotal.next()) {
                x=rsetNumTotal.getString("value");
            }
        rsetNumTotal.close();    
        stmtNumTotal.close();
        ////
         String validaRFC=
         "select count(*) rfc from clients c, accounts a, lots l, current_period h \n" + 
         "where 1=1 \n" + 
         "          and a.cln_id = c.cln_id \n" + 
         "          and a.lot_id = l.lot_id \n" + 
         "          and l.sub_id = h.sub_id \n" + 
         "          and l.sec_id = h.sec_id \n" + 
         "          and l.sub_id= ? \n" + 
         "          and l.sec_id= ?  "+
         "          and a.rte_id not in ("+x+") \n" + 
         "          and c.cln_rfc is null";
        
            PreparedStatement stmtNumTotal2= null;
            ResultSet rsetNumTotal2 = null;
            stmtNumTotal2 = conn.prepareStatement(validaRFC);
            stmtNumTotal2.setLong(1,sub_id);
            stmtNumTotal2.setLong(2,sec_id);
            rsetNumTotal2 = stmtNumTotal2.executeQuery();
            
            while(rsetNumTotal2.next()) {
                y=rsetNumTotal2.getLong("rfc");
            }
            rsetNumTotal2.close();
            stmtNumTotal2.close();
        
        
        conn.close();
        
        
        }
        catch (SQLException e ) {
          e.printStackTrace();
        }
        return y;
    }

}
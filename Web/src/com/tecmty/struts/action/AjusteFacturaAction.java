package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CfdiLogErrorDO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.HisInvoiceVO;
import com.tecmty.db.bean.LecturesDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.PendingInvoiceDO;
import com.tecmty.db.dao.CfdiLogErrorDAO;
import com.tecmty.db.dao.HisInvoiceDAO;
import com.tecmty.db.dao.LecturesDAO;
import com.tecmty.db.dao.PendingInvoiceDAO;
import com.tecmty.mngr.CFDI2013Mngr;
import com.tecmty.mngr.CFDI33Mngr;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.mngr.LecturesMngr;
import com.tecmty.struts.form.AjusteFacturaForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;
import com.tecmty.util.QRCode;
import com.tecmty.util.XML;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class AjusteFacturaAction extends ActionBase {

    private static final String CANCEL_STATUS = 
        "CANCELACION FACTURA EN PROCESO";
    private static final String FACT_STATUS = "FACTURACION EN PROCESO";

    public AjusteFacturaAction() {
    }

    private static Log log = LogFactory.getLog(AjusteFacturaAction.class);

    /**This is the main action called from the Struts framework.
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                    HttpServletRequest request, HttpServletResponse response, 
                    Pager pager) throws IOException, ServletException, 
                                        SCAException {
        FormBase lf = (FormBase)form;
        AjusteFacturaForm fFactura = (AjusteFacturaForm)lf;
        List regs = null;
        String sRet = "success";
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        HttpSession session = request.getSession();
        long lNumberProcess=0;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        if ("cancelarFactura".equals(lf.getAxn())) {
            if (FacturacionMngr.getStatusById(fFactura.getAccIdAux(), 
                                           CANCEL_STATUS).equals("")) {
                /*
             * 1.- Insertar el reg de HIS_INVOICE en la tabla de cancelados
             * 2.- Borrar el reg de HIS_INVOICE
             */
                Connection con = null;
                try {
                    FacturacionMngr.insertStatusById(fFactura.getAccIdAux(), CANCEL_STATUS);
                con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                              Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                              Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                lNumberProcess = GeneracionFacturacionMngr.getProcessInvoice(con);
                //Elimina la Factura anterior
                List lTmp=FacturacionMngr.borraFactura(fFactura.getInvoiceId(),user.getUserId(), (String)session.getAttribute("REP_PREFIX_NAME"), dNow, con);
                //Se hace commit inmediatamente despues de cancelar la factura
                con.commit();
                //con.rollback();
                log.debug("--------inicia creacion XML CANCELADO----------");
                generateXML(fFactura,lTmp,true);
                log.debug("--------finaliza creacion XML CANCELADO----------");
                con.commit();
                request.setAttribute("cancelada","OK");
                lf.setAxn("consulta");
            } catch (Exception e) {
                log.error("Error Ajuste Factura (cancelacion): " + e.getMessage());
                request.setAttribute("error", e.getMessage());
                request.setAttribute("errorCFDI", e.getMessage());
                log.error(e.getMessage());
                request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                saveErrors(request, aes);
                try {
                    if (con != null)
                        con.rollback();
                    //Guarda el Error en HIS_ERROR
                    GeneracionFacturacionMngr.hisError(e.getMessage(), dNow, "AJUSTE DE FACTURA CANCELACION", "Accion de ajustar una Facturacion", null);
                    
                    if(e.getMessage().indexOf("CFDIERROR") != -1){//FIXME Validar la insercion
                        //Se guarda en bitacora de errores.
                        CfdiLogErrorDO doError = new CfdiLogErrorDO();
                        doError.setProcessInvoiceNum(lNumberProcess);
                        doError.setAccId( Long.parseLong( fFactura.getAccId() ) );
                        doError.setFolId(0L);
                        doError.setErrorDate(dNow);
                        doError.setErrorMessage(e.getMessage());
                        CfdiLogErrorDAO.insert(doError, null);
                    }
                } catch (SQLException f) {
                    log.debug(f.getMessage());
                }
            } finally {
                    try {
                        if (con != null)
                            con.close();
                    } catch (SQLException e) {
                        log.debug(e.getMessage());
                        throw new SCAException(e);
                    } finally {
                        log.debug("Regreseando Status");
                        try{
                            FacturacionMngr.deleteStatusById(fFactura.getAccIdAux(), CANCEL_STATUS);
                        }catch(Exception ex){
                            log.error("Error al realizar el delete");
                        }
                    }
                }
            } else {
                request.setAttribute("errorStatus", 
                                     "Esta factura esta en cancelación");
            }
        }
        if ("ajustaFactura".equals(lf.getAxn())) {
        	if(fFactura.getAccIdAux() == null){
        		fFactura.setAccIdAux(fFactura.getAccId());
        	}
            if (FacturacionMngr.getStatusById(fFactura.getAccIdAux(), 
                                           FACT_STATUS).equals("")) {
                /*
             * 3.- Modificar la lectura del periodo que se esta ajustando.
             * 4.- Correr el proceso de Facturacion
             */
             
            Connection con = null;
            try {
                con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                              Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                              Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                PendingInvoiceDO pendInvDO = FacturacionMngr.getPendingInvoice( fFactura.getAccId() );
                //Banderas para validar anticipos no timbrados y movimientos pagados no timbrados.
                boolean AntNoTimb = GeneracionFacturacionMngr.ValAnticiposNoTimbradosAccId(fFactura.getAccId());
                boolean MovPayNoTimb = GeneracionFacturacionMngr.valMovPagadosTimbradosAccId(fFactura.getAccId(),pendInvDO.getCccPeriod());
                List lXMLDatos =  new ArrayList();
                /* Valida si hay anticipos pendientes de timbrar y movimientos con pagos pendientes de timbrar, si hay finaliza proceso y muestra mensaje*/
                if(AntNoTimb == false && MovPayNoTimb == false ){
                    FacturacionMngr.insertStatusById(fFactura.getAccIdAux(),FACT_STATUS);
                    //Elimina el control de factura pendiente
                    PendingInvoiceDO doFilt = new PendingInvoiceDO();
                    doFilt.setAccId( pendInvDO.getAccId() );
                    doFilt.setCccPeriod( pendInvDO.getCccPeriod() );
                    PendingInvoiceDAO.delete(doFilt, con);
                    //Modifica la Lectura 
                    modificaLectura(fFactura.getAccId(), pendInvDO.getCccPeriod(), String.valueOf(pendInvDO.getSubId()), String.valueOf(pendInvDO.getSecId()), fFactura.getAjusteLect(), user.getUserId(), dNow, con);
                    //Genera la nueva Factura ENVIAR EL PERIODO
                    lNumberProcess = GeneracionFacturacionMngr.getProcessInvoice(con);
                    ///proceso de validacion
                    ///termina proceso validacion 
                        
                    lXMLDatos = generaFactura(fFactura.getAccId(), pendInvDO.getCccPeriod(), request, user, con, lNumberProcess, dNow);
                         
                    //Se hace commit inmediatamente despues de timbrar la factura
                    con.commit();
                    //con.rollback();
                    log.debug("--------inicia creacion XML----------");
                    generateXML(fFactura,lXMLDatos,false);
                    con.commit();
                    log.debug("--------finaliza creacion XML----------");
                    SubSecCloseAction.agregaAddenda(String.valueOf(pendInvDO.getSubId()), String.valueOf(pendInvDO.getSecId()), fFactura.getAccId(), con);
                    con.commit();
                    request.setAttribute("ajustada","OK");
                    lf.setAxn("consulta");
                
                }else{
                    String sError = 
                        "No se puede continuar con el proceso de Ajuste de Factura debido a que la cuenta presenta anticipos pendientes de timbrar. Favor de timbrar para continuar con el proceso.";
                    request.setAttribute("invalido", sError);
                    return "success";
                }
            } catch (Exception e) {
                log.error("Error Ajuste Factura (facturacion): " + e.getMessage());
                request.setAttribute("error","OK");
                try{
                    log.error(e.getMessage());
                    request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                }catch(Exception exp){
                    log.error(exp.getMessage());
                }
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                saveErrors(request, aes);
                request.setAttribute("errorCFDI", e.getMessage());
                try {
                    if (con != null)
                        con.rollback();
                    String sTmpE = e.getMessage();
                    if(sTmpE.length() > 590)
                        sTmpE = e.getMessage().substring(0,590);
                    //Guarda el Error en HIS_ERROR
                    GeneracionFacturacionMngr.hisError(sTmpE , dNow, "AJUSTE DE FACTURA FACTURACION", "Accion de ajustar una Facturacion", null);
                    
                    GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_CANCELADA,lNumberProcess,null);
                } catch (SQLException f) {
                    log.debug(f.getMessage());
				}
            } finally {
                    try {
                        if (con != null)
                            con.close();
                    } catch (SQLException e) {
                        log.debug(e.getMessage());
                        throw new SCAException(e);
                    } finally {
                        log.debug("Regreseando Status");
                        try{
                            FacturacionMngr.deleteStatusById(fFactura.getAccIdAux(), FACT_STATUS);
                        }catch(Exception ex){
                            log.error("Error al realizar el delete");
                        }
                    }
                }
            } else {
                request.setAttribute("errorStatus", 
                                     "Esta factura esta en facturación");
            }
        }
        if ("consulta".equals(lf.getAxn())) {
            
            List lTmp;
            List lAjuste;
            try {
                PendingInvoiceDO pendInvDO = FacturacionMngr.getPendingInvoice( fFactura.getAccId() );
                if(pendInvDO != null){
                    lAjuste = FacturacionMngr.facturasLastReimpresion(String.valueOf(pendInvDO.getAccId()), pendInvDO.getCccPeriod(), "0");
                    if(lAjuste == null || lAjuste.size() < 1 )
                        lAjuste = null;
                    request.setAttribute("AjusteFactura", (Object)lAjuste);
                    regs = lAjuste; 
                    fFactura.setAccIdAux( fFactura.getAccId() );
                    request.setAttribute("FACTURAR","OK");
                }
                else{
                    //Obtiene el ultimo periodo facturado y el id de la factura
                    lTmp = FacturacionMngr.getLastInvoice(fFactura.getAccId());
                    if(lTmp != null && lTmp.size() > 0){
                        //VALIDAR QUERY QUE CONTEIEN PERIODO ACTUAL Y ANTERIOR
                        
                        String cccPeriod = (String)((HashMap)lTmp.get(0)).get("CCC_PERIOD");
                        String invoiceId  = String.valueOf( ((Double)((HashMap)lTmp.get(0)).get("INVOICE_ID")).longValue() );
                        ///TASK VALIDACION ACTUAL Y ANTERIOR
                        
                        HashMap hmTmp = FacturacionMngr.getPeriods(fFactura.getAccId());
                        String perAct = (String)hmTmp.get("PERIODO_ACTUAL");
                        String perAnt = (String)hmTmp.get("PERIODO_ANTERIOR");
                        //Valida que los movimientos generados en la factura no contengan pagos.
                        List lPagos = FacturacionMngr.validaPagosInvoice(invoiceId);
                        if(lPagos != null && lPagos.size() > 0){
                            //Los movimientos de las facturas presentan pagos
                            request.setAttribute("invalido","La Factura " + invoiceId + " presenta pagos.");
                        }
                        List lDescuentos = FacturacionMngr.validaDiscInvoice(invoiceId);
                        if(lDescuentos != null && lDescuentos.size() > 0){
                            //Los movimientos de las facturas presentan descuentos
                            String sTmp = "";
                            if(request.getAttribute("invalido") != null)
                                sTmp = "La Factura " + invoiceId + " presenta pagos y descuentos.";
                            else
                                sTmp = "La Factura " + invoiceId + " presenta descuentos.";
                            request.setAttribute("invalido",sTmp);
                        }
                        if(!(cccPeriod.equals(perAct) || cccPeriod.equals(perAnt)))
                            request.setAttribute("invalido","La factura  "+ invoiceId +" no pertenece a la última factuación");
                        lAjuste = FacturacionMngr.facturasLastReimpresion(fFactura.getAccId(), cccPeriod, invoiceId);
                        if(lAjuste == null || lAjuste.size() < 1 )
                            lAjuste = null;
                        request.setAttribute("AjusteFactura", (Object)lAjuste);
                        regs = lAjuste; 
                        fFactura.setAccIdAux( fFactura.getAccId() );
                        request.setAttribute("CANCELAR","OK");
                    } else{
                        //Sin Facturas
                        request.setAttribute("invalido","Usuario Sin Facturas");
                    }
                }
            } catch (Exception e) {
                log.error("Error: " + e.getMessage());
            }
        }
        return sRet;

    }


    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       ServletException {
        FormBase lf = (FormBase)form;
        AjusteFacturaForm fReimpresion = (AjusteFacturaForm)lf;
        ActionForward afRet = null;
        UserSession user = getUser(request);
        HttpSession session = request.getSession();
        Connection con = null;
        List lReimp;


        try {
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);

            lReimp = find(buildFilterForFind(fReimpresion, request), null);
            String subId = "";
            String secId = "";
            for (Iterator it = lReimp.iterator(); it.hasNext(); ) {
                MovementsVO doMov = new MovementsVO();
                doMov = (MovementsVO)it.next();
                fReimpresion.setAccId(Long.toString(doMov.getAccId()));
                fReimpresion.setPeriodo(doMov.getMovApplyPeriod());
                subId = String.valueOf( doMov.getSubId() );
                secId = String.valueOf( doMov.getSecId() );
            }
            String pTmp = GeneracionFacturacionMngr.getReportsPath(con);
            String sTmp = 
                GeneracionFacturacionMngr.emisionDuplicado(fReimpresion.getAccId(), 
                                                           fReimpresion.getCbId()[0], 
                                                           user, con);
            con.commit();
            if ("doForward.emitirDuplicado".equals(lf.getAxn())) {
                //INICIA CREACION DE XML
                log.debug("--------inicia creacion XML----------");
                //generateXML(fReimpresion,lTmp);
                log.debug("--------finaliza creacion XML----------");
                long rdtId = 
                    Long.parseLong(sTmp); 
                String sReport = "REP04_FACTURA.rdf";
                if(fReimpresion.getCbId()[0].compareTo( ((String)session.getAttribute(Constants.PERIOD_STARTS_CFDI)) ) >= 0 ){
                	//REPLACE CBB
                	String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "facturas/";
                	QRCode.createCBBSubSec(fReimpresion.getAccId(), subId, secId, fReimpresion.getCbId()[0], sPathCBB, Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                	
                    //FacturacionMngr.createCBB(fReimpresion.getAccId(), subId, secId, fReimpresion.getCbId()[0], Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                    sReport = "REP04_FACTURA_CFDI_33.rdf";
                }
                ReportCaller rc = 
                    new ReportCaller(sReport, "CACHE", 
                                     pTmp + "duplicado.pdf", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            }
            
        } catch (Exception e) {
            log.debug(e.getMessage());
            try {
                con.rollback();
            } catch (SQLException f) {
                log.debug( f.getMessage() );
            }
        } finally {
            try{
                con.close();
            } catch (SQLException f){
                log.debug( f.getMessage() );
            }
        }
        return afRet;
    }

    private void generateXML(AjusteFacturaForm fFactura,List lXML, boolean esCancelado) throws SQLException,SCAException, 
                                                               IOException {
        List lTmp = GeneracionFacturacionMngr.getSubSecXAccount(Long.parseLong(fFactura.getAccId()));
        LotesDO doTmp = new LotesDO();
        doTmp = (LotesDO)lTmp.get(0);
        String directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXml();
        String sAnio=fFactura.getCbId()[0].substring(0,4)+"/";
        String sMes=fFactura.getCbId()[0].substring(4,6)+"/";
        directoryPathXML+=sAnio+sMes+doTmp.getSubId()+"/"+doTmp.getSecId();
        /*1.- creamos la carpeta fisica de ubicacion de los xml
        //boolean bRet=true;
        //boolean bRet = GeneracionFacturacionMngr.generateFolder(directoryPathXML,con);
        if(bRet){
            //2.- creamos el objeto del tipo directorio
            //String sDirectory=GeneracionFacturacionMngr.generateObjectDirectory(doTmp.getSubId(),doTmp.getSecId(),fFactura.getCbId()[0],directoryPathXML,con);
            //3.- generamos el archivo XML fisico
            //GeneracionFacturacionMngr.generateInvoiceXml(0,Long.parseLong(fReimpresion.getAccId()),0,0,0, fReimpresion.getCbId()[0],sDirectory,con);
            
            //if(band==0) //generar xml actual
            //    GeneracionFacturacionMngr.generateInvoiceXml(0,Long.parseLong(fFactura.getAccId()),0,0,0,0,fFactura.getCbId()[0],sDirectory,con);
            //else  //generar xml cancelado
                GeneracionFacturacionMngr.generateInvoiceXmlC(0,Long.parseLong(fFactura.getAccId()),0,0,0,0,fFactura.getCbId()[0],sDirectory,con);
            
        }
        else
            throw new SQLException("ERROR AL GENERAR CARPETA FISICA DE UBICACION DE XML");*/;
        if(esCancelado){
            for(Iterator i=lXML.iterator();i.hasNext();){
                XML obTmp=(XML)i.next();
                obTmp.Renombrar(directoryPathXML);
            }
        }else{
            for(Iterator i=lXML.iterator();i.hasNext();){
                XML obTmp=(XML)i.next();
                obTmp.crearXML(directoryPathXML);
            }
        }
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
        List lRet = new ArrayList();

        lRet = FacturacionMngr.facturasReimpresion((MovementsVO)doFilter);

        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        AjusteFacturaForm forma = (AjusteFacturaForm)form;
        String sTmp = null;
        MovementsVO doRow = new MovementsVO();

        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPeriodo()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setInvoicePeriod(sTmp);

        return doRow;
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try{
            if (sesion.getAttribute("reimpresion.invoicePeriods") == null) {
                List lPeriods = HisInvoiceDAO.getInvoicePeriods();
                List lTmp = new ArrayList();
                for(int i =0; i < lPeriods.size();i++){
                    String periodo = ((HisInvoiceDO)lPeriods.get(i)).getPeriod();
                    ComboBean cbTmp = new ComboBean(periodo,periodo);
                    lTmp.add(cbTmp);
                }
            ComboBean cb = new ComboBean("-1","");
            lTmp.add(0,cb);
            sesion.setAttribute("reimpresion.invoicePeriods", 
                                (Object)lTmp);
            }
        } catch (SQLException e) {
                log.error("Error al obtener los combos", e);
        }
    }
    
    private List generaFactura(String accId, String cccPeriod, HttpServletRequest request, UserSession user, Connection conGlobal, long lNumberProcess, Date dNow) throws Exception{        
        List regs = new ArrayList();
        //Obtiene las banderas
        boolean bandDomiciliadas = GeneracionFacturacionMngr.bandDomiciliadas();
        boolean bandCondicionadas = GeneracionFacturacionMngr.bandCondicionadas();
        //Obtiene el periodo Actual
        //String cccPeriod = GeneracionFacturacionMngr.getCurrentPeriodAcc(accId);
        //Aqui obtenemos todas la cuenta a ajustar con todos los servicios que se le cobraran
        //y sus caracteristicas p ej (SUBSIDIOS,TARIFA,ETC) 
        String periodoAnt = GeneracionFacturacionMngr.getPreviousPeriod(accId, cccPeriod, conGlobal);
        GeneracionFacturacionMngr.saveAmount("", "", Long.parseLong(accId),conGlobal);
        regs = GeneracionFacturacionMngr.getAccConsumption(accId, cccPeriod, periodoAnt, conGlobal);
        List movRegs = new ArrayList();
        List hInvoiceRegs = new ArrayList();
        List cuentasJuridico = new ArrayList();
        List actualizaCuentasJuridico = new ArrayList();
        //List juridicRegs = new ArrayList();
        long numCuentas = 0;
        String lInvoiceId = "";
        String calComercial = "";
        long subId = 0;
        long secId = 0;
        for (int i = 0; i < regs.size(); i++) {
            FacturacionVO voTmp = (FacturacionVO)regs.get(i);
            MovementsVO movRow = new MovementsVO();
            HisInvoiceVO hisRow = new HisInvoiceVO();

            calComercial = voTmp.getCurrentPeriod();
            // Verifica si ya se le habia asignado un numero de facturacion a la cuenta, de no ser asi se le genera
            if (i > 0) { 
                if (voTmp.getAccId() == 
                    ((FacturacionVO)regs.get(i - 1)).getAccId())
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
            if (voTmp.getDueMonths()+1 >= 
                voTmp.getRteJuridicMonths() && 
                (voTmp.getJuridico().equals("FALSE") || voTmp.getJuridico().equals(Constants.INACTIV))) {
                //Verifica si las cuentas domiciliadas y condicionadas se tomaran en cuenta para ir Juridico
                if ((voTmp.getDomiciliada().equals("FALSE") || 
                     bandDomiciliadas) && 
                    (voTmp.getCondicionada().equals("FALSE") || 
                     bandCondicionadas)){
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
            //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< 

            //>>>>>>>>Se guardan las cuentas que estan siendo facturadas
            hisRow.setAccId(movRow.getAccId());
            hisRow.setPeriod(cccPeriod);
            hisRow.setLocalization(voTmp.getLocalization());
            hisRow.setSubId(voTmp.getSubId());
            subId = voTmp.getSubId();
            hisRow.setSecId(voTmp.getSecId());
            secId = voTmp.getSecId();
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
            
            lInvoiceId = String.valueOf( movRow.getInvoiceId() );
        }

        //>>>>>>> Aqui se eliminan de la lista los movimientos que tengan un precio cero 
        for (int i = 0; i < movRegs.size(); i++) {
            for (int j = movRegs.size() - 1; j >= 0; j--) {
                if (((MovementsVO)movRegs.get(j)).getMovPrice() == 0 ||((MovementsVO)movRegs.get(j)).getMovQuantity() == 0) {
                    movRegs.remove(j);
                }
            }
        }
        //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< 

        //>>>>>>> Aqui se eliminan las cuentas repetidas para insertarlas en las tablas HIS_INVOICE 
        for (int i = 0; i < hInvoiceRegs.size(); i++) {
            for (int j = hInvoiceRegs.size() - 1; j >= 0; j--) {
                if (((HisInvoiceDO)hInvoiceRegs.get(i)).getAccId() == 
                    ((HisInvoiceDO)hInvoiceRegs.get(j)).getAccId()) {
                    if (i != j)
                        hInvoiceRegs.remove(j);
                }
            }
        }
        //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< 

        //Aqui se insertan los movimientos>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>    
        GeneracionFacturacionMngr.insertManyMovements(movRegs, 
                                                      conGlobal);
        //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<

        //Aqui se insertan las cuentas en Juridico>>>>>>>>>>>>>>>>>>>>>>>
        if (cuentasJuridico.size() > 0)
            GeneracionFacturacionMngr.insertManyLegal(GeneracionFacturacionMngr.getLegalVOList(cuentasJuridico, 
                                                                                               user, 
                                                                                               conGlobal), conGlobal);
        //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
        
         //Aqui se actualizan las cuentas inactivas a activas en Juridico>>>>>>>>>>>>>>>>>>>>>>>
         if (actualizaCuentasJuridico.size() > 0)
             GeneracionFacturacionMngr.updateManyLegal(GeneracionFacturacionMngr.getLegalVOList(actualizaCuentasJuridico, 
                                                                                                user, 
                                                                                                conGlobal), conGlobal);
         //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<

        //Aqui se inserta en el historico de Facturación>>>>>>>>>>>>>>>>>>>>>>>
        GeneracionFacturacionMngr.insertManyHisInvoice(hInvoiceRegs, conGlobal);
        //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
        
        List lPayments = GeneracionFacturacionMngr.getPaymentsToInvoice("", "",Long.parseLong(accId), conGlobal);
        //List lPaymentsApplied = new ArrayList();
        //PAGOS APLICADOS
        //List lPrePaymentsApp = GeneracionFacturacionMngr.getPrePaymentsApp(cccPeriod, "","",Long.parseLong(accId), conGlobal);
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
        int iMerge = GeneracionFacturacionMngr.mergeMontosAplicadosFacturas(String.valueOf(0), String.valueOf(0), Long.parseLong(accId), cccPeriod,conGlobal);
        log.debug( iMerge + " Facturas con montos aplicados");

        //Aqui se valida el SUB_ID y el SEC_ID si vienen en 0 llenamos el subId y secId, esto es para cuentas sin consumo
        if(subId == 0 && secId == 0 ) {
            lInvoiceId = String.valueOf(GeneracionFacturacionMngr.getInvoiceSeq());
            HashMap hmTmp = GeneracionFacturacionMngr.getSubXSec(Long.parseLong(accId), conGlobal);
            
            Iterator entries = hmTmp.entrySet().iterator();
            while (entries.hasNext()) {
                Map.Entry e = (Map.Entry)entries.next();
                if(e.getKey().toString().equals("SUB_ID")) {
                    double subId1 = Double.parseDouble(e.getValue().toString());
                    subId = (new Double(subId1)).longValue();
                }
                else if(e.getKey().toString().equals("SEC_ID")) {
                   double secId1 = Double.parseDouble(e.getValue().toString());
                   secId = (new Double(secId1)).longValue();
                    
                } 
            }
            
        }
         //Inserta las facturas de las cuentas que no tengan consumo, pero que si cuentan con Otros Cargos
        int iInvoicesOT = GeneracionFacturacionMngr.insertInvoiceAccountOtherCharges( subId, secId, cccPeriod, Long.parseLong(accId), conGlobal );
            if( iInvoicesOT > 0 ){
               log.debug( "Se insertaron " + iInvoicesOT + " facturas con otros cargos generados (anticipadamente) y que no tienen consumo." );         
                   List regsOT = new ArrayList();
                   List lTmp;
                   long lInvoiceIdOT;
                   //Función que busca cuentas sin consumo, pero con otros cargos para ser facturadas.
                   regsOT = GeneracionFacturacionMngr.getInvoiceAccountOtherCharges(subId, secId, cccPeriod, Long.parseLong(accId), conGlobal);
                    for (int i = 0; i < regsOT.size(); i++) {
                           FacturacionVO voTmOT = (FacturacionVO)regsOT.get(i);
                           MovementsVO movRowOT = new MovementsVO();
                           HisInvoiceVO hisRowOT = new HisInvoiceVO();
                           
                            // Verifica si ya se le habia asignado un numero de facturacion a la cuenta, de no ser asi se le genera
                            lTmp = FacturacionMngr.getLastMovInvoice(String.valueOf(voTmOT.getAccId()), cccPeriod);
                            long sInvoiceIdMov  =  ((Double)((HashMap)lTmp.get(0)).get("INVOICE_ID")).longValue() ;
                            if(sInvoiceIdMov > 0){
                                lInvoiceIdOT = sInvoiceIdMov;
                            }else{
                                lInvoiceIdOT = voTmOT.getInvoiceId();
                            }
                    
                            hisRowOT.setLegal(voTmOT.getJuridico());
                            //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< 
                            //>>>>>>>>Se guardan las cuentas que estan siendo facturadas que no tienen consumo.
                            hisRowOT.setAccId(voTmOT.getAccId());
                            hisRowOT.setPeriod(cccPeriod);
                            hisRowOT.setLocalization(voTmOT.getLocalization());
                            hisRowOT.setSubId(voTmOT.getSubId());
                            subId = voTmOT.getSubId();
                            hisRowOT.setSecId(voTmOT.getSecId());
                            secId = voTmOT.getSecId();
                            hisRowOT.setCutDate(voTmOT.getCutDate());
                            hisRowOT.setDueDate(voTmOT.getDueDate());
                            hisRowOT.setProBalanceAmount(0);
                            hisRowOT.setProBalanceApplied(0);
                            hisRowOT.setClnId(voTmOT.getClnId());
                            hisRowOT.setRteId(voTmOT.getRteId());
                            hisRowOT.setTacId(voTmOT.getTacId());
                            hisRowOT.setCacId(voTmOT.getCacId());
                            hisRowOT.setLotId(voTmOT.getLotId());
                            hisRowOT.setAccDiameter(voTmOT.getAccDiameter());
                            hisRowOT.setMetId(voTmOT.getMetId());
                            hisRowOT.setDomiciliation(voTmOT.getDomiciliada());
                            hisRowOT.setDueMonths(voTmOT.getDueMonths());
                            //Agrega el invoice_id al HIS_INVOICE
                            hisRowOT.setInvoiceId(lInvoiceIdOT);
                            hInvoiceRegs.add(hisRowOT);
                            
                            lInvoiceId = String.valueOf(lInvoiceIdOT);
                  }
            }
            

        //Aqui se inserta en el Historico de Movimientos>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
        GeneracionFacturacionMngr.insertHisMovementsAcc(accId, cccPeriod, lInvoiceId, conGlobal);
        //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
        
        //Aqui se insertan los datos en his_invoice_x_xml, generacion comprobante fiscal digital
        log.debug("-------------------COMIENZA FACTURACION ELECTRONICA---------------------");
        HashMap hmCFDI = CFDI33Mngr.generateCFDI(hInvoiceRegs,lNumberProcess,dNow, user.getUserId(), conGlobal);
        long timbradosInv = ((Long)hmCFDI.get("timbrados")).longValue();
        if(timbradosInv < 1){ //Significa que no se timbro el XML
            String sMessage = "CFDIERROR Imposible realizar el Timbrado";
            if(hmCFDI.get("ultimoError")!= null && !((String)hmCFDI.get("ultimoError")).equals(""))
                sMessage += ": " + hmCFDI.get("ultimoError");
            throw new SQLException(sMessage);
        }
        log.debug("-------------------TERMINA FACTURACION ELECTRONICA---------------------");
        GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_PROCESADA,lNumberProcess,conGlobal);
         
        
        
        //conGlobal.commit();
        
        /*
        //esto actualiza en lectures_summary a cuantas cuentas se le generaron movimientos nuevos
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(lForm.getSubsistema())));
        lParams.add(new Long(Long.parseLong(lForm.getSector())));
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
        lParams.add(new Long(Long.parseLong(lForm.getSubsistema())));
        lParams.add(new Long(Long.parseLong(lForm.getSector())));
        lParams.add(new String(calComercial));
        
        GeneracionFacturacionMngr.updateLecturesSummary(lParams);
        //////////////////////////////////////////////////////////////////////////////////////////////////
        */

        request.setAttribute("finalizado", Constants.CUENTAS_FACTURADAS + numCuentas);
        return (List)hmCFDI.get("listaXML");
    }
    
    private static void modificaLectura(String accId, String cccPeriod, String subId, String secId, String lectura, String userId, Date dNow, Connection con)throws SCAException, SQLException{
        double correctionFactor = FacturacionMngr.getCorrectionFactor(Long.parseLong(accId),cccPeriod);
        double calorificPower = FacturacionMngr.getCalorificPower(accId,cccPeriod);
        double lecturaActual = Double.parseDouble(lectura);

        if(correctionFactor==-1)
            throw new SQLException("FACTOR DE CORRECCION INVALIDO");
        if(calorificPower==-1)
            throw new SQLException("PODER CALORIFICO INVALIDO");
        
        LecturesDO doRow = new LecturesDO();
        //Llena el LecturesVO que sera usad en el calculo de consumos
        LecturesVO voLect = LecturesDAO.getAccountLecturesVO(Long.parseLong( accId ), subId, secId);
        voLect.setCorrectionFactor(correctionFactor);
        voLect.setCalorificPower(calorificPower);
        voLect.setLectLecture(lecturaActual);

        
        double dTmp[] = LecturesMngr.calculos(voLect);
        doRow.setLectConsumption(dTmp[0]);
        doRow.setCorrectVolume(dTmp[1]);
        doRow.setTotalEnergy(dTmp[2]);
        doRow.setLectLecture(Double.parseDouble(lectura));
        doRow.setLastUpdateUser(userId);
        doRow.setLastUpdateDateTime(dNow);
        LecturesDO doFilt = new LecturesDO();
        doFilt.setAccId(Long.parseLong( accId ));
        doFilt.setComercialCal(cccPeriod);
        LecturesDAO.update(doRow, doFilt, con);
    }
}

package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CFDIPaymentsStatusDO;
import com.tecmty.db.bean.CFDIPaymentsStatusVO;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.CfdiConfServiceDO;
import com.tecmty.db.bean.CfdiLogErrorDO;
import com.tecmty.db.bean.CfdiLogErrorVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisCanceledPaymentsDO;
import com.tecmty.db.bean.HisCreditNoteCancelledDO;
import com.tecmty.db.bean.HisDiscountsDO;
import com.tecmty.db.bean.HisErrorDO;
import com.tecmty.db.bean.HisInvoiceXMLDO;
import com.tecmty.db.bean.HisPaymentsXMLDO;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.PaysVO;
import com.tecmty.db.bean.RelatedPaymentsUuidDO;
import com.tecmty.db.bean.RelationShipUuidDO;
import com.tecmty.db.bean.SaveXmlInvoiceDO;
import com.tecmty.db.dao.CFDIPaymentsStatusDAO;
import com.tecmty.db.dao.CfdiLogErrorDAO;
import com.tecmty.db.dao.HisCanceledPaymentsDAO;
import com.tecmty.db.dao.HisCreditNoteCancelledDAO;
import com.tecmty.db.dao.HisErrorDAO;
import com.tecmty.db.dao.HisInvoiceFoliosDAO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.db.dao.HisPaymentsXMLDAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.db.dao.RelatedPaymentsUuidDAO;
import com.tecmty.db.dao.RelationShipUUIDDAO;
import com.tecmty.db.dao.SaveXmlInvoiceDAO;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.GenerateDigitalSeal;
import com.tecmty.util.GetSello;
import com.tecmty.util.QRCode;
import com.tecmty.util.StringUtil;
import com.tecmty.util.TimbrarCFDI;
import com.tecmty.util.XML;

import com.tecmty.util.XmlDSG;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;

import java.net.HttpURLConnection;
import java.net.URL;

import java.sql.Connection;
import java.sql.SQLException;

import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;

import oracle.jdbc.OracleCallableStatement;
import oracle.jdbc.OracleTypes;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.apache.struts.action.ActionForward;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;


public class CFDI33PaymentsMngr {
    public CFDI33PaymentsMngr() {
    }
    private static Log log = LogFactory.getLog(CFDI33PaymentsMngr.class);
    
    private static final String GET_PROCESS_PAYMENT = 
        "SELECT SEQ_PROCESS_PAYMENT.NEXTVAL FROM DUAL"; 

    /**
     * Función que obtiene el consecutivo siguiente del proceso de facturación que se lleva a cabo
     * 
     * @return              regresa el numero de la secuencia del proceso
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getProcessPayment(Connection conGlobal) throws SQLException {
        List lTmp = DataAccessObject.select(GET_PROCESS_PAYMENT, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }
    
    private static final String CFDI_PAYMENTS_STATUS = 
        "SELECT CPS.PROCESS_PAYMENT_NUM, CPS.TOTAL_PROCESS, CPS.PAYMENTS_PROCESED, \n" + 
        "CPS.PAYMENTS_FAILED, CPS.PAYMENT_STATUS, TO_CHAR(FINISH_DATE,'DD/MM/YYYY HH24:MI:SS') FECHA_FIN, \n" +
        "TO_CHAR(STARTED_DATETIME,'DD/MM/YYYY HH24:MI:SS') FECHA_INICIO, STARTED_DATETIME, FINISH_DATE \n" + 
        "        FROM CFDI_PAYMENTS_STATUS CPS\n" + 
        "        WHERE 1=1\n" + 
        "        --AND CPS.PAYMENT_STATUS = ?\n"+
        "        AND CPS.PROCESS_PAYMENT_NUM =  (SELECT MAX(PROCESS_PAYMENT_NUM) FROM CFDI_PAYMENTS_STATUS)";
        
    public static List getCfdiPaymentsStatus() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        //lParams.add(Constants.EN_PROCESO_DE_TIMBRADO);    
        for (Iterator i = 
             DataAccessObject.select(CFDI_PAYMENTS_STATUS, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CFDIPaymentsStatusVO.buildFromDO((HashMap)i.next()));
             //lRet.add( (HashMap)i.next() );
        }
        return lRet;
    }
    
    private static final String CFDI_PAYMENTS_STATUS_HASH = 
        "SELECT CPS.PROCESS_PAYMENT_NUM, CPS.TOTAL_PROCESS, CPS.PAYMENTS_PROCESED, \n" + 
        "CPS.PAYMENTS_FAILED, CPS.PAYMENT_STATUS, TO_CHAR(FINISH_DATE,'DD/MM/YYYY HH24:MI:SS') FECHA_FIN, \n" +
        "TO_CHAR(STARTED_DATETIME,'DD/MM/YYYY HH24:MI:SS') FECHA_INICIO  \n" + 
        "        FROM CFDI_PAYMENTS_STATUS CPS\n" + 
        "        WHERE 1=1\n" + 
        "        --AND CPS.PAYMENT_STATUS = ?\n"+
        "        AND CPS.PROCESS_PAYMENT_NUM =  (SELECT MAX(PROCESS_PAYMENT_NUM) FROM CFDI_PAYMENTS_STATUS)";
        
    public static List getCfdiPaymentsStatusHash() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        //lParams.add(Constants.EN_PROCESO_DE_TIMBRADO);    
        for (Iterator i = 
             DataAccessObject.select(CFDI_PAYMENTS_STATUS_HASH, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            //lRet.add(CFDIPaymentsStatusVO.buildFromDO((HashMap)i.next()));
             lRet.add( (HashMap)i.next() );
        }
        return lRet;
    }
    
    private static final String CFDI_PAYMENTS_COUNT = 
        "select count(p.PAYMENT_ID)CONTADOR\n" + 
        "from payments p\n" + 
        "where p.CFDI_FLAG = ?";
        
    
    public static long getCfdiPaymentsCount() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.CFDI_FLAG_INACTIVO));
        List lTmp = 
            DataAccessObject.select(CFDI_PAYMENTS_COUNT, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CONTADOR")).longValue();
        } else
            return 0;

    }
    
    public static HashMap generatePaymentCFDI(List hPaymentsRegs,long lNumberProcess, Date dNow, String user, Connection conGlobal) throws SQLException, FileNotFoundException, SCAException, Exception{
        HashMap hmRet = new HashMap();
        List lXML = new ArrayList();
        List lXMLD = new ArrayList();
        String sInterrumpido = "NO";
        List lTimbrados = new ArrayList();
        
        if(hPaymentsRegs.isEmpty()){
            hmRet.put("timbrados", new Long(0));
            hmRet.put("errores",new Long(0));
            hmRet.put("erroresConsecutivos",new Long(0));
            hmRet.put("interrumpido", sInterrumpido);
            return hmRet;
        }
        
        //objetos para actualizar la tabla de CFDI_PAYMENTS_STATUS
        CFDIPaymentsStatusDO doRow = new CFDIPaymentsStatusDO();
        CFDIPaymentsStatusDO doFilt = new CFDIPaymentsStatusDO();
        doFilt.setProcessPaymentNum(lNumberProcess);
        
        String formatoFecha = getFormatoFecha(conGlobal);
        List lParametrosGenerales = new ArrayList();
        //Obtiene el primer dato a facturar para obtener el subsistema-sector
        //Obtiene los parametros generales para usar en la factura
        //Obtiene datos de servicio de timbrado
        //Obtiene la informacion de los folios que puede utilizar
        
        //Numero de intentos con respuesta de TimeOut del WebService Timbrado CFDI para interrumpir el proceso del timbrado de la ruta
        long lAttemptsTimeOut = getAttemptsTimeOut(Constants.WS_CFDI_ATTEMPTS, conGlobal);
        int lFolioIndex = 0;
        
        HashMap hmParamGen = new HashMap();
        lParametrosGenerales = getParametrosFacturaCFDI(conGlobal);
       // hmParamGen = (HashMap)lParametrosGenerales.iterator().next();
        
        CfdiConfServiceDO doWSService = null;
        
        long cErrors = 0, cErrorConsec = 0, timbrados = 0;
        for(int i=0;i<hPaymentsRegs.size();i++){
            dNow = new Timestamp(System.currentTimeMillis());
            PaysVO doTmp = (PaysVO)hPaymentsRegs.get(i);
            log.debug("ACC_ID: "+doTmp.getAccId());
            String[] res= new String[2];
            String[] res2= new String[2];
            String errorTimbrado = "";
            String sTipoPago = doTmp.getPaymentTypeA();
            Connection con = null;
            List lFoliosSAT = getFoliosFE(doTmp.getInsysId(), null);
            /*lParametrosGenerales = getParametrosFacturaCFDI(doTmp.getInsysId(), null);
            hmParamGen = (HashMap)lParametrosGenerales.iterator().next();*/
            log.info("--INICIA ITERACION DE PARAMETROS GENERALES");
            
            for(int j=0;j<lParametrosGenerales.size();j++){
                HashMap hmRow = (HashMap)lParametrosGenerales.get(j);
                    if(((Double)(hmRow).get("INSYS_ID")).longValue()==doTmp.getInsysId()) {
                        hmParamGen = (HashMap)lParametrosGenerales.get(j);
                        doWSService = (CfdiConfServiceDO)CfdiConfServiceDO.buildFromDO((HashMap)lParametrosGenerales.get(j));
                    }
            }
            
            try {
                con = 
                conGlobal != null ? conGlobal :DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                //Comparamos el monto para saber si se procesara o no
                if(doTmp.getMonto()!=0) {
                    //El folio SAT será el payment_id
                    String seqFolioSAT = "";
                    
                    String xml = "";
                    String sDigitalSeal="";
                    //Bandera para saber si es de Pagos o Anticipos
                    long lFlagPago = 1; // 
                    
                    FacturacionVO voHeaderFooter = new FacturacionVO();
                    List lHeaderFooter = new ArrayList();
                    List lBody = new ArrayList();
                    log.info("\n-- SE COMIENZA A FORMATEAR EL XML --");
                    //Obtiene los datos necesarios en el Header y Footer
    
                    lHeaderFooter = getDatosHeaderFooterPayments(doTmp.getClnId(),con);
                    if(lHeaderFooter.size()>0)
                        voHeaderFooter = (FacturacionVO)lHeaderFooter.get(0);
                    
                    //Añade al voHeaderFooter los datos necesarios de la serie en uso
                    CfdSeriesFoliosDO doSerie = (CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex);
                    voHeaderFooter.setNumberCertificate( doSerie.getNumberCertificate());
                        voHeaderFooter.setSerieName( doSerie.getSerieName() );
                    voHeaderFooter.setSerieNumAnioAprobacion( doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
                    
                    //Se Llama la funcion que regresa un arreglo que regresa xmlCFDI y la cadena original si es pago normal
                    if(doTmp.getPaymentBalanceType().equals(Constants.PAYMENT_BALANCE_NORMAL)) {
                        boolean bCuenta = (doTmp.getAccId() != 0 ? true : false);
                        seqFolioSAT = Constants.PAGO+String.valueOf(doTmp.getPayId());
                        lBody = getDatosBody(doTmp.getPayId(), bCuenta, con); //FIXME QUERY DE BODY PARA MOVIMIENTOS DIVIDOS
                        res2 = generatePagoCFDI(lBody, doTmp.getPayId(),voHeaderFooter,seqFolioSAT, formatoFecha, hmParamGen, doSerie, sTipoPago, doTmp, con);
                        lFlagPago = 1;
                    }
                    else {
                    //Entra aqui si es adelanto
                        seqFolioSAT = Constants.ANTICIPO+String.valueOf(doTmp.getPayId());
                        res2 = generateIngresoCFDI(doTmp.getPayId(), voHeaderFooter,seqFolioSAT, formatoFecha, hmParamGen, doSerie, sTipoPago,con, doTmp.getMonto());
                        lFlagPago = 0;
                    }
                    //Guarda Xml y datos de facturación de la factura que se consultan en el JAR TimbrarCFDI.jar para realizar el timbrado.
                    CFDI33Mngr.SaveXmlInvoice(voHeaderFooter.getSerieName()+seqFolioSAT,res2[1], doWSService.getInsysId(),user, dNow, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer(), con);
                    
                    //HashMap hmTimbrado = timbrarCFDI(res2[1], voHeaderFooter.getSerieName()+seqFolioSAT,doWSService.getInsysId(),con);
                    HashMap hmTimbrado = timbrarCFDI(res2[1], voHeaderFooter.getSerieName()+seqFolioSAT, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer());
                    
                     //Eliminamos registro de SAVE_XML_INVOICE después del timbrado.
                     SaveXmlInvoiceDO doDel = new SaveXmlInvoiceDO();
                     doDel.setXmlId(voHeaderFooter.getSerieName()+seqFolioSAT);
                     doDel.setInsysId(doWSService.getInsysId());
                     SaveXmlInvoiceDAO.delete(doDel, con);
                     
                    xml = (String)hmTimbrado.get("XML");
                    if(xml == null || !xml.startsWith("<?xml version=")){
                        errorTimbrado = xml;
                        throw new Exception("Error en el Timbrado CFDI");
                    }
                    
                    //Se llena el proceso para pagos e insertar
                    String MainUUID = hmTimbrado.get("UUID").toString();
                    
                    if(doTmp.getPaymentBalanceType().equals(Constants.PAYMENT_BALANCE_NORMAL)) {//FIXME ARREGLAR Y VER SI VA SIN UUID
                        for(int k=0;k<lBody.size();k++){
                            FacturacionVO voTmp = (FacturacionVO)lBody.get(k);
                            RelatedPaymentsUuidDO doRUUID = new RelatedPaymentsUuidDO();
                            
                            if(voTmp.getSerie() != null || voTmp.getFolio() != null) { 
                                if(voTmp.getUUID()!= null) {
                                    doRUUID.setRelatedUUID(voTmp.getUUID());
                                }
                                else {
                                    doRUUID.setSerie(voTmp.getSerie());
                                    doRUUID.setFolio(voTmp.getFolio());
                                }
                                doRUUID.setMainUUID(MainUUID);
                                doRUUID.setTypeMainUUID("P");
                                doRUUID.setTypeRelatedUUID("I");
                                doRUUID.setCancelledFlag(0);
                                doRUUID.setCreatedUser(user);
                                doRUUID.setCreatedDatetime(dNow);
                                doRUUID.setLastUpUser(user);
                                doRUUID.setLastUpDatetime(dNow);
                                doRUUID.setPaymentId(doTmp.getPayId());
                                doRUUID.setPrevBalance(voTmp.getAnterior());
                                doRUUID.setPaymentAmount(doTmp.getMonto());
                                doRUUID.setNewBalance(voTmp.getInsoluto());;
                                RelatedPaymentsUuidDAO.insert(doRUUID, con);
                            }
                        }
                    }    
                    //log.debug("xml->"+xml+"<-");
                    //log.debug("cadenaOriginal->"+cadenaOriginal+"<-")            
                    hmTimbrado.put("LUGAR_EMISION", hmParamGen.get(Constants.UBICACION_FACTURA ).toString());
                    hmTimbrado.put("FECHAHORA_EMISION", formatoFecha);
                    String sMontoTotal = Constants.CURRENCY_FORMAT_SAT.format(doTmp.getMonto());
                    String sMetodoDePago = Constants.MetodoPago;
                    
                    double subtotalAnticipo = doTmp.getMonto()/Constants.CANTIDAD_MENOS_IVA;
                    double dIVA = subtotalAnticipo*Constants.CANTIDAD_IVA;
                    String sSubtotal  = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(subtotalAnticipo));
                    String sTax = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA));
                    
                    res = executeXmlInvoiceSubSecCFDI33(doTmp.getPayId(),hmTimbrado,res2[0],sDigitalSeal,lNumberProcess,con,doTmp.getAccId(),doTmp.getPeriod(),seqFolioSAT,doSerie.getSerieTransactionId(),hmParamGen, sMontoTotal, sMetodoDePago, sTipoPago, lFlagPago, sSubtotal, sTax);
                    if(!"1".equals(res[0]))
                        throw new SQLException(res[0]);
                    
                    //if (conGlobal == null)
                    //con.commit();
                    
                timbrados++;
                
                //Actualizamos el campo PAYMENTS_PROCESED de la tabla CFDI_PAYMENTS_STATUS incrementando el numero de timbrados.
                doRow.setPaymentsProcesed(timbrados);
                cErrorConsec = 0; 
                lXML.add(new XML(res[1],xml));
                CFDIPaymentsStatusDAO.update(doRow, doFilt, con);
                con.commit();
                //Obtener la lista de los pagos que se timbraron
                 lTimbrados.add(doTmp);
                
                } 
                else {
                    //Actaulizamos la bandera en PAYMENTS
                    PaysDO paysFilter = new PaysDO();
                    PaysDO fUpdate = new PaysDO();
                    paysFilter.setPayId(doTmp.getPayId());
                    if(doTmp.getPaymentBalanceType().equals(Constants.PAYMENT_BALANCE_NORMAL)){
                        fUpdate.setCfdiPaymentProcFlag(1);
                    }
                    else {
                        fUpdate.setCfdiPrePaymentProcFlag(1);
                    }
                    PaysDAO.update(fUpdate,paysFilter,con);
                    con.commit();
                }
                 
            }
            catch(Exception e){
                //if (conGlobal == null)
                con.rollback();
                cErrors++;
                
                //Se guarda en bitacora de errores.//FIXME ERRORESSSSSSSSSS
                CfdiLogErrorDO doError = new CfdiLogErrorDO();
                doError.setProcessPaymentNum(lNumberProcess);
                if(doTmp.getAccId()!=0) {
                    doError.setAccId(doTmp.getAccId());
                    doError.setFolId(0L);   
                }
                else {
                    doError.setFolId(doTmp.getFolId());
                    doError.setAccId(0L);
                } 
                //doError.setCccPeriod(doTmp.getPeriod());
                doError.setErrorDate(dNow);
                if(errorTimbrado == null || errorTimbrado.equals(""))
                    errorTimbrado = e.getMessage();
                doError.setErrorMessage(errorTimbrado);
                CfdiLogErrorDAO.insert(doError, con);
                
                //FIXME En caso de ser de tipo timeout usar el contador
                if(errorTimbrado.indexOf("911") != -1)
                    cErrorConsec++;
                    
                doRow.setPaymentsFailed(cErrors);
                CFDIPaymentsStatusDAO.update(doRow, doFilt, con);
                con.commit();
                
                hmRet.put("ultimoError", errorTimbrado);
          
                if(cErrorConsec == lAttemptsTimeOut){
                    log.error("Se interrumpio el proceso de timbrado. " + cErrorConsec + " timbrados fallidos consecutivamente.");
                    sInterrumpido = "SI";
                    break;
                }
            } finally {
                try {
                    if (con != null)
                        con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
         }
            
         
        if(lXML.size() > 0){
            hmRet.put("listaXML",lXML);
        }
        
        //Crear XML en directorio
        if(hmRet.get("listaXML")!=null)
            lXMLD=(List)hmRet.get("listaXML");
        else
            lXMLD=Collections.EMPTY_LIST;
            
        String sAnio= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(0,4);
        String sMes= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(4);
        String sDia= Constants.HSBC_DATE_DAY.format(dNow);
   
        String directoryPathXML = getDirectoryPathXml(null);
        /*String sAnio = cccPeriod.substring(0, 4) + "/";
        String sMes = cccPeriod.substring(4, 6) + "/";*/
        directoryPathXML += 
                sAnio+"/"+sMes+"/"+sDia+"/";
        for(Iterator i=lXML.iterator();i.hasNext();){
            XML obTmp = (XML)i.next();
            obTmp.crearXML(directoryPathXML);
        }
        lXML = new ArrayList();
        
        if(timbrados >0){
            //Generación de CBB de pagos - Normal-Anticipado
            createCBBPagos(lNumberProcess,Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
            //Generación de PDF de pagos - Normal-Anticipado
            GeneraPDF(lTimbrados,user,null);
        }
        
                                                        
        hmRet.put("timbrados", new Long(timbrados));
        hmRet.put("errores",new Long(cErrors));
        hmRet.put("erroresConsecutivos",new Long(cErrorConsec));
        hmRet.put("interrumpido", sInterrumpido);
        
        //Actualiza CFDI_PAYMENTS_STATUS
        dNow = new Timestamp(System.currentTimeMillis());
        doRow = new CFDIPaymentsStatusDO();
        doRow.setFinishDate(dNow);
        doRow.setPaymentStatus(Constants.TIMBRADO_FINALIZADO);
        CFDIPaymentsStatusDAO.update(doRow, doFilt, null);
        
        return hmRet;
    }
    
    private static final String GET_PAYMENTS_TO_CFDI = 
         "WITH PAGOS AS (\n" + 
         "    SELECT p.acc_id,\n" + 
         "               f.FOL_ID,\n" + 
         "               p.payment_id,\n" + 
         "               pm.payment_master_id,\n" + 
         "               CPT.PAYTYPE_KEY payment_type_a,\n" + 
         "               p.payment_date,\n" + 
         "               P.PAYMENT_AMOUNT,\n" + 
         "               CFDI_PAYMENT_PROC_FLAG,\n" + 
         "               CFDI_PRE_PAYMENT_PROC_FLAG,\n" + 
         "               DECODE (a.ACC_ID, NULL, f.CLN_ID, a.CLN_ID) CLN_ID,\n" + 
         "               DECODE (f.FOL_ID, NULL, sx.INSYS_ID, 1) INSYS_ID,\n" + 
         "               CT.TIPO PAYMENT_BALANCE_TYPE,\n" + 
         "               sum( \n" + 
         "                    NVL(PD.PAYMENT_DET_AMOUNT_APPLIED,0)\n" + 
         "               ) monto\n" + 
         "          FROM payments p\n" + 
         "               INNER JOIN (\n" + 
         "                            SELECT 'NORMAL' TIPO FROM DUAL\n" + 
         "                            UNION ALL\n" + 
         "                            SELECT 'ADELANTO' TIPO FROM DUAL\n" + 
         "                          ) CT ON ( 1=1 )\n" + 
         "               LEFT JOIN accounts a ON (a.acc_id = p.acc_id)\n" + 
         "               LEFT JOIN folios f ON (f.fol_id = p.fol_id)\n" + 
         "               LEFT JOIN payment_master pm ON (pm.payment_id = p.payment_id)\n" + 
         "               LEFT JOIN lots l ON (l.LOT_ID = a.LOT_ID)\n" + 
         "               LEFT JOIN sub_x_sec sx ON (sx.SUB_ID = l.SUB_ID AND sx.SEC_ID = l.SEC_ID)\n" + 
         "               LEFT JOIN payment_details pd on (pd.payment_id = p.payment_id AND CT.TIPO = PD.PAYMENT_BALANCE_TYPE)\n" +
         "               LEFT JOIN CAT_PAYMENT_TYPE CPT ON (CPT.PAYTYPE_ID = p.PAYMENT_TYPE )\n" + 
         "         WHERE     1 = 1\n" + 
         "               AND p.PAYMENT_STATUS NOT IN (?)\n" + 
         "               AND ( P.CFDI_PAYMENT_PROC_FLAG = ? OR P.CFDI_PRE_PAYMENT_PROC_FLAG = ?)\n" + 
         "               --and payment_date > sysdate-5\n" + 
         "        group by \n" + 
         "               p.acc_id,\n" + 
         "               f.FOL_ID,\n" + 
         "               p.payment_id,\n" + 
         "               pm.payment_master_id,\n" + 
         "               CPT.PAYTYPE_KEY,\n" + 
         "               p.payment_date,\n" + 
         "               P.PAYMENT_AMOUNT,\n" + 
         "               CFDI_PAYMENT_PROC_FLAG,\n" + 
         "               CFDI_PRE_PAYMENT_PROC_FLAG,\n" + 
         "               DECODE (a.ACC_ID, NULL, f.CLN_ID, a.CLN_ID),\n" + 
         "               DECODE (f.FOL_ID, NULL, sx.INSYS_ID, 1),\n" + 
         "               CT.TIPO \n" + 
         ")\n" + 
         "SELECT  PA.acc_id,\n" + 
         "        PA.FOL_ID,\n" + 
         "        PA.payment_id,\n" + 
         "        PA.payment_master_id,\n" + 
         "        PA.payment_type_a,\n" + 
         "        PA.payment_date,\n" + 
         "        PA.PAYMENT_AMOUNT,\n" + 
         "        PA.CFDI_PAYMENT_PROC_FLAG,\n" + 
         "        PA.CFDI_PRE_PAYMENT_PROC_FLAG,\n" + 
         "        PA.CLN_ID,\n" + 
         "        PA.INSYS_ID,\n" + 
         "        PA.PAYMENT_BALANCE_TYPE,\n" + 
         "        PA.MONTO\n" + 
         "FROM PAGOS PA\n" + 
         "WHERE 1=1\n" + 
         "AND (\n" + 
         "        (PA.PAYMENT_BALANCE_TYPE = 'NORMAL' AND PA.CFDI_PAYMENT_PROC_FLAG = ?)\n" + 
         "    )\n" + 
         "UNION ALL\n" + 
         "SELECT  PA.acc_id,\n" + 
         "        PA.FOL_ID,\n" + 
         "        PA.payment_id,\n" + 
         "        PA.payment_master_id,\n" + 
         "        PA.payment_type_a,\n" + 
         "        PA.payment_date,\n" + 
         "        PA.PAYMENT_AMOUNT,\n" + 
         "        PA.CFDI_PAYMENT_PROC_FLAG,\n" + 
         "        PA.CFDI_PRE_PAYMENT_PROC_FLAG,\n" + 
         "        PA.CLN_ID,\n" + 
         "        PA.INSYS_ID,\n" + 
         "        PA.PAYMENT_BALANCE_TYPE,\n" + 
         "        (NVL(PA.PAYMENT_AMOUNT,0) - NVL(PA_NORM.MONTO,0) ) MONTO\n" + 
         "FROM PAGOS PA\n" + 
         "INNER JOIN PAGOS PA_NORM ON (PA.PAYMENT_ID = PA_NORM.PAYMENT_ID AND PA_NORM.PAYMENT_BALANCE_TYPE = 'NORMAL')\n" + 
         "WHERE 1=1\n" + 
         "AND (\n" + 
         "        (PA.PAYMENT_BALANCE_TYPE = 'ADELANTO' AND PA.CFDI_PRE_PAYMENT_PROC_FLAG = ?)\n" + 
         "    )\n" + 
         "ORDER BY 3, 12 DESC";
         
    public static List getPaymentsToCFDI() throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.CANCELADO);
        lParams.add( new Long(Constants.CFDI_FLAG_INACTIVO));
        lParams.add( new Long(Constants.CFDI_FLAG_INACTIVO));
        lParams.add( new Long(Constants.CFDI_FLAG_INACTIVO));
        lParams.add( new Long(Constants.CFDI_FLAG_INACTIVO));
        
        for(Iterator it = DataAccessObject.select(GET_PAYMENTS_TO_CFDI, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); ){
            lRet.add(PaysVO.buildFromDO((HashMap)it.next()));
        }
        return lRet;
    }
    
    private static final String GET_PARAM_FACT_CFDI = 
    "SELECT  INSYS.INSYS_ID, INSYS.RFC_COMPANY, INSYS.NOMBRE_EMPRESA, INSYS.COMPANY_STREET, \n" + 
    "            INSYS.COMPANY_EXT_NUMBER, INSYS.COMPANY_REZID_ZONE, INSYS.COMPANY_CITY, INSYS.COMPANY_STATE, \n" + 
    "            INSYS.COMPANY_COUNTRY, COMPANY_CP2, REGIMEN_SAT, FACT_UBICACION, CVE_UBICACION,CVE_REGIMEN_FISCAL,\n" + 
    "            ( SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ) DIGESTION_ENCRYPTION,\n" + 
    "            USER_SERVICE, PASSWORD_SERVICE, URL_WEBSERVICE, URI_SERVER\n" + 
    "    FROM INVOICE_SYSTEM INSYS\n" + 
    "        INNER JOIN CFDI_CONF_SERVICE CFDI ON (CFDI.INSYS_ID = INSYS.INSYS_ID)\n" +
    "          WHERE 1=1";
    
    public static List getParametrosFacturaCFDI(Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add( Constants.DIGESTION_ENCRYPTION );
        return DataAccessObject.select(GET_PARAM_FACT_CFDI, lParams, con, new ConnectorVO());
    }
    
    private static final String GET_FOLIOS_FE =
        "SELECT  FE.INSYS_ID, FE.SERIE_NAME, FE.SERIE_TRANSACTION_ID, FE.SEQ_NAME,\n" + 
        "                FE.CERT_PATH, FE.KEY_PATH, FE.NUMBER_CERTIFICATE, FE.PASSWORD_KEY,\n" + 
        "                FE.SERIE_NUMERO_APROBACION, FE.SERIE_ANO_APROBACION, FE.STATUS  \n" + 
        "        FROM CFD_SERIES_FOLIOS FE \n" + 
        "        WHERE 1=1\n" + 
        "        AND FE.INSYS_ID = ?\n" + 
        "        AND FE.STATUS IN (?,?) \n" + 
        "        ORDER BY FE.SERIE_NAME, FE.START_FOLIO";
        
    public static List getFoliosFE(long insysId, Connection con)throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(insysId));
        lParams.add(Constants.ACTIV);
        lParams.add(Constants.POR_ACTIVAR);
        for(Iterator it = DataAccessObject.select(GET_FOLIOS_FE, lParams, con, new ConnectorVO()).iterator(); it.hasNext(); ){
            lRet.add( (CfdSeriesFoliosDO) CfdSeriesFoliosDO.buildFromDO( (HashMap)it.next() ) );
        }
        return lRet;
    }
    
    private static final String GET_ATTEMPS_TIMEOUT = 
    "SELECT  VALUE \n" + 
    "   FROM GENERAL_PARAMETERS\n" + 
    "   WHERE NAME = ?";
    
    private static long getAttemptsTimeOut(String sName, Connection con) throws SQLException{
        long lRet = 1;
        List lParams = new ArrayList();
        lParams.add(sName);
        for(Iterator it = DataAccessObject.select(GET_ATTEMPS_TIMEOUT, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            lRet = Long.parseLong((String)((HashMap)it.next()).get("VALUE"));
        }
        return lRet;
    }
    
    private static final String GET_DATOS_HEADER_FOOTER_PAYMENTS = 
    /* COMIENZA QUERY FACTURACION QUE TRAE LOS DATOS PARA FACTURAR UN PAGO */  
    "        WITH DATOS  \n" + 
    "      AS ( \n" + 
    "             SELECT 1 REG, replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC CLN_RFC, \n" + 
    "            replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME, \n" + 
    "            replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET CLN_FISC_STREET,  \n" + 
    "            replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM CLN_FISC_STREET_NUM, \n" + 
    "            replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM CLN_FISC_INT_NUM, \n" + 
    "            replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE CLN_FISC_RESID_ZONE, \n" + 
    "            replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY CLN_FISC_CITY, \n" + 
    "            replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE CLN_FISC_STATE,\n" + 
    "            replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE  CLN_FISC_ZIP_CODE,\n" + 
    "            BP.PAYTYPE_ID, BP.BP_ACCOUNT, NVL2(BP.PAYTYPE_ID, NVL(BP.BP_ACCOUNT,'XXXX'), NULL) BP_ACCOUNT2, \n" + 
    "            BP.BP_CURRENCY, BP.BP_EXCHANGE_RATE, PT.PAYTYPE_DESCRIPTION, C.CFDI_USE \n" + 
    "            FROM CLIENTS C\n" + 
    "            LEFT JOIN ACCOUNTS A ON (A.CLN_ID = C.CLN_ID)\n" + 
    "            LEFT JOIN CAT_BILLING_PAYMENT BP ON (BP.ACC_ID = A.ACC_ID AND BP.BP_STATUS = 'ACTIVO')\n" + 
    "            LEFT JOIN CAT_PAYMENT_TYPE PT ON (PT.PAYTYPE_ID = BP.PAYTYPE_ID )\n" + 
    "           WHERE C.CLN_ID = ?\n" + 
    "      ) \n" + 
    "      SELECT\n" + 
    "              DATOS.CLN_RFC, DATOS.CLN_NAME, DATOS.CLN_FISC_STREET, DATOS.CLN_FISC_STREET_NUM, DATOS.CLN_FISC_INT_NUM, DATOS.CLN_FISC_RESID_ZONE, \n" + 
    "              DATOS.CLN_FISC_CITY, DATOS.CLN_FISC_STATE, DATOS.CLN_FISC_ZIP_CODE, DATOS.CFDI_USE,  \n" + 
    "              DATOS.PAYTYPE_ID, DATOS.PAYTYPE_DESCRIPTION, DATOS.BP_ACCOUNT, '0' SUBTOTAL,'0' TOTAL, '0' TAXES, '0' PERC_TAXES\n" + 
    "      FROM DATOS\n" + 
    "      WHERE 1=1 \n" + 
    "      AND DATOS.REG = 1";
    
    public static List getDatosHeaderFooterPayments(long clnId, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        
        lParams.add(new Long(clnId));
        
        List lTmp = DataAccessObject.select(GET_DATOS_HEADER_FOOTER_PAYMENTS, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return new ArrayList();
    }
    
    public static String getXMLComprobanteNode(FacturacionVO voTmp,String formatoFecha, String seqFolioSAT, String cerString) throws SQLException {
        String xml="";
        xml+=
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + 
        "<cfdi:Comprobante xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" " + 
        "xmlns:cfdi=\"http://www.sat.gob.mx/cfd/3\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/3 " + 
        "http://www.sat.gob.mx/sitio_internet/cfd/3/cfdv33.xsd\" \n Version=\"3.3\" Serie=\""+voTmp.getSerieName()+"\" Folio=\""+seqFolioSAT+"\" Fecha=\""+formatoFecha+"\" \n Certificado=\""+ cerString +"\" \n Sello=\"";
        return xml;
    }
    
    public static String getXMLComprobante2Node(FacturacionVO voTmp,HashMap map, String tipoDeComprobante) throws SQLException {
        String xml="";
        String sRFC=map.get(Constants.RFC_COMPANY).toString();
            String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE).toString();

        /*  ******COMINEZA DATOS DE FORMA DE PAGO****** */
        String sCurrency = Constants.MonedaPago;
        String sTipoCambio = voTmp.getBpExchangeRate();
        
        if(sTipoCambio!= null)
            sTipoCambio = " TipoCambio=\"" + sTipoCambio + "\"";
        else
            sTipoCambio = "";
        if(sCurrency != null)
            sCurrency = " Moneda=\"" + sCurrency + "\"";
        else
            sCurrency = "";
        /* ******TERMINA DATOS DE FORMA DE PAGO****** */
        
        if(sRFC!=null)
            sRFC=" Rfc=\""+sRFC+"\"";
        else
            sRFC="";
        if(sUbicacion!=null)
            sUbicacion=" LugarExpedicion=\""+sUbicacion+"\"";
        else
            sUbicacion=""; 
        
        xml+= "\" \n"+ sTipoCambio+sCurrency+" SubTotal=\""+voTmp.getSubtotal()+"\""+" Total=\""+voTmp.getTotal()+"\" "+" TipoDeComprobante=\"" + tipoDeComprobante + "\"" + sUbicacion +
        " NoCertificado=\""+ voTmp.getNumberCertificate() +"\"" +
        ">\n"; 
        
        return xml;
    }
    
    public static String getXMLEmisorNode(HashMap map) throws SQLException {
        String xml="";
        String sRFC=map.get(Constants.RFC_COMPANY).toString();
        String sRegimen=map.get(Constants.CveRegimenFiscal).toString();
        
        
        if(sRFC!=null)
            sRFC=" Rfc=\""+sRFC+"\"";
        else
            sRFC="";
        if(sRegimen!=null)
            sRegimen=" RegimenFiscal=\""+sRegimen+"\"";
        else
            sRegimen="";
        //Se omiten los complementos fiscales del emisor, basta con el RFC
        xml+="  <cfdi:Emisor"+sRFC+" Nombre=\""+map.get(Constants.NOMBRE_EMPRESA).toString()+"\""+sRegimen+"/>\n"; 
        return xml;
    }
    
    public static String getXMLReceptorNode(FacturacionVO voTmp,HashMap map) throws SQLException {
        String xml="";
        String sRFCCliente=getXMLVar(voTmp.getClnRfc());
        String sNombreCliente=getXMLVar(voTmp.getClnName());
        String sUsoCFDI = voTmp.getCfdiUse();
        
        if(sRFCCliente!=null && !"".equals(sRFCCliente))
            sRFCCliente=" Rfc=\""+sRFCCliente+"\"";
        else
            sRFCCliente=" Rfc=\"XAXX010101000\"";
        if(sNombreCliente!=null && !"".equals(sNombreCliente))
            sNombreCliente=" Nombre=\""+sNombreCliente+"\"";
        else
            sNombreCliente="";
        if(sUsoCFDI!=null && !"".equals(sUsoCFDI)) {
            //sUsoCFDI=" UsoCFDI=\""+sUsoCFDI+"\"";
                sUsoCFDI=" UsoCFDI=\""+Constants.USO_CFDI_P01+"\"";
        }
        else
            sUsoCFDI="";
       
        xml+="  <cfdi:Receptor"+sRFCCliente+sNombreCliente+sUsoCFDI+"/>\n";
        return xml;
    }
    
    public static String getXMLVar(String strTmp) throws SQLException {
    String varXML="";
        int inicio = strTmp.indexOf("_ident_");
        varXML = strTmp.substring(0,inicio);
        return varXML;
        
    }
    /***	Funcionalidad para generar timbrado CFDI, Para ver llamado a jar referirse a la funcion timbrarCFDIOLD***/
    public static HashMap timbrarCFDI(String xmlCFDI, String xmlID, String userCFDI, String passCFDI, String urlWS, String serverURI) throws Exception{
        HashMap hmRet = new HashMap();
        log.info("\n-- COMIENZA A REALIZAR EL TIMBRADO CFDI --");
        Process p;
        String resWS = "";
        try{
            resWS = TimbrarCFDI.timbrarCFDI(xmlCFDI, xmlID, userCFDI, passCFDI, urlWS, serverURI);
            if(!resWS.startsWith("<tfd:TimbreFiscalDigital")){
                hmRet.put("XML", resWS);
            } else {
                hmRet.put("UUID", getAttributeXMLString(resWS,"UUID"));
                hmRet.put("FechaTimbrado", getAttributeXMLString(resWS,"FechaTimbrado"));
                hmRet.put("SelloCFD", getAttributeXMLString(resWS,"SelloCFD"));
                hmRet.put("SelloSAT", getAttributeXMLString(resWS,"SelloSAT"));
                hmRet.put("NoCertificadoSAT", getAttributeXMLString(resWS,"NoCertificadoSAT"));
                hmRet.put("Version", getAttributeXMLString(resWS,"Version"));
                hmRet.put("RfcProvCertif", getAttributeXMLString(resWS,"RfcProvCertif"));
                //FIXME
                String cadOrigCert = ""; //Crea la Cadena Original Complemento
                cadOrigCert += "||1.1|"; //Constante
                cadOrigCert += getAttributeXMLString(resWS,"UUID") + "|"; 
                cadOrigCert += getAttributeXMLString(resWS,"FechaTimbrado") + "|";
                cadOrigCert += getAttributeXMLString(resWS,"SelloSAT") + "|";
                cadOrigCert += getAttributeXMLString(resWS,"NoCertificadoSAT") + "|";
                cadOrigCert += "|";
                hmRet.put("CadenaOriginalCertificacion",cadOrigCert);
                hmRet.put("XML", addTimbradoXML(xmlCFDI, resWS));
            }
        } catch (Exception e) {
            log.error("Ocurrio un error al enviar la solicitud SOAP al Servidor: " + e.getMessage());
            throw new Exception("ERROR en CFDI: " + e);
        }
        log.info("\n-- TERMINA EL TIMBRADO CFDI --");
        return hmRet;
    }
    
    public static HashMap timbrarCFDIOLD(String xmlCFDI,String xmlID, long Insys_id,Connection con) throws Exception{
        HashMap hmRet = new HashMap();
        log.info("\n-- COMIENZA A REALIZAR EL TIMBRADO CFDI --");
        Process p;
        String resWS = "";
        try{
             //Se obtiene la ruta del .jar TimbrarCFDI.jar
             String sCommand = getGeneralParameterCFDI(Constants.JAVA_EXE_JAR_TIMBRAR,con);
            
             // función para reemplazar caracteres 
             //String sXmlCFDI = ReplaceChar(xmlCFDI);
            
             //Se va formando la cadena con el comando que se ejecutará.
            // sCommand += " "+ "\""+ xmlCFDI.replaceAll("\n", "") +"\""+ " "+ "\""+ xmlID +"\""+ " "+ "\""+ userCFDI+"\""+ " "+ "\""+ passCFDI+"\""+ " "+ "\""+ urlWS+"\""+ " "+ "\""+ serverURI+"\"";
             sCommand += " "+ xmlID + " "+ Insys_id + " " + Constants.URL_STR + " " + Constants.DO_SCHEMA + " " + Constants.PASSWORD;
            //sCommand += " "+ xmlID + " "+ Insys_id + " " +  Constants.URL_STR + " " +  Constants.DO_SCHEMA + " " +  Constants.PASSWORD ;
             log.debug(sCommand);
             p = Runtime.getRuntime().exec(sCommand);                 
             //Funcion que mata el  proceso en un tiempo determinado(timeout)
             //p.waitFor();
        
             BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
             String line = reader.readLine();
             resWS += line;
             while (line != null) {
                   line = reader.readLine();
                if(line != null)
                      resWS += line;
             }
            p.destroy();
            if(!resWS.startsWith("<tfd:TimbreFiscalDigital")){
                hmRet.put("XML", resWS);
            } else {
                hmRet.put("UUID", getAttributeXMLString(resWS,"UUID"));
                hmRet.put("FechaTimbrado", getAttributeXMLString(resWS,"FechaTimbrado"));
                hmRet.put("SelloCFD", getAttributeXMLString(resWS,"SelloCFD"));
                hmRet.put("SelloSAT", getAttributeXMLString(resWS,"SelloSAT"));
                hmRet.put("NoCertificadoSAT", getAttributeXMLString(resWS,"NoCertificadoSAT"));
                hmRet.put("Version", getAttributeXMLString(resWS,"Version"));
                hmRet.put("RfcProvCertif", getAttributeXMLString(resWS,"RfcProvCertif"));
                //FIXME
                String cadOrigCert = ""; //Crea la Cadena Original Complemento
                cadOrigCert += "||1.1|"; //Constante
                cadOrigCert += getAttributeXMLString(resWS,"UUID") + "|"; 
                cadOrigCert += getAttributeXMLString(resWS,"FechaTimbrado") + "|";
                cadOrigCert += getAttributeXMLString(resWS,"SelloSAT") + "|";
                cadOrigCert += getAttributeXMLString(resWS,"NoCertificadoSAT") + "|";
                cadOrigCert += "|";
                hmRet.put("CadenaOriginalCertificacion",cadOrigCert);
                hmRet.put("XML", addTimbradoXML(xmlCFDI, resWS));
            }
        } catch (Exception e) {
            log.error("Ocurrio un error al enviar la solicitud SOAP al Servidor: " + e.getMessage());
            throw new Exception("ERROR en CFDI: " + e);
        }
        log.info("\n-- TERMINA EL TIMBRADO CFDI --");
        return hmRet;
    }
    public static String getCadenaOriginalComprobanteString(FacturacionVO voTmp,String formatoFecha,HashMap map, String tipoDeComprobante, String sFolioFactura) throws SQLException {
        String sCadenaOriginal="";
        String sRFC=map.get(Constants.RFC_COMPANY).toString();;
        String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE ).toString();
        //double Descuento = Double.parseDouble(sDescuento);
        
        /*  ******COMINEZA DATOS DE FORMA DE PAGO****** */
        String sMetodoDePago = Constants.MetodoPago;
        String sCurrency = Constants.MonedaPago;
        String sTipoCambio = voTmp.getBpExchangeRate();
        
       /* if(sDescuento!= null && Descuento!= 0.00)
            sDescuento = "|" + sDescuento;
        else
            sDescuento = "";*/
            
       
        if(sCurrency != null)
            sCurrency = "|" + sCurrency;
        else
            sCurrency = "";
        if(sTipoCambio!= null)
            sTipoCambio = "|" + sTipoCambio;
        else
            sTipoCambio = "";
        /* ******TERMINA DATOS DE FORMA DE PAGO****** */
        
        
        if(sRFC!=null)
            sRFC="|"+sRFC;
        else
            sRFC="";
            
       
        if(sUbicacion!=null)
            sUbicacion="|"+sUbicacion;
        else
            sUbicacion="";
             
        sCadenaOriginal+="||3.3|"+ voTmp.getSerieName()+"|"+ sFolioFactura + "|"+formatoFecha+"|"+voTmp.getNumberCertificate()+
        "|"+voTmp.getSubtotal()+sCurrency+"|"+voTmp.getTotal()+"|"+tipoDeComprobante+sUbicacion;
        return sCadenaOriginal;
    }
    
    public static String getCadenaOriginalEmisorString(HashMap map) throws SQLException {
        String sCadenaOriginal="";
        String sRFC=map.get(Constants.RFC_COMPANY).toString();
        String sRegimen=map.get(Constants.CveRegimenFiscal).toString();
       
        
        if(sRFC!=null)
            sRFC="|"+sRFC;
        else
            sRFC="";
        
        
        if(sRegimen!=null)
            sRegimen="|"+sRegimen;
        else
            sRegimen="";
        
        sCadenaOriginal+=sRFC+"|"+map.get(Constants.NOMBRE_EMPRESA).toString()+sRegimen;
        return sCadenaOriginal;
    }
    
    public static String getCadenaOriginalReceptorString(FacturacionVO voTmp) throws SQLException {
        String sCadenaOriginal="";
        
        String sRFCCliente=getCadVar(voTmp.getClnRfc());
        String sNombreCliente=getCadVar(voTmp.getClnName());
        String sCfdiUse=voTmp.getCfdiUse();
        
        if(sRFCCliente!=null && !"".equals(sRFCCliente))
            sRFCCliente="|"+sRFCCliente;
        else
            sRFCCliente="|XAXX010101000";
        if(sNombreCliente!=null && !"".equals(sNombreCliente))
            sNombreCliente="|"+sNombreCliente;
        else
            sNombreCliente="";
        if(sCfdiUse!=null && !"".equals(sCfdiUse)){
            //sCfdiUse="|"+sCfdiUse;
            sCfdiUse="|"+Constants.USO_CFDI_P01;
        }
        else
            sCfdiUse="";
        
        sCadenaOriginal+=sRFCCliente+sNombreCliente+sCfdiUse;
        return sCadenaOriginal;
    }
    
    public static String getCadVar(String strTmp) throws SQLException {
    String varCad="";
        int inicio = strTmp.indexOf("_ident_");
        strTmp = strTmp.substring(inicio);
        varCad=strTmp.substring(7);
        return varCad;
        
    }
    
    private static SOAPMessage timbradoSOAPRequest(String xmlCFDI, String xmlID, String userCFDI, String passCFDI, String serverURI) throws Exception {
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();

        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("example", serverURI);

        // SOAP Body: Se genera el elemento TimbrarFactura, que es la funcion a consumir del WebService
        SOAPBody soapBody = envelope.getBody();
        SOAPElement soapBodyElem = soapBody.addChildElement("TimbrarFactura", "example");
        
        //Primer parametro de la funcion
        SOAPElement soapBodyElem1 = soapBodyElem.addChildElement("XMLCFDI", "example");
        soapBodyElem1.addTextNode(xmlCFDI);
        
        //Segundo parametro de la funcion
        SOAPElement soapBodyElem2 = soapBodyElem.addChildElement("ID", "example");
        soapBodyElem2.addTextNode(xmlID);
        
        //Tercer parametro de la funcion
        SOAPElement soapBodyElem3 = soapBodyElem.addChildElement("USUARIO", "example");
        soapBodyElem3.addTextNode(userCFDI);
        
        //Cuarto parametro de la funcion
        SOAPElement soapBodyElem4 = soapBodyElem.addChildElement("PWD", "example");
        soapBodyElem4.addTextNode(passCFDI);

        //Se establecen los headers con el nombre de la funcion
        MimeHeaders headers = soapMessage.getMimeHeaders();
        headers.addHeader("SOAPAction", serverURI  + "TimbrarFactura");

        soapMessage.saveChanges();
        
        return soapMessage;
    }
    
    private static String getSOAPResponse(SOAPMessage soapResponse) throws Exception {
        StringWriter stringWriter = new StringWriter();
        Result result = new StreamResult(stringWriter);
        TransformerFactory factory = TransformerFactory.newInstance();
        Transformer transformer = factory.newTransformer();
        Source sourceContent = soapResponse.getSOAPPart().getContent();
        
        try{
            //Se guarda la respuesta del WS en writer
            transformer.transform(sourceContent, result);
        }catch(Exception ex){
            ByteArrayOutputStream os = new ByteArrayOutputStream();
            soapResponse.writeTo(os);
            String responseXml = new String(os.toByteArray());
            if(responseXml.indexOf("<return xsi:type=\"xsd:string\">") != -1){
                String sRes = responseXml.split("<return xsi:type=\"xsd:string\">")[1];
                return sRes.split("</return>")[0];
            }else
                throw new Exception(ex.getMessage());
        }
        
        //Se obtiene el String de la respuesta
        String strBody = stringWriter.getBuffer().toString();
        
        //Se parsea el XML y se obtiene el elemento "return" que contiene el resultado
        return parseXMLForTag(strBody, "return");  
    }
    
    public static String parseXMLForTag(String xml, String tag) {
         try {
             // Create XMLPullParserFactory & XMLPullParser
             XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
             XmlPullParser parser = factory.newPullParser();
             parser.setInput(new StringReader(xml));
    
             // boolean to indicate desired tag has been found
             boolean foundTag = false;
             // variable to fill contents
             StringBuffer tagContents = new StringBuffer();
    
             // loop over document
             int eventType = parser.getEventType();
             while (eventType != XmlPullParser.END_DOCUMENT) {
                 switch (eventType) {
                 case XmlPullParser.START_TAG:
                     if (parser.getName().equals(tag)) {
                         // Found tag, start appending to tagContents
                         foundTag = true;
                     } else if (foundTag) {
                         // New start tag inside desired tag
                         tagContents.append("<" + parser.getName() + ">");
                     }
                     break;
                 case XmlPullParser.END_TAG:
                     if (parser.getName().equals(tag)) {
                         // Finished gathering text for tag
                         return tagContents.toString();
                     } else if (foundTag) {
                         // end tag inside desired tag
                         tagContents.append("</" + parser.getName() + ">");
                     }
                     break;
                 case XmlPullParser.TEXT:
                     if (foundTag) {
                         // text inside desired tag
                         tagContents.append(parser.getText());
                     }
                     break;
                 }
                 // Get next event type
                 eventType = parser.next();
             }
             return null;
         } catch (Exception e) {
             return null;
         }
     }
     
    private static String getAttributeXMLString(String xml, String atributo)throws Exception{
        String sValor[] = xml.split(atributo+ "=\"" );
        if(sValor.length > 0){
            String sTmp = sValor[1];
            return sTmp.split("\"")[0];
        }
        else
            return "";
    }
    
    private static String addTimbradoXML(String xmlCFDI, String timbrado) throws Exception{
        String tagCierraComprobante = "</cfdi:Comprobante>";
        String sTmp = "<cfdi:Complemento>" + timbrado + "</cfdi:Complemento>" + tagCierraComprobante;
        return xmlCFDI.replaceAll(tagCierraComprobante, sTmp);
    }
    
    public static String getMetodoPago(FacturacionVO voTmp)throws Exception{
        //Se genera el String de Metodo de Pago
        String sMetodoDePago = "No Identificado";
        if(voTmp.getPayTypeDescription() != null)
            sMetodoDePago = voTmp.getPayTypeDescription();
        if(voTmp.getBpAccount() != null)
            sMetodoDePago += ". NUM. CTA. PAGO: " + voTmp.getBpAccount();
        return "METODO DE PAGO: " + sMetodoDePago;
    }
    
    public static String getXMLConceptosNode() throws SQLException {
        String xml="";
        xml+=   "   <cfdi:Conceptos>\n" + 
                "       <cfdi:Concepto ClaveProdServ=\""+Constants.ClaveProdServ+"\" Cantidad=\"1\" ClaveUnidad=\""+Constants.ClaveUnidad+"\" Descripcion=\""+Constants.Descripcion+"\" ValorUnitario=\"0\" Importe=\"0\"/>\n" + 
                "   </cfdi:Conceptos>\n";   
        return xml;
    }    
    public static String getXMLComplementosNode(List lBody, String fechaPago, String formaPago, PaysVO payVO) throws SQLException {
        String xml="";
        String xml_aux=""; 
        String sUuid = "";
        double dMonto = 0;
            for(int i=0;i<lBody.size();i++){
                FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
                //Se verifica que tenga serie y UUID, si no trajo nada agrega al xml
                if(voTmp.getUUID()!=null)
                    sUuid=" IdDocumento=\""+voTmp.getUUID()+"\"";
                else
                    sUuid="";
                
                if(voTmp.getSerie() != null || voTmp.getFolio() != null) {
        
            xml+=   "               <pago10:DoctoRelacionado "+sUuid+" Serie=\""+voTmp.getSerie()+"\""+" Folio=\""+voTmp.getFolio()+"\" MonedaDR=\""+Constants.Moneda+"\" MetodoDePagoDR=\""+Constants.MetodoPago+"\" NumParcialidad=\""+voTmp.getParcialidad()+"\" ImpSaldoAnt=\""+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(voTmp.getAnterior()))+"\" ImpPagado=\""+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(voTmp.getMontoPagado()))+"\" ImpSaldoInsoluto=\""+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(voTmp.getInsoluto()))+"\"/>\n";
                    dMonto += voTmp.getMontoPagado();
                }
            }  
        xml_aux+=   "   <cfdi:Complemento>\n" + 
                "       <pago10:Pagos xmlns:pago10=\"http://www.sat.gob.mx/Pagos\" Version=\"1.0\" xsi:schemaLocation=\"http://www.sat.gob.mx/Pagos http://www.sat.gob.mx/sitio_internet/cfd/Pagos/Pagos10.xsd\">\n" +
                "           <pago10:Pago FechaPago=\""+fechaPago+"\" FormaDePagoP=\""+formaPago+"\" MonedaP=\""+Constants.Moneda+"\" Monto=\""+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dMonto))+"\">\n";
        xml=xml_aux+xml;
        xml+=   "           </pago10:Pago>\n" + 
                "       </pago10:Pagos>\n" +
                "   </cfdi:Complemento>\n" +
                "</cfdi:Comprobante>\n";
        payVO.setMonto(dMonto);
        return xml;
    }
    
    public static String getCadenaOriginalConceptosString(List lBody, String fechaPago, String formaPago) throws SQLException {
        String sCadenaOriginal="";
        double dMonto = 0;
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            if(voTmp.getSerie() != null || voTmp.getFolio() != null) {
                dMonto += voTmp.getMontoPagado();
            }
        }
            //parte de Conceptos
            sCadenaOriginal+= "|"+Constants.ClaveProdServ+"|"+Constants.CANTIDAD_PAGO+"|"+Constants.ClaveUnidad+
            "|"+Constants.Descripcion+"|0|0|"+Constants.VERSION+"|"+fechaPago+"|"+formaPago+"|"+Constants.Moneda+"|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dMonto));        
        return sCadenaOriginal;
    }
    
    public static String getCadenaOriginalComplementosString(List lBody) throws SQLException {
        String sCadenaOriginal="";
        String sUuid="";
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i); 
            if(voTmp.getSerie() != null || voTmp.getFolio() != null) {
                if(voTmp.getUUID()!=null)
                    sUuid="|"+voTmp.getUUID();
                 else
                    sUuid="";
                //parte de Conceptos
                sCadenaOriginal+= sUuid+"|"+voTmp.getSerie()+"|"+voTmp.getFolio()+"|"+Constants.Moneda+"|"+Constants.MetodoPago+"|"+voTmp.getParcialidad()+"|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(voTmp.getAnterior())) +"|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(voTmp.getMontoPagado())) +"|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(voTmp.getInsoluto()));
            }
        }
        sCadenaOriginal+="||";
        //sCadenaOriginal = sCadenaOriginal + sCadenaImpuestos;
        return sCadenaOriginal;
    }
    
    private static final String SQL_XML_PAYMENTS_CFDI33  = "BEGIN EXECUTE_XML_PAYMENTS_CFDI33(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";

    public static String[] executeXmlInvoiceSubSecCFDI33(
                                                    long invoiceId, HashMap hmTimbrado, String originalString,
                                                    String encryptedString, long lNumberProcess,
                                                    Connection con, long accId, String period, String seqFolioSAT,
                                                    long lSerieId, HashMap hmParamGen, String montoTotal, String metodoPago,
                                                    String tipoPago, long flagPago, String sSubTotal, String sIva
                                                  )throws Exception {
        String[] sRes = new String[2];
        log.info("\n-- SE COMIENZA GENERA EL XML Y SE REGISTRA EN LA BASE DE DATOS --");
        try {   
                OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_PAYMENTS_CFDI33);
                String xml = (String)hmTimbrado.get("XML");
                Reader reader = new StringReader(xml);
                
                cs.setLong(1,invoiceId);
                cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ) );
                cs.setCharacterStream(3, reader, xml.length());
                cs.setString(4,originalString);
                cs.setString(5,encryptedString);
                cs.setLong(6,0);
                cs.setLong(7,lNumberProcess);
                cs.setLong(8,accId);
                cs.setString(9,period);
                cs.setLong(10,0);
                cs.setString(11,seqFolioSAT);
                //Se agrega el id de la serie en CFD_SERIES_FOLIOS
                cs.setLong(12,lSerieId);
                cs.setString(13,Constants.CFDI_DOC_TYPE_33);
                cs.setString(14, (String)hmTimbrado.get("UUID"));
                cs.setString(15, (String)hmTimbrado.get("LUGAR_EMISION"));
                cs.setString(16, (String)hmTimbrado.get("FECHAHORA_EMISION"));
                cs.setString(17, (String)hmTimbrado.get("SelloSAT"));
                cs.setString(18, (String)hmTimbrado.get("CadenaOriginalCertificacion")); //FIXME, no es el campo
                cs.setString(19, (String)hmTimbrado.get("FechaTimbrado"));
                cs.setString(20, (String)hmTimbrado.get("SelloCFD"));
                cs.setString(21, (String)hmTimbrado.get("NoCertificadoSAT"));
                cs.setString(22, montoTotal);
                cs.setString(23, metodoPago);
                cs.setString(24, (String)hmTimbrado.get("Version"));
                cs.setString(25, (String)hmTimbrado.get("RfcProvCertif"));
                cs.setString(26, tipoPago);
                cs.setLong(27,flagPago);
                cs.setString(28, sSubTotal);
                cs.setString(29, sIva);
                log.debug("\n-- ************************ -- Subtotal:"+accId+" "+sSubTotal);
                log.debug("\n-- ************************ -- Iva:"+accId+" "+sIva);
                //FIXME
                //cs.registerOutParameter(30, OracleTypes.VARCHAR, "P_RES");
                cs.registerOutParameter(30, OracleTypes.VARCHAR);
                cs.execute();
                sRes[0] = cs.getString(30);
                log.debug("sRes->"+sRes);
                cs.close();
                sRes[1] = nombrarXML(invoiceId, 0L, 0L, accId, period, con,seqFolioSAT);
            }catch (Exception e) {
                  throw e;
            }
        return sRes;
    }
    
    private static String nombrarXML(long invoiceId, long folId, long cNoteId, 
                                    long accId, String cccPeriod, Connection con, String sSeq) throws SQLException {
        String prefijo= getGeneralParameter("REP_PREFIX_NAME", con);
        Date dNow = new Date();
        String formatoFecha = Constants.DOMICILIACION_DATE_FORMAT.format(dNow);
       
        //if( folId > 0L )
            return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + sSeq) + ".xml";
        //else
          //  return prefijo + "_" + cccPeriod + "_" + pad("000000","" + accId) + ".xml";   
    }
    
    private static String getGeneralParameter(String name, Connection con) throws SQLException {
        String sRet = "";
        for (Iterator i = 
             getParameters(name, con).iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }
    
    private static String pad(String pad, String cadena) {
        int limit = pad.length()-cadena.length();
        String sTmp = "";
        if(limit >= 0){
            for(int i = 0; i < limit; i++)
                sTmp += "0";
            return sTmp + cadena;
        }
        return "";
    }
    
    public static List getDatosBody(long paymentId, boolean bCuenta,Connection conGlobal) throws SQLException, 
                                                                 Exception {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        FacturacionVO doTmp = new FacturacionVO();
        
        lParams.add(new Long(paymentId));
        lParams.add(Constants.PAYMENT_STATUS_APLICADO);
        lParams.add(Constants.PAYMENT_STATUS_POR_APLICAR); 
        lParams.add(Constants.PAYMENT_STATUS_APLICADO);
        lParams.add(Constants.PAYMENT_STATUS_POR_APLICAR); 
        /*SE TIENE QUE VERIFICAR EL QUERY DE BODY PARA CUANDO SE TIENE UN MOVIMIENTO QUE FUE DIVIDIDO
         *SE TOME EL UUID RELACIONADO DE LA FACTURA DEL MOVIMIENTO ORIGINAL
         * */        
        List lTmp = DataAccessObject.select(bCuenta==true ? GET_DATOS_BODY : GET_DATOS_BODY_FOLIO, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
                //See verifica si es Folio y no tiene ninguna
                if(bCuenta==false) {
                    doTmp = (FacturacionVO)lRet.get(0);
                    if(doTmp.getSerie()==null || doTmp.getFolio()== null )
                        throw new Exception("[ERROR]Timbrar la factura del Folio.");
                }
            }
    
            return lRet;
        } else
            if(bCuenta==false) {
                throw new Exception("[ERROR]Timbrar la factura del Folio.");
            }
            return new ArrayList();
    }
    
    private static final String GET_DATOS_BODY =  
    "WITH PAGO as(\n" + 
    "    select p.payment_id, P.PAYMENT_TYPE, p.payment_date, PD.PAYMENT_DET_DATE, P.PAYMENT_AMOUNT, P.PAYMENT_AMOUNT_APPLIED,\n" + 
    "       HM.INVOICE_PERIOD, HIXML.INVOICE_ID, HIXML.UUID, \n" + 
    "           HIXML.SERIE, HIXML.FOLIO, to_char(to_number(HIXML.TOTAL_AMOUNT))TOTAL_AMOUNT,\n" + 
    "           case when P.PAYMENT_DATE = PD.PAYMENT_DET_DATE\n" + 
    "                then 'NORMAL'\n" + 
    "                else 'ADELANTADO'\n" + 
    "           end PAGO,\n" + 
    "           sum(PD.PAYMENT_DET_AMOUNT_APPLIED) monto_pagado\n" + 
    "    from payments p\n" + 
    "    left join payment_details pd on (p.payment_id = pd.payment_id)\n" + 
    "    left join movements m on (m.mov_id = pd.mov_id and m.acc_id = p.acc_id)\n" + 
    "    left join his_movements hm on (hm.acc_id = m.acc_id and hm.mov_id = pd.mov_id and hm.mov_apply_period = hm.invoice_period )\n" + 
    "    left join his_invoice_x_xml hixml on (HM.APPLY_INVOICE_ID = HIXML.INVOICE_ID )\n" + 
    "    where 1=1\n" + 
    "    and p.payment_id = ?\n" + 
    "    and P.PAYMENT_STATUS in (?,?)\n" + 
    "    and P.PAYMENT_DATE = PD.PAYMENT_DET_DATE\n" + 
    "    and pd.PAYMENT_BALANCE_TYPE in('NORMAL')\n" + 
    "    group by p.payment_id, P.PAYMENT_TYPE, p.payment_date, PD.PAYMENT_DET_DATE, P.PAYMENT_AMOUNT, P.PAYMENT_AMOUNT_APPLIED, \n" + 
    "           HM.INVOICE_PERIOD, HIXML.INVOICE_ID, HIXML.UUID, HIXML.SERIE, HIXML.FOLIO, HIXML.TOTAL_AMOUNT,\n" + 
    "           case when P.PAYMENT_DATE = PD.PAYMENT_DET_DATE\n" + 
    "                then 'NORMAL'\n" + 
    "                else 'ADELANTADO'\n" + 
    "           end\n" + 
    "    order by payment_id desc\n" + 
    "),\n" + 
    "INFO_UUID AS (\n" + 
    "    SELECT PA.UUID, SERIE, FOLIO, count(Distinct pd.payment_id) PARCIALIDAD, sum( PD.PAYMENT_DET_AMOUNT_APPLIED ) MONTO_APLICADO_TOTAL,\n" + 
    "            sum( \n" + 
    "                  DECODE(pa.payment_det_date, pd.payment_det_Date, 0,PD.PAYMENT_DET_AMOUNT_APPLIED) \n" + 
    "                ) MONTO_ANTERIOR\n" + 
    "    FROM PAGO PA\n" + 
    "    LEFT JOIN HIS_MOVEMENTS HM ON (PA.invoice_ID = HM.APPLY_INVOICE_ID  AND HM.MOV_APPLY_PERIOD = HM.INVOICE_PERIOD)\n" + 
    "    LEFT JOIN PAYMENT_DETAILS PD ON (hm.mov_id = pd.mov_id)\n" + 
    "    LEFT JOIN PAYMENTS P ON (P.PAYMENT_ID = PD.PAYMENT_ID)\n" + 
    "    WHERE 1=1\n" + 
    "    AND PD.PAYMENT_DET_DATE <= PA.PAYMENT_DET_DATE\n" + 
    "    AND P.PAYMENT_STATUS in (?,?)\n" + 
    "    GROUP BY PA.UUID, SERIE, FOLIO\n" + 
    "), SIN_ELECTRONICA AS (\n" + 
    "    SELECT M.MOV_ID, COUNT(DISTINCT PD.PAYMENT_ID) PARCIALIDAD,\n" + 
    "            sum( \n" + 
    "                  DECODE(pa.payment_det_date, pd.payment_det_Date, 0,PD.PAYMENT_DET_AMOUNT_APPLIED) \n" + 
    "                ) MONTO_ANTERIOR, to_char(m.mov_total) TOTAL_AMOUNT,\n" + 
    "                sum( \n" + 
    "                  pd.PAYMENT_DET_AMOUNT_APPLIED\n" + 
    "                ) MONTO_APLICADO_TOTAL\n" + 
    "        FROM PAGO PA\n" + 
    "        INNER JOIN PAYMENT_DETAILS PD on (pa.payment_id = pd.payment_id)\n" + 
    "        INNER JOIN MOVEMENTS M  ON (m.mov_id = pd.mov_id and m.invoice_id is null)\n" + 
    "    WHERE 1=1\n" + 
    "    AND INVOICE_PERIOD IS NULL\n" + 
    "    group by M.MOV_ID, m.mov_total\n" + 
    ")\n" + 
    "SELECT pa.payment_id, Pa.PAYMENT_TYPE, pa.payment_date, Pa.PAYMENT_DET_DATE, Pa.PAYMENT_AMOUNT, Pa.PAYMENT_AMOUNT_APPLIED,\n" + 
    "       pa.INVOICE_PERIOD, pa.INVOICE_ID, pa.UUID, pa.SERIE, pa.FOLIO, suu.TOTAL_AMOUNT, pa.PAGO,pa.monto_pagado,\n" + 
    "       SUU.PARCIALIDAD, suu.MONTO_APLICADO_TOTAL, suu.MONTO_ANTERIOR, to_char(pa.payment_date,'YYYY-MM-DD\"T\"HH24:MI:ss')FECHA_PAGO,\n" + 
    "       (suu.TOTAL_AMOUNT-suu.monto_anterior) ANTERIOR, \n" + 
    "       ((suu.TOTAL_AMOUNT-suu.monto_anterior)-pa.monto_pagado)INSOLUTO\n" + 
    "FROM PAGO PA\n" + 
    "INNER JOIN SIN_ELECTRONICA SUU ON(1=1)\n" + 
    "WHERE 1=1\n" + 
    "AND INVOICE_PERIOD IS NULL\n" + 
    "UNION ALL\n" + 
    "SELECT pa.payment_id, Pa.PAYMENT_TYPE, pa.payment_date, Pa.PAYMENT_DET_DATE, Pa.PAYMENT_AMOUNT, Pa.PAYMENT_AMOUNT_APPLIED,\n" + 
    "       pa.INVOICE_PERIOD, pa.INVOICE_ID, pa.UUID, pa.SERIE, pa.FOLIO, pa.TOTAL_AMOUNT, pa.PAGO,pa.monto_pagado,\n" + 
    "       UU.PARCIALIDAD, UU.MONTO_APLICADO_TOTAL, UU.MONTO_ANTERIOR, to_char(pa.payment_date,'YYYY-MM-DD\"T\"HH24:MI:ss')FECHA_PAGO,\n" + 
    "       (pa.TOTAL_AMOUNT-monto_anterior) ANTERIOR,\n" + 
    "       ((pa.TOTAL_AMOUNT-monto_anterior)-pa.monto_pagado)INSOLUTO\n" + 
    "FROM PAGO PA\n" + 
    "--INNER JOIN INFO_UUID UU ON(UU.SERIE = PA.SERIE AND UU.FOLIO = PA.FOLIO)\n" +
    "INNER JOIN INFO_UUID UU ON(PA.UUID = UU.UUID)\n" + 
    "ORDER BY UUID";
    
    private static final String GET_DATOS_BODY_FOLIO =  
    "   WITH PAGO as(\n" + 
    "        select p.payment_id, P.FOL_ID, P.PAYMENT_TYPE, p.payment_date, PD.PAYMENT_DET_DATE, P.PAYMENT_AMOUNT, P.PAYMENT_AMOUNT_APPLIED, \n" + 
    "           M.MOV_APPLY_PERIOD INVOICE_PERIOD, HIXML.INVOICE_ID, HIXML.UUID, \n" + 
    "               HIXML.SERIE, HIXML.FOLIO, to_char(to_number(HIXML.TOTAL_AMOUNT))TOTAL_AMOUNT,\n" + 
    "              PD.PAYMENT_BALANCE_TYPE PAGO,\n" + 
    "              sum(PD.PAYMENT_DET_AMOUNT_APPLIED) monto_pagado\n" + 
    "        from payments p\n" + 
    "        left join payment_details pd on (p.payment_id = pd.payment_id) \n" + 
    "        left join movements m on (m.mov_id = pd.mov_id and m.fol_id = p.fol_id)\n" + 
    "        left join his_invoice_folios hif on (m.fol_id = hif.fol_id)\n" + 
    "        left join his_invoice_x_xml hixml on (hif.INVOICE_ID = HIXML.INVOICE_ID )\n" + 
    "        where 1=1\n" + 
    "        and p.payment_id = ?\n" + 
    "        and P.PAYMENT_STATUS in (?, ?)\n" + 
    "        and P.PAYMENT_DATE = PD.PAYMENT_DET_DATE\n" + 
    "        and pd.PAYMENT_BALANCE_TYPE in('NORMAL')\n" + 
    "        group by p.payment_id, P.FOL_ID, P.PAYMENT_TYPE, p.payment_date, PD.PAYMENT_DET_DATE, P.PAYMENT_AMOUNT, P.PAYMENT_AMOUNT_APPLIED, \n" + 
    "               M.MOV_APPLY_PERIOD, HIXML.INVOICE_ID, HIXML.UUID, HIXML.SERIE, HIXML.FOLIO, HIXML.TOTAL_AMOUNT,PD.PAYMENT_BALANCE_TYPE,\n" + 
    "               case when P.PAYMENT_DATE = PD.PAYMENT_DET_DATE \n" + 
    "                    then 'NORMAL' \n" + 
    "                    else 'ADELANTADO' \n" + 
    "               end\n" + 
    "        order by payment_id desc\n" + 
    "    ),\n" + 
    "    INFO_UUID AS (\n" + 
    "        SELECT PA.UUID, count(Distinct pd.payment_id) PARCIALIDAD, sum( PD.PAYMENT_DET_AMOUNT_APPLIED ) MONTO_APLICADO_TOTAL,\n" + 
    "                sum( \n" + 
    "                      DECODE(pa.payment_det_date, pd.payment_det_Date, 0,PD.PAYMENT_DET_AMOUNT_APPLIED) \n" + 
    "                    ) MONTO_ANTERIOR \n" + 
    "        FROM PAGO PA \n" + 
    "        LEFT JOIN MOVEMENTS HM ON (PA.fol_id = HM.fol_id )\n" + 
    "        LEFT JOIN PAYMENT_DETAILS PD ON (hm.mov_id = pd.mov_id)\n" + 
    "        LEFT JOIN PAYMENTS P ON (P.PAYMENT_ID = PD.PAYMENT_ID) \n" + 
    "        WHERE 1=1\n" + 
    "        AND PD.PAYMENT_DET_DATE <= PA.PAYMENT_DET_DATE\n" + 
    "        AND P.PAYMENT_STATUS in (?, ?)\n" + 
    "        GROUP BY PA.UUID\n" + 
    "    )\n" + 
    "    SELECT pa.payment_id, Pa.PAYMENT_TYPE, pa.payment_date, Pa.PAYMENT_DET_DATE, Pa.PAYMENT_AMOUNT, Pa.PAYMENT_AMOUNT_APPLIED,\n" + 
    "           pa.INVOICE_PERIOD, pa.INVOICE_ID, pa.UUID, pa.SERIE, pa.FOLIO, pa.TOTAL_AMOUNT, pa.PAGO,pa.monto_pagado,\n" + 
    "          UU.PARCIALIDAD, UU.MONTO_APLICADO_TOTAL, UU.MONTO_ANTERIOR, to_char(pa.payment_date,'YYYY-MM-DD\"T\"HH24:MI:ss')FECHA_PAGO,\n" + 
    "          (pa.TOTAL_AMOUNT-monto_anterior) ANTERIOR,\n" + 
    "          ((pa.TOTAL_AMOUNT-monto_anterior)-pa.monto_pagado)INSOLUTO\n" + 
    "    FROM PAGO PA\n" + 
    "    INNER JOIN INFO_UUID UU ON(PA.UUID = UU.UUID)";
    
    public static String[] generatePagoCFDI(List lBody, long paymentId, FacturacionVO voHeaderFooter, String seqFolioSAT, String formatoFecha, HashMap hmParamGen, 
                                    CfdSeriesFoliosDO doSerie, String sTipoPago, PaysVO paVO, Connection con) throws SQLException, 
                                                                     FileNotFoundException,Exception {
        String[] sRes = new String[2];
        FacturacionVO fFactura = new FacturacionVO();
        
         String xmlComprobante1 = "";
        String xmlComprobante2 = "";
        String xmlEmisor = "";
        String xmlReceptor = "";
        String xmlConceptos = "";
        String xmlComplementos = "";  
        String cadenaOriginal="";
        String cadenaComprobante="";
        String cadenaEmisor ="";
        String cadenaReceptor = "";
        String cadenaConceptos="";
        String cadenaComplementos = "";
        String sDigitalSeal="";
        String sFechaPago="";
        String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath());
        
        fFactura = (FacturacionVO)lBody.get(0);
        sFechaPago = fFactura.getFechaPago();
       
        xmlComprobante1 = getXMLComprobanteNode(voHeaderFooter,formatoFecha,seqFolioSAT, cerString);
        xmlComprobante2 = getXMLComprobante2Node(voHeaderFooter,hmParamGen, "P");
        xmlEmisor = getXMLEmisorNode(hmParamGen);
        xmlReceptor = getXMLReceptorNode(voHeaderFooter,hmParamGen);
        xmlConceptos= getXMLConceptosNode();
        xmlComplementos = getXMLComplementosNode(lBody,sFechaPago,sTipoPago,paVO);
        cadenaComprobante = getCadenaOriginalComprobanteString(voHeaderFooter,formatoFecha,hmParamGen,"P",seqFolioSAT);
        cadenaEmisor = getCadenaOriginalEmisorString(hmParamGen);
        cadenaReceptor = getCadenaOriginalReceptorString(voHeaderFooter);
        cadenaConceptos = getCadenaOriginalConceptosString(lBody,sFechaPago,sTipoPago);
        cadenaComplementos = getCadenaOriginalComplementosString(lBody);
        cadenaOriginal = cadenaComprobante+cadenaEmisor+cadenaReceptor+cadenaConceptos+cadenaComplementos;
        sRes[0]=cadenaOriginal;
        //cadenaOriginal = cadenaConceptos+cadenaComplementos;
        log.info("\n-- SE OBTIENE EL SELLO DIGITAL --");
        sDigitalSeal = EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen, con); 
        
        sRes[1] = xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlEmisor+xmlReceptor+xmlConceptos+xmlComplementos;
        return sRes;
    }
    
    public static String[] generateIngresoCFDI(long paymentId, FacturacionVO voHeaderFooter, String seqFolioSAT, String formatoFecha, HashMap hmParamGen, 
                                    CfdSeriesFoliosDO doSerie, String sTipoPago, Connection con, double total) throws SQLException, 
                                                                     FileNotFoundException,Exception {
        String[] sRes = new String[2];
        List lBody = new ArrayList();
        FacturacionVO fFactura = new FacturacionVO();
        String xmlComprobante1 = "";
        String xmlComprobante2 = "";
        String xmlEmisor = "";
        String xmlReceptor = "";
        String xmlConceptos = "";
        String cadenaOriginal="";
        String cadenaComprobante="";
        String cadenaEmisor ="";
        String cadenaReceptor = "";
        String cadenaConceptos="";
        String cadenaImpuestos = "";
        String sDigitalSeal="";
        String sFechaPago="";
        String xmlImpuestos = "";
        String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath());
    
        sFechaPago = fFactura.getFechaPago();
        
        xmlComprobante1 = getXMLComprobanteNodeIngreso(voHeaderFooter,formatoFecha,seqFolioSAT, cerString);
        xmlComprobante2 = getXMLComprobante2NodeIngreso(voHeaderFooter,hmParamGen, "I", total, sTipoPago);
        xmlEmisor = getXMLEmisorNodeIngreso(hmParamGen);
        xmlReceptor = getXMLReceptorNodeIngreso(voHeaderFooter,hmParamGen);
        xmlConceptos= getXMLConceptosNodeIngreso(total);
        xmlImpuestos = getXMLImpuestosNode(total);
        //xmlComplementos = getXMLComplementosNode(lBody,sFechaPago,sTipoPago);
        cadenaComprobante = getCadenaOriginalComprobanteIngresoString(voHeaderFooter,formatoFecha,hmParamGen,"I",seqFolioSAT, total, sTipoPago);
        cadenaEmisor = getCadenaOriginalEmisorString(hmParamGen);
        cadenaReceptor = getCadenaOriginalReceptorString(voHeaderFooter);
        cadenaConceptos = getCadenaOriginalConceptosIngresoString(total);
        cadenaImpuestos = getCadenaOriginalImpuestosString(total);
        
        cadenaOriginal = cadenaComprobante+cadenaEmisor+cadenaReceptor+cadenaConceptos+cadenaImpuestos;
        sRes[0]=cadenaOriginal;
        //cadenaOriginal = cadenaConceptos+cadenaComplementos;
        log.info("\n-- SE OBTIENE EL SELLO DIGITAL --");
        sDigitalSeal = EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen, con); 
        
        sRes[1] = xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos;
        return sRes;
    }
    
    public static String getXMLComprobanteNodeIngreso(FacturacionVO voTmp,String formatoFecha, String seqFolioSAT, String cerString) throws SQLException {
        String xml="";
        xml+=
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + 
        "<cfdi:Comprobante xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" " + 
        "xmlns:cfdi=\"http://www.sat.gob.mx/cfd/3\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/3 " + 
        "http://www.sat.gob.mx/sitio_internet/cfd/3/cfdv33.xsd\" \n Version=\"3.3\" Serie=\""+voTmp.getSerieName()+"\" Folio=\""+seqFolioSAT+"\" Fecha=\""+formatoFecha+"\" \n Certificado=\""+ cerString +"\" \n Sello=\"";
        return xml;
    }
    
    public static String getXMLComprobante2NodeIngreso(FacturacionVO voTmp,HashMap map, String tipoDeComprobante, double total, String sTipoPago) throws SQLException {
        String xml="";
        double totaAnticipo = total/Constants.CANTIDAD_MENOS_IVA;
        
        String sRFC=map.get(Constants.RFC_COMPANY).toString();
            String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE).toString();

        /*  ******COMINEZA DATOS DE FORMA DE PAGO****** */
        String sMetodoDePago = Constants.METODO_PAGO_PUE;
        String sCurrency = Constants.Moneda;
        String sTipoCambio = voTmp.getBpExchangeRate();
        
        if(sTipoCambio!= null)
            sTipoCambio = " TipoCambio=\"" + sTipoCambio + "\"";
        else
            sTipoCambio = "";
        if(sCurrency != null)
            sCurrency = " Moneda=\"" + sCurrency + "\"";
        else
            sCurrency = "";
        /* ******TERMINA DATOS DE FORMA DE PAGO****** */
        
        if(sRFC!=null)
            sRFC=" Rfc=\""+sRFC+"\"";
        else
            sRFC="";
        if(sUbicacion!=null)
            sUbicacion=" LugarExpedicion=\""+sUbicacion+"\"";
        else
            sUbicacion="";
        
        xml+= "\" \n"+ sTipoCambio+sCurrency+" SubTotal=\""+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo))+"\""+" Total=\""+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(total))+"\" "+"MetodoPago=\"" + sMetodoDePago + "\" FormaPago=\""+sTipoPago+"\"" + " TipoDeComprobante=\"" + tipoDeComprobante + "\"" + sUbicacion +
        " NoCertificado=\""+ voTmp.getNumberCertificate() +"\"" +
        ">\n"; 
        
        return xml;
    }
    
    public static String getXMLEmisorNodeIngreso(HashMap map) throws SQLException {
        String xml="";
        String sRFC=map.get(Constants.RFC_COMPANY).toString();
        String sRegimen=map.get(Constants.CveRegimenFiscal).toString();
        
        
        if(sRFC!=null)
            sRFC=" Rfc=\""+sRFC+"\"";
        else
            sRFC="";
        if(sRegimen!=null)
            sRegimen=" RegimenFiscal=\""+sRegimen+"\"";
        else
            sRegimen="";
        //Se omiten los complementos fiscales del emisor, basta con el RFC
        xml+="  <cfdi:Emisor"+sRFC+" Nombre=\""+map.get(Constants.NOMBRE_EMPRESA).toString()+"\""+sRegimen+"/>\n"; 
        return xml;
    }
    
    public static String getXMLReceptorNodeIngreso(FacturacionVO voTmp,HashMap map) throws SQLException {
        String xml="";
        String sRFCCliente=getXMLVar(voTmp.getClnRfc());
        String sNombreCliente=getXMLVar(voTmp.getClnName());
        String sUsoCFDI = voTmp.getCfdiUse();
        
        if(sRFCCliente!=null && !"".equals(sRFCCliente))
            sRFCCliente=" Rfc=\""+sRFCCliente+"\"";
        else
            sRFCCliente=" Rfc=\"XAXX010101000\"";
        if(sNombreCliente!=null && !"".equals(sNombreCliente))
            sNombreCliente=" Nombre=\""+sNombreCliente+"\"";
        else
            sNombreCliente="";
        if(sUsoCFDI!=null && !"".equals(sUsoCFDI)) {
            //sUsoCFDI=" UsoCFDI=\""+sUsoCFDI+"\"";
                sUsoCFDI=" UsoCFDI=\""+Constants.USO_CFDI_P01+"\"";
        }
        else
            sUsoCFDI="";
       
        xml+="  <cfdi:Receptor"+sRFCCliente+sNombreCliente+sUsoCFDI+"/>\n" +   
        "<cfdi:Conceptos>\n";
        return xml;
    }
    
    public static String getXMLConceptosNodeIngreso(double total) throws SQLException {
        String xml=""; 
        double totaAnticipo = total/Constants.CANTIDAD_MENOS_IVA;
        double dIVA = totaAnticipo*Constants.CANTIDAD_IVA;
        String sAnticipo = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo));
            xml+= " <cfdi:Concepto ClaveProdServ=\"" + Constants.ClaveProdServ + "\" ClaveUnidad=\"" + Constants.ClaveUnidad + "\" Cantidad=\""+Constants.CANTIDAD_INGRESO+"\" Descripcion=\""+Constants.DESCRIPCION_INGRESO+"\" ValorUnitario=\""+sAnticipo+"\" Importe=\""+sAnticipo+"\">\n"+
                  "     <cfdi:Impuestos>\n" + 
                  "         <cfdi:Traslados>\n" +
                  "             <cfdi:Traslado Base=\""+ sAnticipo+"\" Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\""+Constants.PERC_TAXES+"\" TipoFactor=\"" + Constants.TipoFactor + "\" Importe=\""+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA))+"\"/>\n"+
                  "         </cfdi:Traslados>\n" + 
                  "     </cfdi:Impuestos>\n" +
                  " </cfdi:Concepto>\n";  
        
        return xml;
    }
    
    public static String getXMLImpuestosNode(double total) throws SQLException {
        String xml="";
        double total116 = total;
        double totaAnticipo = total116/Constants.CANTIDAD_MENOS_IVA;
        double dIVA = totaAnticipo*Constants.CANTIDAD_IVA;
        //String sIVA = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo));
        //log.debug("dIVA->"+dIVA+"<-");
        //log.debug("sTraslados->"+sTraslados+"<-");
        xml+="</cfdi:Conceptos>\n"+
        "  <cfdi:Impuestos TotalImpuestosTrasladados=\""+Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(dIVA)+"\">\n" + 
        "    <cfdi:Traslados>\n" +
        "       <cfdi:Traslado Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\""+Constants.PERC_TAXES+"\" TipoFactor=\"" + Constants.TipoFactor + "\" Importe=\""+Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(dIVA)+"\"/>\n" +
        "    </cfdi:Traslados>\n" + 
        "  </cfdi:Impuestos>\n" + 
        "</cfdi:Comprobante>";
        return xml;
    }
    public static String getCadenaOriginalComprobanteIngresoString(FacturacionVO voTmp,String formatoFecha,HashMap map, String tipoDeComprobante, String sFolioFactura, double total, String sTipoPago) throws SQLException {
           double totaAnticipo = (total/Constants.CANTIDAD_MENOS_IVA);
           
           String sCadenaOriginal="";
           String sRFC=map.get(Constants.RFC_COMPANY).toString();;
           String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE ).toString();
          
           //double Descuento = Double.parseDouble(sDescuento);
           
           /*  ******COMINEZA DATOS DE FORMA DE PAGO****** */
           String sMetodoDePago = Constants.METODO_PAGO_PUE;
           String sCurrency = Constants.Moneda;
           String sTipoCambio = voTmp.getBpExchangeRate();
           
          /* if(sDescuento!= null && Descuento!= 0.00)
               sDescuento = "|" + sDescuento;
           else
               sDescuento = "";*/
               
          
           if(sCurrency != null)
               sCurrency = "|" + sCurrency;
           else
               sCurrency = "";
           if(sTipoCambio!= null)
               sTipoCambio = "|" + sTipoCambio;
           else
               sTipoCambio = "";
           /* ******TERMINA DATOS DE FORMA DE PAGO****** */
           
           
           if(sRFC!=null)
               sRFC="|"+sRFC;
           else
               sRFC="";
               
          
           if(sUbicacion!=null)
               sUbicacion="|"+sUbicacion;
           else
               sUbicacion="";
               
           sCadenaOriginal+="||3.3|"+ voTmp.getSerieName()+"|"+ sFolioFactura + "|"+formatoFecha+"|"+sTipoPago+"|"
           +voTmp.getNumberCertificate()+"|"+String.valueOf((Constants.TASA_FORMAT_SAT_TAX.format(total/Constants.CANTIDAD_MENOS_IVA)))+sCurrency+"|"+String.valueOf((Constants.TASA_FORMAT_SAT_TAX.format(total)))+"|"+tipoDeComprobante+"|"+sMetodoDePago+sUbicacion;
           return sCadenaOriginal;
       }

    public static String getCadenaOriginalConceptosIngresoString(double total) throws SQLException {
           String sCadenaOriginal="";
           double totaAnticipo = total/Constants.CANTIDAD_MENOS_IVA;
           String sAnticipo= String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo));
           double dIVA = totaAnticipo*Constants.CANTIDAD_IVA;
               //parte de Conceptos 
               sCadenaOriginal+= "|"+Constants.ClaveProdServ+"|"+Constants.CANTIDAD_PAGO+"|"+Constants.ClaveUnidad+"|"+Constants.DESCRIPCION_INGRESO+
               "|"+sAnticipo+"|"+sAnticipo+"|"+sAnticipo+"|"+Constants.Impuesto+"|"+Constants.TipoFactor+"|"+Constants.PERC_TAXES+
               "|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA));        
           return sCadenaOriginal;
       }
       
    public static String getCadenaOriginalImpuestosString(double total) throws SQLException {
       
       String sCadenaOriginal="";
       
       double dIVA = (total/Constants.CANTIDAD_MENOS_IVA)*Constants.CANTIDAD_IVA;
           //parte de Conceptos 
           sCadenaOriginal+= "|"+Constants.Impuesto+"|"+Constants.TipoFactor+"|"+Constants.PERC_TAXES
           +"|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA))+"|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA))+"||";        
       return sCadenaOriginal;
    }
    //Fucino para mandar el proceso de facturacion de pagos en un hilo
    
    public static void hiloPayments(List hPaymentsRegs,long lNumberProcess, Date dNow, String user, Connection conGlobal) throws SQLException, 
                                                                 Exception {
        
        PaymentCFDIRunner runnable = new PaymentCFDIRunner(hPaymentsRegs,lNumberProcess, dNow, user, conGlobal);

        Thread thread = new Thread(runnable);
        thread.start();
        try {
            log.debug("");
        } catch (Exception e) {
                log.info("Error en llamada a hilo: " + e.getMessage());
                HisErrorDO doError = new HisErrorDO();
                doError.setErrorTxt(e.getMessage());
                doError.setFechaOperacion(dNow);
                doError.setOperacion(Constants.GENERACION_DE_CARGOS_DE_FACTURACION);
                doError.setDescripcionOperacion("TIMBRAR PAGOS");
                HisErrorDAO.insert(doError, conGlobal);
                throw e;          
        }
    }
    
    //Clase que implementa la interfaz Runnable 
    //Se encarga de ejecutar el metodo de generatePaymentCFDI
    protected static class PaymentCFDIRunner implements Runnable  {
        
        private List hPaymentsRegs;    
        private long lNumberProcess;
        private Date dNow;
        private String user;
        private Connection conGlobal;
        
        public PaymentCFDIRunner(List hPaymentsRegs,long lNumberProcess, Date dNow, String user, Connection conGlobal) {
            this.hPaymentsRegs = hPaymentsRegs;
            this.lNumberProcess = lNumberProcess;
            this.dNow = dNow;
            this.user = user;
            this.conGlobal = conGlobal;
        }

        public void run() {
        Connection con = null;
            try {
            log.info("Entro al hilo");
             CFDI33PaymentsMngr cf = new CFDI33PaymentsMngr();
                 con = 
                conGlobal != null ? conGlobal :DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.FALSE_DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
             cf.generatePaymentCFDI(hPaymentsRegs,lNumberProcess, dNow, user, con);
             
            } catch (Exception e) {
            
                // Ignore
                 log.info("Error Hilo CFDI:" + e.getMessage());
                 HisErrorDO doError = new HisErrorDO();
                 doError.setErrorTxt(e.getMessage());
                 doError.setFechaOperacion(dNow);
                 doError.setOperacion("TIMBRAR PAGOS");
                 doError.setDescripcionOperacion("Accion de timbrar pagos usando un hilo");
                try {
                    HisErrorDAO.insert(doError, con);
                } catch (SQLException f) {
                     log.info("Error al Insertar en HIS_ERROR:" + f.getMessage());
                }
                //Se lanza excepcion
                CFDIPaymentsStatusDO doRow = new CFDIPaymentsStatusDO();
                CFDIPaymentsStatusDO doFilter = new CFDIPaymentsStatusDO();
                doRow.setFinishDate(new Timestamp(System.currentTimeMillis()));
                doRow.setPaymentStatus(Constants.TIMBRADO_FINALIZADO);
 
                try {
                    doFilter.setProcessPaymentNum(lNumberProcess);
                    CFDIPaymentsStatusDAO.update(doRow, doFilter, con);
                    con.commit();
                } catch (SQLException f) {
                    // TODO
                }
                log.debug("Error en Timbrado: " + e.getMessage());
            } finally {
                try{
                    con.close();                
                } catch (SQLException f) {
                    // TODO
                }
            }

        }
    }
    
    public static long numberPaymentCFDI(List hPaymentsRegs){
        long lcont = 0;
        for(int i=0;i<hPaymentsRegs.size();i++){
            PaysVO doTmp = (PaysVO)hPaymentsRegs.get(i);
            if(doTmp.getMonto()!= 0) {
                lcont++; 
            }
        }
        return lcont;
    }
    
    private static final String GET_FECHA_FORMATO_ACTUAL = 
    "SELECT TO_CHAR(SYSDATE, 'YYYY-MM-DD\"T\"HH24:MI:ss') FORMATO_FECHA FROM DUAL";
        
    public static String getFormatoFecha(Connection Con) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_FECHA_FORMATO_ACTUAL, lParams, Con, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("FORMATO_FECHA");
        } else
            return null;
    }
    
    private static final String GENPARAMS_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static List getParameters(String parametro, Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(parametro);
        return HisInvoiceXMLDAO.select(GENPARAMS_SQL, lParams, con, new ConnectorVO());
    }
    
    private static final String CFDI_PAYMENTS_STATUS_FINALIZADO = 
        "SELECT CPS.PROCESS_PAYMENT_NUM, CPS.STARTED_DATETIME, CPS.TOTAL_PROCESS, CPS.PAYMENTS_PROCESED, \n" + 
        "CPS.PAYMENTS_FAILED, CPS.FINISH_DATE, CPS.PAYMENT_STATUS\n" + 
        "        FROM CFDI_PAYMENTS_STATUS CPS\n" + 
        "        WHERE 1=1\n" + 
        "        AND CPS.PAYMENT_STATUS != ?\n" + 
        "        AND CPS.PROCESS_PAYMENT_NUM = (\n" + 
        "            select max(PROCESS_PAYMENT_NUM) from CFDI_PAYMENTS_STATUS\n" + 
        "        )";
        
    public static List getCfdiPaymentsStatusFinalizado() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.EN_PROCESO_DE_TIMBRADO);
              
        for (Iterator i = 
             DataAccessObject.select(CFDI_PAYMENTS_STATUS_FINALIZADO, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CFDIPaymentsStatusVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
     private static final String CFDI_ERROR=
     "SELECT DECODE(CFDIE.ACC_ID,0,'FOLIO '||CFDIE.FOL_ID, CFDIE.ACC_ID)ACC_FOL,  CFDIE.PROCESS_PAYMENT_NUM,CFDIE.ERROR_DATE,CFDIE.ERROR_MESSAGE\n" + 
     "         FROM CFDI_LOG_ERROR CFDIE\n" + 
     "         WHERE 1=1\n" + 
     "         AND CFDIE.PROCESS_PAYMENT_NUM = (select max(PROCESS_PAYMENT_NUM) from CFDI_PAYMENTS_STATUS )\n" + 
     "         ORDER BY CFDIE.ERROR_DATE ASC";
     
     public static List regresarPrint(Connection con) throws SQLException{
         
         List lRet = new ArrayList();
         List lParams = new ArrayList();
         
         for(Iterator i = DataAccessObject.select(CFDI_ERROR, lParams, con, new ConnectorVO()).iterator(); i.hasNext();){
             
             lRet.add(CfdiLogErrorVO.buildFromDO((HashMap)i.next()));
             
         }
         return lRet;
     }
     
     public static List getCfdiPaymentsStatusFinal() throws SQLException {
         List lRet = new ArrayList();
         List lParams = new ArrayList();
         //lParams.add(Constants.TIMBRADO_FINALIZADO);
               
         for (Iterator i = 
              DataAccessObject.select(CFDI_PAYMENTS_STATUS_HASH, lParams, 
                                      null, new ConnectorVO()).iterator(); 
              i.hasNext(); ) {
             //lRet.add(CFDIPaymentsStatusVO.buildFromDO((HashMap)i.next()));
              lRet.add( (HashMap)i.next() );
         }
         return lRet;
     }
     
     public static final String GET_PAYMENT_NUM_STATUS = 
     "SELECT MAX(PROCESS_PAYMENT_NUM)MAX FROM CFDI_PAYMENTS_STATUS";
     
     public static long getPaymentNumStatus() throws SQLException{
         long lRet = 1;
         List lParams = new ArrayList();
         for(Iterator it = DataAccessObject.select(GET_PAYMENT_NUM_STATUS, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
             lRet = ((Double)((HashMap)it.next()).get("MAX")).longValue();
         }
         return lRet;
     }
     
    public static List regresarErrorHash(Connection con) throws SQLException{
        
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        
        for(Iterator i = DataAccessObject.select(CFDI_ERROR_HASH, lParams, con, new ConnectorVO()).iterator(); i.hasNext();){
            
            lRet.add( (HashMap)i.next() );
        }
        return lRet;
    }
    
    private static final String CFDI_ERROR_HASH=
    "SELECT DECODE(CFDIE.ACC_ID,0,'FOLIO '||CFDIE.FOL_ID, CFDIE.ACC_ID)ACC_FOL,  CFDIE.PROCESS_PAYMENT_NUM,TO_CHAR(CFDIE.ERROR_DATE,'DD/MM/YYYY HH24:MI:SS')ERROR_DATE,CFDIE.ERROR_MESSAGE\n" + 
    "         FROM CFDI_LOG_ERROR CFDIE\n" + 
    "         WHERE 1=1\n" + 
    "         AND CFDIE.PROCESS_PAYMENT_NUM = (select max(PROCESS_PAYMENT_NUM) from CFDI_PAYMENTS_STATUS )\n" + 
    "         ORDER BY CFDIE.ERROR_DATE ASC";
    
///////////////////////FUNCION PARA CANCELAR EL TIMBRE DE LOS PAGOS//////////////////////

 public static long undoPayment(long paymentId, String userId, String tipo,HttpServletRequest request ) throws FileNotFoundException, 
                                                         SCAException, 
                                                         Exception {
     long lRes = 0;                                                         
     String sRet = "";
         Connection con = null;
         try {
             con = 
 DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                    Constants.PASSWORD, 
                                    Constants.DATASOURCE_NAME, 
                                    Constants.DATA_SOURCE_CONNECTION, 
                                    Constants.DRIVER);
             Date dNow = new Timestamp(System.currentTimeMillis());
             List lParams = new ArrayList();
             
             PaysDO payDO = new PaysDO();
             PaysDO payFilter = new PaysDO();
             payDO.setCfdiPaymentProcFlag(1);
             payFilter.setPayId(paymentId);
             PaysDAO.update(payDO,payFilter,con );
             //Cancela el folio con el SAT
             HisCanceledPaymentsDO cPaymentsCanDO = new HisCanceledPaymentsDO();
             HisPaymentsXMLDO doTmp1 = new HisPaymentsXMLDO();
             
             doTmp1.setPaymentId(paymentId);
            
             HisPaymentsXMLDO payment =(HisPaymentsXMLDO) HisPaymentsXMLDAO.select(doTmp1, null,con).get(0);
             //armo el nombre
             String oldName = payment.get("XML_NAME").toString();
             String newName = oldName.replaceAll(".xml","_C.xml");
             //actualizo nombre
             List params = new ArrayList();
             params.add(newName); 
             params.add(new Long(paymentId));
             int j = DataAccessObject.executeUpdate(UPDATE_NAME_PAYMENT, params, con, new ConnectorVO());
             log.debug("Nombre xml: " + j);
             cPaymentsCanDO.setCancellationUser(userId);
             cPaymentsCanDO.setCancellationDate(dNow);
             cPaymentsCanDO.setPaymentId(paymentId);
             cPaymentsCanDO.setPaymentType(tipo);
            
             HashMap hmCancelaCFDI = generateCancelledCFDIP(paymentId , con, tipo);
             if(((String)hmCancelaCFDI.get("CANCELADO")).equals("NO")){
                 String sMessage = "CFDIERROR Error al Cancelar el CFDI: ";
                     if( !((String)hmCancelaCFDI.get("ESTATUSUUID")).equals("") )
                         sMessage += hmCancelaCFDI.get("ESTATUSUUID");
                     else
                         sMessage += hmCancelaCFDI.get("XML");
                     throw new Exception(sMessage);
             }
             //TODO Se almacena el XML respuesta de cancelacion
             cPaymentsCanDO.setXmlResponse((String)hmCancelaCFDI.get("XML"));
             cPaymentsCanDO.setUUID(payment.getUuid());
             
             HisCanceledPaymentsDAO.insert(cPaymentsCanDO, con);

                /* //si ocurre algun error en la cancelación, si no se concluyo, lanza mensaje siguiente.
                 catch (Exception e ) {
                     log.error(e.getMessage());
                     String sError = "El proceso de Cancelación se inició, pero quedó inconcluso <br><br>Favor de intentarlo nuevamente hasta finalizar el proceso<br><br>Si persiste el problema póngase en contacto con Sistemas<br><br>";
                     request.setAttribute("CancelUUID", sError);
                     throw new Exception(sError);   
                 }*/
             con.commit();
/*
                 //TODO Crear XML de Respuesta
                 List lXML = new ArrayList();
                 XML obTmp = new XML(oldName);
                 obTmp.setNuevoNombre(newName);
                 
                 lXML.add(obTmp);
                 if(tipo.length() == 0){
                     tipo = ((HashMap)lvalidate.get(0)).get("CNOTE_ID") != null ? "cuenta" : "folio";
                 }
                 generateXML(dNow,tipo,lXML);
                 */
                lRes = 1;
             con.commit();
         } catch (Exception e) {
             log.error(e.getMessage());
                 con.rollback();
                 lRes = 0;
                 throw e;
             
         } finally {
             try {
                 if (con != null)
                     con.close();
             } catch (SQLException e) {
                 log.error(e.getMessage());
             }
         }
    return lRes;
 }
    public static long getPaymentId(long paymentId, String tipo) {
        List lParams = new ArrayList();
        lParams.add(new Long(paymentId));
        List lTmp = new ArrayList();
        try {
            lTmp = 
            DataAccessObject.select(tipo.equals("P")?GET_PAYMENT_ID:GET_INVOICE_ID, lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if (lTmp.size() != 0) {
            return lTmp.size();
        } else
            return 0L;
    }
    
    private static final String GET_PAYMENT_ID = 
        "select HP.PAYMENT_ID from HIS_PAYMENTS_X_XML HP\n" + 
        "WHERE 1=1\n" + 
        "AND HP.PAYMENT_ID = ?\n" + 
        "and not exists(\n" + 
        "    select 1 from HIS_CANCELED_PAYMENTS HCP\n" + 
        "    where 1=1\n" + 
        "    and HCP.payment_id = HP.payment_id\n" + 
        "    and HCP.UUID = HCP.UUID\n" + 
        ")";
        
    private static final String GET_INVOICE_ID = 
        "select HI.PAYMENT_ID from HIS_INVOICE_X_XML HI\n" + 
        "WHERE 1=1\n" + 
        "AND HI.PAYMENT_ID = ?\n" + 
        "and not exists(  \n" + 
        "    select 1 from HIS_CANCELED_PAYMENTS HCP  \n" + 
        "    where 1=1\n" + 
        "    and HCP.payment_id = HI.payment_id  \n" + 
        "    and HCP.UUID = HI.UUID\n" + 
        ")";
        
        
    private static final String UPDATE_NAME_PAYMENT =
        "UPDATE HIS_PAYMENTS_X_XML SET XML_NAME = ? WHERE PAYMENT_ID = ?";
        
    private static final String UPDATE_NAME_PAYMENT_INVOICE =
        "UPDATE HIS_INVOICE_X_XML SET XML_NAME = ? WHERE PAYMENT_ID = ?";
        
    public static HashMap generateCancelledCFDIP(long id, Connection conGlobal,String tipo) throws SQLException, FileNotFoundException, SCAException, Exception{
        HashMap hmRet = new HashMap();
        String cancelado = "NO";
        String estatusUUID = "";
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
        //Obtiene los parametros generales para usar en la factura
        HashMap hmCFDI = getPaymentCFDI(id, conGlobal,tipo);
        //Obtiene datos de servicio de timbrado
        CfdiConfServiceDO doWSService = null;
        HisPaymentsXMLDO doXML = null;
        CfdSeriesFoliosDO doCFD = null;
        InvoiceSystemDO doInsys = null;
        if(!hmCFDI.isEmpty()){
            doWSService = (CfdiConfServiceDO)CfdiConfServiceDO.buildFromDO(hmCFDI);
            doXML = (HisPaymentsXMLDO)HisPaymentsXMLDO.buildFromDO(hmCFDI);
            doCFD = (CfdSeriesFoliosDO)CfdSeriesFoliosDO.buildFromDO(hmCFDI);
            doInsys = (InvoiceSystemDO)InvoiceSystemDO.buildFromDO(hmCFDI);
        }
        
        String xmlUUID = XmlDSG.createCancelacionXML(formatoFecha, doInsys.getRfcCompany(), doXML.getUuid(),doCFD.getCertPath(),doCFD.getKeyPath(),doCFD.getPasswordKey());
        HashMap hmTimbrado = cancelarCFDI( xmlUUID, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer());
        String xml = (String)hmTimbrado.get("XML");
        if(xml == null || !xml.startsWith("<?xml version=")){
            hmRet.put("ESTATUSUUID",estatusUUID);
            hmRet.put("CANCELADO", cancelado);
            hmRet.put("XML", xml);
            return hmRet;
        }
        
        //Verifica la respuesta del WebService
        estatusUUID = parseXMLForTag(xml, "EstatusUUID");
        if(estatusUUID.equals("201")){
            cancelado = "SI";
        }
        hmRet.put("ESTATUSUUID",estatusUUID);
        hmRet.put("CANCELADO", cancelado);
        hmRet.put("XML", xml);
        return hmRet;
    }
    
    public static HashMap getPaymentCFDI(long id, Connection con,String tipo) throws SQLException {
        HashMap hmRet = new HashMap();
        List lParams = new ArrayList();
        lParams.add( new Long( id ) );
        List lTmp = DataAccessObject.select(tipo.equals("P") ? GET_PAYMENT_CFDI:GET_INVOICE_CFDI, lParams, con, new ConnectorVO());
        if(!lTmp.isEmpty())
            hmRet = (HashMap)lTmp.get(0);
        return hmRet;
    }
    
    private static final String GET_PAYMENT_CFDI = 
    "SELECT HPXML.PAYMENT_ID, HPXML.DATETIME_CERTIFICATION, HPXML.UUID, HPXML.SERIE_TRANSACTION_ID,\n" + 
    "CSF.CERT_PATH, CSF.KEY_PATH, CSF.PASSWORD_KEY, CFDI.USER_SERVICE, CFDI.PASSWORD_SERVICE, \n" + 
    "CFDI.URL_WEBSERVICE, CFDI.URI_SERVER, INSYS.RFC_COMPANY \n" + 
    "FROM HIS_PAYMENTS_X_XML HPXML\n" + 
    "LEFT JOIN CFD_SERIES_FOLIOS CSF ON(CSF.SERIE_TRANSACTION_ID = HPXML.SERIE_TRANSACTION_ID)\n" + 
    "LEFT JOIN CFDI_CONF_SERVICE CFDI ON(CSF.INSYS_ID = CFDI.INSYS_ID)\n" + 
    "LEFT JOIN INVOICE_SYSTEM INSYS ON (INSYS.INSYS_ID = CFDI.INSYS_ID)\n" + 
    "WHERE 1=1\n" + 
    "AND HPXML.PAYMENT_ID = ?";
    
    private static final String GET_INVOICE_CFDI = 
    "SELECT HIXML.PAYMENT_ID, HIXML.DATETIME_CERTIFICATION, HIXML.UUID, HIXML.SERIE_TRANSACTION_ID,\n" + 
    "CSF.CERT_PATH, CSF.KEY_PATH, CSF.PASSWORD_KEY, CFDI.USER_SERVICE, CFDI.PASSWORD_SERVICE, \n" + 
    "CFDI.URL_WEBSERVICE, CFDI.URI_SERVER, INSYS.RFC_COMPANY \n" + 
    "FROM  HIS_INVOICE_X_XML HIXML\n" + 
    "LEFT JOIN CFD_SERIES_FOLIOS CSF ON(CSF.SERIE_TRANSACTION_ID = HIXML.SERIE_TRANSACTION_ID)\n" + 
    "LEFT JOIN CFDI_CONF_SERVICE CFDI ON(CSF.INSYS_ID = CFDI.INSYS_ID)\n" + 
    "LEFT JOIN INVOICE_SYSTEM INSYS ON (INSYS.INSYS_ID = CFDI.INSYS_ID)\n" + 
    "WHERE 1=1\n" + 
    "AND HIXML.PAYMENT_ID = ?";
    
    public static HashMap cancelarCFDI(String xmlUUIDCFDI, String userCFDI, String passCFDI, String urlWS, String serverURI) throws Exception{
        HashMap hmRet = new HashMap();
        try{
            // Create SOAP Connection
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            
            // Send SOAP Message to SOAP Server
            SOAPMessage soapResponse = soapConnection.call(timbradoCancelaSOAPRequest(xmlUUIDCFDI, userCFDI, passCFDI, serverURI), urlWS);
            
            // Process the SOAP Response
            String resWS = getSOAPResponse(soapResponse);
            //String resWS="<?xml version=\"1.0\"?><Acuse xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" RfcEmisor=\"AAA010101AAA\" Fecha=\"2013-01-01T18:08:10.906823\"><Folios xmlns=\"http://cancelacfd.sat.gob.mx\"><UUID>005C0D73-8A5E-E341-8AF9-83558D9DB011</UUID><EstatusUUID>201</EstatusUUID></Folios><Signature Id=\"SelloSAT\" xmlns=\"http://www.w3.org/2000/09/xmldsig#\"><SignedInfo><CanonicalizationMethod Algorithm=\"http://www.w3.org/TR/2001/REC-xml-c14n-20010315\" /><SignatureMethod Algorithm=\"http://www.w3.org/2001/04/xmldsig-more#hmac-sha512\" /><Reference URI=\"\"><Transforms>\n" + 
            //"<Transform Algorithm=\"http://www.w3.org/TR/1999/REC-xpath-19991116\"><XPath>not(ancestor-or-self::*[local-name()='Signature'])</XPath></Transform></Transforms><DigestMethod Algorithm=\"http://www.w3.org/2001/04/xmlenc#sha512\" /><DigestValue>BjmcR9qAMVjIyDSmPpp9z29ET95nKZ+5OG1+tsX2FHCoAbG4ke02eBmrj04EAaErEKxR7z3OL1vX7GZhTQeXNA==</DigestValue></Reference></SignedInfo><SignatureValue>PRUEBAs3Vh7XjOpPasAskqXdrrRSazgqZcq0VoT9jLNmvibxuGWZ4wp2QKFrFANbku63Tg//DZFH7x6BJ4B6kv268gWg==</SignatureValue><KeyInfo><KeyName>22001088888800000093</KeyName><KeyValue><RSAKeyValue><Modulus>yxMvUucuS+s3aeWTFZvJrrFWIdes7kIDJmO7DA5DP+ZTapofNt37fgeIHlTUdAVvd/fDKhfiwNSh+vbrNbD58X3UEdQor3ngb6zpjrDjgYsedckPLv6fro4DO0NXLCdALFqhN8ARyX77kYBnvIj1fOSVp401Vc3urLUtiEm16Kle3tOyWhfjgFzdK3oAIXF8oeei/GburWbJnpP+NeGaHVE5bkxLCBp5757nKVonXwzpfpEGuBp204NGkI2/jyA2EH8wyRN4yUvzjT7IJYrHng23klRDlJoRYwa98QQPdQSTpcrlNu8nLhpQdI/zMTLoNF2NiBCkQNuAMacKhnvlVw==</Modulus><Exponent>AQAB</Exponent></RSAKeyValue></KeyValue></KeyInfo></Signature></Acuse>";
            hmRet.put("XML", resWS);
        } catch (Exception e) {
            log.error("Ocurrio un error al enviar la solicitud SOAP al Servidor: " + e.getMessage());
            throw new Exception("ERROR en Cancelacion CFDI: " + e);
        }
        return hmRet;
    }
    
    private static SOAPMessage timbradoCancelaSOAPRequest(String xmlUUIDCFDI, String userCFDI, String passCFDI, String serverURI) throws Exception {
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();

        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("example", serverURI);

        // SOAP Body: Se genera el elemento TimbrarFactura, que es la funcion a consumir del WebService
        SOAPBody soapBody = envelope.getBody();
        SOAPElement soapBodyElem = soapBody.addChildElement("CancelarFactura", "example");
        
        //Primer parametro de la funcion
        SOAPElement soapBodyElem1 = soapBodyElem.addChildElement("UUID", "example");
        soapBodyElem1.addTextNode(xmlUUIDCFDI);
        
        //Tercer parametro de la funcion
        SOAPElement soapBodyElem2 = soapBodyElem.addChildElement("USUARIO", "example");
        soapBodyElem2.addTextNode(userCFDI);
        
        //Cuarto parametro de la funcion
        SOAPElement soapBodyElem3 = soapBodyElem.addChildElement("PWD", "example");
        soapBodyElem3.addTextNode(passCFDI);

        //Se establecen los headers con el nombre de la funcion
        MimeHeaders headers = soapMessage.getMimeHeaders();
        headers.addHeader("SOAPAction", serverURI  + "CancelarFactura");

        soapMessage.saveChanges();

        return soapMessage;
    }
    
    public static long undoPaymentAdelantado(long paymentId, String userId, String tipo,HttpServletRequest request ) throws FileNotFoundException, 
                                                            SCAException, 
                                                            Exception {
        long lRes = 0;                                                         
        String sRet = "";
            Connection con = null;
            try {
                con = 
    DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                Date dNow = new Timestamp(System.currentTimeMillis());
                List lParams = new ArrayList();
                
                PaysDO payDO = new PaysDO();
                PaysDO payFilter = new PaysDO();
                payDO.setCfdiPrePaymentProcFlag(1);
                payFilter.setPayId(paymentId);
                PaysDAO.update(payDO,payFilter,con );
                
                //Cancela el folio con el SAT
                HisCanceledPaymentsDO cPaymentsCanDO = new HisCanceledPaymentsDO();
                HisInvoiceXMLDO doTmp1 = new HisInvoiceXMLDO();
                
                doTmp1.setPaymentId(paymentId);
               
                HisInvoiceXMLDO payment =(HisInvoiceXMLDO) HisInvoiceXMLDAO.select(doTmp1, null,con).get(0);
                //armo el nombre
                String oldName = payment.get("XML_NAME").toString();
                String newName = oldName.replaceAll(".xml","_C.xml");
                //actualizo nombre
                List params = new ArrayList();
                params.add(newName); 
                params.add(new Long(paymentId));
                int j = DataAccessObject.executeUpdate(UPDATE_NAME_PAYMENT_INVOICE, params, con, new ConnectorVO());
                log.debug("Nombre xml: " + j);
                cPaymentsCanDO.setCancellationUser(userId);
                cPaymentsCanDO.setCancellationDate(dNow);
                cPaymentsCanDO.setPaymentId(paymentId);
                cPaymentsCanDO.setPaymentType(tipo);
               
                HashMap hmCancelaCFDI = generateCancelledCFDIP(paymentId , con, tipo);
                if(((String)hmCancelaCFDI.get("CANCELADO")).equals("NO")){
                    String sMessage = "CFDIERROR Error al Cancelar el CFDI: ";
                        if( !((String)hmCancelaCFDI.get("ESTATUSUUID")).equals("") )
                            sMessage += hmCancelaCFDI.get("ESTATUSUUID");
                        else
                            sMessage += hmCancelaCFDI.get("XML");
                        throw new Exception(sMessage);
                }
                //TODO Se almacena el XML respuesta de cancelacion
                cPaymentsCanDO.setXmlResponse((String)hmCancelaCFDI.get("XML"));
                cPaymentsCanDO.setUUID(payment.getUuid());
                
                HisCanceledPaymentsDAO.insert(cPaymentsCanDO, con);

                   /* //si ocurre algun error en la cancelación, si no se concluyo, lanza mensaje siguiente.
                    catch (Exception e ) {
                        log.error(e.getMessage());
                        String sError = "El proceso de Cancelación se inició, pero quedó inconcluso <br><br>Favor de intentarlo nuevamente hasta finalizar el proceso<br><br>Si persiste el problema póngase en contacto con Sistemas<br><br>";
                        request.setAttribute("CancelUUID", sError);
                        throw new Exception(sError);   
                    }*/
                con.commit();
    /*
                    //TODO Crear XML de Respuesta
                    List lXML = new ArrayList();
                    XML obTmp = new XML(oldName);
                    obTmp.setNuevoNombre(newName);
                    
                    lXML.add(obTmp);
                    if(tipo.length() == 0){
                        tipo = ((HashMap)lvalidate.get(0)).get("CNOTE_ID") != null ? "cuenta" : "folio";
                    }
                    generateXML(dNow,tipo,lXML);
                    */
                   lRes = 1;
                con.commit();
            } catch (Exception e) {
                log.error(e.getMessage());
                    con.rollback();
                    lRes = 0;
                    throw e;
            
            } finally {
                try {
                    if (con != null)
                        con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
       return lRes;
    }
    
    private static final String GET_DIRECTORY_PATH_XML =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static String getDirectoryPathXml(Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.DIRECTORY_PATH_PAY));
        List lTmp = 
            DataAccessObject.select(GET_DIRECTORY_PATH_XML, lParams, con, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }
    
    public static String getGeneralParameterCFDI(String sNameGeneralParameter, Connection con)throws SQLException{
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(sNameGeneralParameter);
        for(Iterator it=DataAccessObject.select(GET_SERVICE_REPORTS_PATH, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            sRet = (String)((HashMap)it.next()).get("VALUE");
        }
        return sRet;
    }
    
    private static final String GET_SERVICE_REPORTS_PATH =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
    
    /***	Funcion Encode directa, para ver llamado a jar, ver EncodeMD5RSAOLD ***/
    
    public static String EncodeMD5RSA(String cadena_original, String clave_privada, String cert_publico, HashMap hmParamGen, Connection con)throws SQLException, FileNotFoundException, Exception{
        Process p;
        FileInputStream fin = null;
        String sRes = "";
        
        try {
        	fin = new FileInputStream(cert_publico);
        	sRes = GetSello.encodeSHA256(cadena_original, clave_privada, cert_publico, hmParamGen);
 
            if(sRes.startsWith("ERROR")){
                    throw new Exception(sRes.toString());
            }
        }catch (FileNotFoundException e){
                System.err.println ("Error: el archivo '" + cert_publico + "' no fue encontrado. ");
                //request.setAttribute("error", "Error: " + e.getMessage().trim());
                throw e;
        }catch(Exception e){
                //System.err.println("Error: problema fue encontrado durante la codificacion.");
                throw new Exception(e);    
        }
        finally {
            try {
                fin.close();
            }
            catch(Exception ex) {
                    throw new SQLException("Imposible Generar Sello Digital.");
            }
        }
        log.debug("Cadena Digerida " + sRes);
        return sRes;
    }
    public static String EncodeMD5RSAOLD(String cadena_original, String clave_privada, String cert_publico, HashMap hmParamGen, Connection con)throws SQLException, FileNotFoundException, Exception{
        Process p;
        FileInputStream fin = null;
        String sRes = "";
        
        try {
            fin = new FileInputStream (cert_publico);
             //Se obtiene la ruta del .jar GetSello.jar
             String sCommand = getGeneralParameterCFDI(Constants.JAVA_EXE_JAR_SELLO, con);//AQUI SERIA EL JAR GetSello regresa el sello digital.
             
             /*String sCadena = cadena_original.replaceAll(" ", "_esp_");
             //Se va formando la cadena con el comando que se ejecutara para
             sCommand += " "+ "\""+ sCadena +"\""+ " "+ "\""+ clave_privada +"\""+ " "+ "\""+ cert_publico+"\"";*/
              // función para reemplazar carácteres 
               String sCadena = ReplaceChar(cadena_original);
               
               
               //Se va formando la cadena con el comando que se ejecutara para
               sCommand += " "+  sCadena + " "+ clave_privada + " " + cert_publico;
             log.debug(sCommand);
             p = Runtime.getRuntime().exec(sCommand);                 
             //Funcion que mata el  proceso en un tiempo determinado(timeout)
             p.waitFor();
             
             BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
             String line = reader.readLine();
             sRes += line;
             while (line != null) {
                 line = reader.readLine();
                 if(line != null)
                     sRes += line;
             }
            if(sRes.startsWith("ERROR")){
                    throw new Exception(sRes.toString());
            }
            }catch (FileNotFoundException e)
            {
                System.err.println ("Error: el archivo '" + cert_publico + "' no fue encontrado. ");
                //request.setAttribute("error", "Error: " + e.getMessage().trim());
                throw e;
            } 
            catch(Exception e){
                //System.err.println("Error: problema fue encontrado durante la codificacion.");
                throw new Exception(e);
                
            }
            finally {
                try {
                    fin.close();
                }
                catch(Exception ex) {
                        throw new SQLException("Imposible Generar Sello Digital.");
                }
            }
            log.debug("Cadena Digerida " + sRes);
        return sRes;
    }
    
    /**
     * Función que reemplaza caracteres en la cadena original
    **/
    public static String ReplaceChar(String cadena_original) {
        String sCadena_Original = "";
        sCadena_Original = cadena_original;
        sCadena_Original = sCadena_Original.replaceAll(" ", "_esp_");
        sCadena_Original = sCadena_Original.replaceAll("&", "_amp_");
        sCadena_Original = sCadena_Original.replaceAll("Ä", "_ADIE_");
        sCadena_Original = sCadena_Original.replaceAll("ä", "_adie_");
        sCadena_Original = sCadena_Original.replaceAll("Ë", "_EDIE_");
        sCadena_Original = sCadena_Original.replaceAll("ë", "_edie_");
        sCadena_Original = sCadena_Original.replaceAll("Ï", "_IDIE_");
        sCadena_Original = sCadena_Original.replaceAll("ï", "_idie_");
        sCadena_Original = sCadena_Original.replaceAll("Ö", "_ODIE_");
        sCadena_Original = sCadena_Original.replaceAll("ö", "_odie_");
        sCadena_Original = sCadena_Original.replaceAll("Ü", "_UDIE_");
        sCadena_Original = sCadena_Original.replaceAll("ü", "_udie_");
        sCadena_Original = sCadena_Original.replaceAll("Ñ", "_ENE_");
        sCadena_Original = sCadena_Original.replaceAll("ñ", "_ene_");
        sCadena_Original = sCadena_Original.replaceAll("-", "_gui_");
        sCadena_Original = sCadena_Original.replaceAll("á", "_aacento_");
        sCadena_Original = sCadena_Original.replaceAll("Á", "_AACENTO_");
        sCadena_Original = sCadena_Original.replaceAll("é", "_eacento_");
        sCadena_Original = sCadena_Original.replaceAll("É", "_EACENTO_");
        sCadena_Original = sCadena_Original.replaceAll("í", "_iacento_");
        sCadena_Original = sCadena_Original.replaceAll("Í", "_IACENTO_");
        sCadena_Original = sCadena_Original.replaceAll("ó", "_oacento_");
        sCadena_Original = sCadena_Original.replaceAll("Ó", "_OACENTO_");
        sCadena_Original = sCadena_Original.replaceAll("ú", "_uacento_");
        sCadena_Original = sCadena_Original.replaceAll("Ú", "_UACENTO_");
        
        return sCadena_Original;
        
    }
    
    private static final String CFDI_CUENTA_PAGOS=
    "SELECT COUNT(P.PAYMENT_ID ) PAGOS\n" + 
    "FROM PAYMENTS P\n" + 
    "WHERE 1=1 \n" + 
    "AND P.CFDI_PAYMENT_PROC_FLAG = 0\n" + 
    "OR P.CFDI_PRE_PAYMENT_PROC_FLAG = 0";
    
    //Funcion que revisa si faltna pagos pendientes de timbrar o no
    public static boolean getHowMuchPayments() throws SQLException {
        List lParams = new ArrayList();
        try{
            List lTmp = 
            DataAccessObject.select(CFDI_CUENTA_PAGOS, lParams, null, new ConnectorVO());
            HashMap hmRow = (HashMap)lTmp.get(0);
            //double var = (Double)hmRow.get("PAGOS");
            if(((Double)hmRow.get("PAGOS")).doubleValue()>0) {
                return true;
            }
            else {
                return false;
            }
           
        } catch (SQLException e) {
             log.error(e.getMessage());
        }
        return false;
    }
    public static void createCBBPagos(long lNumProcess, String conString, String conUser, String conPass)throws Exception {
        Process p;
        String sRes = "Resultado: ";
        try{
            String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "pagos/";
            sRes += QRCode.createCBBPagos(String.valueOf(lNumProcess), sPathCBB, conString, conUser, conPass);

        }catch(Exception e){
            log.debug("ERROR: " + e.getMessage());   
                throw new Exception("Imposible generar los CBB: " + e.getMessage());
        }
        log.debug("FIN CBB: " + sRes);
        String strTmp = "";
        int inicio = sRes.indexOf("Resultado: CORRECTO");
        strTmp = sRes.substring(inicio);
        
        if(!"Resultado: CORRECTO".equals(strTmp))
            throw new Exception("Imposible generar los CBB: " + sRes); 
    }
    public static void createCBBPagosOLD(long lNumProcess, String conString, String conUser, String conPass)throws Exception {
        Process p;
        String sRes = "";
        try{
            String sCommand = ConstantsMngr.getGeneralParameter(Constants.JAVA_EXE_JAR_CBB);
            String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "pagos/";
            //El primer parametro es el tipo de CBB. Aqui es pagos
            sCommand +=" " + "Pagos" + " " + lNumProcess + " " + sPathCBB;
            sCommand += " " + conString + " " + conUser + " " + conPass;
            //String sComand = "java -jar C://sigg/cbb/createQRTest.jar 13 1 201310 /sigg/cbb/";
            //String sComand = "java -version";
            p = Runtime.getRuntime().exec(sCommand);
            p.waitFor();
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = reader.readLine();
            sRes += line;
            while (line != null) {
                line = reader.readLine();
                if(line != null)
                    sRes += line;
            }
        }catch(Exception e){
            log.debug("ERROR: " + e.getMessage());   
                throw new Exception("Imposible generar los CBB: " + e.getMessage());
        }
        log.debug("FIN CBB: " + sRes);
        String strTmp = "";
        int inicio = sRes.indexOf("Resultado: CORRECTO");
        strTmp = sRes.substring(inicio);
        
        if(!"Resultado: CORRECTO".equals(strTmp))
            throw new Exception("Imposible generar los CBB: " + sRes); 
    }
    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";
    
    public static String printPagos(long paymentId,String user, 
                                  Connection con) throws SQLException {
         long seq;
         String sTmp = "";

         sTmp = "USER_ID=" + user + "&P_NOTA=" + paymentId;
         List lParam = new ArrayList();
         try {
             seq = getReportsSeq(con);
             lParam.add(new Long(seq));
             lParam.add(new String(sTmp));
             DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, new ConnectorVO());
             
         } catch (SQLException e) {
             throw e;
         }
         return Long.toString(seq);
    }
    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";
        
    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, con, new ConnectorVO()).get(0)).get("VAL"))).longValue();
    }
    
    public static void GeneraPDF(List lTimbrados,String user,Connection con)throws Exception {
       
        for(int i=0;i<lTimbrados.size();i++){
            
            try{
                PaysVO doTmp = (PaysVO)lTimbrados.get(i);
                String sTmp = printPagos(doTmp.getPayId(), user, con);
                long rdtId = Long.parseLong(sTmp);
                String pTmp = getReportsPath(con);
                String sPrefixname = getPrefixname(con);
                String sDebusr = getDebuusr(con);
                //String sDistribute=getDsitribution(con);
                String pdfName = "";
                ActionForward afRet = null;
                String sRep = "";
                
                Date dNow = new Timestamp(System.currentTimeMillis());
                
                String sAnio= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(0,4);
                String sMes= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(4);
                String sDia= Constants.HSBC_DATE_DAY.format(dNow);
                
                pTmp += 
                        sAnio+"/"+sMes+"/"+sDia+"/";
                File directorio = new File(pTmp);
                directorio.mkdir();
                    
                //Validamos si viene de una pago normal o de un pago Anticipado.
                if(doTmp.getPaymentBalanceType().equals(Constants.PAYMENT_BALANCE_NORMAL)) {
                    sRep = "_COMPROBANTE_PAGO_CFDI.rdf";
                    pdfName = pTmp+"P"+StringUtil.lPad("000000",Long.toString(doTmp.getPayId()));
                }else{
                    sRep = "_COMPROBANTE_PAGO_ANTICIPADO_CFDI.rdf";
                    pdfName = pTmp+"PANT"+StringUtil.lPad("000000",Long.toString(doTmp.getPayId()));
                }
                 //ReportCaller rc = new ReportCaller(sRep, "FILE",pTmp+"PAGO_" + cccPeriod + "_" + subsistema + "_" + sector + ".pdf", "PDF", prefixname, debusr, "", "YES");
                 ReportCaller rc = new ReportCaller(sRep, "FILE", pdfName+".pdf", "PDF", sPrefixname, sDebusr, "", "YES");
                 afRet = rc.runReport(rdtId);
                 String s = afRet.getPath();
                 executeRep(s);
                 
            }catch (SQLException e) {
                log.debug("Ocurrió un error al generar PDF: " + e.getMessage());
                throw new SCAException(e);
            }
        }
          
    }
    
    public static void executeRep(String sURL) throws IOException {
        StringBuffer sbRet = new StringBuffer("");
        try {
            HttpURLConnection hucTmp = 
                (HttpURLConnection)new URL(sURL).openConnection();
            hucTmp.setRequestMethod("GET");
            hucTmp.connect();
            BufferedReader brIn = 
                new BufferedReader(new InputStreamReader(hucTmp.getInputStream()));
            String sTmp;
            if (hucTmp.getResponseCode() == HttpURLConnection.HTTP_OK)
                while ((sTmp = brIn.readLine()) != null)
                    sbRet.append(sTmp);
            hucTmp.disconnect();
            
        } catch (IOException e) {
            throw e;
        }
    }
    private static final String GET_DEBUSR = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'DBUSR_REPORTS'";

    public static String getDebuusr(Connection con) throws SQLException {
        return ((String)(((HashMap)DataAccessObject.select(GET_DEBUSR, con, 
                                                           new ConnectorVO()).get(0)).get("VALUE")));

    }
    private static final String GET_PREFIXNAME = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'REP_PREFIX_NAME'";

    public static String getPrefixname(Connection con) throws SQLException {

        return ((String)(((HashMap)DataAccessObject.select(GET_PREFIXNAME, con, 
                                                           new ConnectorVO()).get(0)).get("VALUE")));

    }
    private static String getDsitribution(Connection con) throws SQLException {
        List lTmp=getParameters(Constants.DISTRIBUTION_XML_PAY, con);
        HashMap valueRaw = (HashMap)lTmp.iterator().next();
        return valueRaw.get("VALUE").toString();
    }
    
    private static final String GET_REPORTS_PATH = 
        "SELECT  VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'DIRECTORY_PATH_PAY' ";

    public static String getReportsPath(Connection con) throws SQLException {
        return ((String)(((HashMap)DataAccessObject.select(GET_REPORTS_PATH, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VALUE"))).toString();
    }
    /*private static final String GET_PAYMENTS_TO_PDF = 
         "  SELECT HPX.PAYMENT_ID, 'NORMAL' PAYMENT_TYPE_A FROM HIS_PAYMENTS_X_XML  HPX\n" + 
         "  WHERE 1=1\n" + 
         "  AND HPX.PROCESS_PAYMENT_NUM = ?\n" + 
         "  UNION ALL\n" + 
         "  SELECT HXML.PAYMENT_ID,'ADELANTADO' PAYMENT_TYPE_A  FROM HIS_INVOICE_X_XML  HXML\n" + 
         "  WHERE 1=1\n" + 
         "  AND HXML.PROCESS_PAYMENT_NUM = ?";
         
    public static List getPaymentsToPDF(long lNumProccess) throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(lNumProccess));
        lParams.add(new Long(lNumProccess));
        
        for(Iterator it = DataAccessObject.select(GET_PAYMENTS_TO_PDF, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); ){
            lRet.add(PaysVO.buildFromDO((HashMap)it.next()));
        }
        return lRet;
    }*/
}



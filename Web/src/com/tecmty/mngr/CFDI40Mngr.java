package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.CfdiConfServiceDO;
import com.tecmty.db.bean.CfdiControlStatusDO;
import com.tecmty.db.bean.CfdiLogErrorDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisInvoiceCanceledVO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.HisInvoiceVO;
import com.tecmty.db.bean.HisInvoiceXMLDO;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.db.bean.RelationShipUuidDO;
import com.tecmty.db.bean.SaveXmlInvoiceDO;
import com.tecmty.db.dao.CfdiControlStatusDAO;
import com.tecmty.db.dao.CfdiLogErrorDAO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.db.dao.RelationShipUUIDDAO;
import com.tecmty.db.dao.SaveXmlInvoiceDAO;
import com.tecmty.util.ReportCaller;
import com.tecmty.util.GenerateDigitalSeal;
import com.tecmty.util.XML;
import com.tecmty.util.XmlDSG;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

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


public class CFDI40Mngr {

    public CFDI40Mngr() {
    }
    private static Log log = LogFactory.getLog(CFDI40Mngr.class);
    
    public static HashMap generateCFDI(List hInvoiceRegs,long lNumberProcess, Date dNow, String user, String sRelacionSustitucion, String sUUIDRel, Connection conGlobal) throws SQLException, FileNotFoundException, SCAException, Exception{
        HashMap hmRet = new HashMap();
        List lXML = new ArrayList();
        String sInterrumpido = "NO";
        
        if(hInvoiceRegs.isEmpty()){
            hmRet.put("timbrados", new Long(0));
            hmRet.put("errores",new Long(0));
            hmRet.put("erroresConsecutivos",new Long(0));
            hmRet.put("interrumpido", sInterrumpido);
            return hmRet;
        }
        
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
        List lParametrosGenerales = new ArrayList();
        //Obtiene el primer dato a facturar para obtener el subsistema-sector
        HisInvoiceDO doBase = (HisInvoiceDO)hInvoiceRegs.get(0);
        //Obtiene los parametros generales para usar en la factura
        lParametrosGenerales = getParametrosFacturaSubSecCFDI(doBase.getSubId(), doBase.getSecId(), null);
        //Obtiene datos de servicio de timbrado
        CfdiConfServiceDO doWSService = null;
        if(!lParametrosGenerales.isEmpty())
            doWSService = (CfdiConfServiceDO)CfdiConfServiceDO.buildFromDO((HashMap)lParametrosGenerales.get(0));
        //Obtiene la informacion de los folios que puede utilizar
        List lFoliosSAT = GeneracionFacturacionMngr.getFoliosFE(doBase.getSubId(), doBase.getSecId());
        //Numero de intentos con respuesta de TimeOut del WebService Timbrado CFDI para interrumpir el proceso del timbrado de la ruta
        long lAttemptsTimeOut = getAttemptsTimeOut(Constants.WS_CFDI_ATTEMPTS, null);
        int lFolioIndex = 0;
        
        HashMap hmParamGen = new HashMap();
        hmParamGen = (HashMap)lParametrosGenerales.iterator().next();
        long cErrors = 0, cErrorConsec = 0, timbrados = 0;
        String xmlIdError = "";
        for(int i=0;i<hInvoiceRegs.size();i++){
            log.debug("-- ************  INICIA NUEVA ITERACION ************  --");
            String[] res= new String[2];
            String errorTimbrado = "";
            String xmlInvalido = "";
            xmlIdError = "";
            
            Connection con = null;
            HisInvoiceVO voInvoiceTmp = (HisInvoiceVO)hInvoiceRegs.get(i);
            HisInvoiceDO doTmp = (HisInvoiceDO)hInvoiceRegs.get(i);
            log.debug("-- ************  CUENTA " + doTmp.getAccId() + " ************  -- ");
            String sXmlID = "";
            try {
                con = 
                conGlobal != null ? conGlobal :DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            
                //El folio SAT será el invoice_id
                long seqFolioSAT = doTmp.getInvoiceId();
                
                String xmlComprobante1 = "";
                String xmlComprobante2 = "";
                String xmlRelacionados = "";
                String xmlEmisor = "";
                String xmlReceptor = "";
                String xmlConceptos = "";
                String xmlImpuestos = "";
                String xml = "";
                String cadenaOriginal="";
                String cadenaComprobante="";
                String cadenaRelacionados = "";
                String cadenaEmisor ="";
                String cadenaReceptor = "";
                String cadenaConceptos="";
                String cadenaImpuestos="";
                String sDigitalSeal="";
                String sUUID_MAIN = "";
                String sSeqFolioSAT = "";
                FacturacionVO voHeaderFooter = new FacturacionVO();
                List lHeaderFooter = new ArrayList();
                CfdSeriesFoliosDO doSerie = null;
                List lBody = new ArrayList();
                //List lUUID = new ArrayList();
                double TotalTmp = 0.00;
                double TotalTax = 0.00;
                double SubTotal = 0.00;
                String  Total = "", sSubtotal = "";
                List lPayApplyUUID = new ArrayList();
                List lUUIDRel = new ArrayList();
                
                if(voInvoiceTmp.getUUID() == null || voInvoiceTmp.getUUID().equals("")){
                
                    lHeaderFooter = getDatosHeaderFooter(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),con);
                    if(lHeaderFooter.size()>0)
                        voHeaderFooter = (FacturacionVO)lHeaderFooter.get(0);
                    
                    //Añade al voHeaderFooter los datos necesarios de la serie en uso
                    doSerie = (CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex);
                    voHeaderFooter.setNumberCertificate( doSerie.getNumberCertificate() );
                    voHeaderFooter.setSerieName( doSerie.getSerieName() );
                    voHeaderFooter.setSerieNumAnioAprobacion( doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
                    String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath() );
                    //String PercTaxes = voHeaderFooter.getPercTaxes();
                    sSeqFolioSAT = String.valueOf(seqFolioSAT);
                    
                    
                    //Generar Nodo Relacionados en la Factura... Consultar UUID Relacionados y crear nodo y agregarlo al xml.
                    lPayApplyUUID = getPayApplyUUID(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),con);
                    
                    log.info("-- SE COMIENZA A FORMATEAR EL XML DE FACTURA --");
                    if(lPayApplyUUID.size()>0){
                            xmlRelacionados = getXMLRelacionadosNode(lPayApplyUUID, Constants.CFDI_TIPO_RELACION_APLICACION_EGRESO);
                            cadenaRelacionados = getCadenaOriginalRelacionadosString(lPayApplyUUID, Constants.CFDI_TIPO_RELACION_APLICACION_EGRESO);
                    }
                    
                    if(sRelacionSustitucion != null && sRelacionSustitucion.equals(Constants.CFDI_TIPO_SUSTITUCION_CFDI_PREVIOS) && sUUIDRel != null){
                        lUUIDRel = new ArrayList();
                        lUUIDRel.add(sUUIDRel);
                    
                        xmlRelacionados += getXMLRelacionadosNodeSustitucion(lUUIDRel, Constants.CFDI_TIPO_SUSTITUCION_CFDI_PREVIOS);
                        cadenaRelacionados += getCadenaOriginalRelacionadosSustitucionString(lUUIDRel, Constants.CFDI_TIPO_SUSTITUCION_CFDI_PREVIOS);
                    }
                    
                    //Obtiene los datos necesarios del Body
                    lBody = getDatosBody(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),con);
                    //Iteración para sacar el Total Final = SubTotal + Impuestos y se envia como parámetro.   
                    for(Iterator it = lBody.iterator(); it.hasNext();){
                        FacturacionVO voTmpTotal = new FacturacionVO();
                        voTmpTotal = (FacturacionVO)it.next();
                        TotalTax += Double.parseDouble(voTmpTotal.getTaxes());
                        SubTotal += Double.parseDouble(voTmpTotal.getMovSubTotal());
                        TotalTmp = TotalTax + SubTotal;
                        Total = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(TotalTmp));
                        sSubtotal = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(SubTotal));
                    }
                    
                    xmlComprobante1 = getXMLComprobanteNode(voHeaderFooter,formatoFecha,String.valueOf(seqFolioSAT), cerString);
                    xmlComprobante2 = getXMLComprobante2Node(voHeaderFooter,hmParamGen, "I", sSubtotal, Total, Constants.FORMA_PAGO_POR_DEFINIR);
                    xmlEmisor = getXMLEmisorNode(hmParamGen);
                    xmlReceptor = getXMLReceptorNode(voHeaderFooter,hmParamGen);
                    xmlConceptos= getXMLConceptosNode(lBody);
                    xmlImpuestos = getXMLImpuestosNode(lBody);
                    cadenaComprobante = getCadenaOriginalComprobanteString(voHeaderFooter,formatoFecha,hmParamGen,"I",String.valueOf(doTmp.getInvoiceId()),sSubtotal, Total, Constants.FORMA_PAGO_POR_DEFINIR);
                    cadenaEmisor = getCadenaOriginalEmisorString(hmParamGen);
                    cadenaReceptor = getCadenaOriginalReceptorString(voHeaderFooter, hmParamGen);
                    cadenaConceptos = getCadenaOriginalConceptosString(lBody);
                    cadenaImpuestos = getCadenaOriginalImpuestosString(lBody);
                    cadenaOriginal = cadenaComprobante+cadenaRelacionados+cadenaEmisor+cadenaReceptor+cadenaConceptos+cadenaImpuestos; 
                    log.info("CADENA ORIGINAL:\n" + cadenaOriginal);
                    log.info("-- SE OBTIENE EL SELLO DIGITAL --");
                    sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
                    
                    //Guarda Xml y datos de facturación de la factura que se consultan en el JAR TimbrarCFDI.jar para realizar el timbrado.
                    SaveXmlInvoice( doTmp.getAccId(), doTmp.getPeriod(), 0L, voHeaderFooter.getSerieName()+sSeqFolioSAT,xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlRelacionados+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, cadenaOriginal, doWSService.getInsysId(),user, dNow, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer(), con);
                    
                    Date dIni = new Timestamp(System.currentTimeMillis());
                    HashMap hmTimbrado = timbrarCFDI(xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlRelacionados+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, voHeaderFooter.getSerieName()+sSeqFolioSAT,doWSService.getInsysId());
                    Date dFin = new Timestamp(System.currentTimeMillis());
                    log.debug("*** Tiempo timbrado ****");
                    log.debug("Inicio: " + Constants.REPORTS_FORMAT.format(dIni));
                    log.debug("Fin   : " + Constants.REPORTS_FORMAT.format(dFin));
                    
                    sXmlID = voHeaderFooter.getSerieName()+sSeqFolioSAT;
                    
                    
                    //HashMap hmTimbrado = timbrarCFDI(res2[1], voHeaderFooter.getSerieName()+seqFolioSAT, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer());
                    xml = (String)hmTimbrado.get("XML");
                    if(xml == null || !xml.startsWith("<?xml version=")){
                        xmlIdError = voHeaderFooter.getSerieName()+sSeqFolioSAT;
                        errorTimbrado = xml;
                        xmlInvalido = (String)hmTimbrado.get("xmlInvalido");
                        throw new Exception("Error en el Timbrado CFDI");
                    }
                    
                    //Eliminamos registro de SAVE_XML_INVOICE después del timbrado.
                    SaveXmlInvoiceDO doDel = new SaveXmlInvoiceDO();
                    doDel.setXmlId(voHeaderFooter.getSerieName()+sSeqFolioSAT);
                    doDel.setInsysId(doWSService.getInsysId());
                    SaveXmlInvoiceDAO.delete(doDel, con);
                    
                    //Eliminamos registro de SAVE_XML_INVOICE después del timbrado.
                    /*SaveXmlInvoiceDO doDel = new SaveXmlInvoiceDO();
                    doDel.setXmlId(voHeaderFooter.getSerieName()+seqFolioSAT);
                    doDel.setInsysId(doWSService.getInsysId());
                    SaveXmlInvoiceDAO.delete(doDel, con);*/
                    //log.debug("xml->"+xml+"<-");
                    //log.debug("cadenaOriginal->"+cadenaOriginal+"<-");
                    
                    hmTimbrado.put("LUGAR_EMISION", hmParamGen.get(Constants.UBICACION_FACTURA ).toString());
                    hmTimbrado.put("FECHAHORA_EMISION", formatoFecha);
                    String sMontoTotal = Constants.CURRENCY_FORMAT_SAT.format(Double.parseDouble(Total));
                    //String sMetodoDePago = CFDI2013Mngr.getMetodoPago(voHeFo);
                    String sMetodoDePago = Constants.MetodoPago;
                    String sFormaPago = Constants.FORMA_PAGO_POR_DEFINIR;
                    res = GeneracionFacturacionMngr.executeXmlInvoiceSubSecCFDI33(doTmp.getInvoiceId(),hmTimbrado,cadenaOriginal,sDigitalSeal,lNumberProcess,con,doTmp.getAccId(),doTmp.getPeriod(),seqFolioSAT,doSerie.getSerieTransactionId(),hmParamGen, sMontoTotal, sMetodoDePago,sFormaPago,"I");
                    if(!"1".equals(res[0]))
                        throw new SQLException(res[0]);
                    
                    if (conGlobal == null)
                        con.commit();
                    
                    timbrados++;
                    cErrorConsec = 0;
                    
                    lXML.add(new XML(res[1],xml));
                    
                    sUUID_MAIN = hmTimbrado.get("UUID").toString();
                    if(lPayApplyUUID.size() > 0 ){
                        for (int lu=0;lu<lPayApplyUUID.size();lu++) {
                            FacturacionVO voTmp = (FacturacionVO)lPayApplyUUID.get(lu);
                            //HashMap hmCFDIEgreso=new HashMap();
                             //Obtener el UUID de timbre y éste sera el UUID MAIN
                             String MainUUID = sUUID_MAIN;
                             //Inserción en tabla de UUID Relacionados.
                             //Se generan por defaul con bandera de procesamiento 0 (Default en BD)
                             RelationShipUuidDO doRUUID = null;
                             doRUUID = new RelationShipUuidDO();
                             doRUUID.setMainUUID(MainUUID);
                             doRUUID.setTypeMainUUID("I");
                             doRUUID.setTypeRelatedUUID("I");
                             doRUUID.setRelatedUUID(voTmp.getUUID());
                             doRUUID.setTypeRelation(Constants.CFDI_TIPO_RELACION_APLICACION_EGRESO);
                             doRUUID.setCancelledFlag(0);
                             doRUUID.setCreatedUser(user);
                             doRUUID.setCreatedDatetime(dNow);
                             doRUUID.setLastUpUser(user);
                             doRUUID.setLastUpDatetime(dNow);
                             doRUUID.setcNoteId("");
                             doRUUID.setInvoiceId(String.valueOf(doTmp.getInvoiceId()));
                             RelationShipUUIDDAO.insert(doRUUID, con);
                        }
                    }
                    
                    //Insert en la tabla de relacion de CFDI Sustitutos
                    if(lUUIDRel.size() > 0 ){
                        for (int lu=0;lu<lUUIDRel.size();lu++) {
                            //Obtener el UUID de timbre y éste sera el UUID MAIN
                            String MainUUID = sUUID_MAIN;
                            //Inserción en tabla de UUID Relacionados.
                            //Se generan por defaul con bandera de procesamiento 0 (Default en BD)
                            RelationShipUuidDO doRUUID = null;
                            doRUUID = new RelationShipUuidDO();
                            doRUUID.setMainUUID(MainUUID);
                            doRUUID.setTypeMainUUID("I");
                            doRUUID.setTypeRelatedUUID("I");
                            doRUUID.setRelatedUUID((String)lUUIDRel.get(lu));
                            doRUUID.setTypeRelation(Constants.CFDI_TIPO_SUSTITUCION_CFDI_PREVIOS);
                            doRUUID.setCancelledFlag(0);
                            doRUUID.setCreatedUser(user);
                            doRUUID.setCreatedDatetime(dNow);
                            doRUUID.setLastUpUser(user);
                            doRUUID.setLastUpDatetime(dNow);
                            doRUUID.setcNoteId("");
                            doRUUID.setInvoiceId(String.valueOf(doTmp.getInvoiceId()));
                            //Se marca como relación procesada, ya que en un paso posterior se asegura que se procesará la cancelación con relación
                            doRUUID.setProcInvoiceFlag(1L); 
                            RelationShipUUIDDAO.insert(doRUUID, con);
                        }
                    }
                    
                    con.commit();
                    
                }else{
                    sUUID_MAIN = voInvoiceTmp.getUUID();//Recupera el UUID de la factura , Si esta ya fue timbrada.
                    
                    //Obtiene lista de pagos relacionados con la factura que aún no estan procesados.
                    lPayApplyUUID = getPayApplyNotExistUUID(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),sUUID_MAIN,con);
                    
                    //Solo si lPayApplyUUID > 0, Entonces se realiza la consulta del lHeaderFooter y los datos de Folio.
                    if(lPayApplyUUID.size() >0){
                        doSerie = (CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex);
                        sSeqFolioSAT = String.valueOf(seqFolioSAT);
                        lHeaderFooter = getDatosHeaderFooter(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),con);
                        if(lHeaderFooter.size()>0)
                            voHeaderFooter = (FacturacionVO)lHeaderFooter.get(0);
                    }
                    
                }
                
                
                if(lPayApplyUUID.size()>0){
                    //Obtener de la tabla relacionados (factura - pagos) todos los que tengan bandera 1 (los anteriormente timbrados)
                    List lRelationsTimbrados = getRelatedUUID(sUUID_MAIN, con); //resultadoDeConsulta;
                    
                    //Itera la lista de UUID de pagos aplicados a nuevos saldos
                    for (int lu=0; lu<lPayApplyUUID.size(); lu++) {
                        FacturacionVO voTmp = (FacturacionVO)lPayApplyUUID.get(lu);
                        HashMap hmCFDIEgreso=new HashMap();
                        //Obtener el UUID de timbre y éste sera el UUID MAIN
                        if(lRelationsTimbrados.size() > 0){
                            boolean isTimbrado = false;
                            
                            //Itera la lista de pagos relacionadops que ya fueron procesados
                            for(Iterator it = lRelationsTimbrados.iterator(); it.hasNext();){ 
                                HashMap hmTimbrados = (HashMap)it.next();
                                //En caso de que el elemento de la lista de pagos ya este en la lista de relacionados con bandera procesada
                                //significa que ya no debe generar el egreso de anticipo
                                if(voTmp.getUUID().equals(hmTimbrados.get("RELATED_UUID"))){
                                    isTimbrado = true;
                                    break;
                                }
                            }
                            if(isTimbrado){
                                continue;
                            }
                        }
                        
                        //Si no se encontro el pago dentro de la lista de relacionados procesados, se realiza el timbrado de egreso
                        
                        log.info("-------------- COMIENZA NOTA DE CREDITO POR APLICACIÓN DE ANTICIPO ----------------------");
                        //aqui se hara le generacion de XML y timbrado de Egreso para Aplicación de anticipos.
                        hmCFDIEgreso= generateEgresoCFDI(sUUID_MAIN,doTmp,voTmp, voHeaderFooter,sSeqFolioSAT,lHeaderFooter, lBody, formatoFecha, hmParamGen,lNumberProcess, doSerie,doTmp.getInvoiceId(), dNow ,user, lu,con);
                        if(hmCFDIEgreso.get("error")!=null){
                            xmlIdError = doSerie.getSerieName()+"_CN"+"_"+lu;
                            timbrados--;
                            throw new Exception("ERROR CFDI-Generación de Aplicación de Anticipo:" + " " + hmCFDIEgreso.get("error").toString());
                        }
                        if(hmCFDIEgreso.get("timbrados")!=null){
                            long timbradosInv = ((Long)hmCFDIEgreso.get("timbrados")).longValue();
                            if(timbradosInv <= 0L){ //Significa que no se timbro el XML
                                xmlIdError = doSerie.getSerieName()+"_CN"+"_"+lu;
                                throw new SQLException("ERROR CFDI: Imposible realizar el timbrado ERROR CFDI (Aplicación de Anticipo)");
                            }
                        }else{
                            throw new Exception("ERROR CFDI: Imposible realizar el timbrado CFDI (Aplicación de Anticipo)");
                        }
                        //Eliminamos registro de SAVE_XML_INVOICE después del timbrado.
                         /*SaveXmlInvoiceDO doDel = new SaveXmlInvoiceDO();
                         doDel.setXmlId(voHeaderFooter.getSerieName()+seqFolioSAT);
                         doDel.setInsysId(doWSService.getInsysId());
                         SaveXmlInvoiceDAO.delete(doDel, con);*/
                        
                        //REALIZA UPDATE AL RELACIONADO
                         List lParamsProcInvoiceFlag = new ArrayList();
                         lParamsProcInvoiceFlag.add(new Long(Constants.PROC_INVOICE_FLAG));
                         lParamsProcInvoiceFlag.add(user);
                         lParamsProcInvoiceFlag.add(dNow);
                         lParamsProcInvoiceFlag.add(sUUID_MAIN);//MAIN
                         lParamsProcInvoiceFlag.add(voTmp.getUUID());//RELATED
                         DataAccessObject.executeUpdate(UPDATE_RELATIONSHIP_UUID_PROC_FLAG, lParamsProcInvoiceFlag, con,
                                                             new ConnectorVO());
                        con.commit(); //Se realiza commit inmediatamente despues de la aceptacion de timbrado
                        log.debug("-------------------TERMINA NOTA DE CREDITO POR APLICACIÓN DE ANTICIPO---------------------");
                        
                        
                        log.info("-------------- COMIENZA GENERACIÓN DE CBB Y PDF - NOTA DE CREDITO POR APLICACIÓN DE ANTICIPO ----------------------");
                        long CnoteId = ((Long)hmCFDIEgreso.get("CnoteId")).longValue();
                        String sXmlName = ((String)hmCFDIEgreso.get("xmlName")).toString();
                        
                        
                        List lGeneralParameters = new ArrayList();
                        
                        lGeneralParameters = getGeneralParameters(null);
                        String sPathFac;
                        String sPrefixName;
                        String sDbUser;
                        
                        HashMap hmRow = (HashMap)lGeneralParameters.get(0);
                        sDbUser=(String)(hmRow).get("VALUE");
                        HashMap hmRow1 = (HashMap)lGeneralParameters.get(1);
                        sPathFac=(String)(hmRow1).get("VALUE");
                        HashMap hmRow2 = (HashMap)lGeneralParameters.get(2);
                        sPrefixName=(String)(hmRow2).get("VALUE");
                        
                        if(CnoteId >0){
                            //Generación de CBB de Nota de Crédito por Aplicación de Anticipo.
                            createCBBCnoteXAnticipo(CnoteId,doTmp.getPeriod(),Constants.URL_STR, Constants.DO_SCHEMA, Constants.PASSWORD);
                            //Generación de PDF de Nota de Crédito por Aplicación de Anticipo.
                            GeneraPDFCnoteXAnticipo(CnoteId,sDbUser,sPathFac,sPrefixName,user,doTmp,sXmlName,null);
                            log.debug("-------------------TERMINA GENERACIÓN DE CBB Y PDF - NOTA DE CREDITO POR APLICACIÓN DE ANTICIPO---------------------");
                        }
                        
                    }
                }
            }
            catch(Exception e){
                log.debug("-- Inicio de acciones en catch --");
                if (conGlobal == null)
                    con.rollback();
                //Eliminamos registro de SAVE_XML_INVOICE después del timbrado.
                /*SaveXmlInvoiceDO doDel = new SaveXmlInvoiceDO();
                doDel.setXmlId(sXmlID);
                doDel.setInsysId(doWSService.getInsysId());
                SaveXmlInvoiceDAO.delete(doDel, null); 
                con.commit();*/
                cErrors++;
                
                //timbrados--;
                //Se guarda en bitacora de errores.
                CfdiLogErrorDO doError = new CfdiLogErrorDO();
                doError.setProcessInvoiceNum(lNumberProcess);
                doError.setAccId(doTmp.getAccId());
                doError.setFolId(0L);
                doError.setCccPeriod(doTmp.getPeriod());
                doError.setErrorDate(dNow);
                if(errorTimbrado == null || errorTimbrado.equals(""))
                    errorTimbrado = e.getMessage();
                doError.setErrorMessage(errorTimbrado);
                doError.setXmlId(xmlIdError);
                CfdiLogErrorDAO.insert(doError, null);
                
                //Insersión de XML inválido en nueva tabla
                //xmlInvalido;
                
                //En caso de ser de tipo timeout usar el contador
                if(errorTimbrado.indexOf("911") != -1)
                    cErrorConsec++;
                
                hmRet.put("ultimoError", errorTimbrado);
                hmRet.put("lastXMLIDError", xmlIdError);
                
                if(cErrorConsec == lAttemptsTimeOut){
                    log.error("Se interrumpio el proceso de timbrado. " + cErrorConsec + " timbrados fallidos consecutivamente.");
                    sInterrumpido = "SI";
                    break;
                }
                log.debug("-- Fin de acciones en catch --");
            } finally {
                if (conGlobal == null && con != null)
                    con.close();
            }
            log.debug("-- ************  FIN DE ITERACION ************  --");
        }
        if(lXML.size() > 0){
            hmRet.put("listaXML",lXML);
        }
        hmRet.put("timbrados", new Long(timbrados));
        hmRet.put("errores",new Long(cErrors));
        hmRet.put("erroresConsecutivos",new Long(cErrorConsec));
        hmRet.put("interrumpido", sInterrumpido);
        return hmRet;
    }
    
    private static final String UPDATE_RELATIONSHIP_UUID_PROC_FLAG=
        "UPDATE RELATIONSHIP_UUID SET PROC_INVOICE_FLAG = ?, LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ? WHERE MAIN_UUID =? AND RELATED_UUID = ?";
    
    public static HashMap generateCancelledCFDI(long id, Connection conGlobal,String tipo) throws SQLException, FileNotFoundException, SCAException, Exception{
        HashMap hmRet = new HashMap();
        String cancelado = "NO";
        String estatusUUID = "";
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
        //Obtiene los parametros generales para usar en la factura
        HashMap hmCFDI = getInvoiceCFDI(id, conGlobal,tipo);
        //Obtiene datos de servicio de timbrado
        CfdiConfServiceDO doWSService = null;
        HisInvoiceXMLDO doXML = null;
        CfdSeriesFoliosDO doCFD = null;
        InvoiceSystemDO doInsys = null;
        if(!hmCFDI.isEmpty()){
            doWSService = (CfdiConfServiceDO)CfdiConfServiceDO.buildFromDO(hmCFDI);
            doXML = (HisInvoiceXMLDO)HisInvoiceXMLDO.buildFromDO(hmCFDI);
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
    
    public static List getDatosHeaderFooter(long invoiceId, long accId, String cccPeriod,Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        
        //INICIA IVA
        
         lParams.add(new String(cccPeriod));  
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
         lParams.add(new Long (Constants.SISTEMA_EMPRESA));
         
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long(Constants.SISTEMA_EMPRESA ));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        
        //TERMINA IVA
        
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        
        //INICIA SUBTOTAL
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
         lParams.add(new Long (Constants.SISTEMA_EMPRESA));
         
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long (Constants.SISTEMA_EMPRESA));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        //TERMINA SUBTOTAL
        
        //TOTAL
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
         lParams.add(new Long (Constants.SISTEMA_EMPRESA));
         
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long (Constants.SISTEMA_EMPRESA));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
         lParams.add(new Long(invoiceId));
         lParams.add(new Long (Constants.SISTEMA_EMPRESA));
         
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CONG_REZAGO));//19000
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(Constants.ADEUDO_ANTERIOR));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         lParams.add(new String(cccPeriod));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(invoiceId));
         lParams.add(new Long (Constants.SISTEMA_EMPRESA));
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        
        log.debug("-- EJECUCION DE QUERY QUE OBTIENE DATOS DE HEADER Y FOOTER --");
        List lTmp = DataAccessObject.select(GET_DATOS_HEADER_FOOTER, lParams, conGlobal, new ConnectorVO(), false);
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return new ArrayList();
    }
    
    private static final String GET_DATOS_HEADER_FOOTER = 
    /* COMIENZA QUERY FACTURACION QUE NO CONSIDERA ADEUDOS ANTERIORES, NI PARCIALIDADES, NI SALDOS A FAVOR */
    
     "        WITH TAX AS\n" + 
     "        (\n" + 
     "              SELECT 1 REG,   TRIM(TO_CHAR(SUM(NVL(TAXES,0)),'99999990.00')) TAXES, TRIM(TO_CHAR(ROUND((NVL(PERC_TAXES,0)),2),'99999990.00')) PERC_TAXES  FROM \n" + 
     "              (                                                \n" + 
     "                  (   \n" + 
     "                      SELECT SUM(NVL(TAXES,0)) TAXES, NVL(PERC_TAXES,0) PERC_TAXES FROM \n" + 
     "                      ( \n" + 
     "                          SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES,\n" + 
     "                          M.MOV_PERCENT_TAX1 +  M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES \n" + 
     "                          FROM HIS_MOVEMENTS M \n" + 
     "                          INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
     "                          INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)  \n" + 
     "                          WHERE INVOICE_PERIOD = ? \n" + 
     "                          AND M.ACC_ID = ? \n" + 
     "                          AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?,?) \n" + 
     "                          AND INVOICE_ID = ? \n" + 
     "                          AND CONG_SYSTEM = ? \n" +
     "                      ) \n" + 
     "                      GROUP BY PERC_TAXES\n" + 
     "                  ) \n" + 
     "                  UNION ALL  \n" + 
     "                  ( \n" + 
     "                    SELECT SUM(NVL(TAXES,0)) TAXES, NVL(PERC_TAXES,0) \n" + 
     "                    FROM  \n" + 
     "                    ( \n" + 
     "                                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,   \n" + 
     "                                                 1 MOV_QUANTITY_R, \n" + 
     "                                         CONG_DESCRIPTION CONG_DESCRIPTION, \n" + 
     "                                         CONG_PRESENTATION_ORDER,  \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT, \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,\n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, 0, (PERC_TAXES) ), 2) PERC_TAXES, \n" + 
     "                                         ROUND (SUM (TOTAL), 2) TOTAL \n" + 
     "                                    FROM (SELECT M.ACC_ID, \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0) \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0) \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0) \n" + 
     "                                                   ) \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
     "                                                    * 100 \n" + 
     "                                                    / (  100 \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                   ) AMOUNT, \n" + 
     "                                                   NVL (M.MOV_AMOUNT_TAX1, 0) \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0) \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0) \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                    / (  100 \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                   ) TAXES, \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0) \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0) \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0) \n" + 
     "                                                   ) \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
     "                                                    * 100 \n" + 
     "                                                    / (  100 \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                   ) \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0) \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0) \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0) \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0) \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                    / (  100 \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0) \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0) \n" + 
     "                                                      ) \n" + 
     "                                                   ) TOTAL,\n" + 
     "                                                 M.MOV_PERCENT_TAX1 + M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES, \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ? \n" + 
     "                                                    THEN C.CONG_ID \n" + 
     "                                                    ELSE ? \n" + 
     "                                                 END CONG_ID,  \n" + 
     "                                                  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ? \n" + 
     "                                                    THEN CONG_DESCRIPTION \n" + 
     "                                                    ELSE ? \n" + 
     "                                                 END CONG_DESCRIPTION, \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ? \n" + 
     "                                                    THEN CONG_PRESENTATION_ORDER \n" + 
     "                                                    ELSE 1 \n" + 
     "                                                 END CONG_PRESENTATION_ORDER \n" + 
     "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C \n" + 
     "                                                 ON (C.CON_ID = M.CON_ID) \n" + 
     "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID \n" + 
     "                                                                                      ) \n" + 
     "                                           WHERE INVOICE_PERIOD = ? \n" + 
     "                                             AND M.ACC_ID = ? \n" + 
     "                                             AND (   (    MOV_APPLY_PERIOD < ? \n" + 
     "                                                      AND M.CON_ID NOT IN (?) \n" + 
     "                                                     ) \n" + 
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN \n" + 
     "                                                                                                       (?) \n" + 
     "                                                     ) \n" + 
     "                                                 ) \n" + 
     "                                             AND M.CANCELED IS NULL     \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ? \n" + 
     "                                             AND CG.CONG_SYSTEM = ? \n" +
     "                                            ) WHERE CONG_ID = ? \n" + 
     "                                            GROUP BY ACC_ID, CONG_ID, PERC_TAXES, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER\n" + 
     "                    )\n" + 
     "                    GROUP BY PERC_TAXES  \n" + 
     "                  ) \n" + 
     "              )\n" + 
     "              GROUP BY PERC_TAXES\n" + 
     "        ),\n" + 
     "        DATOS  \n" + 
     "        AS ( \n" + 
     "               SELECT 1 REG, replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC CLN_RFC, "+
     //"              replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME, "+
     "              replace(replace(replace(replace(replace((C.CLN_NAME||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2)),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(C.CLN_NAME||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2)) CLN_NAME, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET CLN_FISC_STREET,   "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM CLN_FISC_STREET_NUM, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM CLN_FISC_INT_NUM, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE CLN_FISC_RESID_ZONE, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY CLN_FISC_CITY, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE CLN_FISC_STATE, "+  
     "              replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE  CLN_FISC_ZIP_CODE,  " +
     "              replace(replace(replace(replace(replace(C.CFDI_REGIMEN,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CFDI_REGIMEN  CFDI_REGIMEN, " +
     "              BP.PAYTYPE_ID, BP.BP_ACCOUNT, NVL2(BP.PAYTYPE_ID, NVL(BP.BP_ACCOUNT,'XXXX'), NULL) BP_ACCOUNT2, " + 
     "              BP.BP_CURRENCY, BP.BP_EXCHANGE_RATE, PT.PAYTYPE_DESCRIPTION, C.CFDI_USE  "+
     "              FROM HIS_INVOICE HI, ACCOUNTS A, CLIENTS C,    " +
     "                   CAT_BILLING_PAYMENT BP, CAT_PAYMENT_TYPE PT "+
     "             WHERE HI.ACC_ID = A.ACC_ID   "+
     "               AND A.CLN_ID = C.CLN_ID   " +
     "               AND BP.ACC_ID (+) = A.ACC_ID " +
     "               AND BP.BP_STATUS (+) = 'ACTIVO' " +
     "               AND PT.PAYTYPE_ID (+) = BP.PAYTYPE_ID"+
     "               AND HI.ACC_ID = ?  "+
     "               AND HI.CCC_PERIOD = ? "+
     "        ) \n" + 
     "        SELECT  \n" +
     //Se quita la obtencion de los certificados
     "                DATOS.CLN_RFC, DATOS.CLN_NAME, DATOS.CLN_FISC_STREET, DATOS.CLN_FISC_STREET_NUM, DATOS.CLN_FISC_INT_NUM, DATOS.CLN_FISC_RESID_ZONE, \n" + 
     "                DATOS.CLN_FISC_CITY, DATOS.CLN_FISC_STATE, DATOS.CLN_FISC_ZIP_CODE,TAX.TAXES, TAX.PERC_TAXES, \n" + 
     "                DATOS.PAYTYPE_ID, DATOS.PAYTYPE_DESCRIPTION, DATOS.BP_ACCOUNT, \n" + 
     "                DATOS.BP_CURRENCY, DATOS.BP_EXCHANGE_RATE, DATOS.CFDI_USE, CFDI_REGIMEN, \n"+
     "        (  \n" + 
     "             SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(AMOUNT,0)),2),'99999990.00')) SUBTOTAL FROM   \n" + 
     "               (   \n" + 
     // INICIA QUERY CONCEPTOS DEL MES
     "                   (   \n" + 
     "                       SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT    \n" + 
     "                       FROM HIS_MOVEMENTS M    \n" + 
     "                       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)     \n" + 
     "                       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)     \n" + 
     "                       WHERE 1=1     \n" + 
     "                       AND INVOICE_PERIOD = ?   \n" + 
     "                       AND M.ACC_ID = ?    \n" + 
     "                       AND MOV_APPLY_PERIOD = ?     \n" + 
     "                       AND M.CON_ID NOT IN (?,?)    \n" + 
     "                       AND INVOICE_ID = ?   \n" + 
     "                       AND CONG_SYSTEM = ?   \n" + 
     "                   )       \n" + 
     // TERMINA QUERY CONCEPTOS DEL MES
     //INICIA QUERY RECARGOS
     "                   UNION ALL   \n" + 
     "                   (      \n" + 
     "                       SELECT SUM(NVL(AMOUNT,0)) AMOUNT   \n" + 
     "                       FROM    \n" + 
     "                       (   \n" + 
     "                SELECT   ACC_ID, CONG_ID, ? CON_ID_R,    \n" + 
     "                                                 1 MOV_QUANTITY_R,  \n" + 
     "                                         CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
     "                                         CONG_PRESENTATION_ORDER,   \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ),2) TAXES,   \n" + 
     "                                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
     "                                    FROM (SELECT M.ACC_ID,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) AMOUNT,  \n" + 
     "                                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TAXES,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   )  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TOTAL,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN C.CONG_ID  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_ID,   \n" + 
     "                                                   \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_DESCRIPTION  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_DESCRIPTION,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_PRESENTATION_ORDER  \n" + 
     "                                                    ELSE 1  \n" + 
     "                                                 END CONG_PRESENTATION_ORDER  \n" + 
     "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
     "                                                 ON (C.CON_ID = M.CON_ID)  \n" + 
     "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
     "                                                                                      )  \n" + 
     "                                           WHERE INVOICE_PERIOD = ?  \n" + 
     "                                             AND M.ACC_ID = ?  \n" + 
     "                                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
     "                                                      AND M.CON_ID NOT IN (?)  \n" + 
     "                                                     )  \n" + 
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
     "                                                                                                       (?)  \n" + 
     "                                                     )  \n" + 
     "                                                 )  \n" + 
     "                                             AND M.CANCELED IS NULL      \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
     "                                             AND CG.CONG_SYSTEM = ? \n" +
     "                                            ) WHERE CONG_ID = ?  \n" + 
     "                                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
     "                       )   \n" + 
     //TERMINA QUERY RECARGOS
     "                   )   \n" + 
     "               ) \n" + 
     "        )SUBTOTAL, \n" + 
     "        (  \n" + 
     "               SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM   \n" + 
     "               (   \n" + 
     "                SELECT SUM(NVL(AMOUNT,0)) TOTAL FROM   \n" + 
     "                (   \n" + 
     // INICIA QUERY CONCEPTOS DEL MES
     "                    (   \n" + 
     "                        SELECT NVL(SUM(NVL(M.MOV_SUBTOTAL,0)),0) AMOUNT    \n" + 
     "                        FROM HIS_MOVEMENTS M    \n" + 
     "                        INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)     \n" + 
     "                        INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)     \n" + 
     "                        WHERE 1=1     \n" + 
     "                        AND INVOICE_PERIOD = ?   \n" + 
     "                        AND M.ACC_ID = ?    \n" + 
     "                        AND MOV_APPLY_PERIOD = ?     \n" + 
     "                        AND M.CON_ID NOT IN (?,?)    \n" + 
     "                        AND INVOICE_ID = ?   \n" + 
     "                        AND CONG_SYSTEM = ?   \n" + 
     "                    )       \n" + 
     // TERMINA QUERY CONCEPTOS DEL MES
    // INICIA QUERY RECARGOS
     "                    UNION ALL   \n" + 
     "                    (      \n" + 
     "                        SELECT SUM(NVL(AMOUNT,0)) AMOUNT   \n" + 
     "                        FROM    \n" + 
     "                        (   \n" + 
     "                                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,    \n" + 
     "                                                 1 MOV_QUANTITY_R,  \n" + 
     "                                         CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
     "                                         CONG_PRESENTATION_ORDER,   \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,   \n" + 
     "                                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
     "                                    FROM (SELECT M.ACC_ID,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) AMOUNT,  \n" + 
     "                                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TAXES,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   )  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TOTAL,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN C.CONG_ID  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_ID,   \n" + 
     "                                                   \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_DESCRIPTION  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_DESCRIPTION,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_PRESENTATION_ORDER  \n" + 
     "                                                    ELSE 1  \n" + 
     "                                                 END CONG_PRESENTATION_ORDER  \n" + 
     "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
     "                                                 ON (C.CON_ID = M.CON_ID)  \n" + 
     "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
     "                                                                                      )  \n" + 
     "                                           WHERE INVOICE_PERIOD = ?  \n" + 
     "                                             AND M.ACC_ID = ?  \n" + 
     "                                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
     "                                                      AND M.CON_ID NOT IN (?)  \n" + 
     "                                                     )  \n" + 
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
     "                                                                                                       (?)  \n" + 
     "                                                     )  \n" + 
     "                                                 )  \n" + 
     "                                             AND M.CANCELED IS NULL      \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
     "                                             AND CG.CONG_SYSTEM = ?  \n" +
     "                                            ) WHERE CONG_ID = ?  \n" + 
     "                                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
     "                        )   \n" + 
     "                    )   \n" + 
     "               )   \n" + 
     // TERMINA QUERY RECARGOS
     "               UNION ALL   \n" + 
     "               (   \n" +
     // INICIA QUERY DE IVA DE CONCEPTOS
     "                   SELECT SUM(NVL(TAXES,0)) TOTAL FROM   \n" + 
     "                   (                                                  \n" + 
     "                       (     \n" + 
     "                           SELECT SUM(NVL(TAXES,0)) TAXES FROM   \n" + 
     "                           (   \n" + 
     "                               SELECT M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3 TAXES   \n" + 
     "                               FROM HIS_MOVEMENTS M   \n" + 
     "                               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)    \n" + 
     "                               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)    \n" + 
     "                               WHERE 1=1     \n" + 
     "                               AND INVOICE_PERIOD = ?   \n" + 
     "                               AND M.ACC_ID = ?    \n" + 
     "                               AND MOV_APPLY_PERIOD = ?     \n" + 
     "                               AND M.CON_ID NOT IN (?,?)    \n" + 
     "                               AND INVOICE_ID = ?   \n" + 
     "                               AND CONG_SYSTEM = ?   \n" +
     "                           )   \n" + 
     "                       )   \n" +
     // TERMINA QUERY DE IVA DE CONCEPTOS
     // INICIA QUERY DE IVA DE RECARGOS
     "                       UNION ALL   \n" + 
     "                       (   \n" + 
     "                         SELECT SUM(NVL(TAXES,0)) TAXES   \n" + 
     "                         FROM    \n" + 
     "                         (   \n" + 
     "                                    SELECT   ACC_ID, CONG_ID, ? CON_ID_R,    \n" + 
     "                                                 1 MOV_QUANTITY_R,  \n" + 
     "                                         CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
     "                                         CONG_PRESENTATION_ORDER,   \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
     "                                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,   \n" + 
     "                                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
     "                                    FROM (SELECT M.ACC_ID,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) AMOUNT,  \n" + 
     "                                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TAXES,  \n" + 
     "                                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                                   )  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * 100  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   )  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                    / (  100  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                                      )  \n" + 
     "                                                   ) TOTAL,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN C.CONG_ID  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_ID,   \n" + 
     "                                                   \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_DESCRIPTION  \n" + 
     "                                                    ELSE ?  \n" + 
     "                                                 END CONG_DESCRIPTION,  \n" + 
     "                                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                                    THEN CONG_PRESENTATION_ORDER  \n" + 
     "                                                    ELSE 1  \n" + 
     "                                                 END CONG_PRESENTATION_ORDER  \n" + 
     "                                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
     "                                                 ON (C.CON_ID = M.CON_ID)  \n" + 
     "                                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
     "                                                                                      )  \n" + 
     "                                           WHERE INVOICE_PERIOD = ?  \n" + 
     "                                             AND M.ACC_ID = ?  \n" + 
     "                                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
     "                                                      AND M.CON_ID NOT IN (?)  \n" + 
     "                                                     )  \n" + 
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
     "                                                                                                       (?)  \n" + 
     "                                                     )  \n" + 
     "                                                 )  \n" + 
     "                                             AND M.CANCELED IS NULL      \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
     "                                             AND CG.CONG_SYSTEM = ?  \n" +
     "                                            ) WHERE CONG_ID = ?  \n" + 
     "                                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
     "                       )   \n" + 
     "                      )   \n" + 
     "               )   \n" + 
     "               )  \n" + 
     //TERMINA QUERY DE IVA DE RECARGOS
     "             ) \n" + 
     "         \n" + 
     "        )TOTAL  \n" + 
     "        FROM DATOS, " +
     //Se quita la obtencion de los certificados
     "        TAX  \n" + 
     "        WHERE 1=1  \n" + 
     //Se quita la obtencion de los certificados
     "        AND TAX.REG(+) = DATOS.REG \n" + 
     "        AND DATOS.REG = 1  ORDER BY PERC_TAXES";
    public static List getDatosBody(long invoiceId, long accId, String cccPeriod,Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CONG_REZAGO));//19000
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(Constants.ADEUDO_ANTERIOR));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        lParams.add(new String(cccPeriod));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new String(cccPeriod));
        lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
        lParams.add(new Long(invoiceId));
        lParams.add(new Long (Constants.SISTEMA_EMPRESA));
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000

        
        lParams.add(new String(cccPeriod));  
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        //lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new Long(invoiceId));
        lParams.add(new Long (Constants.SISTEMA_EMPRESA));
        
        log.debug("-- EJECUCION DE QUERY QUE OBTIENE DATOS DE BODY --");
        log.debug("-- QUERY BODY--" +GET_DATOS_BODY);
        List lTmp = DataAccessObject.select(GET_DATOS_BODY, lParams, conGlobal, new ConnectorVO(),false);
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
    
            return lRet;
        } else
            return new ArrayList();
    }
    
    private static final String GET_DATOS_BODY = 
    /* INICIA QUERY QUE NO CONSIDERA ADEUDOS ANTERIORES NI PARCIALIDADES */
    
    "    SELECT MOV_QUANTITY,  replace(replace(replace(replace(replace(CONG_DESCRIPTION,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CONG_DESCRIPTION CONG_DESCRIPTION,MOV_PRICE,MOV_SUBTOTAL, UNIT_DESCRIPTION, PROD_SERV_CVE, UNIT_CVE,CON_ID,TRIM(TO_CHAR(TAXES,'999999990.00'))TAXES, TRIM(TO_CHAR(ROUND(NVL(PERC_TAXES,0),2),'99999990.00')) PERC_TAXES,replace(replace(replace(replace(replace(CON_DESCRIPTION,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CON_DESCRIPTION CON_DESCRIPTION\n" + 
          "    FROM\n" + 
          "    (\n" + 
            "    (\n" + 
            "        SELECT '1' MOV_QUANTITY, CONG_DESCRIPTION, TRIM(TO_CHAR(ROUND(NVL(SUM(AMOUNT),0),2),'999999990.00')) MOV_PRICE, TRIM(TO_CHAR(ROUND(SUM(AMOUNT),2),'999999990.00')) MOV_SUBTOTAL\n" + 
            "        ,CONG_PRESENTATION_ORDER, ? con_id,  acc_id, 4 PRIORIDAD, UNIT_DESCRIPTION, PROD_SERV_CVE, UNIT_CVE,TRIM(TO_CHAR(TAXES,'999999990.00'))TAXES, TRIM(TO_CHAR(ROUND(NVL(PERC_TAXES,0),2),'99999990.00')) PERC_TAXES,CON_DESCRIPTION\n" + 
            "        FROM \n" + 
            "        ( \n" + 
            "                    SELECT   ACC_ID, CONG_ID, ? CON_ID,  \n" + 
            "                                 1 MOV_QUANTITY,\n" + 
            "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
            "                         CONG_PRESENTATION_ORDER, \n" + 
            "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
            "                         DECODE(CONG_ID, ?, 0, SUM (TAXES) ) TAXES, \n" + 
            "                         ROUND (SUM (TOTAL), 2) TOTAL, \n" +
            "                         UNIT_DESCRIPTION, PROD_SERV_CVE, UNIT_CVE,PERC_TAXES,CON_DESCRIPTION \n" + 
            "                    FROM (SELECT M.ACC_ID,\n" + 
            "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
            "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
            "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
            "                                   )\n" + 
            "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
            "                                    * 100\n" + 
            "                                    / (  100\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
            "                                      )\n" + 
            "                                   ) AMOUNT,\n" + 
            "                                   (NVL (M.MOV_SUBTOTAL, 0)) *  (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100 TAXES,\n" + 
            "                                   (  NVL (M.MOV_SUBTOTAL, 0)\n" + 
            "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)\n" + 
            "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)\n" + 
            "                                   )\n" + 
            "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
            "                                    * 100\n" + 
            "                                    / (  100\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
            "                                      )\n" + 
            "                                   )\n" + 
            "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
            "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)\n" + 
            "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)\n" + 
            "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)\n" + 
            "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
            "                                      )\n" + 
            "                                    / (  100\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX1, 0)\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX2, 0)\n" + 
            "                                       + NVL (M.MOV_PERCENT_TAX3, 0)\n" + 
            "                                      )\n" + 
            "                                   ) TOTAL,\n" + 
            "                                   NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0) PERC_TAXES,\n" + 
            "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
            "                                    THEN C.CONG_ID\n" + 
            "                                    ELSE ?\n" + 
            "                                 END CONG_ID, \n" + 
            "                                 \n" + 
            "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
            "                                    THEN CONG_DESCRIPTION\n" + 
            "                                    ELSE ?\n" + 
            "                                 END CONG_DESCRIPTION,\n" + 
            "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?\n" + 
            "                                    THEN CONG_PRESENTATION_ORDER\n" + 
            "                                    ELSE 1\n" + 
            "                                 END CONG_PRESENTATION_ORDER, \n" +
            "                                 UN.UNIT_DESCRIPTION, C.PROD_SERV_CVE, C.UNIT_CVE, DECODE (AXC.ADD_INFO_DESC_CFDI, NULL, C.CON_DESCRIPTION, C.CON_DESCRIPTION||' '||AXC.ADD_INFO_DESC_CFDI ) CON_DESCRIPTION \n" + 
            "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
            "                                 ON (C.CON_ID = M.CON_ID)\n" + 
            "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)\n" +
            "                                 INNER JOIN CAT_CONCEPT_UNIT UN ON (UN.UNIT_ID = CG.UNIT_ID)\n" + 
            "                                 LEFT JOIN ACC_X_CONCEPT AXC ON(AXC.ACC_ID = M.ACC_ID AND AXC.CON_ID  = M.CON_ID )\n" +
            "                           WHERE INVOICE_PERIOD = ?\n" + 
            "                             AND M.ACC_ID = ?\n" + 
            "                             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
            "                                      AND M.CON_ID NOT IN (?)\n" + 
            "                                     )\n" + 
            "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID NOT IN\n" + 
            "                                                                                       (?)\n" + 
            "                                     )\n" + 
            "                                 )\n" + 
            "                             AND M.CANCELED IS NULL    \n" + 
            "                             AND M.APPLY_INVOICE_ID = ?\n" + 
            "                             AND CG.CONG_SYSTEM = ?\n" +
            "                            ) WHERE CONG_ID = ?\n" + 
            "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER, UNIT_DESCRIPTION,PROD_SERV_CVE, UNIT_CVE,TAXES,PERC_TAXES,CON_DESCRIPTION"+
            "        ) \n" + 
            "        GROUP BY ACC_ID,CONG_ID,CONG_DESCRIPTION,CONG_PRESENTATION_ORDER, UNIT_DESCRIPTION, PROD_SERV_CVE, UNIT_CVE,TAXES,PERC_TAXES,CON_DESCRIPTION\n" + 
            "        \n" + 
            "    )\n" + 
          "    UNION ALL\n" + 
          "    (\n" + 
          "        SELECT TRIM(TO_CHAR(NVL(MOV_QUANTITY,0))) MOV_QUANTITY,CON_DESCRIPTION,TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE,TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL\n" + 
          "        ,CONG_PRESENTATION_ORDER, con_id,acc_id, 2 PRIORIDAD, UNIT_DESCRIPTION, PROD_SERV_CVE, UNIT_CVE,TAXES,PERC_TAXES,CON_DESCRIPTION\n" + 
          "        FROM \n" + 
          "        (\n" + 
          "               SELECT M.MOV_QUANTITY,DECODE(AXC.ADD_INFO_DESC_CFDI,NULL,C.CON_DESCRIPTION,C.CON_DESCRIPTION||' '||AXC.ADD_INFO_DESC_CFDI)||DECODE(RAN_DESCRIPTION, NULL, NULL, ' '||RAN_DESCRIPTION) CON_DESCRIPTION ," +
          "                      M.MOV_PRICE,M.MOV_SUBTOTAL, CONG_PRESENTATION_ORDER,m.con_id,m.acc_id, UN.UNIT_DESCRIPTION,C.PROD_SERV_CVE, C.UNIT_CVE,TRIM(TO_CHAR(M.MOV_AMOUNT_TAX1+M.MOV_AMOUNT_TAX2+M.MOV_AMOUNT_TAX3,'999999990.00')) TAXES,TRIM(NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) PERC_TAXES\n" + 
          "               FROM HIS_MOVEMENTS M \n" + 
          "               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
          "               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
          "               INNER JOIN CAT_CONCEPT_UNIT UN ON (C.UNIT_ID= UN.UNIT_ID)  \n" + 
          "               LEFT JOIN CAT_RANGES RAN ON (RAN.RAN_ID = M.RAN_ID)\n" + 
          "               LEFT JOIN ACC_X_CONCEPT AXC ON(AXC.ACC_ID = M.ACC_ID AND AXC.CON_ID  = M.CON_ID )\n" +
          "               WHERE INVOICE_PERIOD = ? \n" + 
          "               AND M.ACC_ID = ?  \n" + 
          "               AND MOV_APPLY_PERIOD = ?   \n" + 
          "               AND M.CON_ID NOT IN (?)  \n" + 
          "               AND INVOICE_ID = ? \n" + 
          "               AND CG.CONG_SYSTEM = ? \n" +
          "        ) \n" + 
          "    )\n" + 
        "    ORDER BY PRIORIDAD,CONG_PRESENTATION_ORDER,CON_ID, CONG_DESCRIPTION \n" + 
        "    )\n" + 
        "    ";
    /* TERMINA QUERY QUE NO CONSIDERA ADEUDOS ANTERIORES NI PARCIALIDADES */
     

    public static String getXMLComprobanteNode(FacturacionVO voTmp,String formatoFecha, String seqFolioSAT, String cerString) throws SQLException {
        String xml="";
        xml+=
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + 
        "<cfdi:Comprobante xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" " + 
        "xmlns:cfdi=\"http://www.sat.gob.mx/cfd/4\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/4 " + 
        "http://www.sat.gob.mx/sitio_internet/cfd/4/cfdv40.xsd\" \n Version=\"4.0\" Serie=\""+voTmp.getSerieName()+"\" Folio=\""+seqFolioSAT+"\" Fecha=\""+formatoFecha+"\" \n Certificado=\""+ cerString +"\" \n Sello=\"";
        return xml;
    }
    
    public static String getXMLComprobante2Node(FacturacionVO voTmp,HashMap map, String tipoDeComprobante,String sSubtotal, String sTotal, String sFormaPago) throws SQLException {
        String xml="";
        double Descuento = 0.00;
        String sDescuento=voTmp.getAmountDiscount();
        String sRFC=map.get(Constants.RFC_COMPANY).toString();
        String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE).toString();
        
        if(sDescuento!= null){
            Descuento= Double.parseDouble(sDescuento);
        }
        /*  ******COMINEZA DATOS DE FORMA DE PAGO****** */
        String sMetodoDePago = Constants.MetodoPago;
        String sCurrency = Constants.Moneda;
        String sTipoCambio = voTmp.getBpExchangeRate();
        
        if(sDescuento!= null && Descuento!= 0.00)
            sDescuento = " Descuento=\"" + sDescuento + "\"";
        else
            sDescuento = "";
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

        String sFormaPagoValidado = "";
        
        xml+= "\" \n"+ sTipoCambio+sCurrency+" TipoCambio=\""+Constants.TipoCambio+"\""+sDescuento+" SubTotal=\""+sSubtotal+"\""+" Total=\""+sTotal+"\" "+"MetodoPago=\"" + sMetodoDePago + "\"" + " FormaPago=\""+ sFormaPago +"\"" + " TipoDeComprobante=\"" + tipoDeComprobante + "\"" + sUbicacion + " Exportacion=\"" + Constants.CFDI_EXPORTACION_NO + "\"" +
        " NoCertificado=\""+ voTmp.getNumberCertificate() +"\" " +
        ">\n"; 
        
        
        
        return xml;
    }
    public static String getXMLRelacionadosNode(List lUUID, String sTipoDeRelacion) throws SQLException {
        String xml="";
        //String sTipoDeRelacion= Constants.TIPO_RELACION_APLICACION_EGRESO;
        String sRelacionados = "";
        
        if(sTipoDeRelacion!=null)
            sTipoDeRelacion=" TipoRelacion=\""+sTipoDeRelacion+"\"";
        else
            sTipoDeRelacion="";
        
        for(int i=0;i<lUUID.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lUUID.get(i);
                sRelacionados+="    <cfdi:CfdiRelacionado UUID=\""+voTmp.getUUID()+"\"/>\n" ; 
        }
        xml+="  <cfdi:CfdiRelacionados"+sTipoDeRelacion+">\n"+
        sRelacionados +
        "  </cfdi:CfdiRelacionados>\n"; 
                
        return xml;
    }
    
    public static String getXMLRelacionadosNodeSustitucion(List lUUID, String sTipoDeRelacion) throws SQLException {
        String xml="";
        //String sTipoDeRelacion= Constants.TIPO_RELACION_APLICACION_EGRESO;
        String sRelacionados = "";
        
        if(sTipoDeRelacion!=null)
            sTipoDeRelacion=" TipoRelacion=\""+sTipoDeRelacion+"\"";
        else
            sTipoDeRelacion="";
        
        for(int i=0;i<lUUID.size();i++){
            sRelacionados+="    <cfdi:CfdiRelacionado UUID=\""+lUUID.get(i)+"\"/>\n" ; 
        }
        xml+="  <cfdi:CfdiRelacionados"+sTipoDeRelacion+">\n"+
        sRelacionados +
        "  </cfdi:CfdiRelacionados>\n"; 
                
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
    public static String getXMLReceptorNode(FacturacionVO voTmp,HashMap map) throws Exception {
        String xml="";
        String sRFCCliente=getXMLVar(voTmp.getClnRfc());
        String sNombreCliente=getXMLVar(voTmp.getClnName());
        String sUsoCFDI = voTmp.getCfdiUse();
        String sClnFiscZP=getXMLVar(voTmp.getClnFiscZipCode());
        String sClnRegimenFiscal=getXMLVar(voTmp.getCfdiRegimen());
        String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE).toString();
        
        if(sRFCCliente!=null && !"".equals(sRFCCliente)){
            
            if(sRFCCliente.equals(Constants.RFC_GENERICO)){
                 //En caso de que sea RFC Genérico, se debe colocar el lugar de expedición y el régimen genérico
                 sClnFiscZP = sUbicacion;
                 sClnRegimenFiscal = Constants.CFDI_REGIMEN_GENERICO;
            }
        
            sRFCCliente=" Rfc=\""+sRFCCliente+"\"";
            
        } else {
            sRFCCliente=" Rfc=\"" + Constants.RFC_GENERICO + "\"";
            //En caso de que sea RFC Genérico, se debe colocar el lugar de expedición
            sClnFiscZP = sUbicacion;
            sClnRegimenFiscal = Constants.CFDI_REGIMEN_GENERICO;
        }
            
            
        if(sNombreCliente!=null && !"".equals(sNombreCliente))
            sNombreCliente=" Nombre=\""+sNombreCliente+"\"";
        else
            sNombreCliente="";
        if(sUsoCFDI!=null && !"".equals(sUsoCFDI))
            sUsoCFDI=" UsoCFDI=\""+sUsoCFDI+"\"";
        else
            sUsoCFDI="";
       
        String sCFDI40 = "";   
        sCFDI40 += " DomicilioFiscalReceptor=\"" + sClnFiscZP + "\"";
        sCFDI40 += " RegimenFiscalReceptor=\"" + sClnRegimenFiscal + "\"";
       
        xml+="  <cfdi:Receptor"+sRFCCliente+sNombreCliente+sUsoCFDI+sCFDI40+"/>\n";
        return xml;
    }
    
    public static String getXMLVar(String strTmp) throws SQLException {
    String varXML="";
        int inicio = strTmp.indexOf("_ident_");
        varXML = strTmp.substring(0,inicio);
        return varXML;
        
    }
    
    public static String getXMLConceptosNode(List lBody) throws SQLException {
        String xml = "  <cfdi:Conceptos>\n";
        //double dIVA = 0.0;
        String PercTaxes = "";
        
            for(int i=0;i<lBody.size();i++){
                FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
                double Tasa =0.0;
                boolean bObjImp = false;
                if(voTmp.getPercTaxes()!=null && !"".equals(voTmp.getPercTaxes())){
                    Tasa = Double.parseDouble(voTmp.getPercTaxes());
                    Tasa = Tasa/100;
                    PercTaxes = Constants.TASA_FORMAT_SAT.format(Tasa); 
                    bObjImp = true;
                }else{
                    Tasa = Double.parseDouble(Constants.TasaImp);
                    Tasa = Tasa/100;
                    PercTaxes = Constants.TASA_FORMAT_SAT.format(Tasa);
                }
                double taxes = Double.parseDouble(voTmp.getTaxes());
                String Taxes = Constants.TASA_FORMAT_SAT_TAX.format(taxes);
            xml+= "    <cfdi:Concepto ClaveProdServ=\"" + voTmp.getProdServCve() + "\" ClaveUnidad=\"" + voTmp.getUnitCve() + "\" NoIdentificacion=\"" +voTmp.getConId() + "\" Unidad=\"" + voTmp.getUnitDescription().trim() + "\" Cantidad=\""+voTmp.getMovQuantity()+"\" Descripcion=\""+getXMLVar(voTmp.getConDescription())+"\" ValorUnitario=\""+Constants.TASA_FORMAT_SAT_TAX.format(Double.parseDouble(voTmp.getMovPrice()))+"\" Importe=\""+Constants.TASA_FORMAT_SAT_TAX.format(Double.parseDouble(voTmp.getMovSubTotal()))+"\"";
            
            //Si tiene impuestos, se coloca el valor de impuesto y se desgloza el nodo impuestos
            //if( taxes > 0){
            if( bObjImp ){
                xml += " ObjetoImp=\"" + Constants.CFDI_OBJETO_IMPUESTO_SI + "\">\n"; 
                  
                xml +=
                      "      <cfdi:Impuestos>\n" + 
                      "        <cfdi:Traslados>\n" +
                      "          <cfdi:Traslado Base=\""+ voTmp.getMovSubTotal()+"\" Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\""+PercTaxes+"\" TipoFactor=\"" + Constants.TipoFactor + "\" Importe=\""+Taxes+"\"/>\n"+
                      "        </cfdi:Traslados>\n" + 
                "      </cfdi:Impuestos>\n";
            } else{
                xml += " ObjetoImp=\"" + Constants.CFDI_OBJETO_IMPUESTO_NO + "\">\n"; 
            }
            
            xml +="    </cfdi:Concepto>\n";  
            }
        
        return xml;
    }
    
    public static String getXMLImpuestosNode(List lBody) throws SQLException {
        String xml="  </cfdi:Conceptos>\n";
        double dIVA = 0.0;//total de impuestos
        String sTraslados = "";
        String sGetTaxes = "";
        String sPercTaxes = "";
        String valor = "";
        String Taxes = "";
        double taxes = 0.00;
        double subtotal = 0.00;
        for(Iterator it = lBody.iterator(); it.hasNext();){
            FacturacionVO voTmp = new FacturacionVO();
            voTmp = (FacturacionVO)it.next();
            sGetTaxes = voTmp.getTaxes();
            sPercTaxes = voTmp.getPercTaxes();
            dIVA += Double.parseDouble(sGetTaxes);
            double Tasa =0.0;
            Tasa = Double.parseDouble(sPercTaxes);
            Tasa = Tasa/100;
            if(Tasa > 0)
            valor = Constants.TASA_FORMAT_SAT.format(Tasa);
            taxes += Double.parseDouble(voTmp.getTaxes());
            Taxes = Constants.TASA_FORMAT_SAT_TAX.format(taxes);
            /*
            if(Tasa > 0)
                subtotal += Double.parseDouble(voTmp.getMovSubTotal()); //TASK AQUI HAY ERROR
            */  
            //if(Tasa > 0 && Double.parseDouble(voTmp.getTaxes()) > 0)
            if( Tasa > 0 )
                subtotal += Double.parseDouble( voTmp.getMovSubTotal() );
        }
        subtotal = ((Math.rint( subtotal * 100)) / 100);
        
            if(sGetTaxes!=null && !"".equals(sGetTaxes)){
            sTraslados+="      <cfdi:Traslado Base=\"" + subtotal + "\" Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\""+valor+"\" TipoFactor=\"" + Constants.TipoFactor + "\" Importe=\""+Taxes+"\"/>\n"; 
            }
            else{
                Taxes += 0.0;
            sTraslados+="      <cfdi:Traslado Base=\"" + subtotal + "\" Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\"0.00\" TipoFactor=\"Tasa\" Importe=\"0.00\"/>\n"; 
            }
        
        //dIVA=((Math.rint(dIVA * 100)) / 100);
        //log.debug("dIVA->"+dIVA+"<-");
        //log.debug("sTraslados->"+sTraslados+"<-");
        
        if( taxes > 0 ){
            xml +=
        "  <cfdi:Impuestos TotalImpuestosTrasladados=\""+Taxes+"\">\n" + 
        "    <cfdi:Traslados>\n" + sTraslados +
        "    </cfdi:Traslados>\n" + 
        "  </cfdi:Impuestos>\n" + 
        "</cfdi:Comprobante>";
        } else {
            xml +=
            "  <cfdi:Impuestos>\n" +
            "  </cfdi:Impuestos>\n" + 
            "</cfdi:Comprobante>";
        }
        return xml;
    }
    
    public static String getCadenaOriginalComprobanteString(FacturacionVO voTmp,String formatoFecha,HashMap map, String tipoDeComprobante, String sFolioFactura, String sSubtotal, String Total, String sFormaPago) throws SQLException {
        String sCadenaOriginal="";
        double Descuento = 0.00;
        String sDescuento=voTmp.getAmountDiscount();
        String sRFC=map.get(Constants.RFC_COMPANY).toString();;
        String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE ).toString();
        String sTCambio = Constants.TipoCambio;
        
        if(sDescuento !=null){
            Descuento = Double.parseDouble(sDescuento); 
        }
        
        /*  ******COMINEZA DATOS DE FORMA DE PAGO****** */
        String sMetodoDePago = Constants.MetodoPago;
        String sCurrency = Constants.Moneda;
        String sTipoCambio = voTmp.getBpExchangeRate();
        
        if(sDescuento!= null && Descuento!= 0.00)
            sDescuento = "|" + sDescuento;
        else
            sDescuento = "";
            
       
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
            
        sCadenaOriginal+="||" + Constants.CFDI_VERSION_40 + "|"+ voTmp.getSerieName()+"|"+ sFolioFactura + "|"+formatoFecha+"|"+sFormaPago+"|"+voTmp.getNumberCertificate()+
        "|"+sSubtotal+sCurrency+"|"+sTCambio+"|"+Total+"|"+
        tipoDeComprobante +
        "|"+Constants.CFDI_EXPORTACION_NO+
        "|"+sMetodoDePago+
        sDescuento+sTipoCambio+sUbicacion;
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
    public static String getCadenaOriginalReceptorString(FacturacionVO voTmp, HashMap map) throws SQLException {
        String sCadenaOriginal="";
        
        String sRFCCliente=getCadVar(voTmp.getClnRfc());
        String sNombreCliente=getCadVar(voTmp.getClnName());
        String sCfdiUse=voTmp.getCfdiUse();
        String sClnFiscZP=getXMLVar(voTmp.getClnFiscZipCode());
        String sClnRegimenFiscal=getXMLVar(voTmp.getCfdiRegimen());
        String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE).toString();
        
        if(sRFCCliente!=null && !"".equals(sRFCCliente)){
        
            if(sRFCCliente.equals(Constants.RFC_GENERICO)){
                //En caso de que sea RFC Genérico, se debe colocar el lugar de expedición y el régimen genérico
                sClnFiscZP = sUbicacion;
                sClnRegimenFiscal = Constants.CFDI_REGIMEN_GENERICO;
            }
        
            sRFCCliente="|"+sRFCCliente;
        
        }else{
            sRFCCliente="|"+Constants.RFC_GENERICO;
            sClnFiscZP = sUbicacion;
            sClnRegimenFiscal = Constants.CFDI_REGIMEN_GENERICO;
        }
        if(sNombreCliente!=null && !"".equals(sNombreCliente))
            sNombreCliente="|"+sNombreCliente;
        else
            sNombreCliente="";
        if(sCfdiUse!=null && !"".equals(sCfdiUse))
            sCfdiUse="|"+sCfdiUse;
        else
            sCfdiUse="";
        
        sCadenaOriginal+=sRFCCliente+sNombreCliente+"|"+ sClnFiscZP + "|" + sClnRegimenFiscal +sCfdiUse;
        return sCadenaOriginal;
    }

    public static String getCadenaOriginalHeaderStringX(FacturacionVO voTmp,String formatoFecha,HashMap map, long seqFolioSAT, String tipoDeIngreso) throws SQLException {
        String sCadenaOriginal="";
        String sNumAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[0];
        String sAnioAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[1];
        String sDescuento="";
        String sRFC=map.get(Constants.RFC_COMPANY).toString();;
        String sUbicacion=map.get(Constants.UBICACION_FACTURA ).toString();
        String sRegimen=map.get(Constants.REGIMEN_FACTURA ).toString();
        String sRFCCliente=getCadVar(voTmp.getClnRfc());
        String sNombreCliente=getCadVar(voTmp.getClnName());
        String sCalleCliente=getCadVar(voTmp.getClnFiscStreet());
        String sNoExteriorCliente=getCadVar(voTmp.getClnFiscStreetNum());
        String sNoInteriorCliente=getCadVar(voTmp.getClnFiscIntNum());
        String sColoniaCliente=getCadVar(voTmp.getClnFiscResidZone());
        String sMunicipioCliente=getCadVar(voTmp.getClnFiscCity());
        String sEstadoCliente=getCadVar(voTmp.getClnFiscState());
        String sCodigoPostalCliente=getCadVar(voTmp.getClnFiscZipCode());
        
        
        /*  ******COMINEZA DATOS DE FORMA DE PAGO****** */
        String sMetodoDePago =  "|No identificado";
        String sBankAccount = voTmp.getBpAccount();
        String sCurrency = voTmp.getBpCurrency();
        String sTipoCambio = voTmp.getBpExchangeRate();
        
        if(voTmp.getPayTypeDescription() != null)
            sMetodoDePago = "|" + voTmp.getPayTypeDescription();
        if(sBankAccount != null)
            sBankAccount = "|" + sBankAccount;
        else
            sBankAccount = "";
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
        if(sRegimen!=null)
            sRegimen="|"+sRegimen;
        else
            sRegimen="";
        if(sRFCCliente!=null && !"".equals(sRFCCliente))
            sRFCCliente="|"+sRFCCliente;
        else
            sRFCCliente="|XAXX010101000";
        if(sNombreCliente!=null && !"".equals(sNombreCliente))
            sNombreCliente="|"+sNombreCliente;
        else
            sNombreCliente="";
        if(sCalleCliente!=null && !"".equals(sCalleCliente))
            sCalleCliente="|"+sCalleCliente;
        else
            sCalleCliente="";
        if(sNoExteriorCliente!=null && !"".equals(sNoExteriorCliente))
            sNoExteriorCliente="|"+sNoExteriorCliente;
        else
            sNoExteriorCliente="";
        if(sNoInteriorCliente!=null && !"".equals(sNoInteriorCliente))
            sNoInteriorCliente="|"+sNoInteriorCliente;
        else
            sNoInteriorCliente="";
        if(sColoniaCliente!=null && !"".equals(sColoniaCliente))
            sColoniaCliente="|"+sColoniaCliente;
        else
            sColoniaCliente="";
        if(sMunicipioCliente!=null && !"".equals(sMunicipioCliente))
            sMunicipioCliente="|"+sMunicipioCliente;
        else
            sMunicipioCliente="";
        if(sEstadoCliente!=null && !"".equals(sEstadoCliente))
            sEstadoCliente="|"+sEstadoCliente;
        else
            sEstadoCliente="";
        if(sCodigoPostalCliente!=null && !"".equals(sCodigoPostalCliente))
            sCodigoPostalCliente="|"+sCodigoPostalCliente;
        else
            sCodigoPostalCliente="";
        sCadenaOriginal+="||3.2|"+voTmp.getSerieName()+"|"+seqFolioSAT+"|"+formatoFecha+"|"+sNumAprobacion+"|"+
        sAnioAprobacion+"|"+
        tipoDeIngreso+
        "|PAGO EN UNA SOLA EXHIBICION"+"|"+voTmp.getSubtotal()+sDescuento+"|"+voTmp.getTotal()+
        sMetodoDePago + sUbicacion +
        sBankAccount + sTipoCambio + sCurrency +
        sRFC+
        sRegimen+
        sRFCCliente+sNombreCliente+sCalleCliente+sNoExteriorCliente+sNoInteriorCliente+sColoniaCliente+
        sMunicipioCliente+sEstadoCliente+"|"+map.get(Constants.COMPANY_COUNTRY).toString()+sCodigoPostalCliente;
        return sCadenaOriginal;
    }
    
    public static String getCadVar(String strTmp) throws SQLException {
    String varCad="";
        int inicio = strTmp.indexOf("_ident_");
        strTmp = strTmp.substring(inicio);
        varCad=strTmp.substring(7);
        return varCad;
        
    }

    public static String getCadenaOriginalConceptosString(List lBody) throws SQLException {
        String sCadenaOriginal = "";
        String sCadenaImpuestos = "";
        //double dIVA = 0.0;
        String PercTaxes = "";
        String Taxes = "";
        String sObjetoImpuesto = Constants.CFDI_OBJETO_IMPUESTO_NO;
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            double Tasa =0.0;
            boolean bObjImp = false;
            if(voTmp.getPercTaxes()!=null && !"".equals(voTmp.getPercTaxes())){
                Tasa = Double.parseDouble(voTmp.getPercTaxes());
                Tasa = Tasa/100;
                PercTaxes = Constants.TASA_FORMAT_SAT.format(Tasa); 
                bObjImp = true;
            }else{
                Tasa = Double.parseDouble(Constants.TasaImp);
                Tasa = Tasa/100;
                PercTaxes = Constants.TASA_FORMAT_SAT.format(Tasa);
            }
            
            double taxes = Double.parseDouble(voTmp.getTaxes());
            Taxes = Constants.TASA_FORMAT_SAT_TAX.format(taxes);
            
            //parte de impuestos
            //if(taxes > 0){
            if( bObjImp ){
                sObjetoImpuesto = Constants.CFDI_OBJETO_IMPUESTO_SI;
                sCadenaImpuestos = "|"+voTmp.getMovSubTotal()+"|"+Constants.Impuesto+"|"+Constants.TipoFactor+"|"+PercTaxes+"|"+Taxes;
            } else {
                sObjetoImpuesto = Constants.CFDI_OBJETO_IMPUESTO_NO;
                sCadenaImpuestos = "";
            }
            
            //parte de Conceptos
            sCadenaOriginal+= "|"+voTmp.getProdServCve()+"|"+voTmp.getConId()+"|"+voTmp.getMovQuantity()+"|"+voTmp.getUnitCve()+"|"+voTmp.getUnitDescription()+"|"+getCadVar(voTmp.getConDescription().trim())+"|"+Constants.TASA_FORMAT_SAT_TAX.format(Double.parseDouble(voTmp.getMovPrice()))+"|"+Constants.TASA_FORMAT_SAT_TAX.format(Double.parseDouble(voTmp.getMovSubTotal()))+"|"+sObjetoImpuesto;
            
            sCadenaOriginal += sCadenaImpuestos;
            
        }
        //sCadenaOriginal = sCadenaOriginal + sCadenaImpuestos;
        return sCadenaOriginal;
    }

    public static String getCadenaOriginalImpuestosString(List lBody) throws SQLException {
        String sCadenaOriginal="";
        double dIVA = 0.0;//total de impuestos
        double Tasa =0.0;
        String PercTaxes = "";
        String sGetTaxes = "";
        String sPercTaxes = "";
        //String valor = "";
        String Taxes = "";
        double taxes = 0.00;
        double subtotal = 0.00;
        for(Iterator it = lBody.iterator(); it.hasNext();){
               FacturacionVO voTmp = new FacturacionVO();
               voTmp = (FacturacionVO)it.next();
               sGetTaxes = voTmp.getTaxes();
               sPercTaxes = voTmp.getPercTaxes();
               dIVA += Double.parseDouble(sGetTaxes);
               if(sGetTaxes!=null && !"".equals(sGetTaxes)){
                    dIVA += Double.parseDouble(voTmp.getTaxes());
                    if(sPercTaxes!=null && !"".equals(sPercTaxes)){
                        Tasa = Double.parseDouble(sPercTaxes);
                        Tasa = Tasa/100;
                        if(Tasa > 0)
                            PercTaxes = Constants.TASA_FORMAT_SAT.format(Tasa); 
                    }else{
                        Tasa = Double.parseDouble(Constants.TasaImp);
                        Tasa = Tasa/100;
                        if(Tasa > 0)
                            PercTaxes = Constants.TASA_FORMAT_SAT.format(Tasa);
                    }
                           // sCadenaOriginal+= "|"+Constants.Impuesto+"|"+Constants.TipoFactor+"|"+PercTaxes+"|"+voTmp.getTaxes(); 
                   taxes += Double.parseDouble(voTmp.getTaxes());
                   Taxes = Constants.TASA_FORMAT_SAT_TAX.format(taxes);
                    //if(Tasa > 0 && Double.parseDouble(voTmp.getTaxes()) > 0)
                    if(Tasa > 0)
                        subtotal += Double.parseDouble(voTmp.getMovSubTotal());
             }
        }
        subtotal = ((Math.rint( subtotal * 100)) / 100);
        
        if( dIVA > 0){
                    if(sGetTaxes!=null && !"".equals(sGetTaxes)){
                 sCadenaOriginal+= "|"+subtotal+"|"+Constants.Impuesto+"|"+Constants.TipoFactor+"|"+PercTaxes+"|"+Taxes; 
                    }
       // dIVA=((Math.rint(dIVA * 100)) / 100);
        sCadenaOriginal+="|"+Taxes+"||";
        } else {
            sCadenaOriginal+="||";
        }
        return sCadenaOriginal;
    }

    private static final String GET_DATOS_BODY_ACCOUNT = 
    "SELECT '1' MOV_QUANTITY, TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE, " +
    "TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL, " +
    "replace(replace(replace(replace(replace(CON_DESCRIPTION,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CON_DESCRIPTION CONG_DESCRIPTION, " +
    "UNIT_DESCRIPTION \n" + 
    "FROM\n" + 
    "(\n" + 
    "   SELECT NVL(MOV_PRICE,0) MOV_PRICE, NVL(MOV_SUBTOTAL,0) MOV_SUBTOTAL, CON_DESCRIPTION, UNIT_DESCRIPTION " +
    "   FROM\n" + 
    "   ( \n" + 
    "       SELECT      \n" + 
    "               (NVL(SUM(M.MOV_AMOUNT_DISCOUNT),0)) MOV_PRICE, \n" + 
    "               (NVL(SUM(M.MOV_AMOUNT_DISCOUNT),0)) MOV_SUBTOTAL, \n" + 
    "               CC.CON_DESCRIPTION||DECODE(RAN.RAN_DESCRIPTION,NULL,NULL,' '||RAN.RAN_DESCRIPTION) CON_DESCRIPTION, " +
    "               HD.HDISC_ID NUMDESCUENTO,\n" + 
    "               HD.ACC_ID,\n" + 
    "               HD.CNOTE_ID,\n" + 
    "               HD.CREATED_DATETIME FECHA_NOTA, \n" + 
    "               UN.UNIT_DESCRIPTION \n" +
    "       FROM    MOVEMENTS M, \n" + 
    "               ACCOUNTS A,\n" + 
    "               CLIENTS C,  \n" + 
    "               CAT_CONCEPTS CC,\n" + 
    "               HIS_DISCOUNTS HD, \n" + 
    "               CAT_CONCEPT_UNIT UN, \n" + 
    "               CAT_RANGES RAN " +
    "       WHERE           \n" + 
    "               M.ACC_ID=A.ACC_ID \n" + 
    "               AND M.ACC_ID=HD.ACC_ID\n" + 
    "               AND A.ACC_ID=HD.ACC_ID\n" + 
    "               AND C.CLN_ID=A.CLN_ID\n" + 
    "               AND M.CON_ID=CC.CON_ID\n" + 
    "               AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "               AND UN.UNIT_ID = CC.UNIT_ID\n" + 
    "               AND RAN.RAN_ID (+) = M.RAN_ID\n" + 
    "               AND HD.HDISC_STATUS IN (?)\n" + 
    "               AND HD.HDISC_ID=?\n" + 
    "       GROUP BY\n" + 
    "               CC.CON_DESCRIPTION||DECODE(RAN.RAN_DESCRIPTION,NULL,NULL,' '||RAN.RAN_DESCRIPTION),\n" + 
    "               HD.HDISC_ID, \n" + 
    "               HD.ACC_ID,\n" + 
    "               HD.CNOTE_ID,\n" + 
    "               C.CLN_NAME||' '||C.CLN_LNAME_1||' '||C.CLN_LNAME_2, \n" + 
    "               C.CLN_FISCAL_ADDR,\n" + 
    "               C.CLN_FISC_STREET||' No.'||C.CLN_FISC_STREET_NUM||DECODE(C.CLN_FISC_INT_NUM, NULL,'',' Int.'||C.CLN_FISC_INT_NUM)||' Col. '||C.CLN_FISC_RESID_ZONE||' C.P. '||C.CLN_FISC_ZIP_CODE||' '||C.CLN_FISC_CITY||', '||C.CLN_FISC_STATE,\n" + 
    "               C.CLN_RFC, \n" + 
    "               HD.CREATED_DATETIME, MOV_PERCENT_TAX1, MOV_PERCENT_TAX2, MOV_PERCENT_TAX3," +
    "               UN.UNIT_DESCRIPTION \n" + 
    "   )\n" + 
    "   GROUP BY MOV_PRICE, MOV_SUBTOTAL, CON_DESCRIPTION, UNIT_DESCRIPTION \n" + 
    ")";
    
    private static final String GET_DATOS_BODY_FOLIO = 
    "SELECT '1' MOV_QUANTITY, TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE, " +
    "TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL, " +
    "replace(replace(replace(replace(replace(CON_DESCRIPTION,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CON_DESCRIPTION CONG_DESCRIPTION,\n" +
    "UNIT_DESCRIPTION\n" + 
    "FROM\n" + 
    "( \n" + 
    "   SELECT NVL(MOV_PRICE,0) MOV_PRICE, NVL(MOV_SUBTOTAL,0) MOV_SUBTOTAL, CON_DESCRIPTION, UNIT_DESCRIPTION \n" +
    "   FROM\n" + 
    "   (\n" + 
    "   SELECT      \n" + 
    "           (NVL(SUM(M.MOV_AMOUNT_DISCOUNT),0)) MOV_PRICE, \n" + 
    "           (NVL(SUM(M.MOV_AMOUNT_DISCOUNT),0)) MOV_SUBTOTAL, \n" + 
    "           CC.CON_DESCRIPTION, " +
    "           HD.HDISC_ID NUMDESCUENTO,\n" + 
    "           HD.FOL_ID,\n" + 
    "           HD.CNOTE_ID,\n" + 
    "           HD.CREATED_DATETIME FECHA_NOTA,\n" +
    "           UN.UNIT_DESCRIPTION\n" + 
    "   FROM    MOVEMENTS M,\n" + 
    "           FOLIOS F,\n" + 
    "           CLIENTS C,\n" + 
    "           CAT_CONCEPTS CC,\n" + 
    "           HIS_DISCOUNTS HD,\n" +
    "           CAT_CONCEPT_UNIT UN\n" + 
    "   WHERE           \n" + 
    "           M.FOL_ID = F.FOL_ID\n" + 
    "           AND M.FOL_ID = HD.FOL_ID\n" + 
    "           AND F.FOL_ID = HD.FOL_ID\n" + 
    "           AND F.CLN_ID = C.CLN_ID \n" + 
    "           AND M.CON_ID=CC.CON_ID\n" + 
    "           AND HD.CNOTE_ID = M.CNOTE_ID\n" +
    "           AND UN.UNIT_ID = CC.UNIT_ID\n" + 
    "           AND HD.HDISC_STATUS IN (?)\n" + 
    "           AND HD.HDISC_ID=?\n" + 
    "   GROUP BY\n" + 
    "           CON_DESCRIPTION,\n" + 
    "           HD.HDISC_ID, \n" + 
    "           HD.FOL_ID,\n" + 
    "           HD.CNOTE_ID,\n" + 
    "           HD.CREATED_DATETIME, MOV_PERCENT_TAX1, MOV_PERCENT_TAX2, MOV_PERCENT_TAX3," +
    "           UN.UNIT_DESCRIPTION\n" + 
    "   )\n" + 
    "   GROUP BY MOV_PRICE, MOV_SUBTOTAL, CON_DESCRIPTION, UNIT_DESCRIPTION\n" + 
    ")";

    public static List getDatosConceptos(long hDiscId, long accId,Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(Constants.APLICADO));
        lParams.add(new Long(hDiscId));
        String sSQL="";
        if(accId>0)
            sSQL=GET_DATOS_BODY_ACCOUNT;
        else
            sSQL=GET_DATOS_BODY_FOLIO;
        List lTmp = DataAccessObject.select(sSQL, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
    
            return lRet;
        } else
            return new ArrayList();
    }

    public static HashMap timbrarCFDI(String xmlCFDI,String xmlID, long Insys_id) throws Exception{
        HashMap hmRet = new HashMap();
        log.info("-- COMIENZA A REALIZAR EL TIMBRADO CFDI --");
        Process p;
        Date dNow = new Timestamp(System.currentTimeMillis());
        String resWS = "";
        try{
             //Se obtiene la ruta del .jar TimbrarCFDI.jar
            String sCommand = ConstantsMngr.getGeneralParameter(Constants.JAVA_EXE_JAR_TIMBRAR_40);
            
            
             // función para reemplazar caracteres 
             //String sXmlCFDI = ReplaceChar(xmlCFDI);
            
             //Se va formando la cadena con el comando que se ejecutará.
            // sCommand += " "+ "\""+ xmlCFDI.replaceAll("\n", "") +"\""+ " "+ "\""+ xmlID +"\""+ " "+ "\""+ userCFDI+"\""+ " "+ "\""+ passCFDI+"\""+ " "+ "\""+ urlWS+"\""+ " "+ "\""+ serverURI+"\"";
             sCommand += " "+ xmlID + " "+ Insys_id + " " + Constants.URL_STR + " " + Constants.DO_SCHEMA + " " + Constants.PASSWORD;
            //sCommand += " "+ xmlID + " "+ Insys_id + " " +  Constants.URL_STR + " " +  Constants.DO_SCHEMA + " " +  Constants.PASSWORD ;
             log.debug(sCommand);
             
             //***** Inicia el llamado al comando *******************************************
             p = Runtime.getRuntime().exec(sCommand);  
             
             BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
             String line = reader.readLine();
             resWS += line;
             while (line != null) {
                   line = reader.readLine();
                if(line != null)
                      resWS += line;
             }
             //Obtiene segundos del timeout del timbrado CFDI.
             long timeouttimbrado = CFDI40Mngr.getTimeSeconds();
             //Funcion que mata el  proceso en un tiempo determinado(timeout)
             waitForOrKill(p,timeouttimbrado,"",dNow);
             //Funcion que mata subprocesos forzosamente.
             p.destroy();
             //***** Termina el llamado al comando *****************************************
            
            
            //***** Inicia timbre de prueba
            //resWS = "<tfd:TimbreFiscalDigital xmlns:tfd=\"http://www.sat.gob.mx/TimbreFiscalDigital\" xsi:schemaLocation=\"http://www.sat.gob.mx/TimbreFiscalDigital http://www.sat.gob.mx/sitio_internet/cfd/TimbreFiscalDigital/TimbreFiscalDigitalv11.xsd\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" Version=\"1.1\" UUID=\"F4FCA257-1A8A-2E48-B813-223F80C7661F\" FechaTimbrado=\"2018-06-06T19:14:23\" RfcProvCertif=\"SCD110105654\" SelloCFD=\"hyDwVitBUY7G8pwUnfmIozcW7V/xZbrQt6fQm7zYDXlQkGXV+0gGYBo+BIQwTyi35qNSazJXaK88mxA726t4BkNhIkAgUSJHDNzKjqypU1I8dzTBCTBBndPvxfqB/ubRm9NfWYxQmY9dILpElQe0CTCt2G8VNgBQtDFBdecDRucjZRp11fIBF0bD/GOyVE4T41sL10DgIzH3lmjpYvvhW0zgb74bzScHAV53uQsRA3Vh4mAUYb/SnLQROuoE/p0ybX9HavX+AWsYxxsJCdFK7/LmfP4G1w8/jtMJvtDhctmQOIs3ksv68vplwgygBSEsPyA9cGhp3Oz2iCak9X802w==\" NoCertificadoSAT=\"00001000000401041203\" SelloSAT=\"zW6PZ+vcQ2fZNl2Psgt3tezGYLBzgqhv85cWHDCKHMnfkZ+ZWJluVqNf3hfaA+Ir13CNViAyEWivji/G6B61QFkSDBtG079uWcNGfvO91HmvFAWOKzJlcORaU9dgHPQyoMU8pggaRQcLocAKFQO7DgtJNGY+xj5YE7kuXhNLvJcITW/XNve034RkndcJalmyH42QFsSE8xfkGHgkQDsMN7LP9NvTfaxz3a+5tsFluk3UlMRxOyCGc2HGqXOJEgKzUT72bAUkGKa79ZdDwGcYrk0e3iwGyAVhtzVb3AJJsmg9bv44tLiUvLdJ9MOHgpICKaGrafkrjoe+S6ov+wa4vA==\"  />";
            //***** Termina timbre de prueba
            
            
            if(!resWS.startsWith("<tfd:TimbreFiscalDigital")){
                hmRet.put("XML", resWS);
                hmRet.put("XMLInvalido", xmlCFDI);
                log.debug("XML a timbrar " + xmlCFDI );
            } else {
                hmRet.put("UUID", getAttributeXMLString(resWS,"UUID"));
                hmRet.put("FechaTimbrado", getAttributeXMLString(resWS,"FechaTimbrado"));
                hmRet.put("SelloCFD", getAttributeXMLString(resWS,"SelloCFD"));
                hmRet.put("SelloSAT", getAttributeXMLString(resWS,"SelloSAT"));
                hmRet.put("NoCertificadoSAT", getAttributeXMLString(resWS,"NoCertificadoSAT"));
                hmRet.put("Version", getAttributeXMLString(resWS,"Version"));
                hmRet.put("RfcProvCertif", getAttributeXMLString(resWS,"RfcProvCertif"));
                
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
            log.debug("XML a timbrar " + xmlCFDI );
            log.error("Ocurrio un error al enviar la solicitud SOAP al Servidor: " + e.getMessage());
            throw new Exception("ERROR en CFDI: " + e);
        }
        log.info("-- TERMINA EL TIMBRADO CFDI --");
        return hmRet;
    }
    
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
            /*String resWS="<?xml version=\"1.0\"?><Acuse xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" RfcEmisor=\"AAA010101AAA\" Fecha=\"2013-01-01T18:08:10.906823\"><Folios xmlns=\"http://cancelacfd.sat.gob.mx\"><UUID>005C0D73-8A5E-E341-8AF9-83558D9DB011</UUID><EstatusUUID>201</EstatusUUID></Folios><Signature Id=\"SelloSAT\" xmlns=\"http://www.w3.org/2000/09/xmldsig#\"><SignedInfo><CanonicalizationMethod Algorithm=\"http://www.w3.org/TR/2001/REC-xml-c14n-20010315\" /><SignatureMethod Algorithm=\"http://www.w3.org/2001/04/xmldsig-more#hmac-sha512\" /><Reference URI=\"\"><Transforms>\n" + 
            "<Transform Algorithm=\"http://www.w3.org/TR/1999/REC-xpath-19991116\"><XPath>not(ancestor-or-self::*[local-name()='Signature'])</XPath></Transform></Transforms><DigestMethod Algorithm=\"http://www.w3.org/2001/04/xmlenc#sha512\" /><DigestValue>BjmcR9qAMVjIyDSmPpp9z29ET95nKZ+5OG1+tsX2FHCoAbG4ke02eBmrj04EAaErEKxR7z3OL1vX7GZhTQeXNA==</DigestValue></Reference></SignedInfo><SignatureValue>PRUEBAs3Vh7XjOpPasAskqXdrrRSazgqZcq0VoT9jLNmvibxuGWZ4wp2QKFrFANbku63Tg//DZFH7x6BJ4B6kv268gWg==</SignatureValue><KeyInfo><KeyName>22001088888800000093</KeyName><KeyValue><RSAKeyValue><Modulus>yxMvUucuS+s3aeWTFZvJrrFWIdes7kIDJmO7DA5DP+ZTapofNt37fgeIHlTUdAVvd/fDKhfiwNSh+vbrNbD58X3UEdQor3ngb6zpjrDjgYsedckPLv6fro4DO0NXLCdALFqhN8ARyX77kYBnvIj1fOSVp401Vc3urLUtiEm16Kle3tOyWhfjgFzdK3oAIXF8oeei/GburWbJnpP+NeGaHVE5bkxLCBp5757nKVonXwzpfpEGuBp204NGkI2/jyA2EH8wyRN4yUvzjT7IJYrHng23klRDlJoRYwa98QQPdQSTpcrlNu8nLhpQdI/zMTLoNF2NiBCkQNuAMacKhnvlVw==</Modulus><Exponent>AQAB</Exponent></RSAKeyValue></KeyValue></KeyInfo></Signature></Acuse>";*/
            hmRet.put("XML", resWS);
        } catch (Exception e) {
            log.error("Ocurrio un error al enviar la solicitud SOAP al Servidor: " + e.getMessage());
            throw new Exception("ERROR en Cancelacion CFDI: " + e);
        }
        return hmRet;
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
            log.error("error getSOAPResponse: " + ex.getMessage());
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
    
    
    
    /**
     * Starting point for the SAAJ - SOAP Client Testing
     */
     public static void main(String args[]) {
        try {
            // Create SOAP Connection
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();

            // Send SOAP Message to SOAP Server
            String url = "http://www.i-factura.mx/pruebas/ws_timbre/timbrar.php";
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequestCancela(), url);

            // Process the SOAP Response
            printSOAPResponse(soapResponse);

            soapConnection.close();
        } catch (Exception e) {
            System.err.println("Error occurred while sending SOAP Request to Server");
            e.printStackTrace();
        }
    }
        /*
        private static SOAPMessage createSOAPRequest() throws Exception {
            MessageFactory messageFactory = MessageFactory.newInstance();
            SOAPMessage soapMessage = messageFactory.createMessage();
            SOAPPart soapPart = soapMessage.getSOAPPart();
    
            String serverURI = "http://www.i-factura.mx/";
    
            // SOAP Envelope
            SOAPEnvelope envelope = soapPart.getEnvelope();
            envelope.addNamespaceDeclaration("example", serverURI);
    
            // SOAP Body
            SOAPBody soapBody = envelope.getBody();
            SOAPElement soapBodyElem = soapBody.addChildElement("TimbrarFactura", "example");
            SOAPElement soapBodyElem1 = soapBodyElem.addChildElement("XMLCFDI", "example");
            soapBodyElem1.addTextNode("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + 
            "<cfdi:Comprobante xmlns:cfdi=\"http://www.sat.gob.mx/cfd/3\" xmlns:implocal=\"http://www.sat.gob.mx/implocal\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/3 http://www.sat.gob.mx/sitio_internet/cfd/3/cfdv32.xsd http://www.sat.gob.mx/implocal http://www.sat.gob.mx/sitio_internet/cfd/implocal/implocal.xsd\" version=\"3.2\" serie=\"NI\" folio=\"18198\" fecha=\"2013-10-09T08:39:59\" sello=\"esFo+Lzq0x9gmsGxLj+OMhtjEUhzdFNmS+Z6N7M+3wQTotzwx3xrDRTCTfq/KSXegJA+F/whHMP2SH2xT8v+gRNAGndXewPwcww3x75I0gg56VS/u8f/co0pJI7JMbb7N1ZSu8XY4yAmRynjUf5yQpatWXgFLFShURyrmFCljWo=\" formaDePago=\"PAGO EN UNA SOLA EXHIBICION\" noCertificado=\"00001000000203208383\" certificado=\"MIIEsDCCA5igAwIBAgIUMDAwMDEwMDAwMDAyMDMyMDgzODMwDQYJKoZIhvcNAQEFBQAwggGVMTgwNgYDVQQDDC9BLkMuIGRlbCBTZXJ2aWNpbyBkZSBBZG1pbmlzdHJhY2nDs24gVHJpYnV0YXJpYTEvMC0GA1UECgwmU2VydmljaW8gZGUgQWRtaW5pc3RyYWNpw7NuIFRyaWJ1dGFyaWExODA2BgNVBAsML0FkbWluaXN0cmFjacOzbiBkZSBTZWd1cmlkYWQgZGUgbGEgSW5mb3JtYWNpw7NuMSEwHwYJKoZIhvcNAQkBFhJhc2lzbmV0QHNhdC5nb2IubXgxJjAkBgNVBAkMHUF2LiBIaWRhbGdvIDc3LCBDb2wuIEd1ZXJyZXJvMQ4wDAYDVQQRDAUwNjMwMDELMAkGA1UEBhMCTVgxGTAXBgNVBAgMEERpc3RyaXRvIEZlZGVyYWwxFDASBgNVBAcMC0N1YXVodMOpbW9jMRUwEwYDVQQtEwxTQVQ5NzA3MDFOTjMxPjA8BgkqhkiG9w0BCQIML1Jlc3BvbnNhYmxlOiBDZWNpbGlhIEd1aWxsZXJtaW5hIEdhcmPDrWEgR3VlcnJhMB4XDTEzMDMwOTE1MDIxNFoXDTE3MDMwOTE1MDIxNFowgfExMDAuBgNVBAMTJ0FMSU1FTlRPUyBTRUxFQ1RPUyBERUwgTk9SRVNURSBTQSBERSBDVjEwMC4GA1UEKRMnQUxJTUVOVE9TIFNFTEVDVE9TIERFTCBOT1JFU1RFIFNBIERFIENWMTAwLgYDVQQKEydBTElNRU5UT1MgU0VMRUNUT1MgREVMIE5PUkVTVEUgU0EgREUgQ1YxJTAjBgNVBC0THEFTTjg2MDMwNzhBNCAvIEpFVkY2OTAxMTZLUzMxHjAcBgNVBAUTFSAvIEpFVkY2OTAxMTZITkxSWlIwNjESMBAGA1UECxMJTU9OVEVSUkVZMIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCjhMWAphSi8dXWEZOeK9W9ececUGTjNT9sYVrHU6xhoXT5SmprHyFpOXfI5qJwvtqCAXkq2Xj9oqk1NaSpipCTQ7daB5jAD7EseaAolMiJY2U/3GHOoY0k/EzCUa63WRK3OBvIU2BhzYFIAlCignJlRwd5Pbgsi34/1K6qawbHAwIDAQABox0wGzAMBgNVHRMBAf8EAjAAMAsGA1UdDwQEAwIGwDANBgkqhkiG9w0BAQUFAAOCAQEAhZXdyjbTgVuWVOHIAVir4mtjSbbNdTocJcG78rxUdJb2BixTcdOcMy2ldxfS8qbzACqWzM/+id5sksb7CbgoQVN6aYcZQSYkmE05egBYhOukR2ZUoboM3GrmvhyXTv1OCriNjr1Twoj3Kf0amDWK4XqXPVLioc88NXY8dG7Fw/wgcrNRBjFie4MlMmY7v5+4KWpIn2koWUQjz7v/c30AmyGsVxxljuIUlw8nra94Gdo7uGb3xNgOsVoG8XkPyPXbf4xDhfjTsCEEa8cWe4YkgWNPzJ9izsJGjTAWSKCKTpt8jYEAfHnSm3rkryjGbHmYwGB5B0CV46tGWlWkVHVMsA==\" subTotal=\"356.04\" TipoCambio=\"1.0000000000\" Moneda=\"MXN\" total=\"413.00\" metodoDePago=\"NO IDENTIFICADO\" tipoDeComprobante=\"ingreso\" LugarExpedicion=\"TORREON, COAHUILA\" NumCtaPago=\"NO IDENTIFICADO\">\n" + 
            "                    <cfdi:Emisor rfc=\"ASN8603078A4\" nombre=\"ALIMENTOS SELECTOS DEL NORESTE, S.A. DE C.V.\">\n" + 
            "                        <cfdi:DomicilioFiscal calle=\"AV. FUNDIDORA\" noExterior=\"501\" noInterior=\"LOCAL 54\" colonia=\"OBRERA\" municipio=\"MONTERREY\" estado=\"NUEVO LEON\" pais=\"MEXICO\" codigoPostal=\"64010\" />\n" + 
            "                        <cfdi:ExpedidoEn calle=\"BLVD. INDEPENDENCIA\" noExterior=\"1133\" noInterior=\"L-1 OTE\" colonia=\"COL. GRANJAS SAN ISIDRO\" municipio=\"TORREON\" estado=\"COAHUILA\" pais=\"MEXICO\" codigoPostal=\"27130\" />\n" + 
            "                        <cfdi:RegimenFiscal Regimen=\"PERSONA MORAL REGIMEN GENERAL DE LEY\" />\n" + 
            "                  </cfdi:Emisor>\n" + 
            "                    <cfdi:Receptor rfc=\"AUNM86021HU9\" nombre=\"MIGUEL ANGEL AGUILAR NAVA\">\n" + 
            "                        <cfdi:Domicilio calle=\"NIÑOS HEROES \" noExterior=\"843\" colonia=\"CENTRO \" municipio=\"TORREON \" estado=\"COAHUILA\" pais=\"MEXICO\" codigoPostal=\"27000\" />\n" + 
            "                  </cfdi:Receptor>\n" + 
            "                    <cfdi:Conceptos>\n" + 
            "<cfdi:Concepto cantidad=\"1.00\" unidad=\"NOAPLICA\" descripcion=\"CONSUMO GRAVADO AL 16%\" valorUnitario=\"356.03\" importe=\"356.03\" />\n" + 
            "</cfdi:Conceptos>\n" + 
            "                    <cfdi:Impuestos totalImpuestosRetenidos=\"0.00\" totalImpuestosTrasladados=\"56.96\">\n" + 
            "<cfdi:Traslados>\n" + 
            "<cfdi:Traslado impuesto=\"IVA\" tasa=\"16\" importe=\"56.96\" />\n" + 
            "</cfdi:Traslados>\n" + 
            "</cfdi:Impuestos></cfdi:Comprobante>\n");
            SOAPElement soapBodyElem2 = soapBodyElem.addChildElement("ID", "example");
            soapBodyElem2.addTextNode("A123");
            SOAPElement soapBodyElem3 = soapBodyElem.addChildElement("USUARIO", "example");
            soapBodyElem3.addTextNode("AAA010101AAA");
            SOAPElement soapBodyElem4 = soapBodyElem.addChildElement("PWD", "example");
            soapBodyElem4.addTextNode("PWD");
    
            MimeHeaders headers = soapMessage.getMimeHeaders();
            headers.addHeader("SOAPAction", serverURI  + "TimbrarFactura");
    
            soapMessage.saveChanges();
    
            /* Print the request message */
            /*
            System.out.print("Request SOAP Message = ");
            soapMessage.writeTo(System.out);
            System.out.println();
            * /
    
            return soapMessage;
        }*/
        
    private static SOAPMessage createSOAPRequestCancela() throws Exception {
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
    
        String serverURI = "http://www.i-factura.mx/";
    
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("example", serverURI);
    
        // SOAP Body
        SOAPBody soapBody = envelope.getBody();
        SOAPElement soapBodyElem = soapBody.addChildElement("CancelarFactura", "example");
        SOAPElement soapBodyElem1 = soapBodyElem.addChildElement("UUID", "example");
        soapBodyElem1.addTextNode(XmlDSG.createCancelacionXML("2013-11-13T10:21:28", "AAA010101AAA", "0004595B-4D4C-E341-8ABC-4B6EED76979F","C:/gn/factElectro/CSD01_AAA010101AAA.cer","C:/gn/factElectro/CSD01_AAA010101AAA.key","12345678a"));
        //soapBodyElem1.addTextNode("<?xml version=\"1.0\" encoding=\"UTF-8\"?><Cancelacion xmlns=\"http://cancelacfd.sat.gob.mx\" xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" Fecha=\"2012-09-30T14:14:40\" RfcEmisor=\"AAA010101AAA\"><Folios><UUID>AA97B177-9383-4934-8543-0F91A7A02836</UUID></Folios><Signature xmlns=\"http://www.w3.org/2000/09/xmldsig#\"><SignedInfo><CanonicalizationMethod Algorithm=\"http://www.w3.org/TR/2001/REC-xml-c14n-20010315\" /><SignatureMethod Algorithm=\"http://www.w3.org/2000/09/xmldsig#rsa-sha1\" /><Reference URI=\"\"><Transforms><Transform Algorithm=\"http://www.w3.org/2000/09/xmldsig#enveloped-signature\" /></Transforms><DigestMethod Algorithm=\"http://www.w3.org/2000/09/xmldsig#sha1\" /><DigestValue>TmYO2ZK+wpqh6OLirdbntds9dFg=</DigestValue></Reference></SignedInfo><SignatureValue>OjXZOASLum2/DYwBr6IhUnNhsws/CN7ppXOojRu0WK0iAiu7v484h8zVB3P+jzNL80agSyNgjebpJZ4Rsw3FG8dtOR7+A2wRumNVXr5O5imCh+MyUJsemQz1h0Ple/gNwJ3dpLfzYab/2UGnOFepCxelO9Oavn59iw2hcGT7+Fk=</SignatureValue><KeyInfo><X509Data><X509IssuerSerial><X509IssuerName>1.2.840.113549.1.9.2=Responsable: Héctor Ornelas Arciga,2.5.4.45=SAT970701NN3,L=Coyoacán,ST=Distrito Federal,C=MX,2.5.4.17=06300,STREET=Av. Hidalgo 77\\, Col. Guerrero,1.2.840.113549.1.9.1=asisnet@pruebas.sat.gob.mx,OU=Administración de Seguridad de la Información,O=Servicio de Administración Tributaria,CN=A.C. de pruebas</X509IssuerName><X509SerialNumber>286524172099382162235533054511188021807429465655</X509SerialNumber></X509IssuerSerial><X509Certificate>MIIEdDCCA1ygAwIBAgIUMjAwMDEwMDAwMDAxMDAwMDU4NjcwDQYJKoZIhvcNAQEFBQAwggFvMRgwFgYDVQQDDA9BLkMuIGRlIHBydWViYXMxLzAtBgNVBAoMJlNlcnZpY2lvIGRlIEFkbWluaXN0cmFjacOzbiBUcmlidXRhcmlhMTgwNgYDVQQLDC9BZG1pbmlzdHJhY2nDs24gZGUgU2VndXJpZGFkIGRlIGxhIEluZm9ybWFjacOzbjEpMCcGCSqGSIb3DQEJARYaYXNpc25ldEBwcnVlYmFzLnNhdC5nb2IubXgxJjAkBgNVBAkMHUF2LiBIaWRhbGdvIDc3LCBDb2wuIEd1ZXJyZXJvMQ4wDAYDVQQRDAUwNjMwMDELMAkGA1UEBhMCTVgxGTAXBgNVBAgMEERpc3RyaXRvIEZlZGVyYWwxEjAQBgNVBAcMCUNveW9hY8OhbjEVMBMGA1UELRMMU0FUOTcwNzAxTk4zMTIwMAYJKoZIhvcNAQkCDCNSZXNwb25zYWJsZTogSMOpY3RvciBPcm5lbGFzIEFyY2lnYTAeFw0xMjA3MjcxNzAyMDBaFw0xNjA3MjcxNzAyMDBaMIHbMSkwJwYDVQQDEyBBQ0NFTSBTRVJWSUNJT1MgRU1QUkVTQVJJQUxFUyBTQzEpMCcGA1UEKRMgQUNDRU0gU0VSVklDSU9TIEVNUFJFU0FSSUFMRVMgU0MxKTAnBgNVBAoTIEFDQ0VNIFNFUlZJQ0lPUyBFTVBSRVNBUklBTEVTIFNDMSUwIwYDVQQtExxBQUEwMTAxMDFBQUEgLyBIRUdUNzYxMDAzNFMyMR4wHAYDVQQFExUgLyBIRUdUNzYxMDAzTURGUk5OMDkxETAPBgNVBAsTCFVuaWRhZCAxMIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC2TTQSPONBOVxpXv9wLYo8jezBrb34i/tLx8jGdtyy27BcesOav2c1NS/Gdv10u9SkWtwdy34uRAVe7H0a3VMRLHAkvp2qMCHaZc4T8k47Jtb9wrOEh/XFS8LgT4y5OQYo6civfXXdlvxWU/gdM/e6I2lg6FGorP8H4GPAJ/qCNwIDAQABox0wGzAMBgNVHRMBAf8EAjAAMAsGA1UdDwQEAwIGwDANBgkqhkiG9w0BAQUFAAOCAQEATxMecTpMbdhSHo6KVUg4QVF4Op2IBhiMaOrtrXBdJgzGotUFcJgdBCMjtTZXSlq1S4DG1jr8p4NzQlzxsdTxaB8nSKJ4KEMgIT7E62xRUj15jI49qFz7f2uMttZLNThipunsN/NF1XtvESMTDwQFvas/Ugig6qwEfSZc0MDxMpKLEkEePmQwtZD+zXFSMVa6hmOu4M+FzGiRXbj4YJXn9Myjd8xbL/c+9UIcrYoZskxDvMxc6/6M3rNNDY3OFhBK+V/sPMzWWGt8S1yjmtPfXgFs1t65AZ2hcTwTAuHrKwDatJ1ZPfa482ZBROAAX1waz7WwXp0gso7sDCm2/yUVww==</X509Certificate></X509Data></KeyInfo></Signature></Cancelacion>");
        SOAPElement soapBodyElem2 = soapBodyElem.addChildElement("USUARIO", "example");
        soapBodyElem2.addTextNode("AAA010101AAA");
        SOAPElement soapBodyElem3 = soapBodyElem.addChildElement("PWD", "example");
        soapBodyElem3.addTextNode("PWD");
    
        MimeHeaders headers = soapMessage.getMimeHeaders();
        headers.addHeader("SOAPAction", serverURI  + "CancelarFactura");
    
        soapMessage.saveChanges();
    
        /* Print the request message */
        /*
        System.out.print("Request SOAP Message = ");
        soapMessage.writeTo(System.out);
        System.out.println();
        */
    
        return soapMessage;
    }
    
        /**
         * Method used to print the SOAP Response
         */
        private static void printSOAPResponse(SOAPMessage soapResponse) throws Exception {
            
            StringWriter stringWriter = new StringWriter();
            Result result = new StreamResult(stringWriter);
            TransformerFactory factory = TransformerFactory.newInstance();
            Transformer transformer = factory.newTransformer();
            Source sourceContent = soapResponse.getSOAPPart().getContent();
            transformer.transform(sourceContent, result);
            String strBody = stringWriter.getBuffer().toString();
    
            String resultado = parseXMLForTag(strBody, "return");  
            log.debug("Resultado: " +  resultado);
            
            String estatusUUID = parseXMLForTag(resultado, "EstatusUUID");  
            log.debug("EstatusUUID: " +  estatusUUID);
        }
        
        public static String parseXMLForTag(String xml, String tag) throws Exception{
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
                 throw e;
             }
         }
         
         private static String addTimbradoXML(String xmlCFDI, String timbrado) throws Exception{
             String tagCierraComprobante = "\n</cfdi:Comprobante>";
             String sTmp = "  <cfdi:Complemento>\n    " + timbrado + "  </cfdi:Complemento>" + tagCierraComprobante;
             return xmlCFDI.replaceAll(tagCierraComprobante, sTmp);
         }
         
    private static final String GET_INVOICES_TO_CFDI = 
         "select hi.ccc_period, hi.acc_id, hi.invoice_id, c.CLN_NAME, c.CLN_LNAME_1, c.CLN_LNAME_2,\n" + 
         "       hi.sub_id, hi.sec_id " +
         "from his_invoice hi,\n" + 
         "     clients c\n" + 
         "where 1=1\n" + 
         "and hi.cln_id = c.cln_id\n" + 
         "and hi.sub_id = ? \n" + 
         "and hi.sec_id = ? \n" + 
         "and hi.ccc_period = ? \n" + 
         "and NOT exists (\n" + 
         "    select 1 from his_invoice_x_xml hixml\n" + 
         "    where 1=1\n" + 
         "    and hixml.invoice_id = hi.invoice_id\n" + 
         ")\n" +
         "and exists (\n" + 
         "    select 1 from his_movements hm\n" + 
         "    where 1=1\n" + 
         "    and hm.APPLY_INVOICE_ID = hi.INVOICE_ID\n" + 
         "    and hm.MOV_SUBTOTAL != 0\n" + 
         "    and hm.MOV_APPLY_PERIOD = hi.ccc_period\n" + 
         ")";
         
        public static List getInvoicesToCFDI(String subId, String secId, String cccPeriod) throws SQLException{
            List lRet = new ArrayList();
            List lParams = new ArrayList();
            lParams.add( subId );
            lParams.add( secId );
            lParams.add( cccPeriod );
            
            for(Iterator it = DataAccessObject.select(GET_INVOICES_TO_CFDI, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); ){
                lRet.add( HisInvoiceDO.buildFromDO( (HashMap)it.next() ) );
            }
            
            return lRet;
        }
         
         
        private static final String GET_INVOICE_ROUTE_REGS =
        "select count(hi.invoice_id) TOTAL,\n" + 
        "       count(hixml.invoice_id) TIMBRADOS_ANTERIORMENTE\n" + 
        "from his_invoice hi,\n" + 
        "     clients c,\n" + 
        "     his_invoice_x_xml hixml\n" + 
        "where 1=1\n" + 
        "and hi.cln_id = c.cln_id\n" + 
        "and hi.sub_id = ? \n" + 
        "and hi.sec_id = ? \n" + 
        "and hi.INVOICE_ID = hixml.INVOICE_ID (+)\n" + 
        "and hi.ccc_period = ?\n" +
        "and exists (\n" + 
        "    select 1 from his_movements hm\n" + 
        "    where 1=1\n" + 
        "    and hm.APPLY_INVOICE_ID = hi.INVOICE_ID\n" + 
        "    and hm.MOV_SUBTOTAL != 0\n" + 
        "    and hm.MOV_APPLY_PERIOD = hi.ccc_period\n" + 
        ")";
        
    public static HashMap getInvoiceRouteRegs(String subId, String secId, String cccPeriod) throws SQLException{
        HashMap hmRet = new HashMap();
        List lParams = new ArrayList();
        lParams.add( subId );
        lParams.add( secId );
        lParams.add( cccPeriod );
        
        for(Iterator it = DataAccessObject.select(GET_INVOICE_ROUTE_REGS, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); ){
            hmRet = (HashMap)it.next();
        }
        
        return hmRet;
    }
    
    private static final String GET_ATTEMPS_TIMEOUT = 
    "SELECT  VALUE \n" + 
    "   FROM GENERAL_PARAMETERS\n" + 
    "   WHERE NAME = ?";
    
    public static long getAttemptsTimeOut(String sName, Connection con) throws SQLException{
        long lRet = 1;
        List lParams = new ArrayList();
        lParams.add(sName);
        for(Iterator it = DataAccessObject.select(GET_ATTEMPS_TIMEOUT, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            lRet = Long.parseLong((String)((HashMap)it.next()).get("VALUE"));
        }
        return lRet;
    }
    
    private static final String GET_PARAM_FACT_SUBSEC_CFDI = 
    "SELECT INSYS.INSYS_ID, INSYS.RFC_COMPANY, INSYS.NOMBRE_EMPRESA, INSYS.COMPANY_STREET, \n" + 
    "        INSYS.COMPANY_EXT_NUMBER, INSYS.COMPANY_REZID_ZONE, INSYS.COMPANY_CITY, INSYS.COMPANY_STATE, \n" + 
    "        INSYS.COMPANY_COUNTRY, COMPANY_CP2, REGIMEN_SAT, FACT_UBICACION, CVE_UBICACION,CVE_REGIMEN_FISCAL,\n" + 
    "        ( SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?  ) DIGESTION_ENCRYPTION,\n" + 
    "        USER_SERVICE, PASSWORD_SERVICE, URL_WEBSERVICE, URI_SERVER,PERCENT_TAX\n" + 
    "FROM INVOICE_SYSTEM INSYS\n" + 
    "    INNER JOIN CFDI_CONF_SERVICE CFDI ON (CFDI.INSYS_ID = INSYS.INSYS_ID)\n" + 
    "WHERE INSYS.INSYS_ID IN (SELECT INSYS_ID FROM SUB_X_SEC WHERE SUB_ID = ? AND SEC_ID = ?)";
    
    /** Funcion que regresa una lista que contiene la consulta de los filtros especificados en la tabla 
     *  de XXFC.XXFC_CTC_CAT_PARAMETROS.
     * @sub     subsistema a filtrar
     * @sec     sector a filtrar
     * @param   con, es la conexion.
     * @return  regresa una lista con la consulta de parametros generales utilizados en la generacion de la factura.
     * @throws SQLException, en caso de que ocurra un error.
     */
    public static List getParametrosFacturaSubSecCFDI(long sub, long sec, Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add( Constants.DIGESTION_ENCRYPTION );
        lParams.add( new Long( sub) );
        lParams.add( new Long( sec) );
        return DataAccessObject.select(GET_PARAM_FACT_SUBSEC_CFDI, lParams, con, new ConnectorVO());
    }
    
    private static final String GET_INVOICE_CFDI = 
    "SELECT HIXML.INVOICE_ID, HIXML.DATETIME_CERTIFICATION, HIXML.UUID, HIXML.SERIE_TRANSACTION_ID,\n" + 
    "       CSF.CERT_PATH, CSF.KEY_PATH, CSF.PASSWORD_KEY, CFDI.USER_SERVICE, CFDI.PASSWORD_SERVICE,\n" + 
    "       CFDI.URL_WEBSERVICE, CFDI.URI_SERVER, INSYS.RFC_COMPANY\n" + 
    "FROM HIS_INVOICE_X_XML HIXML,\n" + 
    "     CFD_SERIES_FOLIOS CSF,\n" + 
    "     CFDI_CONF_SERVICE CFDI,\n" + 
    "     INVOICE_SYSTEM INSYS\n" + 
    "WHERE 1=1\n" + 
    "AND HIXML.SERIE_TRANSACTION_ID = CSF.SERIE_TRANSACTION_ID\n" + 
    "AND CSF.INSYS_ID = CFDI.INSYS_ID\n" + 
    "AND INSYS.INSYS_ID = CFDI.INSYS_ID\n" + 
    "AND HIXML.INVOICE_ID = ?";
    
    private static final String GET_CNOTE_CFDI = 
    "SELECT HIXML.INVOICE_ID, HIXML.DATETIME_CERTIFICATION, HIXML.UUID, HIXML.SERIE_TRANSACTION_ID,\n" + 
    "       CSF.CERT_PATH, CSF.KEY_PATH, CSF.PASSWORD_KEY, CFDI.USER_SERVICE, CFDI.PASSWORD_SERVICE,\n" + 
    "       CFDI.URL_WEBSERVICE, CFDI.URI_SERVER, INSYS.RFC_COMPANY\n" + 
    "FROM HIS_INVOICE_X_XML HIXML,\n" + 
    "     CFD_SERIES_FOLIOS CSF,\n" + 
    "     CFDI_CONF_SERVICE CFDI,\n" + 
    "     INVOICE_SYSTEM INSYS\n" + 
    "WHERE 1=1\n" + 
    "AND HIXML.SERIE_TRANSACTION_ID = CSF.SERIE_TRANSACTION_ID\n" + 
    "AND CSF.INSYS_ID = CFDI.INSYS_ID\n" + 
    "AND INSYS.INSYS_ID = CFDI.INSYS_ID\n" + 
    "AND HIXML.CNOTE_ID = ?";
    
    public static HashMap getInvoiceCFDI(long id, Connection con,String tipo) throws SQLException {
        HashMap hmRet = new HashMap();
        List lParams = new ArrayList();
        lParams.add( new Long( id ) );
        List lTmp = DataAccessObject.select(tipo.equals("INVOICE") ? GET_INVOICE_CFDI:GET_CNOTE_CFDI, lParams, con, new ConnectorVO());
        if(!lTmp.isEmpty())
            hmRet = (HashMap)lTmp.get(0);
        return hmRet;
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
    
    public static HashMap cancelaUUIDCFDI(long id, String sUUID, Connection conGlobal,String tipo) throws SQLException, FileNotFoundException, SCAException, Exception{
        HashMap hmRet = new HashMap();
        String cancelado = "NO";
        String estatusUUID = "";
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
        //Obtiene los parametros generales para usar en la factura
        HashMap hmCFDI = getInvoiceUUIDCFDI(id, sUUID, conGlobal);
        //Obtiene datos de servicio de timbrado
        CfdiConfServiceDO doWSService = null;
        HisInvoiceXMLDO doXML = null;
        CfdSeriesFoliosDO doCFD = null;
        InvoiceSystemDO doInsys = null;
        if(!hmCFDI.isEmpty()){
            doWSService = (CfdiConfServiceDO)CfdiConfServiceDO.buildFromDO(hmCFDI);
            doXML = (HisInvoiceXMLDO)HisInvoiceXMLDO.buildFromDO(hmCFDI);
            doCFD = (CfdSeriesFoliosDO)CfdSeriesFoliosDO.buildFromDO(hmCFDI);
            doInsys = (InvoiceSystemDO)InvoiceSystemDO.buildFromDO(hmCFDI);
            //F IXME Borrar estos hardcode
            //doCFD.setCertPath("C:\\gn\\factElectro\\00001000000202333760.cer");
            //doCFD.setKeyPath("C:\\gn\\factElectro\\gnn9706053s3_1211131010s.key");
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
    
    private static final String GET_INVOICE_CFDI_UUID = 
    "SELECT HIXML.INVOICE_ID, HIXML.DATETIME_CERTIFICATION, HIXML.UUID, HIXML.SERIE_TRANSACTION_ID,\n" + 
    "       CSF.CERT_PATH, CSF.KEY_PATH, CSF.PASSWORD_KEY, CFDI.USER_SERVICE, CFDI.PASSWORD_SERVICE,\n" + 
    "       CFDI.URL_WEBSERVICE, CFDI.URI_SERVER, INSYS.RFC_COMPANY\n" + 
    "FROM HIS_INVOICE_X_XML HIXML,\n" + 
    "     CFD_SERIES_FOLIOS CSF,\n" + 
    "     CFDI_CONF_SERVICE CFDI,\n" + 
    "     INVOICE_SYSTEM INSYS\n" + 
    "WHERE 1=1\n" + 
    "AND HIXML.SERIE_TRANSACTION_ID = CSF.SERIE_TRANSACTION_ID\n" + 
    "AND CSF.INSYS_ID = CFDI.INSYS_ID\n" + 
    "AND INSYS.INSYS_ID = CFDI.INSYS_ID\n" + 
    "AND HIXML.INVOICE_ID = ? \n" +
    "AND HIXML.UUID = ?";
    
    public static HashMap getInvoiceUUIDCFDI(long id, String sUUID, Connection con) throws SQLException {
        HashMap hmRet = new HashMap();
        List lParams = new ArrayList();
        lParams.add( new Long( id ) );
        lParams.add( sUUID );
        List lTmp = DataAccessObject.select(GET_INVOICE_CFDI_UUID, lParams, con, new ConnectorVO());
        if(!lTmp.isEmpty())
            hmRet = (HashMap)lTmp.get(0);
        return hmRet;
    }
    private static final String GET_UUID_CFDI = 
    "SELECT DISTINCT  HXML.UUID FROM MOVEMENTS MOV \n" + 
    "INNER JOIN HIS_MOVEMENTS HM ON MOV.MOV_ID = HM.MOV_ID\n" + 
    "INNER JOIN HIS_INVOICE_X_XML HXML ON HM.APPLY_INVOICE_ID = HXML.INVOICE_ID\n" + 
    "WHERE 1=1 \n" +
    "  AND HM.MOV_APPLY_PERIOD = HM.INVOICE_PERIOD \n " +
    "  AND MOV.AND MOV.HDISC_ID = ?";

    public static List getUUIDCFDI(long invoiceId,Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add( new Long(invoiceId));
        
        List lTmp = DataAccessObject.select(GET_UUID_CFDI, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
        
            return lRet;
        } else
            return new ArrayList();
    }
    private static final String SQL_XML_SUBSEC_CFDI33  = "BEGIN EXECUTE_XML_SUBSEC_CFDI33(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";
    
    public static String[] executeXmlInvoiceProcessCCNoteCFDI40(long cNoteId, 
                                                   HashMap hmTimbrado,
                                                   String originalString, 
                                                   String encryptedString, 
                                                   long folId,
                                                   long accId,
                                                   long lNumberProcess, 
                                                   Connection con, 
                                                   String sSeqFolioSAT,
                                                   long lSerieId,
                                                   HashMap hmParamGen,
                                                   String montoTotal, String metodoPago, String formaPago,String XmlType) throws Exception {
        String[] sRes= new String[2];
        log.info("\n-- SE COMIENZA GENERA EL XML Y SE REGISTRA EN LA BASE DE DATOS --");
        try {   
                OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_SUBSEC_CFDI33);
                String xml = (String)hmTimbrado.get("XML");
                Reader reader = new StringReader(xml);
                
                cs.setLong(1,0);
                cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ) );
                cs.setCharacterStream(3, reader, xml.length());
                cs.setString(4,originalString);
                cs.setString(5,encryptedString);
                cs.setLong(6,folId);
                cs.setLong(7,lNumberProcess);
                cs.setLong(8,accId);
                cs.setString(9,"");
                cs.setLong(10,cNoteId);
                cs.setString(11,sSeqFolioSAT);
                //Se agrega el id de la serie en CFD_SERIES_FOLIOS
                cs.setLong(12,lSerieId);
                cs.setString(13,Constants.CFDI_VERSION_40);
                cs.setString(14, (String)hmTimbrado.get("UUID"));
                cs.setString(15, (String)hmTimbrado.get("LUGAR_EMISION"));
                cs.setString(16, (String)hmTimbrado.get("FECHAHORA_EMISION"));
                cs.setString(17, (String)hmTimbrado.get("SelloSAT"));
                cs.setString(18, (String)hmTimbrado.get("CadenaOriginalCertificacion"));
                cs.setString(19, (String)hmTimbrado.get("FechaTimbrado"));
                cs.setString(20, (String)hmTimbrado.get("SelloCFD"));
                cs.setString(21, (String)hmTimbrado.get("NoCertificadoSAT"));
                cs.setString(22, montoTotal);
                cs.setString(23, metodoPago);
                cs.setString(24, (String)hmTimbrado.get("Version"));
                cs.setString(25, (String)hmTimbrado.get("RfcProvCertif"));
                cs.setString(26, formaPago);
                cs.setString(27, XmlType);
                cs.registerOutParameter(28, OracleTypes.VARCHAR, "P_RES");
                cs.execute();
                sRes[0] = cs.getString(28);
                log.debug("sRes->"+sRes[0]);
                cs.close();
                //sSeqFolioSAT = "CN"+"_"+"ANT"+cNoteId;//Arma el nombre del XML del anticipo.
                sRes[1] = nombrarXML(0L, folId, cNoteId, accId, "", sSeqFolioSAT);
            }catch (Exception e) {
                  throw e;
            }
        return sRes;  
    }
    private static String nombrarXML(long invoiceId, long folId, long cNoteId, 
                                    long accId, String cccPeriod, String sSeqFolioSAT) throws SQLException {
        String prefijo= getGeneralParameter("REP_PREFIX_NAME");
        Date dNow = new Date();
        String formatoFecha = Constants.DOMICILIACION_DATE_FORMAT.format(dNow);
        
        if( invoiceId > 0L ){
            if( folId > 0L )
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + invoiceId) + "_" + pad("000000000000", "" + folId) + ".xml";
            else
                return prefijo + "_" + cccPeriod + "_" + pad("000000","" + accId) + ".xml";
        } else {
            if( folId > 0L )
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + sSeqFolioSAT) + "_" + pad("000000000000", "" + folId) + ".xml";
            else
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + sSeqFolioSAT) + "_" + pad("000000", "" + accId) + ".xml";
        }
    }
    private static String getGeneralParameter(String name) throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters(name).iterator(); 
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
    
    public static HashMap generateEgresoCFDI(String facturaUUID,HisInvoiceDO doTmp,FacturacionVO voTmp,FacturacionVO voHeaderFooter, String seqFolioSAT, List lHeaderFooter , List lBody,String formatoFecha, HashMap hmParamGen,long lNumberProcess, 
                                        CfdSeriesFoliosDO doSerie, long InvoiceId, Date dNow, String user, long lConsecutivo, Connection con) throws SQLException, SCAException, FileNotFoundException, Exception {
           
            String[] res= new String[2];
            HashMap hmRet = new HashMap();
            HashMap hmTimbrado=new HashMap();
            List lXML=new ArrayList();
            List lXMLD = new ArrayList();
            long creditNoteSeq = DiscountsMngr.getCreditNoteSeq();
            //long cErrors = 0, cErrorConsec = 0, timbradosEP = 0;
            //seqFolioSAT = String.valueOf(creditNoteSeq);
            InvoiceSystemDO doInSys = (InvoiceSystemDO) InvoiceSystemDO.buildFromDO( (HashMap)hmParamGen ) ;
            CfdiConfServiceDO doWSService = null;
            voHeaderFooter.setSerieName( doSerie.getSerieName()+"_CN"+"_"+lConsecutivo);
            voHeaderFooter.setSerieNumAnioAprobacion(  doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
            voHeaderFooter.setNumberCertificate( doSerie.getNumberCertificate() );
            voHeaderFooter.setRfcCompany( doInSys.getRfcCompany() );
            voHeaderFooter.setNombreEmpresa( doInSys.getNombreEmpresa() );
            voHeaderFooter.setCompanyStreet( doInSys.getCompanyStreet() );
            voHeaderFooter.setCompanyExtNumber( doInSys.getCompanyExtNumber() );
            voHeaderFooter.setCompanyRezidZone( doInSys.getCompanyRezidZone() );
            voHeaderFooter.setCompanyCity( doInSys.getCompanyCity() );
            voHeaderFooter.setCompanyState( doInSys.getCompanyState() );
            voHeaderFooter.setCompanyCountry( doInSys.getCompanyCountry() );
            voHeaderFooter.setCompanyCp2( doInSys.getCompanyCp2() );
            if(!hmParamGen.isEmpty())
                doWSService = (CfdiConfServiceDO)CfdiConfServiceDO.buildFromDO(hmParamGen);
            try{
            
                    String xmlComprobante1 = "";
                    String xmlComprobante2 = "";
                    String xmlRelacionados = "";
                    String xmlEmisor = "";
                    String xmlReceptor = "";
                    String xmlConceptos = "";  
                    String cadenaOriginal="";
                    String cadenaComprobante="";
                    String cadenaRelacionados = "";
                    String cadenaEmisor ="";
                    String cadenaReceptor = "";
                    String cadenaConceptos="";
                    String cadenaImpuestos = "";
                    String sDigitalSeal="";
                    String sFechaPago="";
                    String xmlImpuestos = "";
                    String xml = "";
                    String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath());
                    double dPercentTax = ((Double)(hmParamGen).get("PERCENT_TAX")).doubleValue();
                    //double total = 0.00;
                    
                
                        
                        
                        xmlComprobante1 = getXMLComprobanteNode(voHeaderFooter,formatoFecha, seqFolioSAT, cerString);
                        xmlComprobante2 = getXMLComprobante2NodeEgreso(voHeaderFooter,hmParamGen, "E",voTmp.getMontoAplicadoTotal(),dPercentTax);
                        xmlRelacionados = getXMLRelacionadosEgresoNode(facturaUUID);//voTmp.getUUID());
                        xmlEmisor = getXMLEmisorNodeEgreso(hmParamGen);
                        xmlReceptor = getXMLReceptorNodeEgreso(voHeaderFooter,hmParamGen);
                        xmlConceptos= getXMLConceptosNodeEngreso(voTmp.getMontoAplicadoTotal(),dPercentTax);
                        xmlImpuestos = getXMLImpuestosNodeEgreso(voTmp.getMontoAplicadoTotal(),dPercentTax);
                        cadenaComprobante = getCadenaOriginalComprobanteEgresoString(voHeaderFooter,formatoFecha,hmParamGen,"E",String.valueOf(seqFolioSAT),voTmp.getMontoAplicadoTotal(),dPercentTax);
                        cadenaRelacionados = getCadenaOriginalRelacionadosEgresoString(facturaUUID);//voTmp.getUUID());
                        cadenaEmisor = getCadenaOriginalEmisorEgresoString(hmParamGen);
                        cadenaReceptor = getCadenaOriginalReceptorEgresoString(voHeaderFooter, hmParamGen);
                        cadenaConceptos = getCadenaOriginalConceptosEgresoString(lBody,sFechaPago,voTmp.getMontoAplicadoTotal(),dPercentTax);
                        cadenaImpuestos = getCadenaOriginalImpuestosEgresoString(voTmp.getMontoAplicadoTotal(),dPercentTax);
                        cadenaOriginal = cadenaComprobante+cadenaRelacionados+cadenaEmisor+cadenaReceptor+cadenaConceptos+cadenaImpuestos;
                        log.info("Cadena Original" + cadenaOriginal);
                        log.info("\n-- SE OBTIENE EL SELLO DIGITAL --");
                        sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen); 
                    
                        //Guarda Xml y datos de facturación de la factura que se consultan en el JAR TimbrarCFDI.jar para realizar el timbrado.
                        SaveXmlInvoice(doTmp.getAccId(),doTmp.getPeriod(), 0L, voHeaderFooter.getSerieName()+seqFolioSAT,xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlRelacionados+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, cadenaOriginal, doWSService.getInsysId(),user, dNow, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer(), con);
                
                        hmTimbrado = timbrarCFDI(xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlRelacionados+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, voHeaderFooter.getSerieName()+seqFolioSAT,doWSService.getInsysId());
                        // hmTimbrado = timbrarCFDI(xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlRelacionados+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, voHeaderFooter.getSerieName()+seqFolioSAT, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer());
                        //Eliminamos registro de SAVE_XML_INVOICE después del timbrado.
                        SaveXmlInvoiceDO doDel = new SaveXmlInvoiceDO();
                        doDel.setXmlId(voHeaderFooter.getSerieName()+seqFolioSAT);
                        doDel.setInsysId(doWSService.getInsysId());
                        SaveXmlInvoiceDAO.delete(doDel, con);
                          
                        if(hmTimbrado.get("XML")!=null){
                            xml=(String)hmTimbrado.get("XML");
                        }
                        if(xml == null || !xml.startsWith("<?xml version=")){
                            hmRet.put("timbrados", new Long(0));
                            hmRet.put("error",xml);
                            return hmRet;
                        } else {
                            hmRet.put("timbrados", new Long(1));
                        }
                        
                        
                    String MainUUID = hmTimbrado.get("UUID").toString();
                    //Inserción en tabla de UUID Relacionados.
                    RelationShipUuidDO doRUUID = null;
                    doRUUID = new RelationShipUuidDO();
                    doRUUID.setMainUUID(MainUUID);
                    doRUUID.setTypeMainUUID("E");
                    doRUUID.setTypeRelatedUUID("I");
                    doRUUID.setRelatedUUID(facturaUUID);
                    doRUUID.setTypeRelation(Constants.CFDI_TIPO_RELACION_APLICACION_EGRESO);
                    doRUUID.setCancelledFlag(0);
                    doRUUID.setCreatedUser(user);
                    doRUUID.setCreatedDatetime(dNow);
                    doRUUID.setLastUpUser(user);
                    doRUUID.setLastUpDatetime(dNow);
                    doRUUID.setcNoteId(String.valueOf(creditNoteSeq));
                    doRUUID.setInvoiceId("");
                    doRUUID.setPaymentId(voTmp.getPaymentId());
                    RelationShipUUIDDAO.insert(doRUUID, con);
                        
                    hmTimbrado.put("LUGAR_EMISION", hmParamGen.get(Constants.UBICACION_FACTURA ).toString());
                    hmTimbrado.put("FECHAHORA_EMISION", formatoFecha);
                    String sMontoTotal = Constants.CURRENCY_FORMAT_SAT.format(voTmp.getMontoAplicadoTotal());
                    //String sMetodoDePago = CFDI2013Mngr.getMetodoPago(voHeFo);
                    String sMetodoDePago = Constants.METODO_PAGO_PUE;
                    String sFormaPago = Constants.FORMA_PAGO_APLICACION_EGRESO;
                    
                    res= executeXmlInvoiceProcessCCNoteEPCFDI40(creditNoteSeq,
                                                                               hmTimbrado,
                                                                               cadenaOriginal,
                                                                               sDigitalSeal,
                                                                               voHeaderFooter.getFolId(),
                                                                               doTmp.getAccId(),
                                                                               lNumberProcess,
                                                                               con,
                                                                               seqFolioSAT,
                                                                               doSerie.getSerieTransactionId(),
                                                                               hmParamGen,
                                                                               sMontoTotal,
                                                                               sMetodoDePago,sFormaPago,"EP",doTmp.getPeriod(),
                                                                               String.valueOf(lConsecutivo));
                        if (!"1".equals(res[0]))
                            throw new SQLException(res[0]);
                            
                    
                    
                    log.debug("debug: "+res[1]);
                    lXML.add(new XML(res[1],xml));
                    hmRet.put("listaXML",lXML);
                    hmRet.put("CnoteId",new Long(creditNoteSeq));
                    hmRet.put("xmlName",res[1]);
                    
                    
                    if(lXML.size() > 0){
                        hmRet.put("listaXML",lXML);
                    }
                
                    //Crear XML en directorio
                    if(hmRet.get("listaXML")!=null)
                        lXMLD=(List)hmRet.get("listaXML");
                    else
                        lXMLD=Collections.EMPTY_LIST;
                    
                    /*String sAnio= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(0,4);
                    String sMes= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(4);
                    String sDia= Constants.HSBC_DATE_DAY.format(dNow);
                    
                    String directoryPathXML = getDirectoryPathXml(null);//El path es donde se guardan los creditNoteXml de tipo anticipo.
                    /*String sAnio = cccPeriod.substring(0, 4) + "/";
                    String sMes = cccPeriod.substring(4, 6) + "/";
                    directoryPathXML += 
                    sAnio+"/"+sMes+"/"+sDia+"/";
                    for(Iterator i=lXML.iterator();i.hasNext();){
                        XML obTmp = (XML)i.next();
                        obTmp.crearXML(directoryPathXML);
                    }
                    lXML = new ArrayList();*/
                     ///INICIA GENERACION DE XML
                     String subsistema = String.valueOf(doTmp.getSubId());
                     String sector = String.valueOf(doTmp.getSecId());
                      
                     String directoryPathXML = 
                         GeneracionFacturacionMngr.getDirectoryPathXml();
                     String sAnio = doTmp.getPeriod().substring(0, 4) + "/";
                     String sMes = doTmp.getPeriod().substring(4, 6) + "/";
                     directoryPathXML += 
                             sAnio + sMes + subsistema + "/" + sector;
                     for(Iterator i=lXML.iterator();i.hasNext();){
                         XML obTmp = (XML)i.next();
                         obTmp.crearXML(directoryPathXML);
                     }
                     lXML = new ArrayList();
                     //termina xml
                     //*************************************************************
                
            }
            catch(Exception e){
                hmRet.put("error",e.getMessage());
                throw new Exception(e);
            }
            finally{
                return hmRet;
            }
        }
        
    public static String getXMLComprobante2NodeEgreso(FacturacionVO voTmp,HashMap map, String tipoDeComprobante,double total,double lpercentTax) throws SQLException {
        String xml="";
                double dTaza = lpercentTax / 100;
                double dCantidadMenosIva = dTaza + 1;
                double totaAnticipo = total/dCantidadMenosIva;
                
                String sRFC=map.get(Constants.RFC_COMPANY).toString();
                    String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE).toString();

                /*  *****COMINEZA DATOS DE FORMA DE PAGO***** */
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
                /* *****TERMINA DATOS DE FORMA DE PAGO***** */
                
                if(sRFC!=null)
                    sRFC=" Rfc=\""+sRFC+"\"";
                else
                    sRFC="";
        
                if(sUbicacion!=null)
                    sUbicacion=" LugarExpedicion=\""+sUbicacion+"\"";
                else
                    sUbicacion="";
                
        xml+= "\" \n"+ sTipoCambio+sCurrency+" SubTotal=\""+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo))+"\""+" Total=\""+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(total))+"\" "+"MetodoPago=\"" + sMetodoDePago + "\" FormaPago=\""+Constants.FORMA_PAGO_APLICACION_EGRESO+"\"" + " TipoDeComprobante=\"" + tipoDeComprobante + "\"" + sUbicacion + " Exportacion=\"" + Constants.CFDI_EXPORTACION_NO + "\"" +
                " NoCertificado=\""+ voTmp.getNumberCertificate() +"\"" +
                ">\n"; 
                
                return xml;
    }
    
    public static String getXMLEmisorNodeEgreso(HashMap map) throws SQLException {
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
      
    public static String getXMLReceptorNodeEgreso(FacturacionVO voTmp,HashMap map) throws SQLException {
            String xml="";
            String sRFCCliente=getXMLVar(voTmp.getClnRfc());
            String sNombreCliente=getXMLVar(voTmp.getClnName());
            String sUsoCFDI = voTmp.getCfdiUse();
            String sClnFiscZP=getXMLVar(voTmp.getClnFiscZipCode());
            String sClnRegimenFiscal=getXMLVar(voTmp.getCfdiRegimen());
            String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE).toString();
            
            if(sRFCCliente!=null && !"".equals(sRFCCliente)){
            
                if(sRFCCliente.equals(Constants.RFC_GENERICO)){
                    //En caso de que sea RFC Genérico, se debe colocar el lugar de expedición y el régimen genérico
                    sClnFiscZP = sUbicacion;
                    sClnRegimenFiscal = Constants.CFDI_REGIMEN_GENERICO;
                }
            
                sRFCCliente=" Rfc=\""+sRFCCliente+"\"";
            
            } else {
                sRFCCliente=" Rfc=\"" + Constants.RFC_GENERICO + "\"";
                //En caso de que sea RFC Genérico, se debe colocar el lugar de expedición
                sClnFiscZP = sUbicacion;
                sClnRegimenFiscal = Constants.CFDI_REGIMEN_GENERICO;
            }
            
            if(sNombreCliente!=null && !"".equals(sNombreCliente))
                sNombreCliente=" Nombre=\""+sNombreCliente+"\"";
            else
                sNombreCliente="";
            if(sUsoCFDI!=null && !"".equals(sUsoCFDI)) {
                //sUsoCFDI=" UsoCFDI=\""+sUsoCFDI+"\"";
                    sUsoCFDI=" UsoCFDI=\""+sUsoCFDI+"\"";
            }
            else
                sUsoCFDI="";
           
                
            String sCFDI40 = "";   
            sCFDI40 += " DomicilioFiscalReceptor=\"" + sClnFiscZP + "\"";
            sCFDI40 += " RegimenFiscalReceptor=\"" + sClnRegimenFiscal + "\"";
            
            xml+="  <cfdi:Receptor"+sRFCCliente+sNombreCliente+sUsoCFDI+sCFDI40+"/>\n";
            return xml;
        }
        
    public static String getXMLConceptosNodeEngreso(double total, double lpercentTax) throws SQLException {
        String xml = "  <cfdi:Conceptos>\n";
            double dTaza = lpercentTax / 100;
            double dCantidadMenosIva = dTaza + 1;
            double totaAnticipo = total/dCantidadMenosIva;
            double dIVA = totaAnticipo*dTaza;
            String sAnticipo = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo));
            String sFormatIva = String.valueOf(Constants.TASA_FORMAT_SAT.format(dTaza));
       
        xml+= "    <cfdi:Concepto ClaveProdServ=\"" + Constants.ClaveProdServ + "\" ClaveUnidad=\"" + Constants.ClaveUnidad + "\" Cantidad=\""+Constants.CANTIDAD_INGRESO+"\" Descripcion=\""+Constants.DESCRIPCION_EGRESO+"\" ValorUnitario=\""+sAnticipo+"\" Importe=\""+sAnticipo+"\"";
        
        //Si tiene impuestos, se coloca el valor de impuesto y se desgloza el nodo impuestos
        if( dIVA > 0){
            xml += " ObjetoImp=\"" + Constants.CFDI_OBJETO_IMPUESTO_SI + "\">\n"; 
              
            xml +=
                              "      <cfdi:Impuestos>\n" + 
                              "        <cfdi:Traslados>\n" +
                              "          <cfdi:Traslado Base=\""+ sAnticipo+"\" Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\""+sFormatIva+"\" TipoFactor=\"" + Constants.TipoFactor + "\" Importe=\""+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA))+"\"/>\n"+
                              "        </cfdi:Traslados>\n" + 
            "      </cfdi:Impuestos>\n";
        } else{
            xml += " ObjetoImp=\"" + Constants.CFDI_OBJETO_IMPUESTO_NO + "\">\n"; 
        }
        
        xml +="    </cfdi:Concepto>\n";  
                    
            return xml;
        }
        
    public static String getXMLImpuestosNodeEgreso(double total, double lpercentTax) throws SQLException {
        String xml= "  </cfdi:Conceptos>\n";
        String sTraslados = "";
            double dTaza = lpercentTax / 100;
            double dCantidadMenosIva = dTaza + 1;
            double totaAnticipo = total/dCantidadMenosIva;
            double dIVA = totaAnticipo*dTaza;
            String sFormatIva = String.valueOf(Constants.TASA_FORMAT_SAT.format(dTaza));
            
        if(dIVA > 0 ){
            sTraslados+="      <cfdi:Traslado Base=\"" + String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo)) + "\" Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\""+sFormatIva+"\" TipoFactor=\"" + Constants.TipoFactor + "\" Importe=\""+Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(dIVA)+"\"/>\n"; 
        } else{
            sTraslados+="      <cfdi:Traslado Base=\"" + String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo)) + "\" Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\"0.00\" TipoFactor=\"Tasa\" Importe=\"0.00\"/>\n"; 
        }
            
        if(dIVA > 0){
            xml +=
                    "  <cfdi:Impuestos TotalImpuestosTrasladados=\""+Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(dIVA)+"\">\n" + 
            "    <cfdi:Traslados>\n" + sTraslados +
                    "    </cfdi:Traslados>\n" + 
                    "  </cfdi:Impuestos>\n" + 
                    "</cfdi:Comprobante>";
        } else {
            xml +=
            "  <cfdi:Impuestos>\n" +
            "  </cfdi:Impuestos>\n" + 
            "</cfdi:Comprobante>";
        }
            return xml;
        }
        
    public static String getCadenaOriginalComprobanteEgresoString(FacturacionVO voTmp,String formatoFecha,HashMap map, String tipoDeComprobante, String sFolioFactura,double total, double lpercentTax) throws SQLException {
           double dTaza = lpercentTax / 100;
           double dCantidadMenosIva = dTaza + 1;
           double totaAnticipo = total/dCantidadMenosIva;
            
           String sCadenaOriginal="";
           String sRFC=map.get(Constants.RFC_COMPANY).toString();
           String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE ).toString();
                      
           //double Descuento = Double.parseDouble(sDescuento);
                       
            /*  *****COMINEZA DATOS DE FORMA DE PAGO***** */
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
             /* *****TERMINA DATOS DE FORMA DE PAGO***** */
                       
                       
             if(sRFC!=null)
                 sRFC="|"+sRFC;
             else
                 sRFC="";
                           
             if(sUbicacion!=null)
                 sUbicacion="|"+sUbicacion;
             else
                 sUbicacion="";
                           
        //sCadenaOriginal+="||3.3|"+ voTmp.getSerieName()+"|"+ sFolioFactura + "|"+formatoFecha+"|"+Constants.FORMA_PAGO_APLICACION_EGRESO+"|"
        //+voTmp.getNumberCertificate()+"|"+String.valueOf((Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo)))+sCurrency+"|"+String.valueOf((Constants.TASA_FORMAT_SAT_TAX.format(total)))+"|"+tipoDeComprobante+"|"+sMetodoDePago+sUbicacion;
        
        sCadenaOriginal+="||" + Constants.CFDI_VERSION_40 + "|"+ voTmp.getSerieName()+"|"+ sFolioFactura + "|"+formatoFecha+"|"+Constants.FORMA_PAGO_APLICACION_EGRESO+"|"
        +voTmp.getNumberCertificate()+"|"+String.valueOf((Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo)))+sCurrency+"|"+String.valueOf((Constants.TASA_FORMAT_SAT_TAX.format(total)))+"|"+tipoDeComprobante+"|"+
        Constants.CFDI_EXPORTACION_NO+"|"+sMetodoDePago+sUbicacion;
        
           return sCadenaOriginal;
        }
        
    public static String getCadenaOriginalEmisorEgresoString(HashMap map) throws SQLException {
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
       
    public static String getCadenaOriginalReceptorEgresoString(FacturacionVO voTmp, HashMap map) throws SQLException {
            String sCadenaOriginal="";
            
            String sRFCCliente=getCadVar(voTmp.getClnRfc());
            String sNombreCliente=getCadVar(voTmp.getClnName());
            String sCfdiUse=voTmp.getCfdiUse();
            String sClnFiscZP=getXMLVar(voTmp.getClnFiscZipCode());
            String sClnRegimenFiscal=getXMLVar(voTmp.getCfdiRegimen());
            String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE).toString();
            
            if(sRFCCliente!=null && !"".equals(sRFCCliente)){
            
                if(sRFCCliente.equals(Constants.RFC_GENERICO)){
                    //En caso de que sea RFC Genérico, se debe colocar el lugar de expedición y el régimen genérico
                    sClnFiscZP = sUbicacion;
                    sClnRegimenFiscal = Constants.CFDI_REGIMEN_GENERICO;
                }
            
                sRFCCliente="|"+sRFCCliente;
            
            }else{
                sRFCCliente="|"+Constants.RFC_GENERICO;
                sClnFiscZP = sUbicacion;
                sClnRegimenFiscal = Constants.CFDI_REGIMEN_GENERICO;
            }
            
            if(sNombreCliente!=null && !"".equals(sNombreCliente))
                sNombreCliente="|"+sNombreCliente;
            else
                sNombreCliente="";
            if(sCfdiUse!=null && !"".equals(sCfdiUse)){
                //sCfdiUse="|"+sCfdiUse;
                sCfdiUse="|"+sCfdiUse;
            }
            else
                sCfdiUse="";
            
            sCadenaOriginal+=sRFCCliente+sNombreCliente+"|"+ sClnFiscZP + "|" + sClnRegimenFiscal +sCfdiUse;
            return sCadenaOriginal;
        }
        
    public static String getCadenaOriginalConceptosEgresoString(List lBody, String fechaPago,double total,double lpercentTax) throws SQLException {
            String sCadenaOriginal="";
        String sCadenaImpuestos = "";
            //double dMonto = 0;
            //se toman de Constants
            String ClaveProdServ = Constants.ClaveProdServ;
            String ClaveUnidad = Constants.ClaveUnidad;
            String CANTIDAD_PAGO = Constants.CANTIDAD_PAGO;
        String sObjetoImpuesto = Constants.CFDI_OBJETO_IMPUESTO_NO;
        //String VERSION = Constants.VERSION;
            double dTaza = lpercentTax / 100;
            double dCantidadMenosIva = dTaza + 1;
            double totaAnticipo = total/dCantidadMenosIva;
            String sAnticipo= String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo));
            double dIVA = totaAnticipo*dTaza;
            String sFormatIva = String.valueOf(Constants.TASA_FORMAT_SAT.format(dTaza));
        //parte de impuestos
        if(dIVA > 0){
            sObjetoImpuesto = Constants.CFDI_OBJETO_IMPUESTO_SI;
            sCadenaImpuestos = "|"+sAnticipo+"|"+Constants.Impuesto+"|"+Constants.TipoFactor+"|"+sFormatIva+"|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA));
        }
            
               //parte de Conceptos 
            sCadenaOriginal+= "|"+ClaveProdServ+"|"+CANTIDAD_PAGO+"|"+ClaveUnidad+"|"+Constants.DESCRIPCION_EGRESO+
            "|"+sAnticipo+"|"+sAnticipo+"|"+sObjetoImpuesto;
        
        sCadenaOriginal += sCadenaImpuestos;
        
        //-------------
        /*   //parte de Conceptos 
        sCadenaOriginal+= "|"+ClaveProdServ+"|"+CANTIDAD_PAGO+"|"+ClaveUnidad+"|"+Constants.DESCRIPCION_EGRESO+
                  "|"+sAnticipo+"|"+sAnticipo+"|"+sAnticipo+"|"+Constants.Impuesto+"|"+Constants.TipoFactor+"|"+sFormatIva+
                  "|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA));        
        */
            return sCadenaOriginal;
        }
        
    public static String getCadenaOriginalImpuestosEgresoString(double total ,double lpercentTax) throws SQLException {
           String sCadenaOriginal="";
           //constants 
           double dTaza = lpercentTax / 100;
           double dCantidadMenosIva = dTaza + 1;
           double totaAnticipo = total/dCantidadMenosIva;
           double dIVA = (total/dCantidadMenosIva)*dTaza;
           String sFormatIva = String.valueOf(Constants.TASA_FORMAT_SAT.format(dTaza));
        
        if(dIVA > 0){
            sCadenaOriginal+= "|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(totaAnticipo))+"|"+Constants.Impuesto+"|"+Constants.TipoFactor+"|"+sFormatIva+"|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA));
            sCadenaOriginal+= "|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA))+"||";    
        }else {
            sCadenaOriginal+="||";    
        }
                      //parte de Conceptos 
        /*sCadenaOriginal+= "|"+Constants.Impuesto+"|"+Constants.TipoFactor+"|"+sFormatIva
                      +"|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA))+"|"+String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(dIVA))+"||";        
        */
                  return sCadenaOriginal;
       }
       
    public static String getXMLRelacionadosEgresoNode(String lUUID) throws SQLException {
        String xml="";
        String sTipoDeRelacion= Constants.CFDI_TIPO_RELACION_APLICACION_EGRESO;
        String sRelacionados = "";
        
        if(sTipoDeRelacion!=null)
            sTipoDeRelacion=" TipoRelacion=\""+sTipoDeRelacion+"\"";
        else
            sTipoDeRelacion="";
        
        //for(int i=0;i<lUUID.size();i++){
        //    FacturacionVO voTmp = (FacturacionVO)lUUID.get(i);
        sRelacionados+="    <cfdi:CfdiRelacionado UUID=\""+lUUID+"\"/>\n" ; 
        //}
        xml+="  <cfdi:CfdiRelacionados"+sTipoDeRelacion+">\n"+
        sRelacionados +
        "  </cfdi:CfdiRelacionados>\n"; 
                
        return xml;
    }
       
    public static String getCadenaOriginalRelacionadosEgresoString(String lUUID) throws SQLException {
        String sCadenaOriginal="";
        //for(int i=0;i<lUUID.size();i++){
        //    FacturacionVO voTmp = (FacturacionVO)lUUID.get(i);
            sCadenaOriginal+= "|"+Constants.CFDI_TIPO_RELACION_APLICACION_EGRESO+"|"+lUUID;
        //}
        
        return sCadenaOriginal;
    }
    
    private static final String GET_PAY_APPLY_UUID_CFDI = 
    "SELECT HXML.UUID,  SUM(PD.PAYMENT_DET_AMOUNT_APPLIED) MONTO_APLICADO_TOTAL, P.PAYMENT_ID \n" + 
    "     FROM HIS_INVOICE HI \n" + 
    "         INNER JOIN HIS_MOVEMENTS HM ON (HI.ACC_ID = HM.ACC_ID AND HI.INVOICE_ID = HM.APPLY_INVOICE_ID  AND HM.INVOICE_PERIOD = HM.MOV_APPLY_PERIOD  ) \n" + 
    "         INNER JOIN PAYMENT_DETAILS PD ON (PD.MOV_ID = HM.MOV_ID) \n" + 
    "         INNER JOIN PAYMENTS P ON (P.PAYMENT_ID = PD.PAYMENT_ID) \n" + 
    "         LEFT JOIN HIS_INVOICE_X_XML HXML ON (HXML.PAYMENT_ID =P.PAYMENT_ID) \n" + 
    "     WHERE 1=1 \n" +
    "         AND HI.CCC_PERIOD = ? \n" + 
    "         AND HI.ACC_ID = ? \n" + 
    "         AND HI.INVOICE_ID = ?  \n" + 
    "         AND P.PAYMENT_STATUS <> ?  \n" + 
    " GROUP BY HXML.UUID, P.PAYMENT_ID \n";

    public static List getPayApplyUUID(long InvoiceId,long AccId,String ccPeriod,Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(ccPeriod);
        lParams.add( new Long(AccId));
        lParams.add( new Long(InvoiceId));
        lParams.add(Constants.CANCELADO);
        log.debug("-- EJECUCION DE QUERY QUE OBTIENE DATOS DE MONTO APLICADO --");
        List lTmp = DataAccessObject.select(GET_PAY_APPLY_UUID_CFDI, lParams, conGlobal, new ConnectorVO(), false);
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                FacturacionVO voTmp = FacturacionVO.buildFromDO((HashMap)i.next());
                if(voTmp.getUUID() != null && !voTmp.getUUID().equals(""))
                    lRet.add(voTmp);
            }
        
             return lRet;//Se comenta para no timbrar las aplicaciones de pagos anticipos, regresamos un arrayList, soló hasta que se libere lo de pagos.
             //return new ArrayList();
        } else
            return new ArrayList();
    }
    
    public static String getCadenaOriginalRelacionadosString(List lUUID, String sTipoRelacion) throws SQLException {
        String sCadenaOriginal="";
        String sCadenaOriginalt="";
        for(int i=0;i<lUUID.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lUUID.get(i);
            sCadenaOriginal+= "|"+voTmp.getUUID();
        }
        sCadenaOriginalt += "|"+sTipoRelacion + sCadenaOriginal;
        
        return sCadenaOriginalt;
    }
    
    public static String getCadenaOriginalRelacionadosSustitucionString(List lUUID, String sTipoRelacion) throws SQLException {
        String sCadenaOriginal="";
        String sCadenaOriginalt="";
        for(int i=0;i<lUUID.size();i++){
            sCadenaOriginal+= "|"+lUUID.get(i);
        }
        sCadenaOriginalt += "|"+sTipoRelacion + sCadenaOriginal;
        
        return sCadenaOriginalt;
    }
    
    private static final String GET_RELATED_UUID_CFDI = 
        "SELECT RELATED_UUID FROM RELATIONSHIP_UUID \n" + 
        "     WHERE 1=1 \n" +
        "         AND PROC_INVOICE_FLAG = ? \n" + 
        "         AND MAIN_UUID = ? \n" +
        "         AND TYPE_RELATION = ? \n";
        
    
    public static List getRelatedUUID(String sMainUUID, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.PROC_INVOICE_FLAG));
        lParams.add(sMainUUID);
        lParams.add(Constants.CFDI_TIPO_RELACION_APLICACION_EGRESO);
        
        List lTmp = DataAccessObject.select(GET_RELATED_UUID_CFDI, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() > 0){
            for(Iterator i= lTmp.iterator(); i.hasNext();){
                    lRet.add(i.next());
            }
            
        }
        return lRet;     
    }
    /**
     * Función que reemplaza caracteres en el XML CFDI
    **/
    public static String ReplaceChar(String xml_cdfi) {
        String sXmlCFDI = "";
        sXmlCFDI = xml_cdfi;
       // sXmlCFDI = sXmlCFDI.replaceAll(" ", "_esp_");
        sXmlCFDI = sXmlCFDI.replaceAll("&", "_amp_");
        sXmlCFDI = sXmlCFDI.replaceAll("Ä", "_ADIE_");
        sXmlCFDI = sXmlCFDI.replaceAll("ä", "_adie_");
        sXmlCFDI = sXmlCFDI.replaceAll("Ë", "_EDIE_");
        sXmlCFDI = sXmlCFDI.replaceAll("ë", "_edie_");
        sXmlCFDI = sXmlCFDI.replaceAll("Ï", "_IDIE_");
        sXmlCFDI = sXmlCFDI.replaceAll("ï", "_idie_");
        sXmlCFDI = sXmlCFDI.replaceAll("Ö", "_ODIE_");
        sXmlCFDI = sXmlCFDI.replaceAll("ö", "_odie_");
        sXmlCFDI = sXmlCFDI.replaceAll("Ü", "_UDIE_");
        sXmlCFDI = sXmlCFDI.replaceAll("ü", "_udie_");
        sXmlCFDI = sXmlCFDI.replaceAll("Ñ", "_ENE_");
        sXmlCFDI = sXmlCFDI.replaceAll("ñ", "_ene_");
        //sXmlCFDI = sXmlCFDI.replaceAll("-", "_gui_");
        sXmlCFDI = sXmlCFDI.replaceAll("á", "_aacento_");
        sXmlCFDI = sXmlCFDI.replaceAll("Á", "_AACENTO_");
        sXmlCFDI = sXmlCFDI.replaceAll("é", "_eacento_");
        sXmlCFDI = sXmlCFDI.replaceAll("É", "_EACENTO_");
        sXmlCFDI = sXmlCFDI.replaceAll("í", "_iacento_");
        sXmlCFDI = sXmlCFDI.replaceAll("Í", "_IACENTO_");
        sXmlCFDI = sXmlCFDI.replaceAll("ó", "_oacento_");
        sXmlCFDI = sXmlCFDI.replaceAll("Ó", "_OACENTO_");
        sXmlCFDI = sXmlCFDI.replaceAll("ú", "_uacento_");
        sXmlCFDI = sXmlCFDI.replaceAll("Ú", "_UACENTO_");
        
        
        return sXmlCFDI;
    }
    
    public static void SaveXmlInvoice(long loAccId, String sPeriod, long loFolId, String xmlId, String XmlText, String sCadenaOriginal, long InsysId, String user, Date dNow, String userSrv, String passSrv, String urlWS, String uriSrv, Connection con)throws Exception  {
         Connection conSxml = null;
         boolean isException = false;
         Exception exRet = null;
         try{
                 conSxml = 
                 DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                               Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                               Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                               
                 //Guardar XML en tabla y consultarlo en el JAR para luego timbrar.
                 SaveXmlInvoiceDO doSXI = new SaveXmlInvoiceDO();
                 if( loAccId != 0 ){
                    doSXI.setAccId( loAccId );
                    doSXI.setCccPeriod( sPeriod );
                 }
                 if( loFolId != 0 ){
                     doSXI.setFolId( loFolId );
                 }
                 doSXI.setXmlId(xmlId);
                 doSXI.setXmlText(XmlText);
                 doSXI.setCadenaOriginal(sCadenaOriginal);
                 doSXI.setInsysId(InsysId);
                 doSXI.setCreatedUser(user);
                 doSXI.setCreatedDatetime(dNow);
                 doSXI.setUsrServ(userSrv);
                 doSXI.setPassSrv(passSrv);
                 doSXI.setUrlWs(urlWS);
                 doSXI.setUriSrv(uriSrv);
                 SaveXmlInvoiceDAO.insert(doSXI,conSxml);
                 conSxml.commit();
        } catch (Exception e){
            exRet = e;
            isException = true;
            log.error( "Error al SALVAR el XML del comprobante a timbrar " + e.getMessage() );
            try{
                conSxml.rollback();
            }catch (Exception f){
                log.error( f.getMessage() );
            }
        } finally{
            try{
                conSxml.close();
            }catch (Exception f){
                log.error( f.getMessage() );
            }
        }
        if(isException)
            throw exRet;
    }
    
    private static final String GET_PERCENTAGE_TIBRADO = 
        "SELECT TO_CHAR( ROUND( (COUNT(HIXML.INVOICE_ID) * 100) / COUNT(HI.ACC_ID) ) ) PORCENTAJE_AVANCE,\n" + 
        "        SS.SXS_BILL_STATUS\n" + 
        "FROM HIS_INVOICE HI\n" + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = HI.SUB_ID AND CP.SEC_ID = HI.SEC_ID AND HI.CCC_PERIOD = CP.CCC_PERIOD)\n" + 
        "INNER JOIN HIS_MOVEMENTS HM ON (HI.ACC_ID = HM.ACC_ID AND HI.INVOICE_ID = HM.APPLY_INVOICE_ID )\n" + 
        "INNER JOIN SUB_X_SEC SS ON (SS.SUB_ID = HI.SUB_ID AND SS.SEC_ID = HI.SEC_ID)\n" + 
        "LEFT JOIN HIS_INVOICE_X_XML HIXML ON (HI.INVOICE_ID = HIXML.INVOICE_ID)\n" + 
        "WHERE 1=1\n" + 
        "AND HI.SUB_ID = ? \n" + 
        "AND HI.SEC_ID = ? \n" + 
        "AND HM.MOV_APPLY_PERIOD = HM.INVOICE_PERIOD\n" + 
        "GROUP BY SS.SXS_BILL_STATUS";
    
    public static HashMap getPorcentajeTimbrado(String subId, String secId, Connection conn){
        HashMap hmRet = null;
        List lParams = new ArrayList();
        lParams.add(subId);
        lParams.add(secId);

        try {
            hmRet = (HashMap) DataAccessObject.select(GET_PERCENTAGE_TIBRADO, lParams, conn, new ConnectorVO()).get(0);
        } catch (Exception e) {
            log.debug("Error al obtener porcentaje de timbrado: " + e.getMessage());
        }
        
        return hmRet;
    }
    public static void createCBBCnoteXAnticipo(long CnoteId, String sPeriod, String conString, String conUser, String conPass)throws Exception {
        Process p;
        String sRes = "";
        try{
            String sCommand = ConstantsMngr.getGeneralParameter(Constants.JAVA_EXE_JAR_CBB);
            String sPathCBB = ConstantsMngr.getGeneralParameter(Constants.DIRECTORY_PATH_CBB) + "cnote/";
            //El primer parametro es el tipo de CBB. Aqui es pagos
            sCommand += " " + Constants.CBB_TYPE_CNOTE + " " + CnoteId;
            sCommand += " " + sPeriod + " " + sPathCBB;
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
    public static void GeneraPDFCnoteXAnticipo(long CnoteID,String sdebusr, String spathFac, String sprefixname,String user, HisInvoiceDO doTmp,String xmlName,Connection con)throws Exception {
          
            try{
                String sTmp = CFDI40PaymentsMngr.printPagos(CnoteID, user, con);//Se reutiliza la función para insertar en DT_REPORTS.
                long rdtId = Long.parseLong(sTmp);
                String pTmp = spathFac;
                String sPrefixname = sprefixname;
                String sDebusr = sdebusr;
                //String sDistribute=getDsitribution(con);
                String pdfName = "";
                ActionForward afRet = null;
                String sRep = "";
                //Date dNow = new Timestamp(System.currentTimeMillis());

                
               /* String sAnio= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(0,4);
                String sMes= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(4);
                String sDia= Constants.HSBC_DATE_DAY.format(dNow);
                
                pTmp += 
                        sAnio+"/"+sMes+"/"+sDia+"/";*/
                        
                String subsistema = String.valueOf(doTmp.getSubId());
                String sector = String.valueOf(doTmp.getSecId());
            
                String sAnio = doTmp.getPeriod().substring(0, 4) + "/";
                String sMes = doTmp.getPeriod().substring(4, 6) + "/";
                
                       pTmp +=  sAnio + sMes + subsistema + "/" + sector + "/";
                
                /*File directorio = new File(pTmp);
                directorio.mkdir();*/
                
                sRep = "_COMP_PAG_ANT_CFDI.rdf";
                pdfName = pTmp+xmlName.replaceFirst(".xml", "");//F IXME Corregir el nombre del PDF //nota de crédito de Egreso de Pago (EP)
                
                //ReportCaller rc = new ReportCaller(sRep, "FILE",pTmp+"PAGO_" + cccPeriod + "_" + subsistema + "_" + sector + ".pdf", "PDF", prefixname, debusr, "", "YES");
                ReportCaller rc = new ReportCaller(sRep, "FILE", pdfName+".pdf", "PDF", sPrefixname, sDebusr, "", "YES", true);
                afRet = rc.runReport(rdtId);
                String s = afRet.getPath();
                CFDI40PaymentsMngr.executeRep(s);
                 
            }catch (SQLException e) {
                log.debug("Ocurrió un error al generar PDF: " + e.getMessage());
                throw new SCAException(e);
            }
    
          
    }
    
    //Función que obtiene la Ruta donde se generarán los XML de Nota de crédito por Aplicación de Anticipo.
    private static final String GET_DIRECTORY_PATH_XML =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static String getDirectoryPathXml(Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.DIR_PATH_XML_CN_ANT));
        List lTmp = 
            DataAccessObject.select(GET_DIRECTORY_PATH_XML, lParams, con, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }
    
    //Función que obtiene la Ruta donde se generarán los PDF´S de Nota de crédito por Aplicación de Anticipo.
    private static final String GET_REPORTS_PATH = 
        "SELECT  VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'DIR_PATH_XML_CN_ANT' ";

    public static String getReportsPath(Connection con) throws SQLException {
        return ((String)(((HashMap)DataAccessObject.select(GET_REPORTS_PATH, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VALUE"))).toString();
    }
    private static final String GET_PARAM = 
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME IN (?,?,?)";
    
    public static List getGeneralParameters(Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add( Constants.DIRECTORY_PATH_XML );
        lParams.add( Constants.REP_PREFIX_NAME );
        lParams.add( Constants.DBUSR_REPORTS );
        return DataAccessObject.select(GET_PARAM, lParams, con, new ConnectorVO());
    }
    public static String[] executeXmlInvoiceProcessCCNoteEPCFDI40(long cNoteId, 
                                                   HashMap hmTimbrado,
                                                   String originalString, 
                                                   String encryptedString, 
                                                   long folId,
                                                   long accId,
                                                   long lNumberProcess, 
                                                   Connection con, 
                                                   String sSeqFolioSAT,
                                                   long lSerieId,
                                                   HashMap hmParamGen,
                                                   String montoTotal, String metodoPago, String formaPago,String XmlType,String periodo, String sConsecutivo) throws Exception {
        String[] sRes= new String[2];
        log.info("\n-- SE COMIENZA GENERA EL XML Y SE REGISTRA EN LA BASE DE DATOS --");
        try {   
                OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_SUBSEC_CFDI33_EP);
                String xml = (String)hmTimbrado.get("XML");
                Reader reader = new StringReader(xml);
                
                cs.setLong(1,0);
                cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ) );
                cs.setCharacterStream(3, reader, xml.length());
                cs.setString(4,originalString);
                cs.setString(5,encryptedString);
                cs.setLong(6,folId);
                cs.setLong(7,lNumberProcess);
                cs.setLong(8,accId);
                cs.setString(9,"");
                cs.setLong(10,cNoteId);
                cs.setString(11,sSeqFolioSAT);
                //Se agrega el id de la serie en CFD_SERIES_FOLIOS
                cs.setLong(12,lSerieId);
                cs.setString(13,Constants.CFDI_VERSION_40);
                cs.setString(14, (String)hmTimbrado.get("UUID"));
                cs.setString(15, (String)hmTimbrado.get("LUGAR_EMISION"));
                cs.setString(16, (String)hmTimbrado.get("FECHAHORA_EMISION"));
                cs.setString(17, (String)hmTimbrado.get("SelloSAT"));
                cs.setString(18, (String)hmTimbrado.get("CadenaOriginalCertificacion"));
                cs.setString(19, (String)hmTimbrado.get("FechaTimbrado"));
                cs.setString(20, (String)hmTimbrado.get("SelloCFD"));
                cs.setString(21, (String)hmTimbrado.get("NoCertificadoSAT"));
                cs.setString(22, montoTotal);
                cs.setString(23, metodoPago);
                cs.setString(24, (String)hmTimbrado.get("Version"));
                cs.setString(25, (String)hmTimbrado.get("RfcProvCertif"));
                cs.setString(26, formaPago);
                cs.setString(27, XmlType);
                cs.setString(28, sConsecutivo);
                cs.registerOutParameter(29, OracleTypes.VARCHAR, "P_RES");
                cs.execute();
                sRes[0] = cs.getString(29);
                log.debug("sRes->"+sRes[0]);
                cs.close();
                //sSeqFolioSAT = "CN"+"_"+"ANT"+cNoteId;//Arma el nombre del XML del anticipo.
                sRes[1] = nombrarXML_EP(0L, folId, cNoteId, accId, periodo, sSeqFolioSAT);
            }catch (Exception e) {
                  throw e;
            }
        return sRes;  
    }
    private static String nombrarXML_EP(long invoiceId, long folId, long cNoteId, 
                                    long accId, String cccPeriod, String sSeqFolioSAT) throws SQLException {
        String prefijo= getGeneralParameter("REP_PREFIX_NAME");
        //Date dNow = new Date();
        //String formatoFecha = Constants.DOMICILIACION_DATE_FORMAT.format(dNow);
        //SCG_201808_00012345_AP_ANT.xml
        return prefijo + "_" + cccPeriod + "_" + pad("000000","" + accId) + "_AP_ANT" + ".xml";
        /*if( invoiceId > 0L ){
            if( folId > 0L )
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + invoiceId) + "_" + pad("000000000000", "" + folId) + ".xml";
            else
                return prefijo + "_" + cccPeriod + "_" + pad("000000","" + accId) + ".xml";
        } else {
            if( folId > 0L )
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + sSeqFolioSAT) + "_" + pad("000000000000", "" + folId) + ".xml";
            else
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + sSeqFolioSAT) + "_" + pad("000000", "" + accId) + ".xml";
        }*/
    }
         private static final String SQL_XML_SUBSEC_CFDI33_EP  = "BEGIN EXECUTE_XML_SUBSEC_CFDI33_EP(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";

    private static final String GET_PAY_APPLY_UUID_NOT_EXIST_CFDI = 
    "SELECT HXML.UUID,  SUM(PD.PAYMENT_DET_AMOUNT_APPLIED) MONTO_APLICADO_TOTAL, P.PAYMENT_ID\n" + 
    "         FROM HIS_INVOICE HI\n" + 
    "             INNER JOIN HIS_MOVEMENTS HM ON (HI.ACC_ID = HM.ACC_ID AND HI.INVOICE_ID = HM.APPLY_INVOICE_ID  AND HM.INVOICE_PERIOD = HM.MOV_APPLY_PERIOD  )\n" + 
    "             INNER JOIN PAYMENT_DETAILS PD ON (PD.MOV_ID = HM.MOV_ID)\n" + 
    "             INNER JOIN PAYMENTS P ON (P.PAYMENT_ID = PD.PAYMENT_ID)\n" + 
    "             LEFT JOIN HIS_INVOICE_X_XML HXML ON (HXML.PAYMENT_ID =P.PAYMENT_ID)\n" + 
    "         WHERE 1=1 \n" + 
    "             AND HI.CCC_PERIOD =  ?\n" + 
    "             AND HI.ACC_ID = ?\n" + 
    "             AND HI.INVOICE_ID = ? \n" + 
    "             AND P.PAYMENT_STATUS <> ?\n" + 
    "             AND not exists (\n" + 
    "                     SELECT 1 FROM RELATIONSHIP_UUID R\n" + 
    "                     WHERE 1=1 \n" + 
    "                     AND R.PROC_INVOICE_FLAG = 1 \n" + 
    "                     AND R.MAIN_UUID = ?\n" + 
    "                     AND R.TYPE_RELATION = '07'\n" + 
    "            )\n" + 
    "     GROUP BY HXML.UUID, P.PAYMENT_ID";

    public static List getPayApplyNotExistUUID(long InvoiceId,long AccId,String ccPeriod, String facturaUUID,Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(ccPeriod);
        lParams.add( new Long(AccId));
        lParams.add( new Long(InvoiceId));
        lParams.add(Constants.CANCELADO);
        lParams.add(facturaUUID);
        log.debug("-- EJECUCION DE QUERY QUE OBTIENE DATOS DE MONTO APLICADO --");
        List lTmp = DataAccessObject.select(GET_PAY_APPLY_UUID_NOT_EXIST_CFDI, lParams, conGlobal, new ConnectorVO(), false);
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                FacturacionVO voTmp = FacturacionVO.buildFromDO((HashMap)i.next());
                if(voTmp.getUUID() != null && !voTmp.getUUID().equals(""))
                    lRet.add(voTmp);
            }
        
             return lRet;//Se comenta para no timbrar las aplicaciones de pagos anticipos, regresamos un arrayList, soló hasta que se libere lo de pagos.
             //return new ArrayList();
        } else
            return new ArrayList();
    }
    //Funcion que espera o mata el subproceso si no ha terminado
    //en un tiempo(en segundos) determinado que es enviado por parametro
    public static void waitForOrKill(Process self, long timeout, String sAccount, Date dNow) {
        ProcessRunner runnable = new ProcessRunner(self);
        //Random r = new Random();
        //timeout =  r.nextInt(10 - 1) + 1; 
        Thread thread = new Thread(runnable);
        thread.start();
        try {
            log.debug("*** TIMEOUT = " + timeout + " ***");
            runnable.waitForOrKill(timeout * 1000, sAccount, dNow);
        } catch (Exception e) {
             log.debug("ERROR LLAMADO A JAR DE TIMBRAR: " + e.getMessage());
        }
    }
    
    //Clase que implementa la interfaz Runnable 
    //Se encarga de ejecutar un processo y notificar si ha terminado
    protected static class ProcessRunner implements Runnable {
        Process process;
        private boolean finished;

        public ProcessRunner(Process process) {
            this.process = process;
        }

        public void run() {
            try {
                process.waitFor();
            } catch (InterruptedException e) {
                log.error( e.getMessage() );
            }
            synchronized (this) {
                notifyAll();
                finished = true;
            }
        }

        public synchronized void waitForOrKill(long millis, String sAccount, Date dNow) {
            if (!finished) {
                try {
                    wait(millis);
                } catch (InterruptedException e) {
                    log.debug("Error InterruptedException " + e.getMessage());
                }
                if (!finished) {
                    process.destroy();
                    log.debug("************ E R R O R     T I M E O U T   TIMBRAR   " + sAccount + "  ! ! ! ! **************");
                    try {
                        GeneracionFacturacionMngr.hisError(sAccount + " TimeOut de Timbrado", dNow, "JAR DE TIMBRADO CFDI", "Accion de timbrar CFDI", null);
                    } catch (Exception e) {
                        log.error("Error al insertar his_error de timeout de Timbrado cuenta " + sAccount);
                    }
                    
                }
            }
        }
    }
    
    //Query para obtener el tiempo en segundos del timeout
    public static final String TIMEOUT_SECONDS_TIMBRADO = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
    
    //Funcion para obtener el timeout en segundos del timbrado
    public static long getTimeSeconds(){
        long sRet = 1;
        try{
            List lParams = new ArrayList();
            lParams.add(Constants.TIMEOUT_SECONDS_TIMB);
            for(Iterator it=DataAccessObject.select(TIMEOUT_SECONDS_TIMBRADO, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
                sRet = new Double( (String)((HashMap)it.next()).get("VALUE") ).longValue();
            }
        }catch(Exception e){
            log.error( e.getMessage() );
        }
        return sRet;
    }
    
    
    private static final String GET_TO_COMPARE_RFC =
    "SELECT HI.INVOICE_ID, HIX.UUID, HIX.DATETIME_EMISSION, HIX.XML_TEXT, CFDI.CFDI_RFC, CFDI.CFDI_NOMBRE, CFDI.CFDI_UUID,\n" + 
    "        C.CLN_RFC\n" + 
    "FROM HIS_INVOICE HI\n" + 
    "INNER JOIN ACCOUNTS A ON (HI.ACC_ID = A.ACC_ID)\n" + 
    "INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID)\n" + 
    "LEFT JOIN HIS_INVOICE_X_XML HIX ON (HI.INVOICE_ID = HIX.INVOICE_ID)\n" + 
    "INNER JOIN XMLTABLE(\n" + 
    "                XMLNAMESPACES (\n" + 
    "                            'http://www.sat.gob.mx/cfd/4' AS \"cfdi\",\n" + 
    "                            'http://www.sat.gob.mx/TimbreFiscalDigital' AS \"tfd\"\n" + 
    "                            ),\n" + 
    "                '/cfdi:Comprobante'\n" + 
    "                PASSING XMLTYPE(HIX.XML_TEXT)\n" + 
    "                COLUMNS\n" + 
    "                    CFDI_RFC  VARCHAR(100)   PATH  'cfdi:Receptor/@Rfc',\n" + 
    "                    CFDI_NOMBRE  VARCHAR(500)   PATH  'cfdi:Receptor/@Nombre',\n" + 
    "                    CFDI_UUID VARCHAR(100) PATH 'cfdi:Complemento/tfd:TimbreFiscalDigital/@UUID'\n" + 
    "            ) CFDI ON (HIX.UUID = CFDI.CFDI_UUID)\n" + 
    "WHERE 1=1\n" + 
    "AND HI.CCC_PERIOD = ? \n" + 
    "AND HI.ACC_ID = ? \n" + 
    "AND HI.INVOICE_ID = ? \n" + 
    "ORDER BY CCC_PERIOD";
    
    public static boolean getFlagMismoRFC(String periodo, String accId, String invoideId, Connection con) throws SQLException {
        
        boolean bRet = false;
        
        /************************************************************************************************************************/
        String sSQL = GET_TO_COMPARE_RFC;
        
        List lParams = new ArrayList();
        
        lParams.add(periodo);
        lParams.add(accId);
        lParams.add(invoideId);
        
        List lRes = DataAccessObject.select(sSQL, lParams, con, new ConnectorVO());
        HashMap hmRes = (HashMap) lRes.get(0);
        
        String cfdiRFC = (String)hmRes.get("CFDI_RFC");
        String clnRFC = (String)hmRes.get("CLN_RFC");
        
        if(clnRFC == null){ //Manejar el NVL con el Genérico
            clnRFC = Constants.RFC_GENERICO;
        } 
        
        bRet = cfdiRFC.equals(clnRFC) ? true : false;
        
        return bRet;
    }
    
    
    private static final String GET_STATUS_ADJUSTMENT =
    "select ACC_ID, STATUS, CONTROL_DATE, USER_ID, CONTROL_FLAG_INFO, CONTROL_FLAG_CFDI_CANCELLATION, CONTROL_FLAG_CFDI_BILLING, " +
    "       CCC_PERIOD, CONTROL_CFDI_MOTIVO_CANCELA, CONTROL_CFDI_INVOICE_CANCELA \n" + 
    "from CFDI_CONTROL_STATUS\n" + 
    "where 1=1 \n" +
    "AND ACC_ID = ?\n" +
    "AND STATUS = ?";
    
    public static CfdiControlStatusDO getStatusAdjustment(long loAccId, Connection con)throws Exception{
        CfdiControlStatusDO doRet = null;
        List lParams = new ArrayList();
        lParams.add(new Long(loAccId));
        lParams.add(Constants.ESTATUS_AJUSTE_CFDI);
        
        for(Iterator it = DataAccessObject.select(GET_STATUS_ADJUSTMENT, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            doRet = (CfdiControlStatusDO)CfdiControlStatusDO.buildFromDO( (HashMap)it.next() );
        }
        
        return doRet;
    }
    
    private static final String UPDATE_CONTROL_CFDI =
    "update CFDI_CONTROL_STATUS ctl\n" + 
    "    set USER_ID = ?,\n" + 
    "        CONTROL_DATE = ? \n" 
    ;
    
    
    public static int updateControlAdjustment(CfdiControlStatusDO doCtrlStatus, String sUserId, Date dNow, Connection con)throws Exception{
        int iRet = 0;
        String sSQL = UPDATE_CONTROL_CFDI;
        List lParams = new ArrayList();
        
        lParams.add(sUserId);
        lParams.add(dNow);
        
        if(doCtrlStatus.getControlFlagInfo() != 0 ){
            lParams.add(new Long(doCtrlStatus.getControlFlagInfo()));
            sSQL += ",CONTROL_FLAG_INFO = ?\n";
        }
        
        if(doCtrlStatus.getControlFlagCfdiCancellation() != 0 ){
            lParams.add(new Long(doCtrlStatus.getControlFlagCfdiCancellation()));
            sSQL += ",CONTROL_FLAG_CFDI_CANCELLATION = ?\n";
        }
        
        if(doCtrlStatus.getControlFlagCfdiBilling() != 0 ){
            lParams.add(new Long(doCtrlStatus.getControlFlagCfdiBilling()));
            sSQL += ",CONTROL_FLAG_CFDI_BILLING = ?\n";
        }
        
        lParams.add( doCtrlStatus.getAccId() );
        lParams.add(Constants.ESTATUS_AJUSTE_CFDI);
        sSQL += "where 1=1\n" + 
                "and acc_id = ?\n" +
                "and status = ?";
        
        iRet = DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
        
        return iRet;
    }
    
    
    public static CfdiControlStatusDO insertControlAdjustment(long loAccId, String sPeriod, String sCFDIMotivoCancela, String sInvoiceId, String sUserId, Date dNow, Connection con)throws Exception{
        CfdiControlStatusDO doRet = null;
        
        //Se inserta el control de CFDI
        CfdiControlStatusDO doControl = new CfdiControlStatusDO();
        doControl.setAccId( String.valueOf( loAccId ) );   
        doControl.setControlDate( dNow );
        doControl.setControlCfdiMotivoCancela( sCFDIMotivoCancela );
        doControl.setControlCfdiInvoiceCancela( sInvoiceId );
        doControl.setUserId( sUserId );
        doControl.setCccPeriod( sPeriod );
        doControl.setStatus( Constants.ESTATUS_AJUSTE_CFDI );
        
        int iRet = CfdiControlStatusDAO.insert(doControl, con);
        if(iRet > 0 ){
            
            return doControl;
        }
        
        return doRet;
    }
    
    private static final String DELETE_CONTROL_ADJUSTMENT =
    "DELETE FROM CFDI_CONTROL_STATUS\n" +
    "WHERE 1=1 \n" +
    "AND ACC_ID = ?\n" +
    "AND STATUS = ?";
    
    public static int deleteControlAdjustment(CfdiControlStatusDO doCtrlStatus, Connection con)throws Exception{
        int iRet = 0;
        
        List lParams = new ArrayList();
        lParams.add(doCtrlStatus.getAccId());
        lParams.add(Constants.ESTATUS_AJUSTE_CFDI);
        
        iRet = DataAccessObject.executeUpdate(DELETE_CONTROL_ADJUSTMENT, lParams, con, new ConnectorVO());
        
        return iRet;
    }
    
    private static final String GET_INVOICE_CANCELED =
    "SELECT ACC_ID,CCC_PERIOD, SUB_ID, SEC_ID, CCC_DUE_DATE, CCC_CUT_DATE, PRO_BALANCE_AMOUNT, LOCALIZATION,\n" + 
    "        PRO_BALANCE_APPLIED, CLN_ID, RTE_ID, TAC_ID, CAC_ID, LEGAL, DUE_MONTHS, LOT_ID, ACC_DIAMETER,\n" + 
    "        MET_ID, DOMICILIATION, HIC.INVOICE_ID, CANCELLATION_DATE, CANCELLATION_USER, XML_RESPONSE, HIC.UUID,\n" + 
    "        HIXML.FOLIO\n" + 
    "FROM HIS_INVOICE_CANCELED HIC\n" + 
    "LEFT JOIN HIS_INVOICE_X_XML HIXML ON (HIC.INVOICE_ID = HIXML.INVOICE_ID)\n" + 
    "WHERE 1=1\n" + 
    "AND HIC.ACC_ID = ? \n" + 
    "AND HIC.INVOICE_ID = ? ";
    
    public static HisInvoiceCanceledVO getHisInvoiceCanceled( String sAccId, String sInvoiceId, Connection con)throws Exception{
        List lParams = new ArrayList();
        lParams.add( sAccId );
        lParams.add( sInvoiceId );
       
        HisInvoiceCanceledVO invoiceToCancel = new HisInvoiceCanceledVO();
       
        invoiceToCancel = (HisInvoiceCanceledVO)HisInvoiceCanceledVO.buildFromDO( (HashMap) DataAccessObject.select( GET_INVOICE_CANCELED, lParams, con, new ConnectorVO() ).get(0) );
        return invoiceToCancel;
    }
    
    private static final String GET_XML =
    "SELECT XML_TEXT \n" + 
    "FROM(\n" + 
    "    select XML_TEXT \n" + 
    "    from SAVE_XML_INVOICE\n" + 
    "    where 1=1\n" + 
    "    and XML_ID = ?\n" + 
    "    order by created_datetime desc\n" + 
    ")\n" + 
    "WHERE 1=1\n" + 
    "and rownum = 1";
    
    public static StringBuffer getXML(StringBuffer sbuffer, String sXMLId)throws Exception{
        List lParams = new ArrayList();
        lParams.add( sXMLId );
        
        List lRes = DataAccessObject.select( GET_XML, lParams, null, new ConnectorVO() );
        if(lRes.size() > 0){
            HashMap hmTmp = (HashMap)lRes.get(0);
            sbuffer.append(  (String)hmTmp.get("XML_TEXT") );
        }
        
        return sbuffer;
    }
}

package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.CfdiConfServiceDO;
import com.tecmty.db.bean.CfdiLogErrorDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.HisInvoiceVO;
import com.tecmty.db.bean.HisInvoiceXMLDO;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.db.dao.CfdiLogErrorDAO;
import com.tecmty.util.GenerateDigitalSeal;
import com.tecmty.util.XML;
import com.tecmty.util.XmlDSG;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.StringReader;
import java.io.StringWriter;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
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

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;


public class CFDI2013Mngr {

    public CFDI2013Mngr() {
    }
    private static Log log = LogFactory.getLog(CFDI2013Mngr.class);
    
    public static HashMap generateCFDI(List hInvoiceRegs,long lNumberProcess, Date dNow, Connection conGlobal) throws SQLException, FileNotFoundException, SCAException, Exception{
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
        for(int i=0;i<hInvoiceRegs.size();i++){
            String[] res= new String[2];
            String errorTimbrado = "";
            
            Connection con = null;
            HisInvoiceDO doTmp = (HisInvoiceDO)hInvoiceRegs.get(i);
                        
            try {
                con = 
                conGlobal != null ? conGlobal :DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            
                //El folio SAT será el invoice_id
                long seqFolioSAT = doTmp.getInvoiceId();
                
                String xmlHeader1 = "";
                String xmlHeader2 = "";
                String xmlBody = "";
                String xmlFooter = "";
                String xml = "";
                String cadenaOriginal="";
                String cadenaHeader="";
                String cadenaBody="";
                String cadenaFooter="";
                String sDigitalSeal="";
                FacturacionVO voHeaderFooter = new FacturacionVO();
                List lHeaderFooter = new ArrayList();
                List lBody = new ArrayList();
                log.info("\n-- SE COMIENZA A FORMATEAR EL XML --");
                //Obtiene los datos necesarios en el Header y Footer
                lHeaderFooter = getDatosHeaderFooter(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),con);
                if(lHeaderFooter.size()>0)
                    voHeaderFooter = (FacturacionVO)lHeaderFooter.get(0);
                
                //Añade al voHeaderFooter los datos necesarios de la serie en uso
                CfdSeriesFoliosDO doSerie = (CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex);
                voHeaderFooter.setNumberCertificate( doSerie.getNumberCertificate() );
                voHeaderFooter.setSerieName( doSerie.getSerieName() );
                voHeaderFooter.setSerieNumAnioAprobacion( doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
                String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath() );
                
                //Obtiene los datos necesarios del Body
                lBody = getDatosBody(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),con);
                xmlHeader1 = getXMLComprobanteNode(voHeaderFooter,formatoFecha,seqFolioSAT, cerString);
                xmlHeader2 = getXMLEmisorReceptorNode(voHeaderFooter,hmParamGen, "ingreso");
                xmlBody= getXMLConceptosNode(lBody);
                xmlFooter = getXMLImpuestosNode(lHeaderFooter);
                cadenaHeader = getCadenaOriginalHeaderString(voHeaderFooter,formatoFecha,hmParamGen,"ingreso");
                cadenaBody = getCadenaOriginalBodyString(lBody);
                cadenaFooter = getCadenaOriginalFooterString(lHeaderFooter);
                cadenaOriginal = cadenaHeader+cadenaBody+cadenaFooter; 
                log.info("\n-- SE OBTIENE EL SELLO DIGITAL --");
                sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
                
                HashMap hmTimbrado = timbrarCFDI(xmlHeader1+sDigitalSeal+xmlHeader2+xmlBody+xmlFooter, voHeaderFooter.getSerieName()+seqFolioSAT, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer());
                xml = (String)hmTimbrado.get("XML");
                if(xml == null || !xml.startsWith("<?xml version=")){
                    errorTimbrado = xml;
                    throw new Exception("Error en el Timbrado CFDI");
                }
                //log.debug("xml->"+xml+"<-");
                //log.debug("cadenaOriginal->"+cadenaOriginal+"<-");
                
                hmTimbrado.put("LUGAR_EMISION", hmParamGen.get(Constants.UBICACION_FACTURA ).toString());
                hmTimbrado.put("FECHAHORA_EMISION", formatoFecha);
                String sMontoTotal = Constants.CURRENCY_FORMAT_SAT.format(Double.parseDouble(voHeaderFooter.getTotal()));
                String sMetodoDePago = getMetodoPago(voHeaderFooter);
                res = GeneracionFacturacionMngr.executeXmlInvoiceSubSecCFDI2013(doTmp.getInvoiceId(),hmTimbrado,cadenaOriginal,sDigitalSeal,lNumberProcess,con,doTmp.getAccId(),doTmp.getPeriod(),seqFolioSAT,doSerie.getSerieTransactionId(),hmParamGen, sMontoTotal, sMetodoDePago);
                if(!"1".equals(res[0]))
                    throw new SQLException(res[0]);
                
                if (conGlobal == null)
                    con.commit();
                
                timbrados++;
                cErrorConsec = 0;
                
                
                lXML.add(new XML(res[1],xml));
            }
            catch(Exception e){
                if (conGlobal == null)
                    con.rollback();
                cErrors++;
                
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
                CfdiLogErrorDAO.insert(doError, null);
                
                //FIXME En caso de ser de tipo timeout usar el contador
                if(errorTimbrado.indexOf("911") != -1)
                    cErrorConsec++;
                
                hmRet.put("ultimoError", errorTimbrado);
                
                if(cErrorConsec == lAttemptsTimeOut){
                    log.error("Se interrumpio el proceso de timbrado. " + cErrorConsec + " timbrados fallidos consecutivamente.");
                    sInterrumpido = "SI";
                    break;
                }
            } finally {
                if (conGlobal == null && con != null)
                    con.close();
            }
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
         //lParams.add(new Long(Constants.CON_ID_RECARGOS));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
         
         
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
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        
        //TERMINA IVA
        
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
        
        //INICIA SUBTOTAL
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         //lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
         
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
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        //TERMINA SUBTOTAL
        
        //TOTAL
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         //lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
         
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
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
         
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         //lParams.add(new Long(Constants.CON_ID_RECARGOS));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
         lParams.add(new Long(invoiceId));
         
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
         lParams.add(new Long(Constants.CONG_RECARGOS));//1000
        
        List lTmp = DataAccessObject.select(GET_DATOS_HEADER_FOOTER, lParams, conGlobal, new ConnectorVO());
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
     "              SELECT 1 REG, TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES, TRIM(TO_CHAR(ROUND((NVL(PERC_TAXES,0)),2),'99999990.00')) PERC_TAXES  FROM \n" + 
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
     "                          AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?) \n" + 
     "                          AND INVOICE_ID = ? \n" + 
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
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID NOT IN \n" + 
     "                                                                                                       (?) \n" + 
     "                                                     ) \n" + 
     "                                                 ) \n" + 
     "                                             AND M.CANCELED IS NULL     \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ? \n" + 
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
     "              replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET CLN_FISC_STREET,   "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM CLN_FISC_STREET_NUM, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM CLN_FISC_INT_NUM, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE CLN_FISC_RESID_ZONE, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY CLN_FISC_CITY, "+
     "              replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE CLN_FISC_STATE, "+  
     "              replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE  CLN_FISC_ZIP_CODE,  " +
     "              BP.PAYTYPE_ID, BP.BP_ACCOUNT, NVL2(BP.PAYTYPE_ID, NVL(BP.BP_ACCOUNT,'XXXX'), NULL) BP_ACCOUNT2, " + 
     "              BP.BP_CURRENCY, BP.BP_EXCHANGE_RATE, PT.PAYTYPE_DESCRIPTION  "+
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
     "                DATOS.BP_CURRENCY, DATOS.BP_EXCHANGE_RATE, \n"+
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
     "                       AND M.CON_ID NOT IN (?)    \n" + 
     "                       AND INVOICE_ID = ?   \n" + 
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
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID NOT IN  \n" + 
     "                                                                                                       (?)  \n" + 
     "                                                     )  \n" + 
     "                                                 )  \n" + 
     "                                             AND M.CANCELED IS NULL      \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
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
     "                        AND M.CON_ID NOT IN (?)    \n" + 
     "                        AND INVOICE_ID = ?   \n" + 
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
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID NOT IN  \n" + 
     "                                                                                                       (?)  \n" + 
     "                                                     )  \n" + 
     "                                                 )  \n" + 
     "                                             AND M.CANCELED IS NULL      \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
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
     "                               AND M.CON_ID NOT IN (?)    \n" + 
     "                               AND INVOICE_ID = ?   \n" + 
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
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID NOT IN  \n" + 
     "                                                                                                       (?)  \n" + 
     "                                                     )  \n" + 
     "                                                 )  \n" + 
     "                                             AND M.CANCELED IS NULL      \n" + 
     "                                             AND M.APPLY_INVOICE_ID = ?  \n" + 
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
        lParams.add(new Long(Constants.CONG_RECARGOS));//1000

        
        lParams.add(new String(cccPeriod));  
        lParams.add(new Long(accId));
        lParams.add(new String(cccPeriod));
       // lParams.add(new Long(Constants.CON_ID_RECARGOS));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new Long(invoiceId));
        
        
        List lTmp = DataAccessObject.select(GET_DATOS_BODY, lParams, conGlobal, new ConnectorVO());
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
    
    "    SELECT MOV_QUANTITY,  replace(replace(replace(replace(replace(CONG_DESCRIPTION,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CONG_DESCRIPTION CONG_DESCRIPTION,MOV_PRICE,MOV_SUBTOTAL, UNIT_DESCRIPTION\n" + 
          "    FROM\n" + 
          "    (\n" + 
            "    (\n" + 
            "        SELECT '1' MOV_QUANTITY, CONG_DESCRIPTION, TRIM(TO_CHAR(ROUND(NVL(SUM(AMOUNT),0),2),'999999990.00')) MOV_PRICE, TRIM(TO_CHAR(ROUND(SUM(AMOUNT),2),'999999990.00')) MOV_SUBTOTAL\n" + 
            "        ,CONG_PRESENTATION_ORDER, ? con_id,  acc_id, 4 PRIORIDAD, UNIT_DESCRIPTION    \n" + 
            "        FROM \n" + 
            "        ( \n" + 
            "                    SELECT   ACC_ID, CONG_ID, ? CON_ID,  \n" + 
            "                                 1 MOV_QUANTITY,\n" + 
            "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
            "                         CONG_PRESENTATION_ORDER, \n" + 
            "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
            "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) )) TAXES, \n" + 
            "                         ROUND (SUM (TOTAL), 2) TOTAL, \n" +
            "                         UNIT_DESCRIPTION \n" + 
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
            "                                   NVL (M.MOV_AMOUNT_TAX1, 0)\n" + 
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
            "                                   ) TAXES,\n" + 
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
            "                                 UN.UNIT_DESCRIPTION \n" + 
            "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
            "                                 ON (C.CON_ID = M.CON_ID)\n" + 
            "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)\n" +
            "                                 INNER JOIN CAT_CONCEPT_UNIT UN ON (UN.UNIT_ID = CG.UNIT_ID)\n" + 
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
            "                            ) WHERE CONG_ID = ?\n" + 
            "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER, UNIT_DESCRIPTION"+
            "        ) \n" + 
            "        GROUP BY ACC_ID,CONG_ID,CONG_DESCRIPTION,CONG_PRESENTATION_ORDER, UNIT_DESCRIPTION\n" + 
            "        \n" + 
            "    )\n" + 
          "    UNION ALL\n" + 
          "    (\n" + 
          "        SELECT TRIM(TO_CHAR(NVL(MOV_QUANTITY,0))) MOV_QUANTITY,CON_DESCRIPTION,TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE,TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL\n" + 
          "        ,CONG_PRESENTATION_ORDER, con_id,acc_id, 2 PRIORIDAD, UNIT_DESCRIPTION\n" + 
          "        FROM \n" + 
          "        (\n" + 
          "               SELECT M.MOV_QUANTITY,CON_DESCRIPTION||DECODE(RAN_DESCRIPTION, NULL, NULL, ' '||RAN_DESCRIPTION) CON_DESCRIPTION ," +
          "                      M.MOV_PRICE,M.MOV_SUBTOTAL, CONG_PRESENTATION_ORDER,m.con_id,acc_id, UN.UNIT_DESCRIPTION\n" + 
          "               FROM HIS_MOVEMENTS M \n" + 
          "               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
          "               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
          "               INNER JOIN CAT_CONCEPT_UNIT UN ON (C.UNIT_ID= UN.UNIT_ID)  \n" + 
          "               LEFT JOIN CAT_RANGES RAN ON (RAN.RAN_ID = M.RAN_ID)\n" + 
          "               WHERE INVOICE_PERIOD = ? \n" + 
          "               AND M.ACC_ID = ?  \n" + 
          "               AND MOV_APPLY_PERIOD = ?   \n" + 
          "               AND M.CON_ID NOT IN (?)  \n" + 
          "               AND INVOICE_ID = ? \n" + 
          "        ) \n" + 
          "    )\n" + 
        "    ORDER BY PRIORIDAD,CONG_PRESENTATION_ORDER,CON_ID, CONG_DESCRIPTION \n" + 
        "    )\n" + 
        "    ";
    /* TERMINA QUERY QUE NO CONSIDERA ADEUDOS ANTERIORES NI PARCIALIDADES */
     

    public static String getXMLComprobanteNode(FacturacionVO voTmp,String formatoFecha, long seqFolioSAT, String cerString) throws SQLException {
        String xml="";
        xml+=
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + 
        "<cfdi:Comprobante xmlns:cfdi=\"http://www.sat.gob.mx/cfd/3\" xmlns:implocal=\"http://www.sat.gob.mx/implocal\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/3 http://www.sat.gob.mx/sitio_internet/cfd/3/cfdv32.xsd http://www.sat.gob.mx/implocal http://www.sat.gob.mx/sitio_internet/cfd/implocal/implocal.xsd\" version=\"3.2\" serie=\""+voTmp.getSerieName()+"\" folio=\""+seqFolioSAT+"\" fecha=\""+formatoFecha+"\" certificado=\""+ cerString +"\" formaDePago=\"PAGO EN UNA SOLA EXHIBICION\" sello=\"";
        return xml;
    }

    public static String getXMLEmisorReceptorNode(FacturacionVO voTmp,HashMap map, String tipoDeComprobante) throws SQLException {
        String xml="";
        String sRFC=map.get(Constants.RFC_COMPANY).toString();
        String sUbicacion=map.get(Constants.UBICACION_FACTURA ).toString();
        String sRegimen=map.get(Constants.REGIMEN_FACTURA ).toString();
        String sRFCCliente=getXMLVar(voTmp.getClnRfc());
        String sNombreCliente=getXMLVar(voTmp.getClnName());
        String sCalleCliente=getXMLVar(voTmp.getClnFiscStreet());
        String sNoExteriorCliente=getXMLVar(voTmp.getClnFiscStreetNum());
        String sNoInteriorCliente=getXMLVar(voTmp.getClnFiscIntNum());
        String sColoniaCliente=getXMLVar(voTmp.getClnFiscResidZone());
        String sMunicipioCliente=getXMLVar(voTmp.getClnFiscCity());
        String sEstadoCliente=getXMLVar(voTmp.getClnFiscState());
        String sCodigoPostalCliente=getXMLVar(voTmp.getClnFiscZipCode());
        
        /*  ******COMINEZA DATOS DE FORMA DE PAGO****** */
        String sMetodoDePago =  "No identificado";
        String sBankAccount = voTmp.getBpAccount();
        String sCurrency = voTmp.getBpCurrency();
        String sTipoCambio = voTmp.getBpExchangeRate();

        if(sTipoCambio!= null)
            sTipoCambio = " TipoCambio=\"" + sTipoCambio + "\"";
        else
            sTipoCambio = "";
        if(sCurrency != null)
            sCurrency = " Moneda=\"" + sCurrency + "\"";
        else
            sCurrency = "";
        
        if(voTmp.getPayTypeDescription() != null)
            sMetodoDePago = voTmp.getPayTypeDescription();
        if(sBankAccount != null)
            sBankAccount = " NumCtaPago=\"" + sBankAccount + "\"";
        else
            sBankAccount = "";


        /* ******TERMINA DATOS DE FORMA DE PAGO****** */
        
        if(sRFC!=null)
            sRFC=" rfc=\""+sRFC+"\"";
        else
            sRFC="";
        if(sUbicacion!=null)
            sUbicacion=" LugarExpedicion=\""+sUbicacion+"\"";
        else
            sUbicacion="";
        if(sRegimen!=null)
            sRegimen=" Regimen=\""+sRegimen+"\"";
        else
            sRegimen="";
        if(sRFCCliente!=null && !"".equals(sRFCCliente))
            sRFCCliente=" rfc=\""+sRFCCliente+"\"";
        else
            sRFCCliente=" rfc=\"XAXX010101000\"";
        if(sNombreCliente!=null && !"".equals(sNombreCliente))
            sNombreCliente=" nombre=\""+sNombreCliente+"\"";
        else
            sNombreCliente="";
        if(sCalleCliente!=null && !"".equals(sCalleCliente))
            sCalleCliente=" calle=\""+sCalleCliente+"\"";
        else
            sCalleCliente="";
        if(sNoExteriorCliente!=null && !"".equals(sNoExteriorCliente))
            sNoExteriorCliente=" noExterior=\""+sNoExteriorCliente+"\"";
        else
            sNoExteriorCliente="";
        if(sNoInteriorCliente!=null && !"".equals(sNoInteriorCliente))
            sNoInteriorCliente=" noInterior=\""+sNoInteriorCliente+"\"";
        else
            sNoInteriorCliente="";
        if(sColoniaCliente!=null && !"".equals(sColoniaCliente))
            sColoniaCliente=" colonia=\""+sColoniaCliente+"\"";
        else
            sColoniaCliente="";
        if(sMunicipioCliente!=null && !"".equals(sMunicipioCliente))
            sMunicipioCliente=" municipio=\""+sMunicipioCliente+"\"";
        else
            sMunicipioCliente="";
        if(sEstadoCliente!=null && !"".equals(sEstadoCliente))
            sEstadoCliente=" estado=\""+sEstadoCliente+"\"";
        else
            sEstadoCliente="";
        if(sCodigoPostalCliente!=null && !"".equals(sCodigoPostalCliente))
            sCodigoPostalCliente=" codigoPostal=\""+sCodigoPostalCliente+"\"";
        else
            sCodigoPostalCliente="";
        xml+= "\" "+ sTipoCambio+sCurrency+" subTotal=\""+voTmp.getSubtotal()+"\""+" total=\""+voTmp.getTotal()+"\" "+"metodoDePago=\"" + sMetodoDePago + "\" " + " tipoDeComprobante=\"" + tipoDeComprobante + "\"" + sUbicacion + sBankAccount +
        " noCertificado=\""+ voTmp.getNumberCertificate() +"\" " +
        ">\n" +

        //Se omiten los complementos fiscales del emisor, basta con el RFC
        "  <cfdi:Emisor"+sRFC+" nombre=\""+map.get(Constants.NOMBRE_EMPRESA).toString()+"\">\n" + 
        "    <cfdi:DomicilioFiscal calle=\""+map.get(Constants.COMPANY_STREET).toString()+"\" noExterior=\""+map.get(Constants.COMPANY_EXT_NUMBER).toString()+"\" colonia=\""+map.get(Constants.COMPANY_REZID_ZONE).toString()+"\" municipio=\""+map.get(Constants.COMPANY_CITY).toString()+"\" estado=\""+map.get(Constants.COMPANY_STATE).toString()+"\" pais=\""+map.get(Constants.COMPANY_COUNTRY).toString()+"\" codigoPostal=\""+map.get(Constants.COMPANY_CP2).toString()+"\"/>\n" +
        "    <cfdi:RegimenFiscal "+ sRegimen + "/>\n" + 
        "  </cfdi:Emisor>\n" + 
        "  <cfdi:Receptor"+sRFCCliente+sNombreCliente+">\n" + 
        "    <cfdi:Domicilio"+sCalleCliente+sNoExteriorCliente+sNoInteriorCliente+sColoniaCliente+sMunicipioCliente+sEstadoCliente+
        " pais=\""+map.get(Constants.COMPANY_COUNTRY).toString()+"\""+sCodigoPostalCliente+"/>\n" + 
        "  </cfdi:Receptor>\n" + 
        "  <cfdi:Conceptos>\n";
        return xml;
    }

    public static String getXMLVar(String strTmp) throws SQLException {
    String varXML="";
        int inicio = strTmp.indexOf("_ident_");
        varXML = strTmp.substring(0,inicio);
        return varXML;
        
    }
    
    public static String getXMLConceptosNode(List lBody) throws SQLException {
        String xml="";
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            xml+= "    <cfdi:Concepto unidad=\"" + voTmp.getUnitDescription() + "\" cantidad=\""+voTmp.getMovQuantity()+"\" descripcion=\""+getXMLVar(voTmp.getCongDescription().replaceAll("\\s+", " ")).trim()+"\" valorUnitario=\""+voTmp.getMovPrice()+"\" importe=\""+voTmp.getMovSubTotal()+"\"/>\n";
        }
        return xml;
    }
    
    public static String getXMLImpuestosNode(List lHeaderFooter) throws SQLException {
        String xml="";
        double dIVA = 0.0;//total de impuestos
        String sTraslados = "";
        for(Iterator it = lHeaderFooter.iterator(); it.hasNext();){
            FacturacionVO voTmp = new FacturacionVO();
            voTmp = (FacturacionVO)it.next();
            if(voTmp.getTaxes()!=null && !"".equals(voTmp.getTaxes())){
                dIVA += Double.parseDouble(voTmp.getTaxes());
                sTraslados+="      <cfdi:Traslado impuesto=\"IVA\" tasa=\""+voTmp.getPercTaxes()+"\" importe=\""+voTmp.getTaxes()+"\"/>\n"; 
            }
            else{
                dIVA += 0.0;
                sTraslados+="      <cfdi:Traslado impuesto=\"IVA\" tasa=\"0.00\" importe=\"0.00\"/>\n"; 
            }
        }
        dIVA=((Math.rint(dIVA * 100)) / 100);
        //log.debug("dIVA->"+dIVA+"<-");
        //log.debug("sTraslados->"+sTraslados+"<-");
        xml+="</cfdi:Conceptos>\n" + 
        "  <cfdi:Impuestos totalImpuestosTrasladados=\""+Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(dIVA)+"\">\n" + 
        "    <cfdi:Traslados>\n" + sTraslados +
        "    </cfdi:Traslados>\n" + 
        "  </cfdi:Impuestos>\n" + 
        "</cfdi:Comprobante>";
        return xml;
    }
    
    public static String getCadenaOriginalHeaderString(FacturacionVO voTmp,String formatoFecha,HashMap map, String tipoDeIngreso) throws SQLException {
        String sCadenaOriginal="";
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
        sCadenaOriginal+="||3.2|"+formatoFecha+"|"+
        tipoDeIngreso +
        "|PAGO EN UNA SOLA EXHIBICION"+"|"+voTmp.getSubtotal()+sDescuento+"|"+voTmp.getTotal()+
        sMetodoDePago + sUbicacion +
        sBankAccount + sTipoCambio + sCurrency +
        sRFC+
        //Se omiten los datos fiscales del emisor
        "|"+map.get(Constants.NOMBRE_EMPRESA).toString()+"|"+map.get(Constants.COMPANY_STREET).toString()+"|"+
        map.get(Constants.COMPANY_EXT_NUMBER).toString()+"|"+map.get(Constants.COMPANY_REZID_ZONE).toString()+"|"+
        map.get(Constants.COMPANY_CITY).toString()+"|"+map.get(Constants.COMPANY_STATE).toString()+"|"+
        map.get(Constants.COMPANY_COUNTRY).toString()+"|"+map.get(Constants.COMPANY_CP2).toString()+
        sRegimen+
        sRFCCliente+sNombreCliente+sCalleCliente+sNoExteriorCliente+sNoInteriorCliente+sColoniaCliente+
        sMunicipioCliente+sEstadoCliente+"|"+map.get(Constants.COMPANY_COUNTRY).toString()+sCodigoPostalCliente;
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

    public static String getCadenaOriginalBodyString(List lBody) throws SQLException {
        String sCadenaOriginal="";
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            sCadenaOriginal+= "|"+voTmp.getMovQuantity()+"|"+voTmp.getUnitDescription()+"|"+getCadVar(voTmp.getCongDescription().replaceAll("\\s+", " ")).trim()+"|"+voTmp.getMovPrice()+"|"+voTmp.getMovSubTotal();
        }
        return sCadenaOriginal;
    }

    public static String getCadenaOriginalFooterString(List lHeaderFooter) throws SQLException {
        String sCadenaOriginal="";
        double dIVA = 0.0;//total de impuestos
        for(Iterator it = lHeaderFooter.iterator(); it.hasNext();){
                    FacturacionVO voTmp = new FacturacionVO();
                    voTmp = (FacturacionVO)it.next();
                    if(voTmp.getTaxes()!=null && !"".equals(voTmp.getTaxes())){
                        dIVA += Double.parseDouble(voTmp.getTaxes());
                        sCadenaOriginal+="|IVA|"+voTmp.getPercTaxes()+"|"+voTmp.getTaxes(); 
                    }
                    else{
                        dIVA += 0.0;
                        sCadenaOriginal+="|IVA|0.00|0.00";
                    }
        }
        dIVA=((Math.rint(dIVA * 100)) / 100);
        sCadenaOriginal+="|"+Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(dIVA)+"||";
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

    public static HashMap timbrarCFDI(String xmlCFDI, String xmlID, String userCFDI, String passCFDI, String urlWS, String serverURI) throws Exception{
        HashMap hmRet = new HashMap();
        log.info("\n-- COMIENZA A REALIZAR EL TIMBRADO CFDI --");
        try{
            // Create SOAP Connection
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            
            // Send SOAP Message to SOAP Server
            SOAPMessage soapResponse = soapConnection.call(timbradoSOAPRequest(xmlCFDI, xmlID, userCFDI, passCFDI, serverURI), urlWS);
            
            // Process the SOAP Response
            String resWS = getSOAPResponse(soapResponse);
        
            //String resWS = "<tfd:TimbreFiscalDigital xmlns:tfd=\"http://www.sat.gob.mx/TimbreFiscalDigital\" xsi:schemaLocation=\"http://www.sat.gob.mx/TimbreFiscalDigital http://www.sat.gob.mx/sitio_internet/TimbreFiscalDigital/TimbreFiscalDigital.xsd\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" version=\"1.0\" UUID=\"80DE0197-DB42-E341-8AC2-7B3A91B30042\" FechaTimbrado=\"2013-11-01T09:54:25\" selloCFD=\"MpzTcjvgXBMb1cHxPaFsjFK2Q8sIf3YjJqMXvtqu5WuwVRGiNSDpLs9wxO9FRS3jZPiuzI1Sub4AS267N58qUmOWygOl6clWKWXazRI/d5hS16CdzNT13qiR492klij24LS2LZ00gJx1rQz9sJES3zZehhLR4QP41Lab2TivIJw=\" noCertificadoSAT=\"20001000000100004047\" selloSAT=\"HTC1qedKwQUdWbbjzMBnRA8DBI2K+0YPm+nrxPNRP7u3S3MNgOMfoDS4guorgl02R+QeGNkHerD/l9ywXk8dzG5FHplko4YEwxfcc53xiVMq908/iOvI278qHthOqhw8a+/uZgLCbJ8L3DIbb6vXIqjBOkPojyx4zOk4bNwiog4=\" />";
            
            if(!resWS.startsWith("<tfd:TimbreFiscalDigital")){
                hmRet.put("XML", resWS);
            } else {
                hmRet.put("UUID", getAttributeXMLString(resWS,"UUID"));
                hmRet.put("FechaTimbrado", getAttributeXMLString(resWS,"FechaTimbrado"));
                hmRet.put("selloCFD", getAttributeXMLString(resWS,"selloCFD"));
                hmRet.put("selloSAT", getAttributeXMLString(resWS,"selloSAT"));
                hmRet.put("noCertificadoSAT", getAttributeXMLString(resWS,"noCertificadoSAT"));
                String cadOrigCert = ""; //Crea la Cadena Original Complemento
                cadOrigCert += "||1.0|"; //Constante
                cadOrigCert += getAttributeXMLString(resWS,"UUID") + "|"; 
                cadOrigCert += getAttributeXMLString(resWS,"FechaTimbrado") + "|";
                cadOrigCert += getAttributeXMLString(resWS,"selloCFD") + "|";
                cadOrigCert += getAttributeXMLString(resWS,"noCertificadoSAT") + "|";
                cadOrigCert += "|";
                hmRet.put("cadenaOriginalCertificacion",cadOrigCert);
                hmRet.put("XML", addTimbradoXML(xmlCFDI, resWS));
            }
        } catch (Exception e) {
            log.error("Ocurrio un error al enviar la solicitud SOAP al Servidor: " + e.getMessage());
            throw new Exception("ERROR en CFDI: " + e);
        }
        log.info("\n-- TERMINA EL TIMBRADO CFDI --");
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
         
         private static String addTimbradoXML(String xmlCFDI, String timbrado) throws Exception{
             String tagCierraComprobante = "</cfdi:Comprobante>";
             String sTmp = "<cfdi:Complemento>" + timbrado + "</cfdi:Complemento>" + tagCierraComprobante;
             return xmlCFDI.replaceAll(tagCierraComprobante, sTmp);
         }
         
    private static final String GET_INVOICES_TO_CFDI = 
         "select hi.ccc_period, hi.acc_id, hi.invoice_id, c.CLN_NAME, c.CLN_LNAME_1, c.CLN_LNAME_2, \n" + 
         "       hi.sub_id, hi.sec_id, HIXML.UUID\n" + 
         "from his_invoice hi\n" + 
         "inner join clients c on (hi.cln_id = c.cln_id) \n" + 
         "left join his_invoice_x_xml hixml on (hixml.invoice_id = hi.invoice_id)\n" + 
         "where 1=1\n" + 
         "and hi.sub_id = ? \n" + 
         "and hi.sec_id = ? \n" + 
         "and hi.ccc_period = ? \n" + 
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
                lRet.add( HisInvoiceVO.buildFromDO( (HashMap)it.next() ) );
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
    
    private static long getAttemptsTimeOut(String sName, Connection con) throws SQLException{
        long lRet = 1;
        List lParams = new ArrayList();
        lParams.add(sName);
        for(Iterator it = DataAccessObject.select(GET_ATTEMPS_TIMEOUT, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            lRet = Long.parseLong((String)((HashMap)it.next()).get("VALUE"));
        }
        return lRet;
    }
    
    private static final String GET_PARAM_FACT_SUBSEC_CFDI = 
    "SELECT  INSYS.RFC_COMPANY, INSYS.NOMBRE_EMPRESA, INSYS.COMPANY_STREET, \n" + 
    "        INSYS.COMPANY_EXT_NUMBER, INSYS.COMPANY_REZID_ZONE, INSYS.COMPANY_CITY, INSYS.COMPANY_STATE, \n" + 
    "        INSYS.COMPANY_COUNTRY, COMPANY_CP2, REGIMEN_SAT, FACT_UBICACION, \n" + 
    "        ( SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?  ) DIGESTION_ENCRYPTION,\n" + 
    "        USER_SERVICE, PASSWORD_SERVICE, URL_WEBSERVICE, URI_SERVER\n" + 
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
            //FIXME Borrar estos hardcode
            doCFD.setCertPath("C:\\gn\\factElectro\\00001000000202333760.cer");
            doCFD.setKeyPath("C:\\gn\\factElectro\\gnn9706053s3_1211131010s.key");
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
}

package com.tecmty.mngr;
import com.tecmty.Constants;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.CfdiConfServiceDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.SaveXmlInvoiceDO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.db.dao.SaveXmlInvoiceDAO;
import com.tecmty.util.GenerateDigitalSeal;

import java.io.ByteArrayOutputStream;
import java.io.Reader;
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

import oracle.jdbc.OracleCallableStatement;
import oracle.jdbc.OracleTypes;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;


public class CFDICL40Mngr {
    public CFDICL40Mngr() {
    }
    
    private static Log log = 
        LogFactory.getLog(CFDI40Mngr.class);

    public static HashMap generateCFDIC(long invoiceId, 
                                         long folId, 
                                         long lNumberProcess,
                                         String sUserId,
                                         Date dNow,
                                         Connection conGlobal) throws Exception {
        HashMap hmRet = new HashMap();
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFechaClientFol(folId, conGlobal);
        String xmlComprobante1 = "";
        String xmlComprobante2 = "";
        String xmlEmisor = "";
        String xmlReceptor = "";
        String xmlConceptos = "";
        String xmlImpuestos = "";
        String xml = "";
        String cadenaOriginal="";
        String cadenaComprobante="";
        String cadenaEmisor ="";
        String cadenaReceptor = "";
        String cadenaConceptos="";
        String cadenaImpuestos="";
        String sDigitalSeal = "";
        String sSeqFolioSAT = "";
        String insys_id = "";
        String[] res = new String[2];
        double TotalTmp = 0.00;
        double TotalTax = 0.00;
        double SubTotal = 0.00;
        String  Total = "", sSubtotal = "";
        
        //Extraemos la secuencia del folio para el SAT y la informacion general
        List lSeries = GeneracionFacturacionMngr.getFoliosFE("folio", null, String.valueOf( folId ) );
        int lIndex = 0;
        //long seqFolioSAT = ((Long)hmTmp.get("serieId")).longValue();
        long seqFolioSAT = invoiceId;
        sSeqFolioSAT = String.valueOf(seqFolioSAT);
        
        
        /**** Obtener INSYS_ID ****/
        insys_id = getCveUb(folId);
        /**** ****/
        
        //Obtiene los parametros generales de la empresa
        HashMap hmParamGen = (HashMap)GeneracionFacturacionMngr.getParametrosGeneracionFacturaF("folio", null, null, insys_id).get(0);
        
        CfdiConfServiceDO doWSService = null;
        if(!hmParamGen.isEmpty())
            doWSService = (CfdiConfServiceDO)CfdiConfServiceDO.buildFromDO(hmParamGen);
        log.info("\n-- SE COMIENZA A FORMATEAR EL XML --");
        //Creacion de XML Facturación
        List lHeaderFooter = getDatosHeaderFooter(folId,conGlobal);
        FacturacionVO voHeFo = new FacturacionVO();
        if(lHeaderFooter.size()>0)
             voHeFo = (FacturacionVO)lHeaderFooter.get(0);
        CfdSeriesFoliosDO doSerie = (CfdSeriesFoliosDO)lSeries.get(lIndex);
        voHeFo.setNumberCertificate( doSerie.getNumberCertificate() );
        voHeFo.setSerieName( doSerie.getSerieName() );
        voHeFo.setSerieNumAnioAprobacion( doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
        String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath() );
        //String PercTaxes = voHeFo.getPercTaxes();
        //Comienza con la contruccion
        List lBody = getBodyXMLC(folId, conGlobal); 
        
        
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
        
        xmlComprobante1 = CFDI40Mngr.getXMLComprobanteNode(voHeFo,formatoFecha,String.valueOf(invoiceId), cerString);
        xmlComprobante2 = CFDI40Mngr.getXMLComprobante2Node(voHeFo,hmParamGen, "I",sSubtotal,Total, Constants.FORMA_PAGO_POR_DEFINIR);
        xmlEmisor = CFDI40Mngr.getXMLEmisorNode(hmParamGen);
        xmlReceptor = CFDI40Mngr.getXMLReceptorNode(voHeFo,hmParamGen);
        xmlConceptos= CFDI40Mngr.getXMLConceptosNode(lBody);
        xmlImpuestos = CFDI40Mngr.getXMLImpuestosNode(lBody);
        cadenaComprobante = CFDI40Mngr.getCadenaOriginalComprobanteString(voHeFo,formatoFecha,hmParamGen,"I",String.valueOf(invoiceId),sSubtotal, Total, Constants.FORMA_PAGO_POR_DEFINIR);
        cadenaEmisor = CFDI40Mngr.getCadenaOriginalEmisorString(hmParamGen);
        cadenaReceptor = CFDI40Mngr.getCadenaOriginalReceptorString(voHeFo,hmParamGen);
        cadenaConceptos = CFDI40Mngr.getCadenaOriginalConceptosString(lBody);
        cadenaImpuestos = CFDI40Mngr.getCadenaOriginalImpuestosString(lBody);
        cadenaOriginal = cadenaComprobante+cadenaEmisor+cadenaReceptor+cadenaConceptos+cadenaImpuestos;
        log.info("\n-- SE OBTIENE EL SELLO DIGITAL --");
        sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
        
        //Guarda Xml y datos de facturación de la factura que se consultan en el JAR TimbrarCFDI.jar para realizar el timbrado.
        //CFDI33Mngr.SaveXmlInvoice(        voHeFo.getSerieName()+sSeqFolioSAT,xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, doWSService.getInsysId(),"", dNow, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer(), conGlobal);
        SaveXmlInvoice( folId, voHeFo.getSerieName()+sSeqFolioSAT,xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, cadenaOriginal, doWSService.getInsysId(), sUserId, dNow, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer(), conGlobal);
        
        //HashMap hmTimbradx = CFDI33Mngr.timbrarCFDI(xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, voHeFo.getSerieName()+sSeqFolioSAT,doWSService.getInsysId());
        HashMap hmTimbrado = CFDI40Mngr.timbrarCFDI(xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, voHeFo.getSerieName()+sSeqFolioSAT,doWSService.getInsysId());
        
        xml = (String)hmTimbrado.get("XML");
        if(xml == null || !xml.startsWith("<?xml version=")){
            //errorTimbrado = xml;
            //throw new Exception("Error en el Timbrado CFDI");
            hmRet.put("timbrados", new Long(0));
            hmRet.put("error",xml);
            hmRet.put("xmlID",voHeFo.getSerieName()+sSeqFolioSAT);
            hmRet.put("InsysID",new Long(doWSService.getInsysId()));
            return hmRet;
        } else {
            hmRet.put("timbrados", new Long(1));
        }
        
        //Eliminamos registro de SAVE_XML_INVOICE después del timbrado.
        SaveXmlInvoiceDO doDel = new SaveXmlInvoiceDO();
        doDel.setXmlId(voHeFo.getSerieName()+sSeqFolioSAT);
        doDel.setInsysId(doWSService.getInsysId());
        SaveXmlInvoiceDAO.delete(doDel, conGlobal);
        
        //log.debug("xml->"+xml+"<-");
        //log.debug("cadenaOriginal->"+cadenaOriginal+"<-");
        
        hmTimbrado.put("LUGAR_EMISION", hmParamGen.get(Constants.UBICACION_FACTURA ).toString());
        hmTimbrado.put("FECHAHORA_EMISION", formatoFecha);
        String sMontoTotal = Constants.CURRENCY_FORMAT_SAT.format(Double.parseDouble(Total));
        //String sMetodoDePago = CFDI2013Mngr.getMetodoPago(voHeFo);
        String sMetodoDePago = Constants.MetodoPago;
        String sFormaPago = Constants.FORMA_PAGO_POR_DEFINIR;
        res = executeXmlInvoiceProcessCCFDI40(invoiceId, hmTimbrado, cadenaOriginal, sDigitalSeal, folId, 
                          lNumberProcess, conGlobal, seqFolioSAT,doSerie.getSerieTransactionId(),hmParamGen, sMontoTotal, sMetodoDePago,sFormaPago,"I");
        if (!"1".equals(res[0]))
            throw new SQLException(res[0]);
            
            
        hmRet.put("XML", xml);
        hmRet.put("XMLName", res[1]);
        return hmRet;
    }
    
    private static final String QUERY_INSYS_DES = 
        "SELECT DISTINCT INS.INSYS_ID INSYS_ID\n" + 
        "FROM INVOICE_SYSTEM INS\n" + 
        "LEFT JOIN FOLIOS FO ON ( FO.INSYS_ID = INS.INSYS_ID )\n" + 
        "WHERE 1=1\n" + 
        "AND FO.FOL_ID = ?";
    public static String getCveUb (long fol_id){
        String lRet2 = "1";
        List lParams = new ArrayList();
        lParams.add(new Long(fol_id));
        try {
            List lTmp = DataAccessObject.select(QUERY_INSYS_DES, lParams, null, new ConnectorVO());
            
            if (lTmp.size() != 0) {
                HashMap hmRow = (HashMap)lTmp.get(0);
                long lRet = ((Double)(hmRow).get("INSYS_ID")).longValue();
                lRet2 = String.valueOf(lRet);
            } else
                lRet2 = "1";
                
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet2;
    }

    public static List getDatosHeaderFooter(long folId, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(new Long(folId));
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(new Long(folId));
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(new Long(folId));
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(new Long(folId));
        
        List lTmp = DataAccessObject.select(GET_DATOS_HEADERFOOTER, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }        
            return lRet;
        } else
            return new ArrayList();
    }

    private static final String GET_DATOS_HEADERFOOTER =
        "WITH DATOS AS\n" + 
        "(\n" + 
        "    SELECT \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC CLN_RFC, \n" + 
        //"        replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME, \n" + 
        "        replace(replace(replace(replace(replace((C.CLN_NAME ||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2)),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(C.CLN_NAME ||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2)) CLN_NAME, \n" +
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET CLN_FISC_STREET,   \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM CLN_FISC_STREET_NUM, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM CLN_FISC_INT_NUM, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE CLN_FISC_RESID_ZONE, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY CLN_FISC_CITY, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE CLN_FISC_STATE,   \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE  CLN_FISC_ZIP_CODE, CFDI_USE, \n" + 
        "        replace(replace(replace(replace(replace(C.CFDI_REGIMEN,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CFDI_REGIMEN  CFDI_REGIMEN \n" + 
        "      FROM folios f,\n" + 
        "           clients c,\n" + 
        "           his_invoice_folios hif\n" + 
        "     WHERE  1=1\n" + 
        "            AND c.cln_id = hif.cln_invoice_id\n" + 
        "            AND f.fol_id = hif.fol_id\n" + 
        "            AND hif.invoice_status = ?\n" + 
        "            AND f.fol_id = ?                \n" + 
        "), SUBTOTAL AS\n" + 
        "(\n" + 
        "    SELECT TRIM (TO_CHAR (SUM (NVL (summov_subtotal, 0)), '99999990.00')) SUMSUBTOTAL\n" + 
        "      FROM (SELECT NVL (SUM (NVL (m.mov_subtotal, 0)), 0) summov_subtotal\n" + 
        "              FROM movements m,\n" + 
        "                   folios f,\n" + 
        "                   clients c,\n" + 
        "                   cat_concepts cc,\n" + 
        "                   his_invoice_folios hif\n" + 
        "             WHERE (    m.fol_id = f.fol_id\n" + 
        "                    AND m.fol_id = hif.fol_id\n" + 
        "                    AND c.cln_id = hif.cln_invoice_id\n" + 
        "                    --AND c.cln_id=f.cln_invoice_id\n" + 
        "                    AND m.con_id = cc.con_id\n" + 
        "                    AND f.fol_id = hif.fol_id\n" + 
        "                    AND hif.invoice_status = ?\n" + 
        "                    AND f.fol_id = ?\n" + 
        "                   )\n" + 
        "            ) \n" + 
        "), TOTAL AS                                                              \n" + 
        "(                                                             \n" + 
        "    SELECT TRIM (TO_CHAR (ROUND (SUM (NVL (total, 0)), 2), '99999990.00')) TOTAL\n" + 
        "      FROM (SELECT     NVL (SUM (NVL (m.mov_subtotal, 0)), 0)\n" + 
        "                     + (  NVL (SUM (NVL (m.mov_subtotal, 0)), 0)\n" + 
        "                        * (  (  NVL (m.mov_percent_tax1, 0)\n" + 
        "                              + NVL (m.mov_percent_tax2, 0)\n" + 
        "                              + NVL (m.mov_percent_tax3, 0)\n" + 
        "                             )\n" + 
        "                           / 100\n" + 
        "                          )\n" + 
        "                       ) total\n" + 
        "                FROM movements m,\n" + 
        "                     folios f,\n" + 
        "                     clients c,\n" + 
        "                     cat_concepts cc,\n" + 
        "                     his_invoice_folios hif\n" + 
        "               WHERE (    m.fol_id = f.fol_id\n" + 
        "                      AND m.fol_id = hif.fol_id\n" + 
        "                      AND c.cln_id = hif.cln_invoice_id\n" + 
        "                      --and c.cln_id=f.cln_invoice_id\n" + 
        "                      AND m.con_id = cc.con_id\n" + 
        "                      AND f.fol_id = hif.fol_id\n" + 
        "                      AND hif.invoice_status = ?\n" + 
        "                      AND f.fol_id = ?\n" + 
        "                     )\n" + 
        "            GROUP BY m.mov_percent_tax1, m.mov_percent_tax2, m.mov_percent_tax3)\n" + 
        "), TAXES AS\n" + 
        "(\n" + 
        "    SELECT  TRIM (TO_CHAR (ROUND (NVL (taxes, 0), 2), '99999990.00')) taxes, \n" + 
        "        TRIM(TO_CHAR(ROUND((NVL(PERCENT_TAX,0)),2),'99999990.00')) PERC_TAX\n" + 
        "      FROM ((SELECT SUM (NVL (taxes, 0)) taxes, PERCENT_TAX\n" + 
        "               FROM (\n" + 
        "                       SELECT   (  NVL (SUM (NVL (m.mov_subtotal, 0)), 0)\n" + 
        "                               * (  (  NVL (m.mov_percent_tax1, 0)\n" + 
        "                                     + NVL (m.mov_percent_tax2, 0)\n" + 
        "                                     + NVL (m.mov_percent_tax3, 0)\n" + 
        "                                    )\n" + 
        "                                  / 100\n" + 
        "                                 )\n" + 
        "                              ) taxes, m.mov_percent_tax1 PERCENT_TAX\n" + 
        "                         FROM movements m,\n" + 
        "                              folios f,\n" + 
        "                              clients c,\n" + 
        "                              cat_concepts cc,\n" + 
        "                              his_invoice_folios hif\n" + 
        "                        WHERE (    m.fol_id = f.fol_id\n" + 
        "                               AND m.fol_id = hif.fol_id\n" + 
        "                               AND c.cln_id = hif.cln_invoice_id\n" + 
        "                               --and c.cln_id=f.cln_invoice_id\n" + 
        "                               AND m.con_id = cc.con_id\n" + 
        "                               AND f.fol_id = hif.fol_id\n" + 
        "                               AND hif.invoice_status = ?\n" + 
        "                               AND f.fol_id = ?\n" + 
        "                              )\n" + 
        "                     GROUP BY m.mov_percent_tax1,\n" + 
        "                              m.mov_percent_tax2,\n" + 
        "                              m.mov_percent_tax3\n" + 
        "                   )\n" + 
        "                 GROUP BY PERCENT_TAX\n" + 
        "                ))\n" + 
        ")\n" + 
        "SELECT  DATOS.CLN_RFC, DATOS.CLN_NAME, DATOS.CLN_FISC_STREET, DATOS.CLN_FISC_STREET_NUM, DATOS.CLN_FISC_INT_NUM, \n" + 
        "        DATOS.CLN_FISC_RESID_ZONE, DATOS.CLN_FISC_CITY, DATOS.CLN_FISC_STATE, DATOS.CLN_FISC_ZIP_CODE, \n" + 
        "        SUBTOTAL.SUMSUBTOTAL SUBTOTAL, TOTAL.TOTAL, TAXES.TAXES, TAXES.PERC_TAX PERC_TAXES, DATOS.CFDI_USE, DATOS.CFDI_REGIMEN \n" + 
        "FROM DATOS, SUBTOTAL, TOTAL, TAXES";

    public static List getBodyXMLC(long folId, 
                                     Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.POR_IMPRIMIR);
        lParams.add(new Long(folId));
        
        List lTmp = DataAccessObject.select(GET_XML_BODY_CLIENTE, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
            return lRet;
        } else
            return new ArrayList();
    }

    private static final String GET_XML_BODY_CLIENTE = 
        "SELECT \n" + 
        "        to_char(MOV_QUANTITY) MOV_QUANTITY, replace(replace(replace(replace(replace(CON_DESCRIPTION,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CON_DESCRIPTION CON_DESCRIPTION,  " +
        "        to_char(MOV_PRICE) MOV_PRICE, to_char(MOV_SUBTOTAL) MOV_SUBTOTAL, unit_description, PROD_SERV_CVE, UNIT_CVE,CON_ID,TRIM(TO_CHAR(TAXES,'999999990.00'))TAXES,TRIM(TO_CHAR(ROUND(NVL(PERC_TAXES,0),2),'99999990.00')) PERC_TAXES\n" + 
        "  FROM (SELECT   SUM (m.mov_quantity) mov_quantity,\n" + 
        "                 cc.con_description CON_DESCRIPTION, \n" + 
        "                 m.mov_price mov_price,\n" + 
        "                 SUM (m.mov_subtotal) mov_subtotal, \n" + 
        "                 un.unit_description, cc.PROD_SERV_CVE, cc.UNIT_CVE, cc.CON_ID, \n" + 
        "                  NVL (SUM (NVL (m.mov_subtotal, 0)), 0)\n" + 
        "                    * (  (  NVL (m.mov_percent_tax1, 0)\n" + 
        "                    + NVL (m.mov_percent_tax2, 0)\n" + 
        "                    + NVL (m.mov_percent_tax3, 0)\n" + 
        "                    ) \n" + 
        "                       / 100\n" + 
        "                       )\n" + 
        "                    taxes," +
        "            NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0) PERC_TAXES\n" + 
        "            FROM movements m,\n" + 
        "                 folios f,\n" + 
        "                 clients c,\n" + 
        "                 cat_concepts cc,\n" + 
        "                 his_invoice_folios hif, \n" + 
        "                 cat_concept_unit un \n" + 
        "           WHERE (    m.fol_id = f.fol_id\n" + 
        "                  AND m.fol_id = hif.fol_id\n" + 
        "                  AND c.cln_id = hif.cln_invoice_id\n" + 
        "                  --and c.cln_id=f.cln_invoice_id\n" + 
        "                  AND m.con_id = cc.con_id\n" + 
        "                  AND f.fol_id = hif.fol_id\n" + 
        "                  AND un.unit_id = cc.unit_id\n" + 
        "                  AND hif.invoice_status = ?\n" + 
        "                  AND f.fol_id = ?\n" + 
        "                 )\n" + 
        "        GROUP BY cc.con_description, m.mov_price, un.unit_description,PROD_SERV_CVE, UNIT_CVE,cc.CON_ID,m.mov_percent_tax1,m.mov_percent_tax2,m.mov_percent_tax3)";

    private static final String SQL_XML_INVOICE_PROCESS_CLIENTE = 
        "BEGIN EXECUTE_XML_INVOICE_SUBSEC(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";

    public static String executeXmlInvoiceProcessC(long invoiceId, 
                                                   String xmlHeader1, 
                                                   String xmlHeader2, 
                                                   String xmlBody, 
                                                   String xmlFooter, 
                                                   String originalString, 
                                                   String encryptedString, 
                                                   long folId, 
                                                   long lNumberProcess, 
                                                   Connection con, 
                                                   long seqFolioSAT,
                                                   long lSerieId,
                                                   HashMap hmParamGen) throws SQLException {
        String sRes = "";
        try {
            OracleCallableStatement cs = 
                (OracleCallableStatement)con.prepareCall(SQL_XML_INVOICE_PROCESS_CLIENTE);
            cs.setLong(1, invoiceId);
            cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ));
            cs.setString(3, xmlHeader1);
            cs.setString(4, xmlHeader2);
            cs.setString(5, xmlBody);
            cs.setString(6, xmlFooter);
            cs.setString(7, originalString);
            cs.setString(8, encryptedString);
            cs.setLong(9, folId);
            cs.setLong(10, lNumberProcess);
            cs.setLong(11, 0);
            cs.setString(12, "");
            cs.setLong(13, 0);
            cs.setLong(14, seqFolioSAT);
            cs.setLong(15,lSerieId);
            cs.registerOutParameter(16, OracleTypes.VARCHAR, "P_RES");
            cs.execute();
            sRes = cs.getString(16);
            log.debug("sRes->" + sRes);
            cs.close();

        } catch (SQLException e) {
            throw e;
        }
        return sRes;
    }


 private static final String SQL_XML_SUBSEC_CFDI2013  = "BEGIN EXECUTE_XML_SUBSEC_CFDI2013(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";


 private static final String SQL_XML_SUBSEC_CFDI40  = "BEGIN EXECUTE_XML_SUBSEC_CFDI33(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";

 public static String[] executeXmlInvoiceProcessCCFDI40(long invoiceId, 
                                                HashMap hmTimbrado,
                                                String originalString, 
                                                String encryptedString, 
                                                long folId, 
                                                long lNumberProcess, 
                                                Connection con, 
                                                long seqFolioSAT,
                                                long lSerieId,
                                                HashMap hmParamGen,
                                                String montoTotal, String metodoPago,String formaPago,String XmlType) throws Exception {
     String[] sRes = new String[2];
     log.info("\n-- SE COMIENZA GENERA EL XML Y SE REGISTRA EN LA BASE DE DATOS --");
     try {   
             OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_SUBSEC_CFDI40);
             String xml = (String)hmTimbrado.get("XML");
             Reader reader = new StringReader(xml);
             
             cs.setLong(1,invoiceId);
             cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ) );
             cs.setCharacterStream(3, reader, xml.length());
             cs.setString(4,originalString);
             cs.setString(5,encryptedString);
             cs.setLong(6,folId);
             cs.setLong(7,lNumberProcess);
             cs.setLong(8,0);
             cs.setString(9,"");
             cs.setLong(10,0);
             cs.setLong(11,seqFolioSAT);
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
             sRes[1] = nombrarXML(invoiceId, folId, 0L, 0L, "");
         }catch (Exception e) {
               throw e;
         }
     return sRes;  
 }
 
    public static String[] executeXmlInvoiceProcessCCNoteCFDI2013(long cNoteId, 
                                                   HashMap hmTimbrado,
                                                   String originalString, 
                                                   String encryptedString, 
                                                   long folId,
                                                   long accId,
                                                   long lNumberProcess, 
                                                   Connection con, 
                                                   long seqFolioSAT,
                                                   long lSerieId,
                                                   HashMap hmParamGen,
                                                   String montoTotal, String metodoPago) throws Exception {
        String[] sRes= new String[2];
        log.info("\n-- SE COMIENZA GENERA EL XML Y SE REGISTRA EN LA BASE DE DATOS --");
        try {   
                OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_SUBSEC_CFDI2013);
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
                cs.setLong(11,seqFolioSAT);
                //Se agrega el id de la serie en CFD_SERIES_FOLIOS
                cs.setLong(12,lSerieId);
                cs.setString(13,Constants.CFDI_VERSION_40);
                cs.setString(14, (String)hmTimbrado.get("UUID"));
                cs.setString(15, (String)hmTimbrado.get("LUGAR_EMISION"));
                cs.setString(16, (String)hmTimbrado.get("FECHAHORA_EMISION"));
                cs.setString(17, (String)hmTimbrado.get("selloSAT"));
                cs.setString(18, (String)hmTimbrado.get("cadenaOriginalCertificacion"));
                cs.setString(19, (String)hmTimbrado.get("FechaTimbrado"));
                cs.setString(20, (String)hmTimbrado.get("selloCFD"));
                cs.setString(21, (String)hmTimbrado.get("noCertificadoSAT"));
                cs.setString(22, montoTotal);
                cs.setString(23, metodoPago);
                cs.registerOutParameter(24, OracleTypes.VARCHAR, "P_RES");
                cs.execute();
                sRes[0] = cs.getString(24);
                log.debug("sRes->"+sRes[0]);
                cs.close();
                sRes[1] = nombrarXML(0L, folId, cNoteId, accId, "");
            }catch (Exception e) {
                  throw e;
            }
        return sRes;  
    }

    public static String timbrarCFDI(String xmlCFDI, String xmlID, String userCFDI, String passCFDI, String urlWS, String serverURI) throws Exception{
            String sRet = "";
            try{
                // Create SOAP Connection
                SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                
                // Send SOAP Message to SOAP Server
                SOAPMessage soapResponse = soapConnection.call(timbradoSOAPRequest(xmlCFDI, xmlID, userCFDI, passCFDI, serverURI), urlWS);
                
                // Process the SOAP Response
                String resWS = getSOAPResponse(soapResponse);
                
                if(resWS.startsWith("@@")){
                    return resWS;
                } else {
                    sRet = addTimbradoXML(xmlCFDI, resWS);
                }
            } catch (Exception e) {
                System.err.println("Error occurred while sending SOAP Request to Server");
                throw new Exception("ERROR "+e);
            }
            return sRet;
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

            /* Print the request message */
            /*
            System.out.print("Request SOAP Message = ");
            soapMessage.writeTo(System.out);
            System.out.println();
            */

            return soapMessage;
        }

        private static String getSOAPResponse(SOAPMessage soapResponse) throws Exception {
            StringWriter stringWriter = new StringWriter();
            Result result = new StreamResult(stringWriter);
            TransformerFactory factory = TransformerFactory.newInstance();
            Transformer transformer = factory.newTransformer();
            Source sourceContent = soapResponse.getSOAPPart().getContent();
            
            //Se guarda la respuesta del WS en writer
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
                SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(), url);

                // Process the SOAP Response
                printSOAPResponse(soapResponse);

                soapConnection.close();
            } catch (Exception e) {
                System.err.println("Error occurred while sending SOAP Request to Server");
                e.printStackTrace();
            }
        }

        private static SOAPMessage createSOAPRequest() throws Exception {
            MessageFactory messageFactory = MessageFactory.newInstance();
            SOAPMessage soapMessage = messageFactory.createMessage();
            SOAPPart soapPart = soapMessage.getSOAPPart();

            String serverURI = "http://www.i-factura.mx/";

            // SOAP Envelope
            SOAPEnvelope envelope = soapPart.getEnvelope();
            envelope.addNamespaceDeclaration("example", serverURI);

            /*
            Constructed SOAP Request Message:
            <SOAP-ENV:Envelope xmlns:SOAP-ENV="http://schemas.xmlsoap.org/soap/envelope/" xmlns:example="http://ws.cdyne.com/">
                <SOAP-ENV:Header/>
                <SOAP-ENV:Body>
                    <example:VerifyEmail>
                        <example:email>mutantninja@gmail.com</example:email>
                        <example:LicenseKey>123</example:LicenseKey>
                    </example:VerifyEmail>
                </SOAP-ENV:Body>
            </SOAP-ENV:Envelope>
             */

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
            */

            return soapMessage;
        }

        /**
         * Method used to print the SOAP Response
         */
        private static void printSOAPResponse(SOAPMessage soapResponse) throws Exception {
            /*
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            Source sourceContent = soapResponse.getSOAPPart().getContent();
            System.out.print("\nResponse SOAP Message = ");
            StreamResult result = new StreamResult(System.out);
            transformer.transform(sourceContent, result);
            */
            
            StringWriter stringWriter = new StringWriter();
            Result result = new StreamResult(stringWriter);
            TransformerFactory factory = TransformerFactory.newInstance();
            Transformer transformer = factory.newTransformer();
            Source sourceContent = soapResponse.getSOAPPart().getContent();
            transformer.transform(sourceContent, result);
            String strBody = stringWriter.getBuffer().toString();
            
            
             //Create the transformer
             //TransformerFactory transformerFactory = TransformerFactory.newInstance();
            // Transformer transformer = transformerFactory.newTransformer();

             //Extract the content of the reply
            //Source sourceContent = soapResponse.getSOAPPart().getContent();
            
             String resultado = parseXMLForTag(strBody, "return");  
             
             System.out.println("Resultado: " +  resultado);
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
                 StringBuilder tagContents = new StringBuilder();
        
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

    private static String nombrarXML(long invoiceId, long folId, long cNoteId, 
                                    long accId, String cccPeriod) throws SQLException {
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
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + cNoteId) + "_" + pad("000000000000", "" + folId) + ".xml";
            else
                return prefijo + "_" + formatoFecha + "_" + pad("000000000000","" + cNoteId) + "_" + pad("000000", "" + accId) + ".xml";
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
    
    public static void SaveXmlInvoice(long loFolId, String xmlId, String XmlText, String sCadenaOriginal, long InsysId, String user, Date dNow, String userSrv, String passSrv, String urlWS, String uriSrv, Connection con)throws Exception  {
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
                 doSXI.setFolId( loFolId );
                 doSXI.setXmlId(xmlId);
                 doSXI.setXmlText(XmlText);
                 doSXI.setCadenaOriginal( sCadenaOriginal );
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
}

package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisDiscountsDO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.util.GenerateDigitalSeal;

import java.io.FileNotFoundException;

import java.sql.Connection;
import java.sql.SQLException;

import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPMessage;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;

public class FE2012Mngr {
    /**
     * Clase Facturacion Electronica 2012 Manager
     * Contiene los cambios indicados por el SAT correspondientes al 2012 para la generacion de comprobantes digitales.
     */
    private static Log log = LogFactory.getLog(FE2012Mngr.class);
    
    /**
     * Funcion que crea el comprobante fiscal de facturacion electronica 2012.
     * Version funcional para varias series de folios configurados por SUB-SEC
     * 
     * @param hInvoiceRegs
     * @param lNumberProcess
     * @param conGlobal
     * @throws SQLException
     * @throws FileNotFoundException
     */
    public static void generateComprobanteFiscalDigitalSubSec(List hInvoiceRegs,long lNumberProcess, Date dNow, Connection conGlobal) throws SQLException, FileNotFoundException, SCAException,Exception {
        if(hInvoiceRegs.size() < 1)
            return;
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
        List lParametrosGenerales = new ArrayList();
        //Obtiene el primer dato a facturar para obtener el subsistema-sector
        HisInvoiceDO doBase = (HisInvoiceDO)hInvoiceRegs.get(0);
        //Obtiene los parametros generales para usar en la factura
        lParametrosGenerales = GeneracionFacturacionMngr.getParametrosGeneracionFacturaSubSec(doBase.getSubId(), doBase.getSecId(), conGlobal);
        //Obtiene la informacion de los folios que puede utilizar
        List lFoliosSAT = GeneracionFacturacionMngr.getFoliosFE(doBase.getSubId(), doBase.getSecId());
        int lFolioIndex = 0;
        
        HashMap hmParamGen = new HashMap();
        hmParamGen = (HashMap)lParametrosGenerales.iterator().next();
        for(int i=0;i<hInvoiceRegs.size();i++){
            String res="";
            
            
            //long seqFolioSAT = getSeqFolioSAT(null);
            HashMap hmTmp = GeneracionFacturacionMngr.getSeqFolioSAT(lFoliosSAT, lFolioIndex, dNow, null);
            //extraemos la secuencia del folio para el SAT
            long seqFolioSAT = ((Long)hmTmp.get("serieId")).longValue();
            lFolioIndex = ((Integer)hmTmp.get("serieIndex")).intValue();
    
            HisInvoiceDO doTmp = (HisInvoiceDO)hInvoiceRegs.get(i);
            String xmlHeader1 = "";
            String xmlHeader2 = "";
            String xmlBody = "";
            String xmlFooter = "";
            String cadenaOriginal="";
            String cadenaHeader="";
            String cadenaBody="";
            String cadenaFooter="";
            String sDigitalSeal="";
            FacturacionVO voHeaderFooter = new FacturacionVO();
            List lHeaderFooter = new ArrayList();
            List lBody = new ArrayList();
            
            //Obtiene los datos necesarios en el Header y Footer
            lHeaderFooter = getDatosHeaderFooter(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
            if(lHeaderFooter.size()>0)
                voHeaderFooter = (FacturacionVO)lHeaderFooter.get(0);
            
            //Añade al voHeaderFooter los datos necesarios de la serie en uso
            CfdSeriesFoliosDO doSerie = (CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex);
            voHeaderFooter.setNumberCertificate( doSerie.getNumberCertificate() );
            voHeaderFooter.setSerieName( doSerie.getSerieName() );
            voHeaderFooter.setSerieNumAnioAprobacion( doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
            String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath() );
            
            //Obtiene los datos necesarios del Body
            lBody = getDatosBody(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
            xmlHeader1 = getXMLComprobanteNode(voHeaderFooter,formatoFecha,seqFolioSAT, cerString);
            xmlHeader2 = getXMLEmisorReceptorNode(voHeaderFooter,hmParamGen, "ingreso");
            xmlBody= getXMLConceptosNode(lBody);
            xmlFooter = getXMLImpuestosNode(lHeaderFooter);
            cadenaHeader = getCadenaOriginalHeaderString(voHeaderFooter,formatoFecha,hmParamGen,seqFolioSAT,"ingreso");
            cadenaBody = getCadenaOriginalBodyString(lBody);
            cadenaFooter = getCadenaOriginalFooterString(lHeaderFooter); 
            cadenaOriginal = cadenaHeader+cadenaBody+cadenaFooter;
            
            sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
            
            //log.debug("xml->"+xmlHeader1+sDigitalSeal+xmlHeader2+xmlBody+xmlFooter+"<-");
            //log.debug("cadenaOriginal->"+cadenaOriginal+"<-");
            res = GeneracionFacturacionMngr.executeXmlInvoiceSubSec(doTmp.getInvoiceId(),xmlHeader1,xmlHeader2,xmlBody,xmlFooter,cadenaOriginal,sDigitalSeal,lNumberProcess,conGlobal,doTmp.getAccId(),doTmp.getPeriod(),seqFolioSAT,doSerie.getSerieTransactionId(),hmParamGen);
            if(!"1".equals(res))
                throw new SQLException(res);
        }
    
    }
    
    public static String getXMLComprobanteNode(FacturacionVO voTmp,String formatoFecha, long seqFolioSAT, String cerString) throws SQLException {
        String xml="";
        xml+=
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + 
        "<Comprobante xmlns=\"http://www.sat.gob.mx/cfd/2\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/2 http://www.sat.gob.mx/sitio_internet/cfd/2/cfdv22.xsd\" version=\"2.2\" serie=\""+voTmp.getSerieName()+"\" folio=\""+seqFolioSAT+"\" fecha=\""+formatoFecha+"\" certificado=\""+ cerString +"\" sello=\"";
        return xml;
    }
    
    public static String getXMLEmisorReceptorNode(FacturacionVO voTmp,HashMap map, String tipoDeComprobante) throws SQLException {
        String xml="";
        String sNumAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[0];
        String sAnioAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[1];
        String sDescuento="";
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
        //FIXME
        String sMetodoDePago =  "No identificado";
        String sBankAccount = voTmp.getBpAccount();
        String sCurrency = voTmp.getBpCurrency();
        String sTipoCambio = voTmp.getBpExchangeRate();
        
        if(voTmp.getPayTypeDescription() != null)
            sMetodoDePago = voTmp.getPayTypeDescription();
        if(sBankAccount != null)
            sBankAccount = " NumCtaPago=\"" + sBankAccount + "\"";
        else
            sBankAccount = "";
        if(sCurrency != null)
            sCurrency = " Moneda=\"" + sCurrency + "\"";
        else
            sCurrency = "";
        if(sTipoCambio!= null)
            sTipoCambio = " TipoCambio=\"" + sTipoCambio + "\"";
        else
            sTipoCambio = "";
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
        xml+=
        "\" noAprobacion=\""+sNumAprobacion+"\" anoAprobacion=\""+sAnioAprobacion+"\" formaDePago=\"PAGO EN UNA SOLA EXHIBICION\" noCertificado=\""+ voTmp.getNumberCertificate() +"\" subTotal=\""+voTmp.getSubtotal()+"\""+sDescuento+" total=\""+voTmp.getTotal()+"\" " + 
        "metodoDePago=\"" + sMetodoDePago + "\" " + sBankAccount + sCurrency + sTipoCambio +
        " tipoDeComprobante=\"" + tipoDeComprobante + "\"" +
        sUbicacion + 
        ">\n" + 
        //Se omiten los complementos fiscales del emisor, basta con el RFC
        //"  <Emisor"+sRFC+" nombre=\""+map.get(Constants.NOMBRE_EMPRESA).toString()+"\">\n" + 
        //"    <DomicilioFiscal calle=\""+map.get(Constants.COMPANY_STREET).toString()+"\" noExterior=\""+map.get(Constants.COMPANY_EXT_NUMBER).toString()+"\" colonia=\""+map.get(Constants.COMPANY_REZID_ZONE).toString()+"\" municipio=\""+map.get(Constants.EXECUTE_CITY).toString()+"\" estado=\""+map.get(Constants.COMPANY_STATE).toString()+"\" pais=\""+map.get(Constants.COMPANY_COUNTRY).toString()+"\" codigoPostal=\""+map.get(Constants.COMPANY_CP2).toString()+"\"/>\n" +
        "  <Emisor"+sRFC+">\n" + 
        "    <RegimenFiscal "+ sRegimen + "/>\n" + 
        "  </Emisor>\n" + 
        "  <Receptor"+sRFCCliente+sNombreCliente+">\n" + 
        "    <Domicilio"+sCalleCliente+sNoExteriorCliente+sNoInteriorCliente+sColoniaCliente+sMunicipioCliente+sEstadoCliente+
        " pais=\""+map.get(Constants.COMPANY_COUNTRY).toString()+"\""+sCodigoPostalCliente+"/>\n" + 
        "  </Receptor>\n" + 
        "  <Conceptos>\n";
        return xml;
    }
    
    public static String getXMLConceptosNode(List lBody) throws SQLException {
        String xml="";
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            xml+= "    <Concepto unidad=\"" + voTmp.getUnitDescription() + "\" cantidad=\""+voTmp.getMovQuantity()+"\" descripcion=\""+getXMLVar(voTmp.getCongDescription())+"\" valorUnitario=\""+voTmp.getMovPrice()+"\" importe=\""+voTmp.getMovSubTotal()+"\"/>\n";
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
                sTraslados+="      <Traslado impuesto=\"IVA\" tasa=\""+voTmp.getPercTaxes()+"\" importe=\""+voTmp.getTaxes()+"\"/>\n"; 
            }
            else{
                dIVA += 0.0;
                sTraslados+="      <Traslado impuesto=\"IVA\" tasa=\"0.00\" importe=\"0.00\"/>\n"; 
            }
        }
        dIVA=((Math.rint(dIVA * 100)) / 100);
        //log.debug("dIVA->"+dIVA+"<-");
        //log.debug("sTraslados->"+sTraslados+"<-");
        xml+="</Conceptos>\n" + 
        "  <Impuestos totalImpuestosTrasladados=\""+Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(dIVA)+"\">\n" + 
        "    <Traslados>\n" + sTraslados +
        "    </Traslados>\n" + 
        "  </Impuestos>\n" + 
        "</Comprobante>";
        return xml;
    }
    
    public static String getXMLVar(String strTmp) throws SQLException {
    String varXML="";
        int inicio = strTmp.indexOf("_ident_");
        varXML = strTmp.substring(0,inicio);
        return varXML;
        
    }
    
    public static String getCadenaOriginalHeaderString(FacturacionVO voTmp,String formatoFecha,HashMap map, long seqFolioSAT, String tipoDeIngreso) throws SQLException {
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
        //FIXME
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
        sCadenaOriginal+="||2.2|"+voTmp.getSerieName()+"|"+seqFolioSAT+"|"+formatoFecha+"|"+sNumAprobacion+"|"+
        sAnioAprobacion+"|"+
        tipoDeIngreso+
        "|PAGO EN UNA SOLA EXHIBICION"+"|"+voTmp.getSubtotal()+sDescuento+"|"+voTmp.getTotal()+
        //FIXME
        sMetodoDePago + sUbicacion +
        sBankAccount + sTipoCambio + sCurrency +
        sRFC+
        //Se omiten los datos fiscales del emisor
        //"|"+map.get(Constants.NOMBRE_EMPRESA).toString()+"|"+map.get(Constants.COMPANY_STREET).toString()+"|"+
        //map.get(Constants.COMPANY_EXT_NUMBER).toString()+"|"+map.get(Constants.COMPANY_REZID_ZONE).toString()+"|"+
        //map.get(Constants.EXECUTE_CITY).toString()+"|"+map.get(Constants.COMPANY_STATE).toString()+"|"+
        //map.get(Constants.COMPANY_COUNTRY).toString()+"|"+map.get(Constants.COMPANY_CP2).toString()+
        sRegimen+
        sRFCCliente+sNombreCliente+sCalleCliente+sNoExteriorCliente+sNoInteriorCliente+sColoniaCliente+
        sMunicipioCliente+sEstadoCliente+"|"+map.get(Constants.COMPANY_COUNTRY).toString()+sCodigoPostalCliente;
        return sCadenaOriginal;
    }
    
    public static String getCadenaOriginalBodyString(List lBody) throws SQLException {
        String sCadenaOriginal="";
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            sCadenaOriginal+= "|"+voTmp.getMovQuantity()+"|"+voTmp.getUnitDescription()+"|"+getCadVar(voTmp.getCongDescription())+"|"+voTmp.getMovPrice()+"|"+voTmp.getMovSubTotal();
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
    
    public static String getCadVar(String strTmp) throws SQLException {
    String varCad="";
        int inicio = strTmp.indexOf("_ident_");
        strTmp = strTmp.substring(inicio);
        varCad=strTmp.substring(7);
        return varCad;
        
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
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
       
       //INICIA NO CONSIDERAMOS PARCIALIDADES  
         /*lParams.add(new String(cccPeriod));
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));*/
      //TERMINA NO CONSIDERAMOS PARCIALIDADES
         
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
         lParams.add(new Long(Constants.CON_ID_RECARGOS));//1006
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
         lParams.add(new Long(invoiceId));
       
           //NO CONSIDERAMOS PARCIALIDADES  
           /*  lParams.add(new String(cccPeriod));
             lParams.add(new Long(accId));
             lParams.add(new String(cccPeriod));
             lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));//1199
             lParams.add(new Long(invoiceId)); */
           //NO CONSIDERAMOS PARCIALIDADES
         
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
         lParams.add(new Long(Constants.CON_ID_RECARGOS));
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
     "                          AND MOV_APPLY_PERIOD = ? AND M.CON_ID NOT IN (?,?) \n" + 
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
     "                                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN \n" + 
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
     /* Se quita la obtencion de los certificados
     "        ,CER AS ( \n" + 
     "            SELECT 1 REG, SERIE_NAME, MIN(TO_NUMBER(FOLIO_NEXT)) FOLIO_NEXT,  \n" + 
     "                   SERIE_NUMERO_APROBACION||'_'||SERIE_ANO_APROBACION SERIE_NUM_ANIO_APROBACION \n" + 
     "              FROM CFD_SERIES_FOLIOS  \n" + 
     "             WHERE START_FOLIO =  \n" + 
     "                   (  \n" + 
     "                     SELECT MIN(TO_NUMBER(START_FOLIO)) START_FOLIO    \n" + 
     "                       FROM CFD_SERIES_FOLIOS SER   \n" + 
     "                      WHERE 1 = 1   \n" + 
     "                        AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)   \n" + 
     "                        AND SER.ORGANIZATION_ID = 1    \n" + 
     "                   ) \n" + 
     "          GROUP BY SERIE_NAME, SERIE_NUMERO_APROBACION||'_'||SERIE_ANO_APROBACION \n" + 
     "        ) \n" + 
     */
     "        SELECT  \n" +
     //Se quita la obtencion de los certificados
     //"                CER.SERIE_NAME, TO_CHAR(CER.FOLIO_NEXT) FOLIO_NEXT, CER.SERIE_NUM_ANIO_APROBACION,   \n" + 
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
     "                       AND M.CON_ID NOT IN (?,?)    \n" + 
     "                       AND INVOICE_ID = ?   \n" + 
     "                   )       \n" + 
     // TERMINA QUERY CONCEPTOS DEL MES
     // INICIA QUERY PARCIALIDAD, NO SON CONSIDERADAS
     /*"                   UNION ALL  \n" + 
     "                   (   \n" + 
     "                       SELECT NVL(SUM(NVL(M.MOV_TOTAL,0)),0) AMOUNT   \n" + 
     "                       FROM HIS_MOVEMENTS M  \n" + 
     "                       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)   \n" + 
     "                       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
     "                       WHERE INVOICE_PERIOD = ?   \n" + 
     "                       AND M.ACC_ID = ?   \n" + 
     "                       AND MOV_APPLY_PERIOD = ? AND M.CON_ID IN (?)   \n" + 
     "                       AND INVOICE_ID = ?    \n" + 
     "                   )   \n" + */
     //TERMINA QUERY PARCIALIDAD, NO SON CONSIDERADAS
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
     "                    )       \n" + 
     // TERMINA QUERY CONCEPTOS DEL MES
    // INICIA QUERY PARCIALIDAD, NO SON CONSIDERADAS LAS PARCIALIDADES
    /* "                    UNION ALL  \n" + 
     "                    (   \n" + 
     "                       SELECT NVL(SUM(NVL(M.MOV_TOTAL,0)),0) AMOUNT   \n" + 
     "                       FROM HIS_MOVEMENTS M  \n" + 
     "                       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)   \n" + 
     "                       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
     "                       WHERE INVOICE_PERIOD = ?   \n" + 
     "                       AND M.ACC_ID = ?   \n" + 
     "                       AND MOV_APPLY_PERIOD = ? AND M.CON_ID IN (?)   \n" + 
     "                       AND INVOICE_ID = ?    \n" + 
     "                    )   \n" + */
    // TERMINA QUERY PARCIALIDAD, NO SON CONSIDERADAS LAS PARCIALIDADES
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
     "                                            ) WHERE CONG_ID = ?  \n" + 
     "                                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
     "                       )   \n" + 
     "                      )   \n" + 
     "               )   \n" + 
     "               )  \n" + 
     //TERMINA QUERY DE IVA DE RECARGOS
     //INICIA QUERY DE SALDO A FAVOR APLICADO, NO SON CONSIDERADOS
     /*"                      UNION ALL-- (-) PRO_BALANCE_APPLIED  \n" + 
     "                      (  \n" + 
     "                        SELECT -(NVL(HI.PRO_BALANCE_APPLIED,0)) TOTAL             \n" + 
     "                        FROM HIS_INVOICE HI    \n" + 
     "                        INNER JOIN LOTS L ON (L.LOT_ID=HI.LOT_ID)  \n" + 
     "                        INNER JOIN CLIENTS C ON (C.CLN_ID = HI.CLN_ID)  \n" + 
     "                        INNER JOIN CAT_RESIDENTIAL_ZONE RZN ON (L.RZN_ID = RZN.RZN_ID)  \n" + 
     "                        INNER JOIN SECTORS SEC ON (SEC.SEC_ID = L.SEC_ID)  \n" + 
     "                        WHERE HI.CCC_PERIOD = ?  \n" + 
     "                        AND   HI.ACC_ID      = ?  \n" + 
     "                        AND   HI.CAC_ID      NOT IN (?,?)  \n" + 
     "                      ) \n" + */
     //TERMINA QUERY DE SALDO A FAVOR APLICADO, NO SON CONSIDERADOS
     //INICIA QUERY ADUEDOS, NO SON CONSIDERADOS
     /*"                      UNION ALL--(+ )ADEUDO  \n" + 
     "                      (  \n" + 
     "                        SELECT SUM(NVL(AMOUNT,0)) TOTAL  \n" + 
     "                        FROM  \n" + 
     "                        (  \n" + 
     "                         SELECT   ACC_ID, CONG_ID, CONG_DESCRIPTION CONG_DESCRIPTION,  \n" + 
     "                         CONG_PRESENTATION_ORDER,   \n" + 
     "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,  \n" + 
     "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) ), 2) TAXES,   \n" + 
     "                         ROUND (SUM (TOTAL), 2) TOTAL  \n" + 
     "                         FROM (SELECT M.ACC_ID,  \n" + 
     "                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                   )  \n" + 
     "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                    * 100  \n" + 
     "                                    / (  100  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                   ) AMOUNT,  \n" + 
     "                                   NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                    / (  100  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                   ) TAXES,  \n" + 
     "                                   (  NVL (M.MOV_SUBTOTAL, 0)  \n" + 
     "                                    - NVL (M.MOV_AMOUNT_DISCOUNT, 0)  \n" + 
     "                                    - NVL (M.MOV_SUBSIDY_AMOUNT, 0)  \n" + 
     "                                   )  \n" + 
     "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                    * 100  \n" + 
     "                                    / (  100  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                   )  \n" + 
     "                                 + NVL (M.MOV_AMOUNT_TAX1, 0)  \n" + 
     "                                 + NVL (M.MOV_AMOUNT_TAX2, 0)  \n" + 
     "                                 + NVL (M.MOV_AMOUNT_TAX3, 0)  \n" + 
     "                                 - (  NVL (M.MOV_AMOUNT_PAID, 0)  \n" + 
     "                                    * (  NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                    / (  100  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX1, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX2, 0)  \n" + 
     "                                       + NVL (M.MOV_PERCENT_TAX3, 0)  \n" + 
     "                                      )  \n" + 
     "                                   ) TOTAL,  \n" + 
     "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                    THEN C.CONG_ID  \n" + 
     "                                    ELSE ?  \n" + 
     "                                 END CONG_ID,   \n" + 
     "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                    THEN CONG_DESCRIPTION  \n" + 
     "                                    ELSE ?  \n" + 
     "                                 END CONG_DESCRIPTION,  \n" + 
     "                                 CASE WHEN C.CONG_ID = ? AND MOV_APPLY_PERIOD = ?  \n" + 
     "                                    THEN CONG_PRESENTATION_ORDER  \n" + 
     "                                    ELSE 1  \n" + 
     "                                 END CONG_PRESENTATION_ORDER  \n" + 
     "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C  \n" + 
     "                                 ON (C.CON_ID = M.CON_ID)  \n" + 
     "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID  \n" + 
     "                                                                      )  \n" + 
     "                           WHERE INVOICE_PERIOD = ?  \n" + 
     "                             AND M.ACC_ID = ?  \n" + 
     "                             AND (   (    MOV_APPLY_PERIOD < ?  \n" + 
     "                                      AND M.CON_ID NOT IN (?)  \n" + 
     "                                     )  \n" + 
     "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN  \n" + 
     "                                                                                       (?)  \n" + 
     "                                     )  \n" + 
     "                                 )  \n" + 
     "                             AND M.CANCELED IS NULL  \n" + 
     "                             AND M.APPLY_INVOICE_ID = ?    \n" + 
     "                            ) WHERE CONG_ID = ? \n" + 
     "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER \n" + 
     "                        )  \n" + 
     "                      ) \n" + */
     //TERMINA QUERY ADEUDOS, NO SON CONSIDERADOS
     "             ) \n" + 
     "         \n" + 
     "        )TOTAL  \n" + 
     "        FROM DATOS, " +
     //Se quita la obtencion de los certificados
     //"        CER, \n " +
     "        TAX  \n" + 
     "        WHERE 1=1  \n" + 
     //Se quita la obtencion de los certificados
     //"        AND DATOS.REG = CER.REG \n" + 
     "        AND TAX.REG(+) = DATOS.REG \n" + 
     //"        AND TAX.REG = CER.REG \n" + 
     "        AND DATOS.REG = 1  ORDER BY PERC_TAXES";
    
    /* TERMINA QUERY FACTURACION QUE NO CONSIDERA ADEUDOS ANTERIORES, NI PARCIALIDADES, NI SALDOS A FAVOR */
    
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
         lParams.add(new Long(Constants.CON_ID_RECARGOS));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
         lParams.add(new Long(invoiceId));
         
        // INICIA PARCIALIDADES
        
        /* lParams.add(new String(cccPeriod));  
         lParams.add(new Long(accId));
         lParams.add(new String(cccPeriod));
         lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
         lParams.add(new Long(invoiceId)); */
        
        //TERMINA PARCIALIDADES
         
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
          
          // INICIA QUERY DE ADEUDOS ANTERIORES Y PARCIALIDADES
          
         /* "     (\n" + 
          "        SELECT '1' MOV_QUANTITY,CONG_DESCRIPTION, TRIM(TO_CHAR(ROUND(NVL(SUM(AMOUNT),0),2),'999999990.00')) MOV_PRICE, TRIM(TO_CHAR(ROUND(SUM(AMOUNT),2),'999999990.00')) MOV_SUBTOTAL\n" + 
          "        ,CONG_PRESENTATION_ORDER, 0 con_id,  acc_id, 1 PRIORIDAD    \n" + 
          "        FROM \n" + 
          "        ( \n" + 
            "                    SELECT   ACC_ID, CONG_ID, \n" + 
            "                                 1 MOV_QUANTITY,\n" + 
            "                         CONG_DESCRIPTION CONG_DESCRIPTION,\n" + 
            "                         CONG_PRESENTATION_ORDER, \n" + 
            "                         ROUND ( DECODE(CONG_ID, ?, SUM (TOTAL), SUM (AMOUNT) ), 2 ) AMOUNT,\n" + 
            "                         ROUND ( DECODE(CONG_ID, ?, 0, SUM (TAXES) )) TAXES, \n" + 
            "                         ROUND (SUM (TOTAL), 2) TOTAL\n" + 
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
            "                                 END CONG_PRESENTATION_ORDER\n" + 
            "                            FROM HIS_MOVEMENTS M INNER JOIN CAT_CONCEPTS C\n" + 
            "                                 ON (C.CON_ID = M.CON_ID)\n" + 
            "                                 INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID\n" + 
            "                                                                      )\n" + 
            "                           WHERE INVOICE_PERIOD = ?\n" + 
            "                             AND M.ACC_ID = ?\n" + 
            "                             AND (   (    MOV_APPLY_PERIOD < ?\n" + 
            "                                      AND M.CON_ID NOT IN (?)\n" + 
            "                                     )\n" + 
            "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
            "                                                                                       (?)\n" + 
            "                                     )\n" + 
            "                                 )\n" + 
            "                             AND M.CANCELED IS NULL    \n" + 
            "                             AND M.APPLY_INVOICE_ID = ?\n" + 
            "                            ) WHERE CONG_ID = ?\n" + 
            "                            GROUP BY ACC_ID, CONG_ID, CONG_DESCRIPTION, CONG_PRESENTATION_ORDER"+
          "        ) \n" + 
          "        GROUP BY ACC_ID,CONG_ID,CONG_DESCRIPTION,CONG_PRESENTATION_ORDER\n" + 
          "        \n" + 
          "    )\n" + 
            "    UNION ALL\n" + */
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
            "                                  OR (MOV_APPLY_PERIOD <= ? AND M.CON_ID IN\n" + 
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
          "               AND M.CON_ID NOT IN (?,?)  \n" + 
          "               AND INVOICE_ID = ? \n" + 
          "        ) \n" + 
          "    )\n" + 
      /*  "      UNION ALL\n" + 
        "      (\n" + 
        "        SELECT TRIM(TO_CHAR(NVL(MOV_QUANTITY,0))) MOV_QUANTITY,CON_DESCRIPTION,TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE,TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL\n" + 
        "        ,CONG_PRESENTATION_ORDER, con_id,acc_id, 3 PRIORIDAD\n" + 
        "        FROM \n" + 
        "        (\n" + 
        "               SELECT M.MOV_QUANTITY,CON_DESCRIPTION, M.MOV_TOTAL MOV_PRICE, M.MOV_TOTAL MOV_SUBTOTAL, CONG_PRESENTATION_ORDER,m.con_id,acc_id\n" + 
        "               FROM HIS_MOVEMENTS M \n" + 
        "               INNER JOIN CAT_CONCEPTS C ON (C.CON_ID=M.CON_ID)  \n" + 
        "               INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID)   \n" + 
        "               WHERE INVOICE_PERIOD = ? \n" + 
        "               AND M.ACC_ID = ?  \n" + 
        "               AND MOV_APPLY_PERIOD = ?   \n" + 
        "               AND M.CON_ID IN (?)  \n" + 
        "               AND INVOICE_ID = ? \n" + 
        "      ) \n" + 
        "    )\n" + */
        "    ORDER BY PRIORIDAD,CONG_PRESENTATION_ORDER,CON_ID, CONG_DESCRIPTION \n" + 
        "    )\n" + 
        "    ";
    /* TERMINA QUERY QUE NO CONSIDERA ADEUDOS ANTERIORES NI PARCIALIDADES */


    /**
     * Funcion para generar comprobante fiscal digital de una nota de credito
     * 
     * @param doTmp
     * @param tipo
     * @param lNumberProcess
     * @param dNow
     * @param con
     * @throws SQLException
     * @throws SCAException
     * @throws FileNotFoundException
     */
    public static void generateComprobanteFiscalDigital(HisDiscountsDO doTmp,String tipo, long lNumberProcess, Date dNow, Connection con) throws SQLException, SCAException, FileNotFoundException, Exception {
     
         String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
         String res="";
         
         //Extraemos la secuencia del folio para el SAT
         List lSeries = GeneracionFacturacionMngr.getFoliosFE(tipo, String.valueOf( doTmp.getAccId() ) );
         int lIndex = 0;
         HashMap hmTmp = GeneracionFacturacionMngr.getSeqFolioSAT(lSeries, lIndex, dNow, null);
         long seqFolioSAT = ((Long)hmTmp.get("serieId")).longValue();
         lIndex = ((Integer)hmTmp.get("serieIndex")).intValue();
         
         //Obtiene los parametros generales de la empresa
         HashMap hmParamGen = (HashMap)GeneracionFacturacionMngr.getParametrosGeneracionFactura(tipo, String.valueOf( doTmp.getAccId() ), null).get(0);
         InvoiceSystemDO doInSys = (InvoiceSystemDO) InvoiceSystemDO.buildFromDO( (HashMap)hmParamGen ) ;
         
         String xmlHeader1 = "";
         String xmlHeader2 = "";
         String xmlBody = "";
         String xmlFooter = "";
         String cadenaOriginal="";
         String cadenaHeader="";
         String cadenaBody="";
         String cadenaFooter="";
         String sDigitalSeal="";
         FacturacionVO voHeaderFooter = new FacturacionVO();
         List lBody = new ArrayList();
         List lPercentTaxes = new ArrayList();
         lPercentTaxes = getTaxesXPerc(doTmp.getHdiscId(),doTmp.getAccId(),doTmp.getFolId(),con);
         
         voHeaderFooter = (FacturacionVO)DiscountsMngr.getDatosHeaderFooterFE(doTmp.getCNoteId(),doTmp.getHdiscId(),doTmp.getAccId(),doTmp.getFolId(),con).get(0);
         //Copia los datos de facturacion de la empresa
         CfdSeriesFoliosDO doSerie = (CfdSeriesFoliosDO)lSeries.get( lIndex );
         voHeaderFooter.setSerieName( doSerie.getSerieName() );
         voHeaderFooter.setSerieNumAnioAprobacion(  doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
         voHeaderFooter.setNumberCertificate( doSerie.getNumberCertificate() );
         voHeaderFooter.setRfcCompany( doInSys.getRfcCompany() );
         voHeaderFooter.setNombreEmpresa( doInSys.getNombreEmpresa() );
         voHeaderFooter.setCompanyStreet( doInSys.getCompanyStreet() );
         voHeaderFooter.setCompanyExtNumber( doInSys.getCompanyExtNumber() );
         voHeaderFooter.setCompanyRezidZone( doInSys.getCompanyRezidZone() );
         voHeaderFooter.setExecuteCity( doInSys.getExecuteCity() );
         voHeaderFooter.setCompanyState( doInSys.getCompanyState() );
         voHeaderFooter.setCompanyCountry( doInSys.getCompanyCountry() );
         voHeaderFooter.setCompanyCp2( doInSys.getCompanyCp2() );
         String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath() );
         
         lBody = getDatosConceptos(doTmp.getHdiscId(),doTmp.getAccId(),con);
         xmlHeader1 = getXMLComprobanteNode(voHeaderFooter,formatoFecha,seqFolioSAT,cerString);
         xmlHeader2 = getXMLEmisorReceptorNode(voHeaderFooter, hmParamGen, "egreso");
         xmlBody = getXMLConceptosNode(lBody);
         xmlFooter = getXMLImpuestosNode(lPercentTaxes);
         cadenaHeader = getCadenaOriginalHeaderString(voHeaderFooter,formatoFecha,hmParamGen,seqFolioSAT,"egreso");
         cadenaBody = getCadenaOriginalBodyString(lBody);
         cadenaFooter = getCadenaOriginalFooterString(lPercentTaxes); 
         cadenaOriginal = cadenaHeader+cadenaBody+cadenaFooter;
         sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
         //log.debug("xml->"+xmlHeader1+sDigitalSeal+xmlHeader2+xmlBody+xmlFooter+"<-");
         //log.debug("cadenaOriginal->"+cadenaOriginal+"<-");
         res = DiscountsMngr.executeXmlInvoiceProcess(doTmp.getCNoteId(),xmlHeader1,xmlHeader2,xmlBody,xmlFooter,cadenaOriginal,sDigitalSeal,lNumberProcess,con,doTmp.getFolId(),doTmp.getAccId(),seqFolioSAT, hmParamGen, doSerie.getSerieTransactionId() );
         if(!"1".equals(res))
             throw new SQLException(res);
    }
    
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
    
    private static final String GET_PERC_X_TAXES_ACCOUNT = 
        "    SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES, TRIM(TO_CHAR(ROUND(NVL(PERC_TAXES,0),2),'99999990.00')) PERC_TAXES FROM \n" + 
        "    ( \n" + 
        "       SELECT        \n" + 
        "       M.MOV_AMOUNT_DISCOUNT  SUBTOTAL, \n" + 
        "       ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES,\n" + 
        "       NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0) PERC_TAXES,\n" + 
        "       M.MOV_AMOUNT_DISCOUNT + ROUND((M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)),2) TOTAL \n" + 
        "       FROM    MOVEMENTS M,  \n" + 
        "               ACCOUNTS A, \n" + 
        "               CLIENTS C,   \n" + 
        "               CAT_CONCEPTS CC, \n" + 
        "               HIS_DISCOUNTS HD  \n" + 
        "       WHERE \n" + 
        "               M.ACC_ID=A.ACC_ID  \n" + 
        "               AND M.ACC_ID=HD.ACC_ID \n" + 
        "               AND A.ACC_ID=HD.ACC_ID \n" + 
        "               AND C.CLN_ID=A.CLN_ID \n" + 
        "               AND M.CON_ID=CC.CON_ID \n" + 
        "               AND HD.CNOTE_ID = M.CNOTE_ID \n" + 
        "               AND HD.HDISC_STATUS IN (?) \n" + 
        "               AND HD.HDISC_ID = ? AND HD.ACC_ID= ? \n" + 
        "    )\n" + 
        "    GROUP BY PERC_TAXES ORDER BY PERC_TAXES";
        
        private static final String GET_PERC_X_TAXES_FOLIO =
        
        "    SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES, TRIM(TO_CHAR(ROUND(NVL(PERC_TAXES,0),2),'99999990.00')) PERC_TAXES FROM  \n" + 
        "    ( \n" + 
        "       SELECT       \n" + 
        "       M.MOV_AMOUNT_DISCOUNT  SUBTOTAL, \n" + 
        "       ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES,\n" + 
        "       NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0) PERC_TAXES, \n" + 
        "       M.MOV_AMOUNT_DISCOUNT + ROUND((M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)),2) TOTAL \n" + 
        "       FROM    MOVEMENTS M,  \n" + 
        "               FOLIOS F, \n" + 
        "               CLIENTS C,   \n" + 
        "               CAT_CONCEPTS CC, \n" + 
        "               HIS_DISCOUNTS HD  \n" + 
        "       WHERE \n" + 
        "               M.FOL_ID = F.FOL_ID \n" + 
        "               AND M.FOL_ID = HD.FOL_ID \n" + 
        "               AND F.FOL_ID = HD.FOL_ID \n" + 
        "               AND C.CLN_ID=F.CLN_ID \n" + 
        "               AND M.CON_ID=CC.CON_ID \n" + 
        "               AND HD.CNOTE_ID = M.CNOTE_ID \n" + 
        "               AND HD.HDISC_STATUS IN (?) \n" + 
        "               AND HD.HDISC_ID = ? AND HD.FOL_ID= ?  \n" + 
        "    )\n" + 
        "    GROUP BY PERC_TAXES ORDER BY PERC_TAXES";

        public static List getTaxesXPerc(long hDiscId, long accId, long folId, Connection conGlobal) throws SQLException {
            List lRet = new ArrayList();
            List lParams = new ArrayList();
            lParams.add(new String(Constants.APLICADO));
            lParams.add(new Long(hDiscId));
            if(accId>0)
                lParams.add(new Long(accId));
            else
                lParams.add(new Long(folId));
            String sSQL = "";
            if(accId>0)
                sSQL = GET_PERC_X_TAXES_ACCOUNT;
            else
                sSQL = GET_PERC_X_TAXES_FOLIO;
            List lTmp = DataAccessObject.select(sSQL, lParams, conGlobal, new ConnectorVO());
            if(lTmp.size() != 0){
                for (Iterator i = lTmp.iterator(); i.hasNext(); ){
                    lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
                }
                return lRet;
            } else
                return new ArrayList();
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
   
}

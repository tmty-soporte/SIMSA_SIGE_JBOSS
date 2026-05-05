package com.tecmty.struts.util;

import com.tecmty.Constants;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.CfdiConfServiceDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.HisInvoiceVO;
import com.tecmty.mngr.CFDI33Mngr;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.util.GenerateDigitalSeal;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class ValidateXML {
    private static Log log = LogFactory.getLog(ValidateXML.class);
    
    public static void main(String[] args) {
        String sDbUrl = "jdbc:oracle:thin:@//187.216.33.19:15211/SIGE.GNN.COM.MX";
        String sDbUser = "SIGE";
        String sDbPassword = "SIM54.SIGE";
        boolean bUsingDS = false;
        
        String sAccId = "8073";
        String sPeriod = "201711";
        
        String sXML = "";
        Connection conn = null;
        try {
            conn = DBConnector.getConnectionReadCommitted(sDbUrl, sDbUser, sDbPassword, Constants.DATASOURCE_NAME, bUsingDS, Constants.DRIVER);
        
            sXML = getCFDI( getInvoicesToCFDI(sAccId, sPeriod, conn), conn);
            log.debug(sXML);
        } catch (Exception e) {
            log.error("Error: " + e.getMessage());
        }
    }
    
    public static String getCFDI(List hInvoiceRegs, Connection conGlobal) throws Exception{
        
        if(hInvoiceRegs.isEmpty()){
            return "No se encontró factura ";
        }
        
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha(conGlobal);
        List lParametrosGenerales = new ArrayList();
        //Obtiene el primer dato a facturar para obtener el subsistema-sector
        HisInvoiceDO doBase = (HisInvoiceDO)hInvoiceRegs.get(0);
        //Obtiene los parametros generales para usar en la factura
        lParametrosGenerales = CFDI33Mngr.getParametrosFacturaSubSecCFDI(doBase.getSubId(), doBase.getSecId(), conGlobal);
        //Obtiene datos de servicio de timbrado
        CfdiConfServiceDO doWSService = null;
        if(!lParametrosGenerales.isEmpty())
            doWSService = (CfdiConfServiceDO)CfdiConfServiceDO.buildFromDO((HashMap)lParametrosGenerales.get(0));
        //Obtiene la informacion de los folios que puede utilizar
        List lFoliosSAT = GeneracionFacturacionMngr.getFoliosFE(doBase.getSubId(), doBase.getSecId(), conGlobal);
        //Numero de intentos con respuesta de TimeOut del WebService Timbrado CFDI para interrumpir el proceso del timbrado de la ruta
        int lFolioIndex = 0;
        
        HashMap hmParamGen = new HashMap();
        hmParamGen = (HashMap)lParametrosGenerales.iterator().next();
        for(int i=0;i<hInvoiceRegs.size();i++){

            
            HisInvoiceVO voInvoiceTmp = (HisInvoiceVO)hInvoiceRegs.get(i);
            HisInvoiceDO doTmp = (HisInvoiceDO)hInvoiceRegs.get(i);
                        

            //El folio SAT será el invoice_id
            long seqFolioSAT = doTmp.getInvoiceId();
            
            String xmlComprobante1 = "";
            String xmlComprobante2 = "";
            String xmlRelacionados = "";
            String xmlEmisor = "";
            String xmlReceptor = "";
            String xmlConceptos = "";
            String xmlImpuestos = "";
            String cadenaOriginal="";
            String cadenaComprobante="";
            String cadenaRelacionados = "";
            String cadenaEmisor ="";
            String cadenaReceptor = "";
            String cadenaConceptos="";
            String cadenaImpuestos="";
            String sDigitalSeal="";
            String sSeqFolioSAT = "";
            FacturacionVO voHeaderFooter = new FacturacionVO();
            List lHeaderFooter = new ArrayList();
            List lBody = new ArrayList();
            double TotalTmp = 0.00;
            double TotalTax = 0.00;
            double SubTotal = 0.00;
            String  Total = "", sSubtotal = "";
            List lPayApplyUUID = new ArrayList();
            
            lHeaderFooter = CFDI33Mngr.getDatosHeaderFooter(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
            if(lHeaderFooter.size()>0)
                voHeaderFooter = (FacturacionVO)lHeaderFooter.get(0);
            
            //Añade al voHeaderFooter los datos necesarios de la serie en uso
            CfdSeriesFoliosDO doSerie = (CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex);
            voHeaderFooter.setNumberCertificate( doSerie.getNumberCertificate() );
            voHeaderFooter.setSerieName( doSerie.getSerieName() );
            voHeaderFooter.setSerieNumAnioAprobacion( doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
            String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath() );
            sSeqFolioSAT = String.valueOf(seqFolioSAT);
            
            
            //Generar Nodo Relacionados en la Factura... Consultar UUID Relacionados y crear nodo y agregarlo al xml.
            lPayApplyUUID = CFDI33Mngr.getPayApplyUUID(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
            
            if(voInvoiceTmp.getUUID() == null || voInvoiceTmp.getUUID().equals("")){
                log.info("\n-- SE COMIENZA A FORMATEAR EL XML DE FACTURA --");
                if(lPayApplyUUID.size()>0){
                        xmlRelacionados = CFDI33Mngr.getXMLRelacionadosNode(lPayApplyUUID);
                        cadenaRelacionados = CFDI33Mngr.getCadenaOriginalRelacionadosString(lPayApplyUUID);
                }/*else{
                    continue;
                }*/
                //Obtiene los datos necesarios del Body
                lBody = CFDI33Mngr.getDatosBody(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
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
                
                xmlComprobante1 = CFDI33Mngr.getXMLComprobanteNode(voHeaderFooter,formatoFecha,String.valueOf(seqFolioSAT), cerString);
                xmlComprobante2 = CFDI33Mngr.getXMLComprobante2Node(voHeaderFooter,hmParamGen, "I", sSubtotal, Total);
                xmlEmisor = CFDI33Mngr.getXMLEmisorNode(hmParamGen);
                xmlReceptor = CFDI33Mngr.getXMLReceptorNode(voHeaderFooter,hmParamGen);
                xmlConceptos= CFDI33Mngr.getXMLConceptosNode(lBody);
                xmlImpuestos = CFDI33Mngr.getXMLImpuestosNode(lHeaderFooter,lBody);
                cadenaComprobante = CFDI33Mngr.getCadenaOriginalComprobanteString(voHeaderFooter,formatoFecha,hmParamGen,"I",String.valueOf(doTmp.getInvoiceId()),sSubtotal, Total);
                cadenaEmisor = CFDI33Mngr.getCadenaOriginalEmisorString(hmParamGen);
                cadenaReceptor = CFDI33Mngr.getCadenaOriginalReceptorString(voHeaderFooter);
                cadenaConceptos = CFDI33Mngr.getCadenaOriginalConceptosString(lBody);
                cadenaImpuestos = CFDI33Mngr.getCadenaOriginalImpuestosString(lHeaderFooter,lBody);
                cadenaOriginal = cadenaComprobante+cadenaRelacionados+cadenaEmisor+cadenaReceptor+cadenaConceptos+cadenaImpuestos; 
                sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSAInCode(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
                log.info("*******************************************************************************************************************");
                log.info(" ");
                log.info("*******************************************************************************************************************");
                return xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlRelacionados+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos;
            }
        }
        return "No hay información";
    }
    
    
    private static final String GET_INVOICE_TO_CFDI = 
         "select hi.ccc_period, hi.acc_id, hi.invoice_id, c.CLN_NAME, c.CLN_LNAME_1, c.CLN_LNAME_2,\n" + 
         "       hi.sub_id, hi.sec_id, HIXML.UUID\n" + 
         "from his_invoice hi\n" + 
         "inner join clients c on (hi.cln_id = c.cln_id) \n" + 
         "left join his_invoice_x_xml hixml on (hixml.invoice_id = hi.invoice_id)\n" + 
         "where 1=1\n" + 
         "and hi.acc_id = ? \n" + 
         "and hi.ccc_period = ? \n";
         
        public static List getInvoicesToCFDI(String sAccId, String sPeriod, Connection conn) throws SQLException{
            List lRet = new ArrayList();
            List lParams = new ArrayList();
            lParams.add( sAccId );
            lParams.add( sPeriod );
            
            for(Iterator it = DataAccessObject.select(GET_INVOICE_TO_CFDI, lParams, conn, new ConnectorVO()).iterator(); it.hasNext(); ){
                lRet.add( HisInvoiceVO.buildFromDO( (HashMap)it.next() ) );
            }
            
            return lRet;
        }
}

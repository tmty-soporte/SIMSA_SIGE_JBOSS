package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisInvoiceVO;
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

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class RegeneraCFDMngr {
    public RegeneraCFDMngr() {
    }
    private static Log log = LogFactory.getLog(RegeneraCFDMngr.class);

    
    /**
     * Funcion MAIN de correccion CFD
     */
    public static void main(String args[]) {
        Connection conGlobal = null;
        Date dNow = new Timestamp(System.currentTimeMillis());
        long lNumberProcess = 0;
        String subId = "11";
        String secId = "1";
        String cccPeriod = "201310";
        try {
             conGlobal = DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                         Constants.DO_SCHEMA, 
                                                         Constants.PASSWORD, 
                                                         Constants.DATASOURCE_NAME, 
                                                         false,Constants.DRIVER);
            
            lNumberProcess = GeneracionFacturacionMngr.getProcessInvoice(conGlobal);
            generateComprobanteFiscalDigitalSubSec(getInvoicesToReCFD(subId, secId, cccPeriod),lNumberProcess,dNow,conGlobal);
            GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_PROCESADA,lNumberProcess,conGlobal);
            conGlobal.commit();
        }catch (Exception e) {
            try {
                if (conGlobal != null)
                    conGlobal.rollback();
            
                GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_CANCELADA,lNumberProcess,null);
                GeneracionFacturacionMngr.hisError(e.getMessage(), dNow, Constants.GENERACION_DE_CARGOS_DE_FACTURACION, "Accion de generar los cargos de Facturacion", null);
                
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
    }
    
    private static final String GET_INVOICE_TO_RECFD = 
    "select hi.invoice_id, hixml.folio, hi.acc_id, hi.ccc_period, hi.sub_id, hi.sec_id \n" + 
    "from his_invoice hi,\n" + 
    "his_invoice_x_xml_resp hixml\n" + 
    "where 1=1\n" + 
    "and hi.invoice_id = hixml.invoice_id\n" + 
    "and hi.sub_id = ? \n" + 
    "and hi.sec_id = ? \n" + 
    "and hi.ccc_period = ? ";
    
    private static List getInvoicesToReCFD(String subId, String secId, String cccPeriod) throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(subId);
        lParams.add(secId);
        lParams.add(cccPeriod);
        for(Iterator it = DataAccessObject.select(GET_INVOICE_TO_RECFD, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            lRet.add( HisInvoiceVO.buildFromDO( (HashMap)it.next() ) );
        }
        return lRet;
    }
    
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
        HisInvoiceVO doBase = (HisInvoiceVO)hInvoiceRegs.get(0);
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
            //HashMap hmaTmp = GeneracionFacturacionMngr.getSeqFolioSAT(lFoliosSAT, lFolioIndex, dNow, null);
            //extraemos la secuencia del folio para el SAT
            //long seqFolioSAT = ((Long)hmTmp.get("serieId")).longValue();
            // long seqFolioSAT = ((Long)hmTmp.get("serieId")).longValue();
            //lFolioIndex = ((Integer)hmTmp.get("serieIndex")).intValue();
    
            HisInvoiceVO doTmp = (HisInvoiceVO)hInvoiceRegs.get(i);
            long seqFolioSAT = Long.parseLong(doTmp.getFolio());
            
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
            lHeaderFooter = FE2012Mngr.getDatosHeaderFooter(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
            if(lHeaderFooter.size()>0)
                voHeaderFooter = (FacturacionVO)lHeaderFooter.get(0);
            
            //Añade al voHeaderFooter los datos necesarios de la serie en uso
            CfdSeriesFoliosDO doSerie = (CfdSeriesFoliosDO)lFoliosSAT.get(lFolioIndex);
            voHeaderFooter.setNumberCertificate( doSerie.getNumberCertificate() );
            voHeaderFooter.setSerieName( doSerie.getSerieName() );
            voHeaderFooter.setSerieNumAnioAprobacion( doSerie.getSerieNumeroAprobacion() + "_" + doSerie.getSerieAnoAprobacion() );
            String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath() );
            
            //Obtiene los datos necesarios del Body
            lBody = FE2012Mngr.getDatosBody(doTmp.getInvoiceId(),doTmp.getAccId(),doTmp.getPeriod(),conGlobal);
            xmlHeader1 = FE2012Mngr.getXMLComprobanteNode(voHeaderFooter,formatoFecha,seqFolioSAT, cerString);
            xmlHeader2 = FE2012Mngr.getXMLEmisorReceptorNode(voHeaderFooter,hmParamGen, "ingreso");
            xmlBody= FE2012Mngr.getXMLConceptosNode(lBody);
            xmlFooter = FE2012Mngr.getXMLImpuestosNode(lHeaderFooter);
            cadenaHeader = FE2012Mngr.getCadenaOriginalHeaderString(voHeaderFooter,formatoFecha,hmParamGen,seqFolioSAT,"ingreso");
            cadenaBody = FE2012Mngr.getCadenaOriginalBodyString(lBody);
            cadenaFooter = FE2012Mngr.getCadenaOriginalFooterString(lHeaderFooter); 
            cadenaOriginal = cadenaHeader+cadenaBody+cadenaFooter;
            
            sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSAInCode(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
            
            //log.debug("xml->"+xmlHeader1+sDigitalSeal+xmlHeader2+xmlBody+xmlFooter+"<-");
            //log.debug("cadenaOriginal->"+cadenaOriginal+"<-");
            res = GeneracionFacturacionMngr.executeXmlInvoiceSubSec(doTmp.getInvoiceId(),xmlHeader1,xmlHeader2,xmlBody,xmlFooter,cadenaOriginal,sDigitalSeal,lNumberProcess,conGlobal,doTmp.getAccId(),doTmp.getPeriod(),seqFolioSAT,doSerie.getSerieTransactionId(),hmParamGen);
            if(!"1".equals(res))
                throw new SQLException(res);
        }
    
    }
}

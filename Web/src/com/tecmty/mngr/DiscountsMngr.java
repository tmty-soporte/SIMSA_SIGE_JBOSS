package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.AccxConceptsDO;
import com.tecmty.db.bean.AclaracionEdoCtaVO;
import com.tecmty.db.bean.CatLevelsDiscountsVO;
import com.tecmty.db.bean.CfdSeriesFoliosDO;
import com.tecmty.db.bean.CfdiConfServiceDO;
import com.tecmty.db.bean.CfdiLogErrorDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisDicsXMovIdTmpDO;
import com.tecmty.db.bean.HisDiscountsDO;
import com.tecmty.db.bean.HisDiscountsVO;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.db.bean.MovIdXUuIdDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.RelationShipUuidDO;
import com.tecmty.db.bean.RetentionVO;
import com.tecmty.db.bean.SaveXmlInvoiceDO;
import com.tecmty.db.dao.AccxConceptsDAO;
import com.tecmty.db.dao.CfdiControlStatusDAO;
import com.tecmty.db.dao.CfdiLogErrorDAO;
import com.tecmty.db.dao.HisDicsXMovIdTmpDAO;
import com.tecmty.db.dao.HisDiscountsDAO;
import com.tecmty.db.dao.HisInvoiceDAO;
import com.tecmty.db.dao.MovIdXUuIdDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.RelationShipUUIDDAO;
import com.tecmty.db.dao.SaveXmlInvoiceDAO;
import com.tecmty.util.GenerateDigitalSeal;
import com.tecmty.util.XML;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;

import java.sql.Clob;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.sql.rowset.serial.SerialClob;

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


public class DiscountsMngr {
    private static Log log = LogFactory.getLog(DiscountsMngr.class);
    private static boolean flagnoTimbrado =  false;

    /**
     * Query que obtiene los Movimientos de una cuenta que no están pagados o que están parcialmente pagados.
     **/
    private static final String QUERY_MOVIMIENTOS_CUENTA_SQL =
        //"--       INNER JOIN TOTAL_DUE TD ON ( M.ACC_ID = TD.ACC_ID) " + "WHERE 1=1 " + 
        //"     --  AND NVL(HDISC_ID,-1)NOT IN(SELECT /*+ HASH_AJ */ HDISC_ID FROM HIS_DISCOUNTS)";
        "SELECT M.MOV_ID, M.ACC_ID, M.CON_ID, M.MOV_DATE, M.MOV_APPLY_PERIOD, M.MOV_QUANTITY, M.MOV_PRICE, " + 
        "       M.MOV_SUBTOTAL, M.MOV_AMOUNT_DISCOUNT, M.MOV_AMOUNT_TAX1, M.MOV_PERCENT_TAX1, M.MOV_AMOUNT_TAX2, " + 
        "       M.MOV_PERCENT_TAX2, M.MOV_AMOUNT_TAX3, M.MOV_PERCENT_TAX3, M.HDISC_ID, M.MOVS_ID, M.MOV_TOTAL, " + 
        "       M.MOV_AMOUNT_PAID, M.MOV_SUBSIDY_AMOUNT " + 
        "FROM   MOVEMENTS M " + 
        "       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
        "       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "       AND M.ACC_ID = ? AND M.MOVS_ID IN (?)" + 
        "       AND CG.CONG_SYSTEM = ? AND M.MOV_AMOUNT_PAID < M.MOV_TOTAL " + 
        "       AND not existS (SELECT /*+ HASH_AJ */ 1 FROM HIS_DISCOUNTS HD2 where HD2.HDISC_ID=NVL(M.HDISC_ID,-1))" +
        "       AND EXISTS (SELECT MOV_ID FROM CFDI_HIS_DISC_X_MOVID_TMP HDM WHERE 1=1 AND HDM.HDISC_ID = ? AND HDM.MOV_ID = M.MOV_ID)";

    private static final String FILTROS_MOV_PENDIENTES_CUENTA_SQL =
        "       AND M.HDISC_ID IS NULL";

    /**
     * Query que obtiene los Movimientos de un folio que no están pagados o que están parcialmente pagados.
     **/
    private static final String QUERY_MOVIMIENTOS_FOLIO_SQL =
        //"      -- AND NVL(HDISC_ID,-1)NOT IN(SELECT /*+ HASH_AJ */ HDISC_ID FROM HIS_DISCOUNTS)" +
        "SELECT M.MOV_ID, M.FOL_ID, M.CON_ID, M.MOV_DATE, M.MOV_APPLY_PERIOD, M.MOV_QUANTITY, M.MOV_PRICE, " + 
        "       M.MOV_SUBTOTAL, M.MOV_AMOUNT_DISCOUNT, M.MOV_AMOUNT_TAX1, M.MOV_PERCENT_TAX1, M.MOV_AMOUNT_TAX2, " + 
        "       M.MOV_PERCENT_TAX2, M.MOV_AMOUNT_TAX3, M.MOV_PERCENT_TAX3, M.HDISC_ID, M.MOVS_ID, M.MOV_TOTAL, " + 
        "       M.MOV_AMOUNT_PAID, M.MOV_SUBSIDY_AMOUNT " + 
        "FROM   MOVEMENTS M " + 
        "       INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
        "       INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "       INNER JOIN TOTAL_DUE_FOLIOS TD ON ( M.FOL_ID = TD.FOL_ID) " + 
        "WHERE 1=1 " + "       AND M.FOL_ID = ? AND M.MOVS_ID IN (?) " + 
        "       AND CG.CONG_SYSTEM = ? AND M.MOV_AMOUNT_PAID < M.MOV_TOTAL  " + 
        "       AND not existS (SELECT /*+ HASH_AJ */ 1 FROM HIS_DISCOUNTS HD2 where HD2.HDISC_ID=NVL(M.HDISC_ID,-1)) " + 
        "       AND EXISTS (SELECT MOV_ID FROM CFDI_HIS_DISC_X_MOVID_TMP HDM WHERE 1=1 AND HDM.HDISC_ID = ? AND HDM.MOV_ID = M.MOV_ID) ";


    /**
     * Función que lleva a cabo la lógica de aplicar un descuento.
     * 
     * @param doHDISC Objeto con los datos de la Cabecera del Descuento
     * @param lMovId Movimientos a los que les serán aplicados descuentos
     * @param lMovAmount Cantidades de descuento por aplicar a los movimientos
     * @return Cadena con "ERROR" o "OK"
     * @throws SQLException Lanza excepción en caso de error en la lógica
     * @throws com.tecmty.SCAException Lanza excepción en caso de error en la lógica
     */
    public static String applyDiscountMovs(HisDiscountsDO doHDISC, List lMovId, 
                                           List lMovAmount, 
                                           String isTotalDiscount, 
                                           String tipo, long creditNoteSeq, HttpServletRequest request) throws SQLException, 
                                                               SCAException, FileNotFoundException {
        String sRet = "";
        flagnoTimbrado = false;
        List lXML=new ArrayList();
        HashMap hmCFDI=new HashMap();
        Connection con = null;
        long lNumberProcess = 0;
        Date dNow = new Timestamp(System.currentTimeMillis());
        try {
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            
            log.debug("*** DESCUENTO ***");
            
            doHDISC.setCreatedDateTime(dNow);
            doHDISC.setLastUpdateDateTime(dNow);
            doHDISC.setHdiscId(getSecuenciaDescuento());
            String usuario = doHDISC.getCreatedUser();
            HisDiscountsDAO.insert(doHDISC, con);
                //Guarda los descuentos a los movimientos- tabla operación.
            for (Iterator it = lMovId.iterator(); it.hasNext(); ) {
                long LMovId = Long.parseLong((String)it.next());
                //MovementsDO doTmp = (MovementsDO)lMovId.get(i);
                HisDicsXMovIdTmpDO doRow = new HisDicsXMovIdTmpDO();
                doRow.setHdiscId(doHDISC.getHdiscId());
                doRow.setMovId(LMovId);
                doRow.setCreatedDatetime(dNow);
                doRow.setCreatedUser(usuario);
                doRow.setLastUpDatetime(dNow);
                doRow.setLastUpUser(usuario); 
                HisDicsXMovIdTmpDAO.insert(doRow, con);
                //con.commit(); 
            }
            
            //Query validacion
            validateDiscountsHdisc(doHDISC.getHdiscId(),con);
            
            hmCFDI= generateCFDI40(doHDISC,tipo,lNumberProcess,dNow,usuario,con,doHDISC, lMovId, 
                                           lMovAmount, 
                                           isTotalDiscount, 
                                           tipo, creditNoteSeq);
            if(hmCFDI.get("error")!=null){
                request.setAttribute("xmlId", hmCFDI.get("xmlID") );
                request.setAttribute("showXMLError", "OK");
                throw new Exception("ERROR CFDI: " + hmCFDI.get("error"));
            }
            if(hmCFDI.get("timbrados")!=null){
                long timbradosInv = ((Long)hmCFDI.get("timbrados")).longValue();
                if(timbradosInv < 0L){ //Significa que no se timbro el XML por alguna razón
                    //request.setAttribute("xmlId", hmCFDI.get("lastXMLIDError") );
                    //request.setAttribute("showXMLError", "OK");
                    throw new SQLException("ERROR CFDI: Imposible realizar el timbrado ERROR CFDI");
                }
                /* Descuento de los movimentos que no tienen UUID
                 * 1) Busqueda de Movimientos que no han sido descontados 
                 * 2) Proceso de update de movimientos pendientes
                 * */
                List lMovsToDisc = new ArrayList();
                boolean aplicaDescuento = true;
                long Band = 1;
                if ("cuenta".equals(tipo))
                    lMovsToDisc = findMovementsFromMovs(doHDISC.getAccId(), tipo, Band, doHDISC.getHdiscId(), con);
                else if ("folio".equals(tipo))
                    lMovsToDisc = findMovementsFromMovs(doHDISC.getFolId(), tipo, Band, doHDISC.getHdiscId(), con);
                
                for (Iterator it = lMovsToDisc.iterator(); it.hasNext(); ) {
                    MovementsDO doTmpMov = (MovementsDO)it.next();
                    for (Iterator i = lMovId.iterator(), i2 = lMovAmount.iterator(); i.hasNext(); ) {
                        long LMovId = Long.parseLong((String)i.next());
                        double amount = ((Double)i2.next()).doubleValue();
                        if (doTmpMov.getMovId() == LMovId) {
                            MovementsDO doRow = new MovementsDO();
                            MovementsDO doFilter = new MovementsDO();
                            doFilter.setMovId(doTmpMov.getMovId());
                            doRow.setHdiscId(doHDISC.getHdiscId());
                            doRow.setCNoteId(creditNoteSeq);
                            doRow.setLastUpdateDateTime(dNow);
                            doRow.setLastUpdateUser(doHDISC.getCreatedUser());
                            
                            //Se recalculan los ivas y el total
                            doCalculationsMovs(amount, doRow, doTmpMov);
                            MovementsDAO.update(doRow, doFilter, con);
                            if (doRow.getMovsId() != 
                                Constants.STATUS_SALDADO_DESCUENTO)
                                aplicaDescuento = false;
                        }
                    }
                }
                
                //if (aplicaDescuento) { es para saber si todos los movimientos estan saldados con descuento
                if ("true".equals(isTotalDiscount) || aplicaDescuento) {
                    HisDiscountsDO doRowHDISC = new HisDiscountsDO();
                    doRowHDISC.setHdiscStatus(Constants.STATUS_DESCUENTO_APLICADO);
                    HisDiscountsDO doFilterHDISC = new HisDiscountsDO();
                    doFilterHDISC.setHdiscId(doHDISC.getHdiscId());
                    HisDiscountsDAO.update(doRowHDISC, doFilterHDISC, con);
                }
                
            }else{
                throw new Exception("ERROR CFDI: imposible realizar el timbrado CFDI");
            }
            lXML=(List)hmCFDI.get("listaXML");
            GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_PROCESADA, 
                                                       lNumberProcess, 
                                                       con);
                                                       
            //Eliminamos los datos del descuento en la tabla de operación ..
            HisDicsXMovIdTmpDO doDel = new HisDicsXMovIdTmpDO();
            doDel.setHdiscId(doHDISC.getHdiscId());
            HisDicsXMovIdTmpDAO.delete(doDel, con);
            
            con.commit(); //Se realiza commit inmediatamente despues de la aceptacion de timbrado
            //con.rollback();
            log.debug("-------------------TERMINA FACTURACION ELECTRONICA---------------------");
            
            generateXML(doHDISC.getCNoteId(), dNow, tipo, con,lXML);
            con.commit();
            //GeneracionFacturacionMngr.generateInvoiceXml(doHDISC.getCNoteId(),0,0,0,0,"","",con);
            
            
        } catch (Exception e) {
            log.error(">>>>>>> E R R O R : " + e.getMessage());
            long exlNumberProcess = 0L;
            
            if(hmCFDI.get("true")!=null){
                sRet = "DESCUENTO PARCIAL: Se realizaron descuentos con el siguiente ID: "+doHDISC.getHdiscId()+". Sin embargo ocurrió el siguiente error:\\n ";
            }else{
                sRet = e.getMessage();  
            }
            
            try {
                if (con != null)
                    con.rollback();
                if(!flagnoTimbrado){
                  //Eliminamos registro de SAVE_XML_INVOICE después del timbrado.
                    /*
                  SaveXmlInvoiceDO doDelxml = new SaveXmlInvoiceDO();
                  doDelxml.setXmlId((String)hmCFDI.get("xmlID"));
                  doDelxml.setInsysId(((Long)hmCFDI.get("InsysID")).longValue());
                  SaveXmlInvoiceDAO.delete(doDelxml, con);
                  con.commit();
                    */
                }
                
                //Si el HashMap de CFDI no es nulo y contiene un error, se guarda en la tabla log
                if(!hmCFDI.isEmpty() && hmCFDI.get("error") != null && !((String)hmCFDI.get("error")).equals("") ){
                    //Se inserta el error de timbrado
                    CfdiLogErrorDO doError = new CfdiLogErrorDO();
                    
                    
                    if( hmCFDI.get("lNumberProcess") != null && !((String)hmCFDI.get("lNumberProcess")).equals("") && !((String)hmCFDI.get("lNumberProcess")).equals("0") ){
                        exlNumberProcess = Long.parseLong( (String)hmCFDI.get("lNumberProcess") );
                    }else {
                        exlNumberProcess = GeneracionFacturacionMngr.getProcessInvoice(con);
                    }
                    
                    doError.setProcessInvoiceNum(exlNumberProcess);
                    doError.setFolId(tipo.equals("folio") ? doHDISC.getFolId() : 0L);
                    doError.setAccId(tipo.equals("cuenta") ? doHDISC.getAccId() : 0L);
                    doError.setXmlId( (String)hmCFDI.get("lastXMLIDError") );
                    doError.setErrorDate(dNow);
                    doError.setErrorMessage((String)hmCFDI.get("error"));
                    sRet += (String)hmCFDI.get("error");
                    CfdiLogErrorDAO.insert(doError, null);
                }
                /* Si ocurre un error en el proceso de timbrado, se actualiza el monto total descontado en HIS_DISCOUNT */
                int iMerge = mergeUpdateHisDiscountsAmount(doHDISC.getHdiscId(),con);
                log.debug( iMerge + " Movimientos actualizados en el monto total descontado");
                 
                //Borra los datos del descuento en la tabla de operación HIS_DISC_X_MOVID_TMP.
                HisDicsXMovIdTmpDO doDel = new HisDicsXMovIdTmpDO();
                doDel.setHdiscId(doHDISC.getHdiscId());
                HisDicsXMovIdTmpDAO.delete(doDel, con);
                
                con.commit();
                 
                GeneracionFacturacionMngr.hisError(e.getMessage(), dNow, "DESCUENTOS", "Accion de descontar movimientos", null);
                if(flagnoTimbrado != true){
                   GeneracionFacturacionMngr.updateStatusxXML(Constants.FACTURA_CANCELADA,exlNumberProcess,null);
                }
                flagnoTimbrado = false;
            } catch (Exception ex) {
                log.error("Error en Manejo de Excepción de Descuentos: " + ex.getMessage());
            }
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
                throw new SCAException(e);
            }
        }
        return sRet;
    }
    
    private static void generateXML(long cNoteId, Date dNow, String tipo, Connection con,List xml) throws SQLException,SCAException, 
                                                           IOException {
        String sAnio= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(0,4);
        String sMes= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(4);
        
        log.info( " " + cNoteId ); 
        
        String directoryPathXML="";
        if ("cuenta".equals(tipo))
            directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXmlCreditNoteAccount();
        else if ("folio".equals(tipo))
                directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXmlCreditNoteFolio();//FIXME CAMBIARLO A LOCAL
             else throw new SQLException("NO SE ENCONTRO EL TIPO DE NOTA DE CREDITO A GENERAR");
        directoryPathXML+=sAnio+"/"+sMes;
        
        //1.- creamos la carpeta fisica de ubicacion de los xml
        /*boolean bRet = GeneracionFacturacionMngr.generateFolder(directoryPathXML,con);
        if(bRet){
            //2.- creamos el objeto del tipo directorio
            String sDirectory=GeneracionFacturacionMngr.generateObjectDirectoryCreditNote(Long.parseLong(sAnio),sMes,directoryPathXML,tipo,con);
            //3.- generamos el archivo XML fisico
            if(!"1".equals(GeneracionFacturacionMngr.generateInvoiceXml(cNoteId,0,0,0,0,0,"",sDirectory,con)))
                throw new SQLException("NOTA DE CREDITO: ERROR AL GENERAR CARPETA FISICA DE UBICACION DE XML");
        }
        else
            throw new SQLException("ERROR AL GENERAR CARPETA FISICA DE UBICACION DE XML");*/
         for(Iterator i=xml.iterator();i.hasNext();){///TASK ds
             XML obTmp=(XML)i.next();
             obTmp.crearXML(directoryPathXML);
         }
    }
    
    /*public static void generateComprobanteFiscalDigital(HisDiscountsDO doTmp,String tipo, long lNumberProcess, Date dNow, Connection con) throws SQLException, SCAException, FileNotFoundException,Exception {
    
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
        String res="";
        
        //Extraemos la secuencia del folio para el SAT
        List lSeries = GeneracionFacturacionMngr.getFoliosFE(tipo, String.valueOf( doTmp.getAccId() ), String.valueOf( doTmp.getFolId() ) );
        int lIndex = 0;
        HashMap hmTmp = GeneracionFacturacionMngr.getSeqFolioSAT(lSeries, lIndex, dNow, null);
        long seqFolioSAT = ((Long)hmTmp.get("serieId")).longValue();
        lIndex = ((Integer)hmTmp.get("serieIndex")).intValue();
        
        //Obtiene los parametros generales de la empresa
        HashMap hmParamGen = (HashMap)GeneracionFacturacionMngr.getParametrosGeneracionFactura(tipo, String.valueOf( doTmp.getAccId() ),String.valueOf( doTmp.getFolId() ), null).get(0);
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
        //lPercentTaxes = getTaxesXPerc(doTmp.getHdiscId(),doTmp.getAccId(),doTmp.getFolId(),con);
        
        voHeaderFooter = (FacturacionVO)getDatosHeaderFooterFE(doTmp.getCNoteId(),doTmp.getHdiscId(),doTmp.getAccId(),doTmp.getFolId(),con).get(0);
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
        voHeaderFooter.setCompanyCity( doInSys.getCompanyCity() );
        voHeaderFooter.setCompanyState( doInSys.getCompanyState() );
        voHeaderFooter.setCompanyCountry( doInSys.getCompanyCountry() );
        voHeaderFooter.setCompanyCp2( doInSys.getCompanyCp2() );
        
        //lBody = getDatosBody(doTmp.getHdiscId(),doTmp.getAccId(),con);
        xmlHeader1 = getXMLHeaderString(voHeaderFooter,formatoFecha,seqFolioSAT);
        xmlHeader2 = getXMLHeader2String(voHeaderFooter);
        xmlBody=getXMLBodyString(lBody);
        xmlFooter = getXMLFooterString(voHeaderFooter,lPercentTaxes);
        cadenaHeader = getCadenaOriginalHeaderString(voHeaderFooter,formatoFecha,seqFolioSAT);
        cadenaBody = getCadenaOriginalBodyString(lBody);
        cadenaFooter = getCadenaOriginalImpuestosString(voHeaderFooter,lPercentTaxes); 
        cadenaOriginal = cadenaHeader+cadenaBody+cadenaFooter;
        sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSAInCode(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
        //log.debug("xml->"+xmlHeader1+sDigitalSeal+xmlHeader2+xmlBody+xmlFooter+"<-");
        //log.debug("cadenaOriginal->"+cadenaOriginal+"<-");
        res=executeXmlInvoiceProcess(doTmp.getCNoteId(),xmlHeader1,xmlHeader2,xmlBody,xmlFooter,cadenaOriginal,sDigitalSeal,lNumberProcess,con,doTmp.getFolId(),doTmp.getAccId(),seqFolioSAT, hmParamGen, doSerie.getSerieTransactionId() );
        if(!"1".equals(res))
            throw new SQLException(res);
    }*/
    
    
    public static String getXMLVar(String strTmp) throws SQLException {
    String varXML="";
        int inicio = strTmp.indexOf("_ident_");
        varXML = strTmp.substring(0,inicio);
        return varXML;
        
    }
    
    public static String getXMLHeaderString(FacturacionVO voTmp,String formatoFecha, long seqFolioSAT) throws SQLException {
        String xml="";
        xml+=
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + 
        "<Comprobante xmlns=\"http://www.sat.gob.mx/cfd/2\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/2 http://www.sat.gob.mx/sitio_internet/cfd/2/cfdv2.xsd\" version=\"2.0\" serie=\""+voTmp.getSerieName()+"\" folio=\""+seqFolioSAT+"\" fecha=\""+formatoFecha+"\" sello=\"";
        return xml;
    }

    public static String getXMLHeaderStringCFDI2013(FacturacionVO voTmp,String formatoFecha, long seqFolioSAT, String cerString) throws SQLException {
        String xml="";
        xml+=
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + 
        "<cfdi:Comprobante xmlns:cfdi=\"http://www.sat.gob.mx/cfd/3\" xmlns:implocal=\"http://www.sat.gob.mx/implocal\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.sat.gob.mx/cfd/3 http://www.sat.gob.mx/sitio_internet/cfd/3/cfdv32.xsd http://www.sat.gob.mx/implocal http://www.sat.gob.mx/sitio_internet/cfd/implocal/implocal.xsd\" version=\"3.2\" serie=\""+voTmp.getSerieName()+"\" folio=\""+seqFolioSAT+"\" fecha=\""+formatoFecha+"\" certificado=\""+ cerString +"\" formaDePago=\"PAGO EN UNA SOLA EXHIBICION\" sello=\"";
        return xml;
    }
    
    
    
    public static String getXMLHeader2String(FacturacionVO voTmp) throws SQLException {
        String xml="";
        String sNumAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[0];
        String sAnioAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[1];
        String sDescuento=voTmp.getAmountDiscount();
        String sRFC=voTmp.getRfcCompany();
        
        String sRFCCliente=getXMLVar(voTmp.getClnRfc());
        String sNombreCliente=getXMLVar(voTmp.getClnName());
         String sCalleCliente=getXMLVar(voTmp.getClnFiscStreet());
         String sNoExteriorCliente=getXMLVar(voTmp.getClnFiscStreetNum());
         String sNoInteriorCliente=getXMLVar(voTmp.getClnFiscIntNum());
         String sColoniaCliente=getXMLVar(voTmp.getClnFiscResidZone());
         String sMunicipioCliente=getXMLVar(voTmp.getClnFiscCity());
         String sEstadoCliente=getXMLVar(voTmp.getClnFiscState());
         String sCodigoPostalCliente=getXMLVar(voTmp.getClnFiscZipCode());
         
        if(sDescuento!=null)
            sDescuento=" descuento=\""+sDescuento+"\"";
        else
            sDescuento="";
        if(sRFC!=null)
            sRFC=" rfc=\""+sRFC+"\"";
        else
            sRFC="";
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
        "\" noAprobacion=\""+sNumAprobacion+"\" anoAprobacion=\""+sAnioAprobacion+"\" formaDePago=\"PAGO EN UNA SOLA EXHIBICION\" noCertificado=\""+voTmp.getNumberCertificate()+"\" subTotal=\""+voTmp.getSubtotal()+"\""+sDescuento+" total=\""+voTmp.getTotal()+"\" tipoDeComprobante=\"egreso\">\n" + 
        "<Emisor"+sRFC+" nombre=\""+voTmp.getNombreEmpresa()+"\">\n" + 
        "<DomicilioFiscal calle=\""+voTmp.getCompanyStreet()+"\" noExterior=\""+voTmp.getCompanyExtNumber()+"\" colonia=\""+voTmp.getCompanyRezidZone()+"\" municipio=\""+voTmp.getCompanyCity()+"\" estado=\""+voTmp.getCompanyState()+"\" pais=\""+voTmp.getCompanyCountry()+"\" codigoPostal=\""+voTmp.getCompanyCp2()+"\"/>\n" + 
        " </Emisor>\n" + 
        " <Receptor"+sRFCCliente+sNombreCliente+">\n" + 
        " <Domicilio"+sCalleCliente+sNoExteriorCliente+sNoInteriorCliente+sColoniaCliente+sMunicipioCliente+sEstadoCliente+
        " pais=\""+voTmp.getCompanyCountry()+"\""+sCodigoPostalCliente+"/>\n" + 
        "  </Receptor>\n" + 
        " <Conceptos>\n";
        return xml;
    }

    public static String getXMLHeader2StringCFDI2013(FacturacionVO voTmp,HashMap map) throws SQLException {
        String xml="";
        String sDescuento=voTmp.getAmountDiscount();
        String sRFC=map.get(Constants.RFC_COMPANY).toString();
        String sUbicacion=map.get(Constants.UBICACION_FACTURA).toString();
        String sRegimen=map.get(Constants.REGIMEN_FACTURA ).toString();
        
        /*String sRFCCliente=voTmp.getClnRfc();
        String sNombreCliente=voTmp.getClnName();
        String sCalleCliente=voTmp.getClnFiscStreet();
        String sNoExteriorCliente=voTmp.getClnFiscStreetNum();
        String sNoInteriorCliente=voTmp.getClnFiscIntNum();
        String sColoniaCliente=voTmp.getClnFiscResidZone();
        String sMunicipioCliente=voTmp.getClnFiscCity();
        String sEstadoCliente=voTmp.getClnFiscState();
        String sCodigoPostalCliente=voTmp.getClnFiscZipCode();*/
        
        String sRFCCliente=getXMLVar(voTmp.getClnRfc());
        String sNombreCliente=getXMLVar(voTmp.getClnName());
        String sCalleCliente=getXMLVar(voTmp.getClnFiscStreet());
        String sNoExteriorCliente=getXMLVar(voTmp.getClnFiscStreetNum());
        String sNoInteriorCliente=getXMLVar(voTmp.getClnFiscIntNum());
        String sColoniaCliente=getXMLVar(voTmp.getClnFiscResidZone());
        String sMunicipioCliente=getXMLVar(voTmp.getClnFiscCity());
        String sEstadoCliente=getXMLVar(voTmp.getClnFiscState());
        String sCodigoPostalCliente=getXMLVar(voTmp.getClnFiscZipCode());
         
         /*
        String sRFCCliente=getXMLVar(voTmp.getClnRfc());
        String sNombreCliente=getXMLVar(voTmp.getClnName());
        String sCalleCliente=getXMLVar(voTmp.getClnFiscStreet());
        String sNoExteriorCliente=getXMLVar(voTmp.getClnFiscStreetNum());
        String sNoInteriorCliente=getXMLVar(voTmp.getClnFiscIntNum());
        String sColoniaCliente=getXMLVar(voTmp.getClnFiscResidZone());
        String sMunicipioCliente=getXMLVar(voTmp.getClnFiscCity());
        String sEstadoCliente=getXMLVar(voTmp.getClnFiscState());
        String sCodigoPostalCliente=getXMLVar(voTmp.getClnFiscZipCode());*/
         
        String sMetodoDePago =  " metodoDePago=\"NO IDENTIFICADO\"";
         
        if(sDescuento!=null)
            sDescuento=" descuento=\""+sDescuento+"\"";
        else
            sDescuento="";
        if(sRegimen!=null)
            sRegimen=" Regimen=\""+sRegimen+"\"";
        else
            sRegimen="";
        if(sUbicacion!=null)
            sUbicacion=" LugarExpedicion=\""+sUbicacion+"\"";
        else
            sUbicacion="";
        if(sRFC!=null)
            sRFC=" rfc=\""+sRFC+"\"";
        else
            sRFC="";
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
                "\" subTotal=\""+voTmp.getSubtotal()+
                "\" "+sDescuento+
                " total=\""+voTmp.getTotal()+
                "\" "+sMetodoDePago+
                " tipoDeComprobante=\"egreso\""+
                sUbicacion+
                " noCertificado=\""+voTmp.getNumberCertificate()+
                "\">\n" + 
                "<cfdi:Emisor"+sRFC+
                " nombre=\""+voTmp.getNombreEmpresa()+"\">\n" + 
                "<cfdi:DomicilioFiscal calle=\""+voTmp.getCompanyStreet()+
                "\" noExterior=\""+voTmp.getCompanyExtNumber()+
                "\" colonia=\""+voTmp.getCompanyRezidZone()+
                "\" municipio=\""+voTmp.getCompanyCity()+
                "\" estado=\""+voTmp.getCompanyState()+
                "\" pais=\""+voTmp.getCompanyCountry()+
                "\" codigoPostal=\""+voTmp.getCompanyCp2()+"\"/>\n" + 
                "    <cfdi:RegimenFiscal "+ sRegimen + "/>\n" + 
                " </cfdi:Emisor>\n" + 
                " <cfdi:Receptor"+
                sRFCCliente+
                sNombreCliente+">\n" + 
                " <cfdi:Domicilio"+
                sCalleCliente+
                sNoExteriorCliente+
                sNoInteriorCliente+
                sColoniaCliente+
                sMunicipioCliente+
                sEstadoCliente+
                " pais=\""+voTmp.getCompanyCountry()+
                "\""+sCodigoPostalCliente+"/>\n" + 
                "  </cfdi:Receptor>\n" + 
                " <cfdi:Conceptos>\n";
        return xml;
    }
    
    public static String getXMLBodyString(List lBody) throws SQLException {
        String xml="";
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            xml+= "<Concepto cantidad=\""+voTmp.getMovQuantity()+"\" descripcion=\""+getXMLVar(voTmp.getConDescription())+"\" valorUnitario=\""+voTmp.getMovPrice()+"\" importe=\""+voTmp.getMovSubTotal()+"\"/>\n";
        }
        return xml;
    }
    
    public static String getXMLBodyStringCFDI2013(List lBody) throws SQLException {
        String xml="";
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            xml+= "<cfdi:Concepto cantidad=\""+voTmp.getMovQuantity()+"\" unidad=\"NO APLICA\" descripcion=\""+getXMLVar(voTmp.getConDescription())+"\" valorUnitario=\""+voTmp.getMovPrice()+"\" importe=\""+voTmp.getMovSubTotal()+"\"/>\n";
        }
        return xml;
    }
    
    public static String getXMLFooterString(FacturacionVO voTmp,List lPercentTaxes) throws SQLException {
        String xml="";
        String sIVA=voTmp.getTaxes(); 
        String sTraslados = "";
        for(Iterator it = lPercentTaxes.iterator(); it.hasNext();){
            FacturacionVO voTmpTaxes = new FacturacionVO();
            voTmpTaxes = (FacturacionVO)it.next();
            sTraslados+="  <Traslado impuesto=\"IVA\" tasa=\""+voTmpTaxes.getPercTaxes()+"\" importe=\""+voTmpTaxes.getTaxes()+"\"/>\n";
        }
        xml+=
        "</Conceptos>\n" + 
        " <Impuestos totalImpuestosTrasladados=\""+sIVA+"\">\n" + 
        " <Traslados>\n" + 
            sTraslados+
       // "  <Traslado impuesto=\"IVA\" tasa=\"16.00\" importe=\""+sIVA+"\"/>\n" + 
        "  </Traslados>\n" + 
        "  </Impuestos>\n" + 
        "</Comprobante>";
        return xml;
    }

    public static String getXMLImpuestosNode(List lPercentTaxes) throws SQLException {
        String xml="  </cfdi:Conceptos>\n";
        String sTraslados = "";
        String Taxes = "";
        String valor = "";
        String sIVA = "";
        double acumula = 0.0;
        double subtotal = 0.0;
        String PercTaxes = "";
        for(Iterator it = lPercentTaxes.iterator(); it.hasNext();){
            FacturacionVO voTmpTaxes = new FacturacionVO();
            voTmpTaxes = (FacturacionVO)it.next();
            acumula =acumula + Double.parseDouble(voTmpTaxes.getTaxes());
            double Tasa =0.0;
            Tasa = Double.parseDouble(voTmpTaxes.getPercTaxes());
            Tasa = Tasa/100;
            valor = Constants.TASA_FORMAT_SAT.format(Tasa);
            
            //if(Tasa > 0 && Double.parseDouble(voTmpTaxes.getTaxes()) > 0){
            if(Tasa > 0 ){
                acumula =acumula + Double.parseDouble(voTmpTaxes.getTaxes());
                PercTaxes = Constants.TASA_FORMAT_SAT.format(Tasa);
                subtotal += Double.parseDouble( voTmpTaxes.getSubtotal() );
            }
        }
        //DecimalFormat df = new DecimalFormat("0#.00");
        sIVA = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(acumula));
        String sSubtotal = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(subtotal));
        //sTraslados+="  <cfdi:Traslado                                   Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\""+valor+"\" TipoFactor=\""+ Constants.TipoFactor + "\" Importe=\""+sIVA+"\"/>\n";
        
        if(PercTaxes!=null && !"".equals(PercTaxes)){
            sTraslados+="      <cfdi:Traslado Base=\"" + sSubtotal + "\" Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\""+valor+"\" TipoFactor=\"" + Constants.TipoFactor + "\" Importe=\""+sIVA+"\"/>\n"; 
        }
        else{
            Taxes += 0.0;
            sTraslados+="      <cfdi:Traslado Base=\"" + sSubtotal + "\" Impuesto=\""+Constants.Impuesto+"\" TasaOCuota=\"0.00\" TipoFactor=\"Tasa\" Importe=\"0.00\"/>\n"; 
        }
        
        if( acumula > 0 ){
            xml +=
        " <cfdi:Impuestos TotalImpuestosTrasladados=\""+sIVA+"\">\n" + 
            "    <cfdi:Traslados>\n" + sTraslados +
        "  </cfdi:Traslados>\n" + 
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
    public static String getXMLRelacionadosNode(String lUUID) throws SQLException {
        String xml="";
        String sTipoDeRelacion= Constants.TipoRelacion;
        String sRelacionados = "";
        
        if(sTipoDeRelacion!=null)
            sTipoDeRelacion=" TipoRelacion=\""+sTipoDeRelacion+"\"";
        else
            sTipoDeRelacion="";
        
        //for(int i=0;i<lUUID.size();i++){
        //    FacturacionVO voTmp = (FacturacionVO)lUUID.get(i);
        sRelacionados+="  <cfdi:CfdiRelacionado UUID=\""+lUUID+"\"/>\n" ; 
        //}
        xml+="<cfdi:CfdiRelacionados"+sTipoDeRelacion+">\n"+
        sRelacionados +
        "</cfdi:CfdiRelacionados>\n"; 
                
        return xml;
    }
    
    public static String getCadVar(String strTmp) throws SQLException {
    String varCad="";
        int inicio = strTmp.indexOf("_ident_");
        strTmp = strTmp.substring(inicio);
        varCad=strTmp.substring(7);
        return varCad;
        
    }
    
    public static String getCadenaOriginalHeaderString(FacturacionVO voTmp,String formatoFecha,long seqFolioSAT) throws SQLException {
        String sCadenaOriginal="";
        String sNumAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[0];
        String sAnioAprobacion=voTmp.getSerieNumAnioAprobacion().split("_")[1];
        String sDescuento=voTmp.getAmountDiscount();
        String sRFC=voTmp.getRfcCompany();
        /*String sRFCCliente=voTmp.getClnRfc();
        String sNombreCliente=voTmp.getClnName();
        String sCalleCliente=voTmp.getClnFiscStreet();
        String sNoExteriorCliente=voTmp.getClnFiscStreetNum();
        String sNoInteriorCliente=voTmp.getClnFiscIntNum();
        String sColoniaCliente=voTmp.getClnFiscResidZone();
        String sMunicipioCliente=voTmp.getClnFiscCity();
        String sEstadoCliente=voTmp.getClnFiscState();
        String sCodigoPostalCliente=voTmp.getClnFiscZipCode();*/
        
        String sRFCCliente=getCadVar(voTmp.getClnRfc());
        String sNombreCliente=getCadVar(voTmp.getClnName());
        String sCalleCliente=getCadVar(voTmp.getClnFiscStreet());
        String sNoExteriorCliente=getCadVar(voTmp.getClnFiscStreetNum());
        String sNoInteriorCliente=getCadVar(voTmp.getClnFiscIntNum());
        String sColoniaCliente=getCadVar(voTmp.getClnFiscResidZone());
        String sMunicipioCliente=getCadVar(voTmp.getClnFiscCity());
        String sEstadoCliente=getCadVar(voTmp.getClnFiscState());
        String sCodigoPostalCliente=getCadVar(voTmp.getClnFiscZipCode());
        if(sDescuento!=null)
            sDescuento="|"+sDescuento;
        else
            sDescuento="";
        if(sRFC!=null)
            sRFC="|"+sRFC;
        else
            sRFC="";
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
        sCadenaOriginal+="||3.2|"+voTmp.getSerieName()+"|"+seqFolioSAT+"|"+formatoFecha+"|"+sNumAprobacion+"|"+sAnioAprobacion+"|egreso|PAGO EN UNA SOLA EXHIBICION"+"|"+voTmp.getSubtotal()+sDescuento+"|"+voTmp.getTotal()
        +"|"+voTmp.getRfcCompany()+"|"+voTmp.getNombreEmpresa()+"|"+voTmp.getCompanyStreet()+"|"+voTmp.getCompanyExtNumber()+"|"+voTmp.getCompanyRezidZone()+"|"+voTmp.getCompanyCity()+"|"+voTmp.getCompanyState()+"|"+voTmp.getCompanyCountry()+"|"+voTmp.getCompanyCp2()
        +sRFCCliente+sNombreCliente+sCalleCliente+sNoExteriorCliente+sNoInteriorCliente+sColoniaCliente+sMunicipioCliente+sEstadoCliente+"|"+voTmp.getCompanyCountry()+sCodigoPostalCliente;
        return sCadenaOriginal;
    }
    
    public static String getCadenaOriginalHeaderString(FacturacionVO voTmp,HashMap map,String formatoFecha,long seqFolioSAT) throws SQLException {
        String sCadenaOriginal="";
        String sDescuento=voTmp.getAmountDiscount();
        String sRFC=voTmp.getRfcCompany();
        String sRegimen=map.get(Constants.REGIMEN_FACTURA ).toString();
        String sMetodoDePago =  "|NO IDENTIFICADO";
        String sUbicacion=map.get(Constants.UBICACION_FACTURA).toString();
        /*String sRFCCliente=voTmp.getClnRfc();
        String sNombreCliente=voTmp.getClnName();
        String sCalleCliente=voTmp.getClnFiscStreet();
        String sNoExteriorCliente=voTmp.getClnFiscStreetNum();
        String sNoInteriorCliente=voTmp.getClnFiscIntNum();
        String sColoniaCliente=voTmp.getClnFiscResidZone();
        String sMunicipioCliente=voTmp.getClnFiscCity();
        String sEstadoCliente=voTmp.getClnFiscState();
        String sCodigoPostalCliente=voTmp.getClnFiscZipCode();*/
        
        String sRFCCliente=getCadVar(voTmp.getClnRfc());
        String sNombreCliente=getCadVar(voTmp.getClnName());
         String sCalleCliente=getCadVar(voTmp.getClnFiscStreet());
         String sNoExteriorCliente=getCadVar(voTmp.getClnFiscStreetNum());
         String sNoInteriorCliente=getCadVar(voTmp.getClnFiscIntNum());
         String sColoniaCliente=getCadVar(voTmp.getClnFiscResidZone());
         String sMunicipioCliente=getCadVar(voTmp.getClnFiscCity());
         String sEstadoCliente=getCadVar(voTmp.getClnFiscState());
         String sCodigoPostalCliente=getCadVar(voTmp.getClnFiscZipCode());
        if(sDescuento!=null)
            sDescuento="|"+sDescuento;
        else
            sDescuento="";
        if(sRegimen!=null)
            sRegimen="|"+sRegimen;
        else
            sRegimen="";
        if(sUbicacion!=null)
            sUbicacion="|"+sUbicacion;
        else
            sUbicacion="";
        if(sRFC!=null)
            sRFC="|"+sRFC;
        else
            sRFC="";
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
        sCadenaOriginal+="||3.2|"+formatoFecha+
        "|egreso"+
        "|PAGO EN UNA SOLA EXHIBICION"+"|"+voTmp.getSubtotal()+sDescuento+"|"+voTmp.getTotal()+
        sMetodoDePago+sUbicacion+
        "|"+voTmp.getRfcCompany()+
        "|"+voTmp.getNombreEmpresa()+"|"+voTmp.getCompanyStreet()+
        "|"+voTmp.getCompanyExtNumber()+"|"+voTmp.getCompanyRezidZone()+
        "|"+voTmp.getCompanyCity()+"|"+voTmp.getCompanyState()+
        "|"+voTmp.getCompanyCountry()+"|"+voTmp.getCompanyCp2()+
        sRegimen+
        sRFCCliente+sNombreCliente+sCalleCliente+sNoExteriorCliente+sNoInteriorCliente+sColoniaCliente+
        sMunicipioCliente+sEstadoCliente+"|"+voTmp.getCompanyCountry()+sCodigoPostalCliente;
        return sCadenaOriginal;
    }
    
    public static String getCadenaOriginalBodyString(List lBody) throws SQLException {
        String sCadenaOriginal="";
        for(int i=0;i<lBody.size();i++){
            FacturacionVO voTmp = (FacturacionVO)lBody.get(i);
            sCadenaOriginal+= "|"+voTmp.getMovQuantity()+"|"+"NO APLICA|"+getCadVar(voTmp.getConDescription())+"|"+voTmp.getMovPrice()+"|"+voTmp.getMovSubTotal();
        }
        return sCadenaOriginal;
    }
    
    public static String getCadenaOriginalImpuestosString(List lPercentTaxes) throws SQLException {
        String sCadenaOriginal="";
        double dIVA = 0.0;//total de impuestos
        double Tasa =0.0;
        String PercTaxes = "";
        double acumula = 0.0;
        double subtotal = 0.0;
        String sIVA = "";
        for(Iterator it = lPercentTaxes.iterator(); it.hasNext();){
                    FacturacionVO voTmpTaxes = new FacturacionVO();
                    voTmpTaxes = (FacturacionVO)it.next();
                    if(voTmpTaxes.getTaxes()!=null && !"".equals(voTmpTaxes.getTaxes())){
                        dIVA += Double.parseDouble(voTmpTaxes.getTaxes());
                        if(voTmpTaxes.getPercTaxes()!=null && !"".equals(voTmpTaxes.getPercTaxes())){
                            acumula =acumula + Double.parseDouble(voTmpTaxes.getTaxes());
                            Tasa = Double.parseDouble(voTmpTaxes.getPercTaxes());
                            Tasa = Tasa/100;
                            //if(Tasa > 0 && Double.parseDouble(voTmpTaxes.getTaxes()) > 0){
                            if(Tasa > 0){
                            PercTaxes = Constants.TASA_FORMAT_SAT.format(Tasa); 
                                acumula =acumula + Double.parseDouble(voTmpTaxes.getTaxes());
                                subtotal += Double.parseDouble( voTmpTaxes.getSubtotal() );
                            }
                        }else{
                            Tasa = Double.parseDouble(Constants.TasaImp);
                            Tasa = Tasa/100;
                            if(Tasa > 0 && Double.parseDouble(voTmpTaxes.getTaxes()) > 0){
                            PercTaxes = Constants.TASA_FORMAT_SAT.format(Tasa);
                                subtotal += Double.parseDouble( voTmpTaxes.getSubtotal() );
                            }
                        }  
        }
                    
                    
        }
        sIVA = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(acumula));
        String sSubtotal = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(subtotal));
        
        if( acumula > 0){
            if(PercTaxes!=null && !"".equals(PercTaxes)){
                 sCadenaOriginal+= "|"+sSubtotal+"|"+Constants.Impuesto+"|"+Constants.TipoFactor+"|"+PercTaxes+"|"+sIVA; 
            }
            // dIVA=((Math.rint(dIVA * 100)) / 100);
        sCadenaOriginal+="|"+sIVA+"||";
        } else {
            sCadenaOriginal+="||";
        }
        
        return sCadenaOriginal;
    }
    public static String getCadenaOriginalRelacionadosString(String lUUID) throws SQLException {
        String sCadenaOriginal="";
        //for(int i=0;i<lUUID.size();i++){
        //    FacturacionVO voTmp = (FacturacionVO)lUUID.get(i);
            sCadenaOriginal+= "|"+Constants.TipoRelacion+"|"+lUUID;
        //}
        
        return sCadenaOriginal;
    }
    
    private static final String SQL_XML_INVOICE_PROCESS_DISCOUNTS  = "BEGIN EXECUTE_XML_INVOICE_SUBSEC(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);END;";
    
    public static String executeXmlInvoiceProcess( long cNoteId, String xmlHeader1,
                                                    String xmlHeader2, String xmlBody,
                                                    String xmlFooter, String originalString,
                                                    String encryptedString, long lNumberProcess,
                                                    Connection con, long folId, long accId, long seqFolioSAT,
                                                    HashMap hmParamGen, long serieId
                                                  )throws SQLException {
        String sRes="";
        try {   
                OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_INVOICE_PROCESS_DISCOUNTS);
                cs.setLong(1,0);
                cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ) );
                cs.setString(3,xmlHeader1);
                cs.setString(4,xmlHeader2);
                cs.setString(5,xmlBody);
                cs.setString(6,xmlFooter);
                cs.setString(7,originalString);
                cs.setString(8,encryptedString);
                cs.setLong(9,folId);
                cs.setLong(10,lNumberProcess);
                cs.setLong(11,accId);
                cs.setString(12,"");
                cs.setLong(13,cNoteId);
                cs.setLong(14,seqFolioSAT);
                cs.setLong(15,serieId);
                cs.registerOutParameter(16, OracleTypes.VARCHAR, "P_RES");
                cs.execute();
                sRes = cs.getString(16);
                cs.close();
            }catch (SQLException e) {
                  throw e;
            }
        return sRes;   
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
    
/////////////////////////////////
     public static HashMap generateCFDI40(HisDiscountsDO doTmp,String tipo, long lNumberProcess, Date dNow, String user, Connection con,HisDiscountsDO doHDISC, List lMovId, 
                                           List lMovAmount, 
                                           String isTotalDiscount, 
                                           String TipoM, long creditNoteSeq) throws SQLException, SCAException, FileNotFoundException, Exception {
        log.info( TipoM );
        String formatoFecha = GeneracionFacturacionMngr.getFormatoFecha();
        String[] res= new String[2];
        HashMap hmRet = new HashMap();
        HashMap hmTimbrado=new HashMap();
        List lXML=new ArrayList();
        //String insys_id = "";
        //Extraemos la secuencia del folio para el SAT
        
        //insys_id = getCveUb(doTmp.getFolId());
        List lSeries = GeneracionFacturacionMngr.getFoliosFEIN_ID(tipo, String.valueOf( doTmp.getAccId() ), String.valueOf( doTmp.getFolId() ) );
        int lIndex = 0;
        //HashMap hmTmp = GeneracionFacturacionMngr.getSeqFolioSAT(lSeries, lIndex, dNow, null);
        //long seqFolioSAT = ((Long)hmTmp.get("serieId")).longValue();
        //lIndex = ((Integer)hmTmp.get("serieIndex")).intValue();
        long seqFolioSAT = doTmp.getCNoteId();
        //Obtiene los parametros generales de la empresa
        HashMap hmParamGen = (HashMap)GeneracionFacturacionMngr.getParametrosGeneracionFactura(tipo, String.valueOf( doTmp.getAccId() ), String.valueOf( doTmp.getFolId() ), null).get(0);
        InvoiceSystemDO doInSys = (InvoiceSystemDO) InvoiceSystemDO.buildFromDO( (HashMap)hmParamGen ) ;
        CfdiConfServiceDO doWSService = null;
        if(!hmParamGen.isEmpty())
            doWSService = (CfdiConfServiceDO)CfdiConfServiceDO.buildFromDO(hmParamGen);
        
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
        //String errorTimbrado = "";
        String cadenaMovsId = "";
        String CSV = "";
        String cadenaMovsAlt = "";
        boolean bPar = false;
        try{
            FacturacionVO voHeaderFooter = new FacturacionVO();
            List lBody = new ArrayList();
            List lUUID = new ArrayList();
            List lUUIDR = new ArrayList();
            List lMovsToUUID = new ArrayList();
            List lPercentTaxes = new ArrayList();
           
            log.info("\n-- SE COMIENZA A FORMATEAR EL XML --");
            voHeaderFooter = (FacturacionVO)getDatosHeaderFooterFE(doTmp.getCNoteId(),doTmp.getHdiscId(),doTmp.getAccId(),doTmp.getFolId(),con).get(0);
            //Copia los datos de facturacion de la empresa
            CfdSeriesFoliosDO doSerie = (CfdSeriesFoliosDO)lSeries.get( lIndex );
            voHeaderFooter.setSerieName( doSerie.getSerieName()+"_CN" );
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
            String cerString = GenerateDigitalSeal.getCertificado( doSerie.getCertPath() );
            //String PercTaxes = voHeaderFooter.getPercTaxes();
            List lMovsToDisc = new ArrayList();
            boolean isValid = false;
            MovementsDO doTmpMov = new MovementsDO();
            if ("cuenta".equals(tipo)){
                lMovsToDisc = findMovementsFromMovs(doHDISC.getAccId(), tipo, 0, doHDISC.getHdiscId(), con);
                lUUID = getUUIDCFDI(doTmp.getHdiscId(),tipo,con);
                //Verificamos si el UUID viene vacio para buscar si fue un movimiento dividido
                lUUIDR = getUUIDCFDIPar(doTmp.getHdiscId(),tipo,con);
                if(!lUUIDR.isEmpty()){
                //Recorremos la lista de movimientos divididos y comparamos los que su UUID aun no esta
                    for (int lu=0;lu<lUUIDR.size();lu++) {
                       bPar = false;
                       FacturacionVO voTmp = (FacturacionVO)lUUIDR.get(lu);
                            for (int l=0;l<lUUID.size();l++) {
                                FacturacionVO voTmpR = (FacturacionVO)lUUID.get(l);
                                if(voTmp.getUUID().equals(voTmpR.getUUID())) {
                                    bPar = true;
                                    break;
                                }    
                            } 
                            if(!bPar)
                                lUUID.add(lUUID.size(),voTmp);
                    }   
                }
            }
            else if ("folio".equals(tipo)){
                lMovsToDisc = findMovementsFromMovs(doHDISC.getFolId(), tipo, 0, doHDISC.getHdiscId(), con);
                lUUID = getUUIDCFDI(doTmp.getHdiscId(),tipo,con);
            }
            
            double TotalTmp = 0.00;
            double TotalTax = 0.00;
            double SubTotal = 0.00;
            //String Total = "";
            
            //Obtiene los datos necesarios del body
            //Iteración para generar un comprobante (Nota de crédito) por cada UUID.
            if (lUUID.isEmpty() ){
                //En caso de que no vaya a generar Notas de Crédito, se retorna objeto
                hmRet.put("timbrados", new Long(0L));
                hmRet.put("listaXML", new ArrayList());
            }
            else {
                
                 for (int lu=0;lu<lUUID.size();lu++) {
                    FacturacionVO voTmp = (FacturacionVO)lUUID.get(lu);
                    long cNumber = lu+1;

                    String sSeqFolioSAT = seqFolioSAT+"NC"+cNumber;
                    //long lSeqFolioSat = (new Double(sSeqFolioSAT)).longValue();
                    
                    cadenaMovsId = "";
                    //recupera lo movimientos por UUID 
                    lMovsToUUID = getMOVS_X_UUIDCFDI(doTmp.getHdiscId(),tipo,voTmp.getUUID(),con);
                     
                    //Agregamos la lista de movimientos por UUID los que fueron divididos
                     for (int j=0;j<lUUIDR.size();j++) {
                         FacturacionVO voTmpR = (FacturacionVO)lUUIDR.get(j);
                         if(voTmp.getUUID().equals(voTmpR.getUUID())) {
                             lMovsToUUID.add(lMovsToUUID.size(),voTmpR) ;
                         }    
                    } 
                
                    for(int lm=0;lm<lMovsToUUID.size();lm++){
                        FacturacionVO voTmpmovs = (FacturacionVO)lMovsToUUID.get(lm);
                        cadenaMovsId += voTmpmovs.getMovId()+ ",";
                    } 
                    /*Realiza la lógica para insertar los descuentos en los movimientos, por cuenta o por folio y actualiza HisDiscounts.*/
                    boolean aplicaDescuento = true;
                    for (Iterator it = lMovsToDisc.iterator(); it.hasNext(); ) {
                        doTmpMov = (MovementsDO)it.next();
                        isValid = false;
                        for (int i=0; i<lMovsToUUID.size(); i++){
                            FacturacionVO voUUIDTmp = (FacturacionVO)lMovsToUUID.get(i);
                            if(doTmpMov.getMovId() == voUUIDTmp.getMovId()){
                                isValid = true;
                                break;
                            }
                        }
                        //Si no encontro el valor en la lista de UUIDS
                        if(!isValid){
                            //Se salta al siguiente valor
                            continue;
                        }
                        
                        for (Iterator i = lMovId.iterator(), i2 = 
                             lMovAmount.iterator(); i.hasNext(); ) {
                            long LMovId = Long.parseLong((String)i.next());
                            double amount = ((Double)i2.next()).doubleValue();
                            if (doTmpMov.getMovId() == LMovId) {
                                MovementsDO doRow = new MovementsDO();
                                MovementsDO doFilter = new MovementsDO();
                                doFilter.setMovId(doTmpMov.getMovId());
                                doRow.setHdiscId(doHDISC.getHdiscId());
                                doRow.setCNoteId(creditNoteSeq);
                                doRow.setLastUpdateDateTime(dNow);
                                doRow.setLastUpdateUser(doHDISC.getCreatedUser());
                                
                                //Se recalculan los ivas y el total
                                doCalculationsMovs(amount, doRow, doTmpMov);
                                MovementsDAO.update(doRow, doFilter, con);
                                if (doRow.getMovsId() != 
                                    Constants.STATUS_SALDADO_DESCUENTO)
                                    aplicaDescuento = false;
                            }
                        }
                    }
                    if (!cadenaMovsAlt.equals("")) {
                        cadenaMovsId += doTmpMov.getMovId()+ ",";  
                    }
                    
                    
                    //if (aplicaDescuento) { es para saber si todos los movimientos estan saldados con descuento
                    if ("true".equals(isTotalDiscount) || aplicaDescuento) {
                        HisDiscountsDO doRowHDISC = new HisDiscountsDO();
                        doRowHDISC.setHdiscStatus(Constants.STATUS_DESCUENTO_APLICADO);
                        HisDiscountsDO doFilterHDISC = new HisDiscountsDO();
                        doFilterHDISC.setHdiscId(doHDISC.getHdiscId());
                        HisDiscountsDAO.update(doRowHDISC, doFilterHDISC, con);
                    }
                    lNumberProcess = GeneracionFacturacionMngr.getProcessInvoice(con);
                    log.debug("-------------------COMIENZA FACTURACION ELECTRONICA---------------------");
                    //se ejecuta commit para actualizar movimientos y continua con el proceso.
                    //con.commit();
                    
                    //Ajustar llamados para agregar join a tabla "temporal"  con movimientos
                    CSV = cadenaMovsId.substring(0, cadenaMovsId.length() - 1 );
                    lPercentTaxes = getTaxesXPerc(doTmp.getHdiscId(),doTmp.getAccId(),doTmp.getFolId(),CSV,con);        
                    lBody = getDatosBody(doTmp.getHdiscId(),doTmp.getAccId(),CSV,con);
                    
                    TotalTax = 0.00;
                    SubTotal = 0.00;
                    TotalTmp = 0.00;
                    String sTotal  = "";
                    String sSubTotal = "";
                    //Iteración para sacar el Total Final = SubTotal + Impuestos y se envia como parámetro.   
                    for(Iterator it = lPercentTaxes.iterator(); it.hasNext();){
                        FacturacionVO voTmpTotal = new FacturacionVO();
                        voTmpTotal = (FacturacionVO)it.next();
                        TotalTax += Double.parseDouble(voTmpTotal.getTaxes());
                        SubTotal += Double.parseDouble(voTmpTotal.getSubtotal());
                        TotalTmp = TotalTax + SubTotal;
                        sTotal = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(TotalTmp));
                        sSubTotal = String.valueOf(Constants.TASA_FORMAT_SAT_TAX.format(SubTotal));
                    }
                    //Funciones para armar el XML Comprobante 
                    xmlComprobante1 = CFDI40Mngr.getXMLComprobanteNode(voHeaderFooter,formatoFecha,sSeqFolioSAT, cerString);
                    xmlComprobante2 = getXMLComprobante2Node(voHeaderFooter,lPercentTaxes,hmParamGen, "E",sSubTotal,sTotal);
                    xmlRelacionados = getXMLRelacionadosNode(voTmp.getUUID());
                    xmlEmisor = CFDI40Mngr.getXMLEmisorNode(hmParamGen);
                    xmlReceptor = CFDI40Mngr.getXMLReceptorNode(voHeaderFooter,hmParamGen);
                    xmlConceptos= CFDI40Mngr.getXMLConceptosNode(lBody);
                    xmlImpuestos = getXMLImpuestosNode(lPercentTaxes);
                    cadenaComprobante = getCadenaOriginalComprobanteString(voHeaderFooter,lPercentTaxes,formatoFecha,hmParamGen,"E",String.valueOf(sSeqFolioSAT),sSubTotal,sTotal);
                    cadenaRelacionados = getCadenaOriginalRelacionadosString(voTmp.getUUID());
                    cadenaEmisor = CFDI40Mngr.getCadenaOriginalEmisorString(hmParamGen);
                    cadenaReceptor = CFDI40Mngr.getCadenaOriginalReceptorString(voHeaderFooter, hmParamGen);
                    cadenaConceptos = CFDI40Mngr.getCadenaOriginalConceptosString(lBody);
                    cadenaImpuestos = getCadenaOriginalImpuestosString(lPercentTaxes);
                    cadenaOriginal = cadenaComprobante+cadenaRelacionados+cadenaEmisor+cadenaReceptor+cadenaConceptos+cadenaImpuestos;
                    log.info("Cadena Original: " + cadenaOriginal);
                    log.info("\n-- SE OBTIENE EL SELLO DIGITAL --");
                    sDigitalSeal = GenerateDigitalSeal.EncodeMD5RSA(cadenaOriginal, doSerie.getPasswordKey(), doSerie.getKeyPath(), hmParamGen);
                    
                    long loAccId = 0L;
                    long loFolId = 0L;
                    
                    if( doTmp.getAccId() > 0)
                        loAccId = doTmp.getAccId();
                    else
                        loFolId = doTmp.getFolId();
                    
                    //Guarda Xml y datos de facturación de la factura que se consultan en el JAR TimbrarCFDI.jar para realizar el timbrado.
                    CFDI40Mngr.SaveXmlInvoice(loAccId, null, loFolId, voHeaderFooter.getSerieName()+sSeqFolioSAT,xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlRelacionados+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, cadenaOriginal, doWSService.getInsysId(),user, dNow, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer(), con);
                                        
                    //hmTimbrado = CFDI33Mngr.timbrarCFDI(xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlRelacionados+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, voHeaderFooter.getSerieName()+sSeqFolioSAT, doWSService.getUserService(), doWSService.getPasswordService(), doWSService.getUrlWebservice(), doWSService.getUriServer());
                    hmTimbrado = CFDI40Mngr.timbrarCFDI(xmlComprobante1+sDigitalSeal+xmlComprobante2+xmlRelacionados+xmlEmisor+xmlReceptor+xmlConceptos+xmlImpuestos, voHeaderFooter.getSerieName()+sSeqFolioSAT,doWSService.getInsysId());
                    
                    if(hmTimbrado.get("XML")!=null){
                        xml=(String)hmTimbrado.get("XML");
                    }
                    if(xml == null || !xml.startsWith("<?xml version=")){
                        hmRet.put("timbrados", new Long(-1));
                        hmRet.put("error",xml);
                        hmRet.put("xmlID",voHeaderFooter.getSerieName()+sSeqFolioSAT);
                        hmRet.put("InsysID",new Long(doWSService.getInsysId()));
                        hmRet.put("lNumberProcess", String.valueOf(lNumberProcess)  );
                        return hmRet;
                    } else {
                        hmRet.put("timbrados", new Long(1));
                    }
                    
                    //Eliminamos registro de SAVE_XML_INVOICE después del timbrado.
                    SaveXmlInvoiceDO doDel = new SaveXmlInvoiceDO();
                    doDel.setXmlId(voHeaderFooter.getSerieName()+sSeqFolioSAT);
                    doDel.setInsysId(doWSService.getInsysId());
                    SaveXmlInvoiceDAO.delete(doDel, con);
                    
                    //Obtener el UUID de timbre y éste sera el UUID MAIN
                    String MainUUID = hmTimbrado.get("UUID").toString();
                    
                    //Inserción en tabla de UUID Relacionados.
                    RelationShipUuidDO doRUUID = null;
                    doRUUID = new RelationShipUuidDO();
                    doRUUID.setMainUUID(MainUUID);
                    doRUUID.setTypeMainUUID("E");
                    doRUUID.setTypeRelatedUUID("I");
                    doRUUID.setRelatedUUID(voTmp.getUUID());
                    doRUUID.setTypeRelation("01");
                    doRUUID.setCancelledFlag(0);
                    doRUUID.setCreatedUser(user);
                    doRUUID.setCreatedDatetime(dNow);
                    doRUUID.setLastUpUser(user);
                    doRUUID.setLastUpDatetime(dNow);
                    doRUUID.setcNoteId(String.valueOf(doTmp.getCNoteId()));
                    doRUUID.setInvoiceId("");
                    RelationShipUUIDDAO.insert(doRUUID, con);
                     
                    for(int lm=0;lm<lMovsToUUID.size();lm++){
                        FacturacionVO voTmpmovs = (FacturacionVO)lMovsToUUID.get(lm);
                        //Guarda movimientos por cada UUID --> CFDI_MOV_ID_X_UUID
                        MovIdXUuIdDO doRowMxU = new MovIdXUuIdDO();
                        doRowMxU.setMovId(voTmpmovs.getMovId());
                        doRowMxU.setUUID(MainUUID);
                        doRowMxU.setCreatedDatetime(dNow);
                        doRowMxU.setCreatedUser(user);
                        doRowMxU.setLastUpDatetime(dNow);
                        doRowMxU.setLastUpUser(user); 
                        MovIdXUuIdDAO.insert(doRowMxU, con);
                    }
                     
                    
                    hmTimbrado.put("LUGAR_EMISION", hmParamGen.get(Constants.UBICACION_FACTURA ).toString());
                    hmTimbrado.put("FECHAHORA_EMISION", formatoFecha);
                    String sMontoTotal = Constants.CURRENCY_FORMAT_SAT.format(Double.parseDouble(sTotal));
                    //String sMetodoDePago = CFDI2013Mngr.getMetodoPago(voHeFo);
                    String sMetodoDePago = Constants.MetodoPago;
                    String sFormaPago = Constants.FORMA_PAGO_POR_DEFINIR;
                    res=CFDI40Mngr.executeXmlInvoiceProcessCCNoteCFDI40(doTmp.getCNoteId(),
                                                                               hmTimbrado,
                                                                               cadenaOriginal,
                                                                               sDigitalSeal,
                                                                               doTmp.getFolId(),
                                                                               doTmp.getAccId(),
                                                                               lNumberProcess,
                                                                               con,
                                                                               sSeqFolioSAT,
                                                                               doSerie.getSerieTransactionId(),
                                                                               hmParamGen,
                                                                               sMontoTotal,
                                                                               sMetodoDePago,sFormaPago,"E");
                    
                    if (!"1".equals(res[0]))
                        throw new SQLException(res[0]);
                    log.debug("debug: "+res[1]);
                    con.commit();
                    lXML.add(new XML(res[1],xml));
                    hmRet.put("listaXML",lXML);
                    hmRet.put("true","hdisc");
                }
            }
        }
        catch(Exception e){
            hmRet.put("error",e.getMessage());
            throw new Exception(e);
        }
        finally{
            return hmRet;
        }
     }
         
                
     private static final String SQL_XML_INVOICE_PROCESS_DISCOUNTS_CFDI2013  = "BEGIN EXECUTE_XML_SUBSEC_CFDI2013(?,?,?,?,?,?,?,?,?,?);END;";
     
     public static String executeXmlInvoiceProcessCFDI2013( long cNoteId, String xml, String originalString,
                                                     String encryptedString, long lNumberProcess,
                                                     Connection con, long folId, long accId, long seqFolioSAT,
                                                     HashMap hmParamGen, long serieId
                                                   )throws SQLException {
         String sRes="";
         try {   
                 OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_XML_INVOICE_PROCESS_DISCOUNTS_CFDI2013);
                 Clob clobXml = null;
                 clobXml = new SerialClob(xml.toCharArray());
                 cs.setLong(1,0);
                 cs.setString(2, (String)hmParamGen.get( Constants.NOMBRE_EMPRESA ) );
                 cs.setString(3,xml);
                 cs.setString(4,originalString);
                 cs.setString(5,encryptedString);
                 cs.setLong(6,folId);
                 cs.setLong(7,lNumberProcess);
                 cs.setLong(8,accId);
                 cs.setString(9,"");
                 cs.setLong(10,cNoteId);
                 cs.setLong(11,seqFolioSAT);
                 cs.setLong(12,serieId);
                 //cs.registerOutParameter(13, OracleTypes.VARCHAR, "P_RES");
                 cs.registerOutParameter(13, OracleTypes.VARCHAR);
                 cs.execute();
                 sRes = cs.getString(13);
                 cs.close();
             }catch (SQLException e) {
                   throw e;
             }
         return sRes;   
     }
/////////////////////////////////

    private static final String GET_ORGANIZACION_NAME = 
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static String getOrganizacionName() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.NOMBRE_EMPRESA));
        List lTmp = 
            DataAccessObject.select(GET_ORGANIZACION_NAME, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }

    /*
     * Función que lleva a cabo la lógica de saldar un Movimiento
     * Según la cantidad que trae disponible un pago, checa si es posible saldar un Movimieto; si lo cubre totalmente
     * el Movimiento queda en status de PAGADO con y la cantidad pagada será igual a la del total del Movimiento, el
     * Pago debe incrementar su cantidad disponible por el total del Movimiento; si no se cubre totalmente el Movimiento
     * el status queda PARCIALMENTE PAGADO y la cantidad pagada será igual a la disponible en el PAGO, despues el PAGO
     * ya no tendra cantidad disponible, su MONTO será igual al MONTO APLICADO.
     *
     * Se genera un Detalle de Pago que une un Pago con un Movimiento, denotando la cantidad ingresada en la operación.
     *
     * @param amount datos del Pago que esta siendo procesado.
     * @param doMov datos del Movimiento que esta siendo procesado.
     *
    private static double doCalculations(double amount, MovementsDO doMov) {
        double total =
            doMov.getMovSubtotal() + doMov.getMovAmountTax1() + doMov.getMovAmountTax2() + doMov.getMovAmountTax3() -
            doMov.getMovAmountDiscount() - doMov.getMovSubsidyAmount();
        double saldoMov = total - doMov.getMovAmountPaid();
        //Si Cubre todo le Movimiento entra a poenrle estatus de PAGADO
        if ((((double)Math.round((amount) * 100)) / 100) >= (((double)Math.round((saldoMov) * 100)) / 100)) {
            amount -= ((((double)Math.round((saldoMov) * 100)) / 100));
            doMov.setMovAmountDiscount(total);
            doMov.setMovsId(Constants.STATUS_SALDADO_DESCUENTO);
        } else {
            doMov.setMovAmountDiscount(amount);
            doMov.setMovsId(Constants.STATUS_PAGADO_PARCIALMENTE);
            amount = 0;
        }
        double subtotal =
            doMov.getMovSubtotal() - doMov.getMovAmountPaid() - doMov.getMovSubsidyAmount() - doMov.getMovAmountDiscount();
        doMov.setMovAmountTax1(MovementsMngr.getPercentAmount(subtotal, doMov.getMovPercentTax1()));
        doMov.setMovAmountTax2(MovementsMngr.getPercentAmount(subtotal, doMov.getMovPercentTax2()));
        doMov.setMovAmountTax3(MovementsMngr.getPercentAmount(subtotal, doMov.getMovPercentTax3()));
        return amount;
    }*/

    /**
     * Función que lleva a cabo la lógica de recalcular los ivas y el total de un movimiento, además de aplicar la
     * cantidad descuento al movimiento.
     * 
     * @param amount    cantidad de Descuento a aplicar
     * @param doMov     Objeto que contiene el movimiento a ser procesado
     * @param doTmp     Objeto que contiene el movimiento original que será procesado
     */
    private static void doCalculationsMovs(double amount, MovementsDO doMov, 
                                           MovementsDO doTmp) {
        doMov.setMovAmountDiscount(amount);
        double subtotal = 
            doTmp.getMovSubtotal() - doTmp.getMovSubsidyAmount() - 
            doMov.getMovAmountDiscount();
        doMov.setMovAmountTax1(MovementsMngr.getPercentAmount(subtotal, 
                                                              doTmp.getMovPercentTax1()));
        doMov.setMovAmountTax2(MovementsMngr.getPercentAmount(subtotal, 
                                                              doTmp.getMovPercentTax2()));
        doMov.setMovAmountTax3(MovementsMngr.getPercentAmount(subtotal, 
                                                              doTmp.getMovPercentTax3()));
        double total = 
            doTmp.getMovSubtotal() + doMov.getMovAmountTax1() + doMov.getMovAmountTax2() + 
            doMov.getMovAmountTax3() - doMov.getMovAmountDiscount() - 
            doTmp.getMovSubsidyAmount();
        doMov.setMovTotal(total);
        double saldoMov = 
            doTmp.getMovSubtotal() + doMov.getMovAmountTax1() + doMov.getMovAmountTax2() + 
            doMov.getMovAmountTax3() - doTmp.getMovSubsidyAmount() - 
            doMov.getMovAmountPaid();
        //Si Cubre todo el Movimiento entra a ponerle estatus de PAGADO
        if ((((double)Math.round((amount) * 100)) / 100) >= 
            (((double)Math.round((saldoMov) * 100)) / 100)) {
            doMov.setMovsId(Constants.STATUS_SALDADO_DESCUENTO);
        } else {
            /* Se pone el estatus SALDO PENDIENTE cuando el descuento no cubre el saldo restante del movimiento.
             * Esto para tener un control al final del día; en caso de que se le halla realizado un pago, ya sea mínimo
             * o total, su estatus cambiaría a PAGADO PARCIALMENTE y así identificaríamos que el Descuento es válido y
             * no debe ser deshecho; en caso de que el estatus permanezca en SALDO PENDIENTE, identifica que no se
             * realizó ningún pago, y dicho descuento debe ser deshecho.
             */
            doMov.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
        }
    }

    /*
     * Función que busca los Movimientos de una cuenta con status SALDO PENDIENTE o PAGADO PARCIALMENTE.
     *
     *
     * @param cuenta número de cuenta que esta siendo procesada
     * @param congId
     * @param sistema número indicador del Sistema EMPRESA
     * @return regresa lista con los Movimientos encontrados
     * @throws SQLException lanza excepción en caso de error en la lógica
     *
    private static List findMovements(long cuenta, String congId, long sistema) throws SQLException {
        List lParams = new ArrayList();
        boolean bandRezago = false;
        String sSQL = QUERY_MOVIMIENTOS_SQL;
        lParams.add(new Long(cuenta)); //Cuenta
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE)); //Status Saldo Pendiente
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE)); //Status Pagado Parcialmente
        lParams.add(new Long(sistema)); //Status de Sistema de Aguas
        if (congId.startsWith("R")) {
            congId = congId.replaceFirst("R", "");
            bandRezago = true;
        }
        lParams.add(congId);
        sSQL += " AND CG.CONG_ID = ? AND M.MOV_APPLY_PERIOD <= ";
        if (bandRezago)
            sSQL += "TD.LAST_DUE_PERIOD ";
        else
            sSQL += "TD.CURRENT_DUE_PERIOD AND M.MOV_APPLY_PERIOD > TD.LAST_DUE_PERIOD ";
        sSQL += "ORDER BY M.MOV_APPLY_PERIOD ASC, CG.CONG_PRIORITY ASC";
        List lRet = new ArrayList();
        for (Iterator i = MovementsDAO.select(sSQL, lParams, null).iterator(); i.hasNext(); ) {
            lRet.add(MovementsDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }*/

     /**
          * Función que busca los Movimientos de una cuenta con status SALDO PENDIENTE o PAGADO PARCIALMENTE.
          * 
          * @param cuenta número de cuenta que esta siendo procesada
          * @return regresa lista con los Movimientos encontrados
          * @throws SQLException lanza excepción en caso de error en la lógica
          */
          public static List findMovementsFromMovs(long cuenta, 
                                                       String tipo, long Band, long lHdiscId, Connection con) throws SQLException {
                  List lParams = new ArrayList();
                  String sSQL = "";
                  String sSQL2 = "";
                  
                  //Bandera 1 Significa que debe buscar los movimientos pendientes (sin UUID)
                  //Bandera 0 Significa que debe buscar todos los movimientos
                  if(Band ==1){
                      sSQL2 = FILTROS_MOV_PENDIENTES_CUENTA_SQL;
                  }else{
                      sSQL2 = "";
                  }
                  if ("cuenta".equals(tipo))
                      sSQL = QUERY_MOVIMIENTOS_CUENTA_SQL + sSQL2;
                  else if ("folio".equals(tipo))
                      sSQL = QUERY_MOVIMIENTOS_FOLIO_SQL  + sSQL2;
                  lParams.add(new Long(cuenta)); //Cuenta
                  lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE)); //Status Saldo Pendiente
                  //Se omitió descontar un saldo Pagado Parcialmente
                  //lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE)); //Status Pagado Parcialmente
                  lParams.add(new Long(Constants.SISTEMA_EMPRESA)); //Status de Sistema de Aguas
                  
                  lParams.add(new Long(lHdiscId));
                  List lRet = new ArrayList();
                  for (Iterator i = 
                       MovementsDAO.select(sSQL, lParams, con, new ConnectorVO()).iterator(); 
                       i.hasNext(); ) {
                      lRet.add(MovementsDO.buildFromDO((HashMap)i.next()));
                  }
                  return lRet;
              }

    private static String GET_SECUENCE_HIS_DISCOUNTS = 
        "SELECT SEQ_HIS_DISCOUNTS.NEXTVAL FROM DUAL";

    /**
     * Toma el número siguiente de la SECUENCIA para el Historico de Descuento
     * 
     * @return regresa el numero siguiente de la secuencia
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    private static long getSecuenciaDescuento() throws SQLException {
        List lParams = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_SECUENCE_HIS_DISCOUNTS, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }

    /**
     * Query que busca los atributos que posee el usuario que dara el descuento
     */
    private static final String GET_USER_DISCOUNT = 
        "SELECT LD.LDISC_DESCRIPTION, LD.LDISC_PERMITTED_PERCENT, LD.LDISC_PERMITTED_AMOUNT, " + 
        "       LD.LDISC_MAXIMUM_PARTIAL, LD.LDISC_PERCENT_PARTIAL, LD.LDISC_MWD, LD.LDISC_ID " + 
        "FROM CAT_LEVELS_DISCOUNTS LD " + 
        "INNER JOIN CAT_LEVELS_DISCOUNTS_X_USERS LDU ON (LD.LDISC_ID = LDU.LDISC_ID ) " + 
        "WHERE LD.LDISC_STATUS = ? AND LDU.USER_ID = ? ";

    /**
     * Funcion que regresa los atributos del usuario que dara el descuento, ademas de calcular cual será la máxima
     * cantidad total que podrá descontar al cliente.
     * 
     * @param usuario       id de usuario a ser consultado
     * @param deuda         deuda de la cuenta
     * @return              regresa objeto con los atributos de usuario
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static CatLevelsDiscountsVO getLevelDiscount(String usuario, 
                                                        double deuda) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        lParams.add(usuario);
        CatLevelsDiscountsVO voTmp = new CatLevelsDiscountsVO();
        List lTmp = 
            DataAccessObject.select(GET_USER_DISCOUNT, lParams, null, new ConnectorVO());
        if (lTmp.size() < 1)
            return null;
        for (Iterator it = lTmp.iterator(); it.hasNext(); ) {
            voTmp = 
                    (CatLevelsDiscountsVO)CatLevelsDiscountsVO.buildFromDO((HashMap)it.next());
        }
        //lParams = new ArrayList();
        //lParams.add(cuenta);
        //double deuda = 
        //    ((Double)((HashMap)DataAccessObject.select(GET_DUE_ACCOUNT, lParams, null).get(0)).get("TOTAL_AMOUNT1_CURR_PERIOD")).doubleValue();
        double percentDisc = (deuda * voTmp.getLdiscPermittedPercent() / 100);
        if (percentDisc < voTmp.getLdiscPermittedAmount())
            voTmp.setMaxAmountDiscount(percentDisc);
        else
            voTmp.setMaxAmountDiscount(voTmp.getLdiscPermittedAmount());
        return voTmp;
    }

    /**
     * Query que valida la realizacion del descuento
     */
    private static final String DISCOUNT_VALIDATE = 
        "SELECT HD.HDISC_ID, HD.CREATED_DATETIME, ADD_MONTHS(HD.CREATED_DATETIME, ?) NEXT_DISCOUNT_DATE, " + 
        "       CREATED_USER, CU.LASTNAME1||' '||CU.LASTNAME2||' '||CU.NAME AS USER_NAME, " + 
        "       PL.PAYMENT_LOC_DESCRIPTION " + "FROM HIS_DISCOUNTS HD " + 
        "       INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID = HD.PAYMENT_LOC_ID) " + 
        "       INNER JOIN CAT_USERS CU ON (CU.USER_ID = HD.CREATED_USER) " + 
        "WHERE HD.CREATED_DATETIME > ADD_MONTHS(SYSDATE, -? ) AND (HD.HDISC_STATUS = ? OR HD.HDISC_STATUS = ? ) ";

    /**
     * Funcion que valida que se pueda realizar un descuento a la cuenta.
     * 
     * @param id                id (cuenta o folio) a ser procesado
     * @param tipo              tipo de deuda a buscar (cuenta o folio)
     * @param monthsWithoutDisc numero de meses sin descuento para validar si se da el descuento o no
     * @return                  regresa objeto con los atributos del ultimo descuento
     * @throws SQLException     lanza excepción en caso de error en la lógica
     */
    public static final HisDiscountsVO getLastDiscount(String id, String tipo, 
                                                       long monthsWithoutDisc) throws SQLException {
        HisDiscountsVO voTmp = null;
        List lParams = new ArrayList();
        lParams.add(new Long(monthsWithoutDisc));
        lParams.add(new Long(monthsWithoutDisc));
        lParams.add(Constants.APLICADO);
        lParams.add(Constants.POR_APLICAR);
        lParams.add(id);
        String sSQL = DISCOUNT_VALIDATE;
        if ("cuenta".equals(tipo))
            sSQL += "AND HD.ACC_ID = ? ";
        else if ("folio".equals(tipo))
            sSQL += "AND HD.FOL_ID = ? ";
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            voTmp = 
                    (HisDiscountsVO)HisDiscountsVO.buildFromDO((HashMap)it.next());
        }
        return voTmp;
    }


    /**
     * Query que obtiene el estado de cuenta
     */
    private static final String DESCUENTOS_EDO_CTA_SQL = 
        " SELECT M.ACC_ID, M.MOV_ID, DECODE(M.HDISC_ID,NULL,M.MOVS_ID,?) MOVS_ID, M.MOV_APPLY_PERIOD, CG.CONG_DESCRIPTION, " +
        "       C.CON_DESCRIPTION||DECODE(RAN.RAN_DESCRIPTION,NULL,NULL,' '||RAN.RAN_DESCRIPTION) CON_DESCRIPTION, " +
        "       CG.CONG_ID, C.CON_ID, NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0) PERCENT_TAXES, " + 
        "   (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) SUBTOTAL, " + 
        "   NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, " + 
        "   (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) + " + 
        "   NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL " + 
        " FROM       MOVEMENTS           M " + 
        " INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        " INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        " INNER JOIN ACCOUNTS            A  ON (M.ACC_ID = A.ACC_ID) " + 
        " INNER JOIN LOTS                L  ON (A.LOT_ID = L.LOT_ID) " + 
        " INNER JOIN CURRENT_PERIOD      CP ON (L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID) " + 
        " LEFT JOIN CAT_RANGES          RAN ON (RAN.RAN_ID = M.RAN_ID) " + 
        " WHERE " + " 1=1 " + " AND M.MOVS_ID IN (?,?) " + 
        " AND CG.CONG_SYSTEM = ? " + " AND M.ACC_ID = ? " + 
        " AND (C.CON_ID <> ? OR (SELECT DECODE(VALUE,1,1,0) FROM GENERAL_PARAMETERS WHERE NAME = ? )= 1) ";
    //" AND not existS (SELECT /*+ HASH_AJ */ 1 FROM HIS_DISCOUNTS HD2 where HD2.HDISC_ID=NVL(M.HDISC_ID,-1))";

    /**
     * Query que obtiene el estado de folio
     */
    private static final String DESCUENTOS_EDO_FOLIO_SQL =
        //"   AND not existS (SELECT /*+ HASH_AJ */ 1 FROM HIS_DISCOUNTS HD2 where HD2.HDISC_ID=NVL(M.HDISC_ID,-1)) " + 
        "SELECT M.FOL_ID, M.MOV_ID, DECODE(M.HDISC_ID,NULL,M.MOVS_ID,?) MOVS_ID, M.MOV_APPLY_PERIOD, CG.CONG_DESCRIPTION, " +
        "       C.CON_DESCRIPTION||DECODE(RAN.RAN_DESCRIPTION,NULL,NULL,' '||RAN.RAN_DESCRIPTION) CON_DESCRIPTION, " +
        "       CG.CONG_ID, C.CON_ID, NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0) PERCENT_TAXES, " + 
        "           (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) SUBTOTAL, " + 
        "           NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES, " + 
        "           (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) + " + 
        "           NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL " + 
        "FROM       MOVEMENTS           M " + 
        "INNER JOIN CAT_CONCEPTS        C  ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN FOLIOS              F  ON (M.FOL_ID = F.FOL_ID) " + 
        " LEFT JOIN CAT_RANGES          RAN ON (RAN.RAN_ID = M.RAN_ID) " + 
        "WHERE   1=1   AND M.MOVS_ID IN (?,?)   AND CG.CONG_SYSTEM = ?   AND M.FOL_ID = ? " + 
        "ORDER BY M.MOV_APPLY_PERIOD ASC, CG.CONG_PRESENTATION_ORDER";

    /**
     * Función que busca los detalles de Estado de una Cuenta o de un Folio
     * 
     * @param id            Id de cuenta a ser consultada
     * @param tipo          Tipo de descuento (cuenta o folio)
     * @return              Regresa lista con los diferentes conceptos que contiene el Edo de cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getDescuentosEstado(long id, 
                                           String tipo) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.SISTEMA_EMPRESA));
        lParams.add(new Long(id));
        String sSQL = "";
        if ("cuenta".equals(tipo)) {
            lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
            lParams.add(Constants.NAME_DESCONTAR_PARCIALIDAD);
            sSQL += 
                    DESCUENTOS_EDO_CTA_SQL + " AND M.MOV_APPLY_PERIOD >= CP.CCC_PERIOD ORDER BY M.MOV_APPLY_PERIOD ASC, CG.CONG_PRESENTATION_ORDER, M.CON_ID, CON_DESCRIPTION ";
        } else if ("folio".equals(tipo))
            sSQL += DESCUENTOS_EDO_FOLIO_SQL;
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(voTmp.getMovApplyPeriod()));
            lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * Función que busca el detalle de REZAGO del Edo de Cuenta de una cuenta
     * 
     * @param cuenta        Id de cuenta a ser consultada
     * @param lRet          lista con el rezago que contiene el Edo de cuenta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void addRezagoDetail(long cuenta, 
                                       List lRet) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.SISTEMA_EMPRESA));
        lParams.add(new Long(cuenta));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(Constants.NAME_DESCONTAR_PARCIALIDAD);
        String sSQL = 
            DESCUENTOS_EDO_CTA_SQL + " AND M.MOV_APPLY_PERIOD < CP.CCC_PERIOD ORDER BY M.MOV_APPLY_PERIOD ASC, CG.CONG_PRESENTATION_ORDER";
        boolean band = false;
        for (Iterator i = 
             DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            if (!band) {
                AclaracionEdoCtaVO voTmp = new AclaracionEdoCtaVO();
                voTmp.setSubtotal(0);
                voTmp.setTaxes(0);
                voTmp.setTotal(0);
                lRet.add(voTmp);
                band = true;
            }
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)i.next());
            voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(voTmp.getMovApplyPeriod()));
            lRet.add(voTmp);
        }
    }

    /**
     * Query que obtiene la deuda de una cuenta por grupos de conceptos
     */
    private static final String GET_GROUPS_DUE_ACCOUNT =
        //"   AND M.MOV_APPLY_PERIOD <= CP.CCC_PERIOD " + 
        //"   --AND NVL(HDISC_ID,-1)NOT IN(SELECT /*+ HASH_AJ */ HDISC_ID FROM HIS_DISCOUNTS) " + 
        "SELECT COUNT(M.ACC_ID) AS NUM_CONCEPTS, M.ACC_ID, CG.CONG_DESCRIPTION,CG.CONG_PRESENTATION_ORDER, CG.CONG_ID, " + 
        "       SUM((  NVL (M.MOV_SUBTOTAL, 0) - NVL (M.MOV_AMOUNT_DISCOUNT, 0) - NVL (M.MOV_SUBSIDY_AMOUNT, 0)) " + 
        "       - (  NVL (M.MOV_AMOUNT_PAID, 0) * 100 / (  100 + NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "       + NVL (M.MOV_PERCENT_TAX2, 0) + NVL (M.MOV_PERCENT_TAX3, 0)))) SUBTOTAL " + 
        "FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
        "   INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "   INNER JOIN ACCOUNTS A ON (M.ACC_ID = A.ACC_ID) " + 
        "   INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID) " + 
        "   INNER JOIN CURRENT_PERIOD CP ON ( L.SEC_ID = CP.SEC_ID AND L.SUB_ID = CP.SUB_ID ) " + 
        "WHERE 1 = 1 " + "   AND M.MOVS_ID IN (?) " + 
        "   AND CG.CONG_SYSTEM = ? " + "   AND M.ACC_ID = ? " + 
        "   AND (C.CON_ID <> ? OR (SELECT DECODE(VALUE,1,1,0) FROM GENERAL_PARAMETERS WHERE NAME = ? )= 1)" + 
        "   AND not existS (SELECT /*+ HASH_AJ */ 1 FROM HIS_DISCOUNTS HD2 where HD2.HDISC_ID=NVL(M.HDISC_ID,-1))" + 
        "GROUP BY M.ACC_ID, CG.CONG_DESCRIPTION, CG.CONG_ID, CG.CONG_PRESENTATION_ORDER " + 
        "ORDER BY  CG.CONG_PRESENTATION_ORDER";

    /**
     * Query que obtiene la deuda de un folio grupos de conceptos
     */
    private static final String GET_GROUPS_DUE_FOLIO =
        //"   --AND NVL(HDISC_ID,-1)NOT IN(SELECT /*+ HASH_AJ */ HDISC_ID FROM HIS_DISCOUNTS) " +
        "SELECT COUNT(M.FOL_ID) AS NUM_CONCEPTS, M.FOL_ID, CG.CONG_DESCRIPTION,CG.CONG_PRESENTATION_ORDER, CG.CONG_ID, " + 
        "       SUM((  NVL (M.MOV_SUBTOTAL, 0) - NVL (M.MOV_AMOUNT_DISCOUNT, 0) - NVL (M.MOV_SUBSIDY_AMOUNT, 0)) " + 
        "       - (  NVL (M.MOV_AMOUNT_PAID, 0) * 100 / (  100 + NVL (M.MOV_PERCENT_TAX1, 0) " + 
        "       + NVL (M.MOV_PERCENT_TAX2, 0) + NVL (M.MOV_PERCENT_TAX3, 0)))) SUBTOTAL " + 
        "FROM MOVEMENTS M INNER JOIN CAT_CONCEPTS C ON (C.CON_ID = M.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CG ON (CG.CONG_ID = C.CONG_ID) " + 
        "INNER JOIN FOLIOS A ON (M.FOL_ID = A.FOL_ID) " + 
        "WHERE 1 = 1    AND M.MOVS_ID IN (?)    AND CG.CONG_SYSTEM = ? " + 
        "   AND M.FOL_ID = ? " + 
        "   AND not existS (SELECT /*+ HASH_AJ */ 1 FROM HIS_DISCOUNTS HD2 where HD2.HDISC_ID=NVL(M.HDISC_ID,-1))" + 
        "GROUP BY M.FOL_ID, CG.CONG_DESCRIPTION, CG.CONG_ID, CG.CONG_PRESENTATION_ORDER " + 
        "ORDER BY  CG.CONG_PRESENTATION_ORDER";

    /**
     * Función que regresa la deuda de una cuenta o folios por grupos de conceptos
     * 
     * @param id            id (cuenta o folio) a ser consultado
     * @param tipo          tipo de deuda a buscar (cuenta o folio)
     * @return              regresa lista con los grupos de conceptos
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getGroupsDue(String id, 
                                    String tipo) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        //Se omitió descontar un saldo Pagado Parcialmente
        //lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.SISTEMA_EMPRESA));
        lParams.add(id);
        String sSQL = "";
        if ("cuenta".equals(tipo)) {
            lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
            lParams.add(Constants.NAME_DESCONTAR_PARCIALIDAD);
            sSQL += GET_GROUPS_DUE_ACCOUNT;
        } else if ("folio".equals(tipo))
            sSQL += GET_GROUPS_DUE_FOLIO;
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            lRet.add(voTmp);
        }
        return lRet;
    }

    /**
     * Query que valida si la cuenta esta en RETENCION
     */
    private static final String GET_IN_RETENTION = 
        "SELECT R.RETN_STATUS, R.CREATED_DATETIME, CU.LASTNAME1||' '||CU.LASTNAME2||''||CU.NAME USER_NAME, " + 
        "       PL.PAYMENT_LOC_DESCRIPTION, R.RETN_MOTIVE " + 
        "FROM RETENTION R " + 
        "INNER JOIN CAT_USERS CU ON(CU.USER_ID = R.USER_ID) " + 
        "INNER JOIN PAYMENT_LOCALIZATION PL ON (PL.PAYMENT_LOC_ID = R.PAYMENT_LOC_ID)" + 
        "WHERE ACC_ID = ? ";

    public static RetentionVO accountInRetention(String cuenta) throws SQLException {
        RetentionVO doReten = null;
        List lParams = new ArrayList();
        lParams.add(cuenta);
        for (Iterator it = 
             DataAccessObject.select(GET_IN_RETENTION, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            doReten = (RetentionVO)RetentionVO.buildFromDO((HashMap)it.next());
            if (!Constants.RETENIDA.equals(doReten.getRetnStatus()))
                doReten = null;
        }
        return doReten;
    }

    private static final String PENDING_DISCOUNTS_MOVS = 
        "SELECT MOV_ID, MOVS_ID,  MOV_AMOUNT_PAID, HDISC_ID, MOV_AMOUNT_DISCOUNT, MOV_AMOUNT_TAX1, MOV_PERCENT_TAX1, " + 
        "       MOV_AMOUNT_TAX2, MOV_PERCENT_TAX2, MOV_AMOUNT_TAX3, MOV_PERCENT_TAX3, MOV_TOTAL " + 
        "FROM MOVEMENTS " + 
        "WHERE HDISC_ID IN(SELECT HDISC_ID FROM HIS_DISCOUNTS WHERE HDISC_STATUS = ?) " + 
        "ORDER BY ACC_ID, FOL_ID";

    /**
     * Query que actualiza la cabecera de un descuento.
     * Cambia el estatus a APLICADO o CANCELADO POR SISTEMA según corresponda.
     * Se concatena en la función "undoDiscount()" su clausula WHERE.
     */
    private static final String UPDATE_HIS_DISC_STATUS = 
        "UPDATE HIS_DISCOUNTS SET HDISC_STATUS = ?, LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ?  WHERE HDISC_ID IN ";

    /**
     * Query que actualiza a los movimientos por un descuento CANCELADO POR SISTEMA.
     * Cambia el estatus a  PAGADO PARCIALMENTE o SALDO PENDIENTE según corresponda.
     * Quita el id de descuento y pone en 0 la cantidad de descuento, además de recalcular sus impuestos y total.
     * Se concatena en la función "undoDiscount()" su clausula WHERE.
     */
    private static final String UNDO_DISCOUNTS_MOVS = 
        "UPDATE MOVEMENTS SET HDISC_ID = NULL, MOV_AMOUNT_DISCOUNT = ?, MOVS_ID = DECODE( MOV_AMOUNT_PAID, 0, ?, ?), " + 
        "       LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ?, " + 
        "	MOV_AMOUNT_TAX1 =(MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX1/100), " + 
        "       MOV_AMOUNT_TAX2 =(MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX2/100), " + 
        "       MOV_AMOUNT_TAX3 =(MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX3/100), " + 
        "	MOV_TOTAL = MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT + " + 
        "       ((MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX1/100)) + " + 
        "       ((MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX2/100)) + " + 
        "       ((MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX3/100)) " + 
        "WHERE HDISC_ID IN ";

    /**
     * Query que actualiza a los movimientos por un descuento APLICADO.
     * Cambia el estatus a PAGADO, PAGADO PARCIALMENTE o SALDADO POR DESCUENTO según corresponda.
     * Se concatena en la función "undoDiscount()" su clausula WHERE.
     */
    private static final String FIX_DISCOUNTS_MOVS = 
        "UPDATE MOVEMENTS SET MOVS_ID = DECODE( MOVS_ID, ?, DECODE( MOV_AMOUNT_PAID, 0, ?, ?), MOVS_ID), " + 
        "       LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ? WHERE HDISC_ID IN ";

    public static void undoDiscount() throws SQLException {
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
            //FIXME Validar los parámetros del Query para encontrar los descuentos a deshacer, validar Query.
            lParams.add(Constants.POR_APLICAR);
            List lUndoIds = new ArrayList();
            List lDoIds = new ArrayList();
            List lIds = new ArrayList();
            //List lMovs = new ArrayList();
            //Se obtienen todos los Movimientos con Descuento por Aplicar y los Ids de los que fueron pagados
            for (Iterator it = 
                 DataAccessObject.select(PENDING_DISCOUNTS_MOVS, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                MovementsDO doMov = 
                    (MovementsDO)MovementsDO.buildFromDO((HashMap)it.next());
                //lMovs.add(doMov);
                addToList(lIds, doMov.getHdiscId());
                /*
                * En caso de que un movimiento tenga estatus PARCIALMENTE PAGADO, se obtiene su HDISC_ID pues significa
                * que se ha realizado un pago(no importa que sea parcial), entonces todos los movimientos restantes
                * asociados al mismo ID de descuento, seran validos.
                */
                if (doMov.getMovsId() == 
                    Constants.STATUS_PAGADO_PARCIALMENTE || 
                    doMov.getMovsId() == Constants.STATUS_PAGADO || 
                    doMov.getMovsId() == 
                    Constants.STATUS_MONTO_CANCELADO_PARCIALIDAD) {
                    addToList(lDoIds, doMov.getHdiscId());
                }
            }
            //Se obtienen los Ids de los que no fueron pagados
            for (Iterator i = lIds.iterator(); i.hasNext(); ) {
                long idTmp = Long.parseLong(String.valueOf(i.next()));
                boolean band = true;
                for (Iterator j = lDoIds.iterator(); j.hasNext() && band; ) {
                    if (idTmp == Long.parseLong(String.valueOf(j.next())))
                        band = false;
                }
                if (band)
                    lUndoIds.add(new Long(idTmp));
            }
            //Se lleva a cabo la aplicacion del Descuento
            if (lDoIds.size() > 0) {
                //Parámetros para la atualización de HIS_DISOCUNTS
                lParams = new ArrayList();
                lParams.add(Constants.APLICADO);
                lParams.add(Constants.USER_SYSTEM);
                lParams.add(dNow);
                //Parámetros para la actualización de MOVEMENTS
                List lParamsMovs = new ArrayList();
                lParamsMovs.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
                lParamsMovs.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
                lParamsMovs.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
                lParamsMovs.add(Constants.USER_SYSTEM);
                lParamsMovs.add(dNow);
                String sSQL = "( ";
                for (Iterator it = lDoIds.iterator(); it.hasNext(); ) {
                    long idTmp = Long.parseLong(String.valueOf(it.next()));
                    lParams.add(new Long(idTmp));
                    lParamsMovs.add(new Long(idTmp));
                    sSQL += "?";
                    if (it.hasNext())
                        sSQL += ", ";
                }
                sSQL += " )";
                //Cambia estatus a Headers de Descuentos
                DataAccessObject.executeUpdate(UPDATE_HIS_DISC_STATUS + sSQL, 
                                               lParams, con, 
                                               new ConnectorVO());
                //Deshace descuentos en Movimientos 
                DataAccessObject.executeUpdate(FIX_DISCOUNTS_MOVS + sSQL, 
                                               lParamsMovs, con, 
                                               new ConnectorVO());
            }
            //Se lleva a cabo deshacer el Descuento
            if (lUndoIds.size() > 0) {
                //Parámetros para la atualización de HIS_DISOCUNTS
                lParams = new ArrayList();
                lParams.add(Constants.STATUS_DESCUENTO_CANCELADO);
                lParams.add(Constants.USER_SYSTEM);
                lParams.add(dNow);
                //Parámetros para la actualización de MOVEMENTS
                List lParamsMovs = new ArrayList();
                lParamsMovs.add(new Long(Constants.DEFAULT_0));
                lParamsMovs.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
                lParamsMovs.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
                lParamsMovs.add(Constants.USER_SYSTEM);
                lParamsMovs.add(dNow);
                String sSQL = "( ";
                for (Iterator it = lUndoIds.iterator(); it.hasNext(); ) {
                    long idTmp = Long.parseLong(String.valueOf(it.next()));
                    lParams.add(new Long(idTmp));
                    lParamsMovs.add(new Long(idTmp));
                    sSQL += "?";
                    if (it.hasNext())
                        sSQL += ", ";
                }
                sSQL += " )";
                //Cambia estatus a Headers de Descuentos
                DataAccessObject.executeUpdate(UPDATE_HIS_DISC_STATUS + sSQL, 
                                               lParams, con, 
                                               new ConnectorVO());
                //Deshace descuentos en Movimientos
                DataAccessObject.executeUpdate(UNDO_DISCOUNTS_MOVS + sSQL, 
                                               lParamsMovs, con, 
                                               new ConnectorVO());
            }
            con.commit();
        } catch (SQLException e) {
            log.error(">>>>>>> E R R O R : " + e.getMessage());
            try {
                con.rollback();
            } catch (SQLException f) {
                log.error(f.getMessage());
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

    public static void addToList(List lista, long value) {
        boolean band = true;
        for (int i = 0; i < lista.size(); i++) {
            if (Long.parseLong(String.valueOf(lista.get(i))) == value)
                band = false;
        }
        if (band)
            lista.add(new Long(value));
    }

    public static String printAccDescuento(String cnoteId, UserSession user, 
                                           Connection con) throws SQLException {

        /*long seq;
        String sTmp = "";

        if ("cuenta".equals(tipoDescuento))
            sTmp = "USER_ID=" + user.getUserId() + "&P_ACC_ID=" + tipoId + "&P_HDISC_ID=" + hdiscId;
        else
            sTmp = "USER_ID=" + user.getUserId() + "&P_FOL_ID=" + tipoId + "&P_HDISC_ID=" + hdiscId;
        List lParam = new ArrayList();
        try {
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));

            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, 
                                           new ConnectorVO());

            con.commit();
        } catch (SQLException e) {
            throw e;
        }
        return Long.toString(seq);*/
         long seq;
         String sTmp = "P_NOTA=" + cnoteId + "&USER_ID=" + user.getUserId();
         List lParam = new ArrayList();
         try {
             seq = getReportsSeq(con);
             lParam.add(new Long(seq));
             lParam.add(new String(sTmp));
             DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, new ConnectorVO());
             if(con!=null)
                con.commit();
         } catch (SQLException e) {
             throw e;
         }
         return Long.toString(seq);
    }

    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }

    private static String VERIFDESC_SQL = 
        "SELECT ACC_ID, HDISC_ID, NUM_MOVS , MOVS_POR_PAGAR, CREATED_DATETIME, " + 
        "        CREATED_USER, USER_NAME,  PAYMENT_LOC_DESCRIPTION " + 
        "FROM( " + 
        "SELECT  M.ACC_ID, M.HDISC_ID, COUNT(M.HDISC_ID) NUM_MOVS , SUM(DECODE(M.MOVS_ID,?,1,0)) MOVS_POR_PAGAR, " + 
        "        max(HD.CREATED_DATETIME) CREATED_DATETIME, " + 
        "        HD.CREATED_USER, CU.LASTNAME1||' '||CU.LASTNAME2||' '||CU.NAME AS USER_NAME,  PL.PAYMENT_LOC_DESCRIPTION " + 
        "    FROM MOVEMENTS M, HIS_DISCOUNTS HD ,PAYMENT_LOCALIZATION PL,   " + 
        "               CAT_USERS CU     " + "    WHERE 1=1   " + 
        "    AND M.HDISC_ID = HD.HDISC_ID " + 
        "    AND PL.PAYMENT_LOC_ID = HD.PAYMENT_LOC_ID " + 
        "    AND CU.USER_ID = HD.CREATED_USER " + 
        "    AND M.HDISC_ID IS NOT NULL  " + "    AND M.ACC_ID = ? " + 
        "    GROUP BY M.ACC_ID, M.HDISC_ID, HD.CREATED_DATETIME, " + 
        "            HD.CREATED_USER, PL.PAYMENT_LOC_DESCRIPTION, CU.LASTNAME1||' '||CU.LASTNAME2||' '||CU.NAME " + 
        "    ORDER BY M.ACC_ID, HD.CREATED_DATETIME " + "    ) " + 
        "WHERE MOVS_POR_PAGAR > 0";

    /**
     * Función que valida una cuenta para realizarle un Descuento.
     * 
     * @param cuenta        Numero Identificador de la cuenta a consultar
     * @return              Regresa número según el resultado:
     *                      0: Cuenta válida
     *                      1: Cuenta con Descuento sin ningún pago
     *                      2: Cuenta con Descuento con pago parcial
     * @throws SQLException Lanza excepción en caso de error en la lógica
     */
    public static HisDiscountsVO verificaDescuento(long cuenta) throws SQLException {
        HisDiscountsVO voRet = new HisDiscountsVO();
        voRet.setDescuentoValido(0);
        String sSQL = VERIFDESC_SQL;
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
        lParams.add(new Long(cuenta));
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            voRet = 
                    (HisDiscountsVO)HisDiscountsVO.buildFromDO((HashMap)it.next());
            //Si el número de movimientos del descuento es igual al número de movimientos por pagar, no ha recibido ningun pago
            if (voRet.getNumMovs() == voRet.getMovsPorPagar())
                voRet.setDescuentoValido(1);
            else
                voRet.setDescuentoValido(2);
        }
        return voRet;
    }

    private static final String UPDATE_HIS_DISC_STATUS_VENTANILLAS = 
        "UPDATE HIS_DISCOUNTS SET HDISC_STATUS = ?, LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ?  " + 
        "WHERE HDISC_STATUS = ? AND HDISC_ID = ?";


    public static boolean applyDiscountsVentanillas(List applyDiscounts, 
                                                    Date dNow, 
                                                    Connection con) throws SQLException {
        boolean aplicoDesc = false;
        for (Iterator it = applyDiscounts.iterator(); it.hasNext(); ) {
            long idTmp = Long.parseLong(String.valueOf(it.next()));
            List lParams = new ArrayList();
            lParams.add(Constants.APLICADO);
            lParams.add(Constants.USER_SYSTEM);
            lParams.add(dNow);
            lParams.add(Constants.POR_APLICAR);
            lParams.add(new Long(idTmp));
            //Cambia estatus a Headers de Descuentos
            if (DataAccessObject.executeUpdate(UPDATE_HIS_DISC_STATUS_VENTANILLAS, 
                                               lParams, con, 
                                               new ConnectorVO()) > 0) {
                aplicoDesc = true;
            }
        }
        return aplicoDesc;
    }
    
    private static final String GET_CREDIT_NOTE_SEQ = 
        "SELECT SEQ_CREDIT_NOTE.NEXTVAL VAL FROM DUAL";

    public static long getCreditNoteSeq() {
        long valor = 0;
        try {
            valor = ((Double)(((HashMap)DataAccessObject.select(GET_CREDIT_NOTE_SEQ, null, new ConnectorVO()).get(0)).get("VAL"))).longValue();
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return valor;
    }
    
    /*
    private static final String GET_FOLIOS_DISPONIBLES_CLIENTE = 
    "SELECT SUM(END_FOLIO)-SUM(FOLIO_ACTUAL) FOLIOS_DISPONIBLES FROM CFD_SERIES_FOLIOS\n" + 
    "WHERE SERIE_NAME = ?";

    public static long getFoliosDisponibles() throws SQLException {
    
        List lParams = new ArrayList();
        lParams.add(new String(Constants.NAME_SERIE));
        
        List lTmp = DataAccessObject.select(GET_FOLIOS_DISPONIBLES_CLIENTE, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            
            return ((Double)(hmRow).get("FOLIOS_DISPONIBLES")).longValue();
        } else
           return 0;
    }
    */
    
    private static final String GET_DATOS_HEADER_FOOTER_ACCOUNT = 
    "SELECT  \n" + 
    "(\n" + 
    "    SELECT SERIE_NAME\n" + 
    "    FROM CFD_SERIES_FOLIOS SER \n" + 
    "    WHERE 1 = 1\n" + 
    "    AND SER.ORGANIZATION_ID = 1 \n" + 
    "    GROUP BY SERIE_NAME\n" + 
    ")SERIE_NAME,\n" + 
    "( \n" + 
    "    SELECT TO_CHAR(MIN(FOLIO_NEXT)) FOLIO_NEXT FROM  \n" + 
    "    (  \n" + 
    "    SELECT TO_NUMBER(FOLIO_NEXT) FOLIO_NEXT   \n" + 
    "    FROM CFD_SERIES_FOLIOS SER  \n" + 
    "    WHERE 1 = 1  \n" + 
    "    AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)  \n" + 
    "    AND SER.ORGANIZATION_ID = 1   \n" + 
    "    )\n" + 
    ")FOLIO_NEXT,\n" + 
    "( \n" + 
    "    SELECT SERIE_NUMERO_APROBACION||'_'||SERIE_ANO_APROBACION FROM CFD_SERIES_FOLIOS \n" + 
    "    WHERE START_FOLIO = \n" + 
    "    ( \n" + 
    "        SELECT MIN(START_FOLIO) FROM  \n" + 
    "        (  \n" + 
    "         SELECT TO_NUMBER(START_FOLIO) START_FOLIO   \n" + 
    "         FROM CFD_SERIES_FOLIOS SER  \n" + 
    "         WHERE 1 = 1  \n" + 
    "         AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)  \n" + 
    "         AND SER.ORGANIZATION_ID = 1   \n" + 
    "        ) \n" + 
    "    )\n" + 
    ")SERIE_NUM_ANIO_APROBACION,\n" + 
    "( \n" + 
    "  SELECT VALUE NUMBER_CERTIFICATE FROM GENERAL_PARAMETERS WHERE NAME = ? \n" + 
    ")NUMBER_CERTIFICATE,\n" + 
    "( \n" + 
    "  SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(SUBTOTAL,0)),2),'99999990.00')) SUBTOTAL FROM \n" + 
    "  (\n" + 
    "   SELECT      \n" + 
    //"   M.MOV_AMOUNT_DISCOUNT - (ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2)) SUBTOTAL,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT  SUBTOTAL,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100) TAXES,\n" + 
    //"   M.MOV_AMOUNT_DISCOUNT TOTAL\n" + 
    "   M.MOV_AMOUNT_DISCOUNT + (M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)) TOTAL\n" + 
    "   FROM    MOVEMENTS M, \n" + 
    "           ACCOUNTS A,\n" + 
    "           CLIENTS C,  \n" + 
    "           CAT_CONCEPTS CC,\n" + 
    "           HIS_DISCOUNTS HD \n" + 
    "   WHERE\n" + 
    "           M.ACC_ID=A.ACC_ID \n" + 
    "           AND M.ACC_ID=HD.ACC_ID\n" + 
    "           AND A.ACC_ID=HD.ACC_ID\n" + 
    "           AND C.CLN_ID=A.CLN_ID\n" + 
    "           AND M.CON_ID=CC.CON_ID\n" + 
    "           AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "           AND HD.HDISC_STATUS IN (?)\n" + 
    "           AND HD.HDISC_ID = ? AND HD.ACC_ID= ?\n" + 
    ")\n" + 
    ")SUBTOTAL,\n" + 
    "(\n" + 
    " SELECT TRIM(TO_CHAR(0,'99999990.00')) AMOUNT_DISCOUNT FROM DUAL\n" + 
    ")AMOUNT_DISCOUNT,\n" + 
    "( \n" + 
    "SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM \n" + 
    "(\n" + 
    "   SELECT      \n" + 
    //"   M.MOV_AMOUNT_DISCOUNT + (ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2)) SUBTOTAL,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT SUBTOTAL,\n" + 
    "   ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT + (M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)) TOTAL\n" + 
    "   FROM    MOVEMENTS M, \n" + 
    "           ACCOUNTS A,\n" + 
    "           CLIENTS C,  \n" + 
    "           CAT_CONCEPTS CC,\n" + 
    "           HIS_DISCOUNTS HD \n" + 
    "   WHERE\n" + 
    "           M.ACC_ID=A.ACC_ID \n" + 
    "           AND M.ACC_ID=HD.ACC_ID\n" + 
    "           AND A.ACC_ID=HD.ACC_ID\n" + 
    "           AND C.CLN_ID=A.CLN_ID\n" + 
    "           AND M.CON_ID=CC.CON_ID\n" + 
    "           AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "           AND HD.HDISC_STATUS IN (?)\n" + 
    "           AND HD.HDISC_ID = ? AND HD.ACC_ID= ?\n" + 
    ")\n" + 
    ")TOTAL,\n" + 
    "(\n" + 
    "SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES FROM \n" + 
    "(\n" + 
    "   SELECT      \n" + 
    //"   M.MOV_AMOUNT_DISCOUNT + (ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2)) SUBTOTAL,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT  SUBTOTAL,\n" + 
    "   ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT + (M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)) TOTAL\n" + 
    "   FROM    MOVEMENTS M, \n" + 
    "           ACCOUNTS A,\n" + 
    "           CLIENTS C,  \n" + 
    "           CAT_CONCEPTS CC,\n" + 
    "           HIS_DISCOUNTS HD \n" + 
    "   WHERE\n" + 
    "           M.ACC_ID=A.ACC_ID \n" + 
    "           AND M.ACC_ID=HD.ACC_ID\n" + 
    "           AND A.ACC_ID=HD.ACC_ID\n" + 
    "           AND C.CLN_ID=A.CLN_ID\n" + 
    "           AND M.CON_ID=CC.CON_ID\n" + 
    "           AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "           AND HD.HDISC_STATUS IN (?)\n" + 
    "           AND HD.HDISC_ID = ? AND HD.ACC_ID= ?\n" + 
    ")\n" + 
    ")TAXES,\n" + 
    "(\n" + 
    " SELECT VALUE RFC_COMPANY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")RFC_COMPANY,\n" + 
    "(\n" + 
    " SELECT VALUE NOMBRE_EMPRESA FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")NOMBRE_EMPRESA,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_STREET FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_STREET,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_EXT_NUMBER FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_EXT_NUMBER,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_REZID_ZONE FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_REZID_ZONE,\n" + 
    "(\n" + 
    " SELECT VALUE EXECUTE_CITY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")EXECUTE_CITY,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_STATE FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_STATE,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_COUNTRY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_COUNTRY,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_CP2 FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_CP2,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC \n" + 
    " FROM HIS_DISCOUNTS HD, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HD.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HD.CNOTE_ID = ? \n" + 
    ")CLN_RFC,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME\n" + 
    " FROM HIS_DISCOUNTS HD, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HD.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HD.CNOTE_ID = ?\n" + 
    ")CLN_NAME,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET \n" + 
    " FROM HIS_DISCOUNTS HD, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HD.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HD.CNOTE_ID = ?\n" + 
    ") CLN_FISC_STREET,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM \n" + 
    " FROM HIS_DISCOUNTS HD, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HD.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HD.CNOTE_ID = ?\n" + 
    ") CLN_FISC_STREET_NUM,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM  \n" + 
    " FROM HIS_DISCOUNTS HD, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HD.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HD.CNOTE_ID = ?\n" + 
    ") CLN_FISC_INT_NUM,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE \n" + 
    " FROM HIS_DISCOUNTS HD, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HD.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HD.CNOTE_ID = ?\n" + 
    ") CLN_FISC_RESID_ZONE ,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY  \n" + 
    " FROM HIS_DISCOUNTS HD, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HD.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HD.CNOTE_ID = ?\n" + 
    ") CLN_FISC_CITY,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE \n" + 
    " FROM HIS_DISCOUNTS HD, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HD.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HD.CNOTE_ID = ?\n" + 
    ")CLN_FISC_STATE,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE \n" + 
    " FROM HIS_DISCOUNTS HD, ACCOUNTS A, CLIENTS C  \n" + 
    " WHERE  \n" + 
    " HD.ACC_ID = A.ACC_ID AND  \n" + 
    " A.CLN_ID = C.CLN_ID AND  \n" + 
    " HD.CNOTE_ID = ?\n" + 
    ")CLN_FISC_ZIP_CODE\n" + 
    "FROM DUAL";
    
    private static final String GET_DATOS_HEADER_FOOTER_FOLIO = 
    "SELECT  \n" + 
    "(\n" + 
    "    SELECT SERIE_NAME\n" + 
    "    FROM CFD_SERIES_FOLIOS SER \n" + 
    "    WHERE 1 = 1\n" + 
    "    AND SER.ORGANIZATION_ID = 1 \n" + 
    "    GROUP BY SERIE_NAME\n" + 
    ")SERIE_NAME,\n" + 
    "( \n" + 
    "    SELECT TO_CHAR(MIN(FOLIO_NEXT)) FOLIO_NEXT FROM  \n" + 
    "    (  \n" + 
    "    SELECT TO_NUMBER(FOLIO_NEXT) FOLIO_NEXT   \n" + 
    "    FROM CFD_SERIES_FOLIOS SER  \n" + 
    "    WHERE 1 = 1  \n" + 
    "    AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)  \n" + 
    "    AND SER.ORGANIZATION_ID = 1   \n" + 
    "    )\n" + 
    ")FOLIO_NEXT,\n" + 
    "( \n" + 
    "    SELECT SERIE_NUMERO_APROBACION||'_'||SERIE_ANO_APROBACION FROM CFD_SERIES_FOLIOS \n" + 
    "    WHERE START_FOLIO = \n" + 
    "    ( \n" + 
    "        SELECT MIN(START_FOLIO) FROM  \n" + 
    "        (  \n" + 
    "         SELECT TO_NUMBER(START_FOLIO) START_FOLIO   \n" + 
    "         FROM CFD_SERIES_FOLIOS SER  \n" + 
    "         WHERE 1 = 1  \n" + 
    "         AND TO_NUMBER(FOLIO_NEXT) BETWEEN TO_NUMBER(START_FOLIO) AND TO_NUMBER(END_FOLIO)  \n" + 
    "         AND SER.ORGANIZATION_ID = 1   \n" + 
    "        ) \n" + 
    "    )\n" + 
    ")SERIE_NUM_ANIO_APROBACION,\n" + 
    "( \n" + 
    "  SELECT VALUE NUMBER_CERTIFICATE FROM GENERAL_PARAMETERS WHERE NAME = ? \n" + 
    ")NUMBER_CERTIFICATE,\n" + 
    "( \n" + 
    "  SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(SUBTOTAL,0)),2),'99999990.00')) SUBTOTAL FROM \n" + 
    "  (\n" + 
    "   SELECT      \n" + 
    //"   M.MOV_AMOUNT_DISCOUNT + (ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2)) SUBTOTAL,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT SUBTOTAL,\n" + 
    "   ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT + (M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)) TOTAL\n" + 
    "   FROM    MOVEMENTS M, \n" + 
    "           FOLIOS F,\n" + 
    "           CLIENTS C,  \n" + 
    "           CAT_CONCEPTS CC,\n" + 
    "           HIS_DISCOUNTS HD \n" + 
    "   WHERE\n" + 
    "           M.FOL_ID = F.FOL_ID\n" + 
    "           AND M.FOL_ID = HD.FOL_ID\n" + 
    "           AND F.FOL_ID = HD.FOL_ID\n" + 
    "           AND C.CLN_ID=F.CLN_ID\n" + 
    "           AND M.CON_ID=CC.CON_ID\n" + 
    "           AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "           AND HD.HDISC_STATUS IN (?)\n" + 
    "           AND HD.HDISC_ID = ? AND HD.FOL_ID= ?\n" + 
    " )\n" + 
    ")SUBTOTAL,\n" + 
    "(\n" + 
    " SELECT TRIM(TO_CHAR(0,'99999990.00')) AMOUNT_DISCOUNT FROM DUAL\n" + 
    ")AMOUNT_DISCOUNT,\n" + 
    "( \n" + 
    "SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM \n" + 
    "(\n" + 
    "   SELECT      \n" + 
    //"   M.MOV_AMOUNT_DISCOUNT + (ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2)) SUBTOTAL,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT SUBTOTAL,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100) TAXES,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT + (M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)) TOTAL\n" + 
    "   FROM    MOVEMENTS M, \n" + 
    "           FOLIOS F,\n" + 
    "           CLIENTS C,  \n" + 
    "           CAT_CONCEPTS CC,\n" + 
    "           HIS_DISCOUNTS HD \n" + 
    "   WHERE\n" + 
    "           M.FOL_ID = F.FOL_ID\n" + 
    "           AND M.FOL_ID = HD.FOL_ID\n" + 
    "           AND F.FOL_ID = HD.FOL_ID\n" + 
    "           AND C.CLN_ID = F.CLN_ID\n" + 
    "           AND M.CON_ID = CC.CON_ID\n" + 
    "           AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "           AND HD.HDISC_STATUS IN (?)\n" + 
    "           AND HD.HDISC_ID = ? AND HD.FOL_ID= ?\n" + 
    ")\n" + 
    ")TOTAL,\n" + 
    "(\n" + 
    "SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES FROM \n" + 
    "(\n" + 
    "   SELECT      \n" + 
    "   M.MOV_AMOUNT_DISCOUNT  SUBTOTAL,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100) TAXES,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT + (M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)) TOTAL\n" + 
    "   FROM    MOVEMENTS M, \n" + 
    "           FOLIOS F,\n" + 
    "           CLIENTS C,  \n" + 
    "           CAT_CONCEPTS CC,\n" + 
    "           HIS_DISCOUNTS HD \n" + 
    "   WHERE\n" + 
    "           M.FOL_ID = F.FOL_ID\n" + 
    "           AND M.FOL_ID = HD.FOL_ID\n" + 
    "           AND F.FOL_ID = HD.FOL_ID\n" + 
    "           AND C.CLN_ID=F.CLN_ID\n" + 
    "           AND M.CON_ID=CC.CON_ID\n" + 
    "           AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "           AND HD.HDISC_STATUS IN (?)\n" + 
    "           AND HD.HDISC_ID = ? AND HD.FOL_ID= ? \n" + 
    ")\n" + 
    ")TAXES,\n" + 
    "(\n" + 
    " SELECT VALUE RFC_COMPANY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")RFC_COMPANY,\n" + 
    "(\n" + 
    " SELECT VALUE NOMBRE_EMPRESA FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")NOMBRE_EMPRESA,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_STREET FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_STREET,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_EXT_NUMBER FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_EXT_NUMBER,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_REZID_ZONE FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_REZID_ZONE,\n" + 
    "(\n" + 
    " SELECT VALUE EXECUTE_CITY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")EXECUTE_CITY,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_STATE FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_STATE,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_COUNTRY FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_COUNTRY,\n" + 
    "(\n" + 
    " SELECT VALUE COMPANY_CP2 FROM GENERAL_PARAMETERS WHERE NAME = ?\n" + 
    ")COMPANY_CP2,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC \n" + 
    " FROM HIS_DISCOUNTS HD, FOLIOS F, CLIENTS C   \n" + 
    " WHERE   \n" + 
    " HD.FOL_ID = F.FOL_ID AND   \n" + 
    " F.CLN_ID = C.CLN_ID AND "+
    " HD.CNOTE_ID = ? \n" + 
    ")CLN_RFC,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME\n" + 
    " FROM HIS_DISCOUNTS HD, FOLIOS F, CLIENTS C   \n" + 
    " WHERE   \n" + 
    " HD.FOL_ID = F.FOL_ID AND   \n" + 
    " F.CLN_ID = C.CLN_ID AND "+
    " HD.CNOTE_ID = ? \n" + 
    ")CLN_NAME,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET \n" + 
    " FROM HIS_DISCOUNTS HD, FOLIOS F, CLIENTS C   \n" + 
    " WHERE   \n" + 
    " HD.FOL_ID = F.FOL_ID AND   \n" + 
    " F.CLN_ID = C.CLN_ID AND "+
    " HD.CNOTE_ID = ? \n" + 
    ") CLN_FISC_STREET,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM \n" + 
    " FROM HIS_DISCOUNTS HD, FOLIOS F, CLIENTS C   \n" + 
    " WHERE   \n" + 
    " HD.FOL_ID = F.FOL_ID AND   \n" + 
    " F.CLN_ID = C.CLN_ID AND "+
    " HD.CNOTE_ID = ? \n" + 
    ") CLN_FISC_STREET_NUM,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM  \n" + 
    " FROM HIS_DISCOUNTS HD, FOLIOS F, CLIENTS C   \n" + 
    " WHERE   \n" + 
    " HD.FOL_ID = F.FOL_ID AND   \n" + 
    " F.CLN_ID = C.CLN_ID AND "+
    " HD.CNOTE_ID = ? \n" + 
    ") CLN_FISC_INT_NUM,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE \n" + 
    " FROM HIS_DISCOUNTS HD, FOLIOS F, CLIENTS C   \n" + 
    " WHERE   \n" + 
    " HD.FOL_ID = F.FOL_ID AND   \n" + 
    " F.CLN_ID = C.CLN_ID AND "+
    " HD.CNOTE_ID = ? \n" + 
    ") CLN_FISC_RESID_ZONE ,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY  \n" + 
    " FROM HIS_DISCOUNTS HD, FOLIOS F, CLIENTS C   \n" + 
    " WHERE   \n" + 
    " HD.FOL_ID = F.FOL_ID AND   \n" + 
    " F.CLN_ID = C.CLN_ID AND "+
    " HD.CNOTE_ID = ? \n" + 
    ") CLN_FISC_CITY,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE \n" + 
    " FROM HIS_DISCOUNTS HD, FOLIOS F, CLIENTS C   \n" + 
    " WHERE   \n" + 
    " HD.FOL_ID = F.FOL_ID AND   \n" + 
    " F.CLN_ID = C.CLN_ID AND "+
    " HD.CNOTE_ID = ? \n" + 
    ")CLN_FISC_STATE,\n" + 
    "(\n" + 
    " SELECT replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE \n" + 
    " FROM HIS_DISCOUNTS HD, FOLIOS F, CLIENTS C   \n" + 
    " WHERE   \n" + 
    " HD.FOL_ID = F.FOL_ID AND   \n" + 
    " F.CLN_ID = C.CLN_ID AND "+
    " HD.CNOTE_ID = ? \n" + 
    ")CLN_FISC_ZIP_CODE\n" + 
    "FROM DUAL";
    
    public static List getDatosHeaderFooter(long cNoteId, long hDiscId, long accId, long folId, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(Constants.NUMBER_CERTIFICATE));
        lParams.add(new String(Constants.APLICADO));
        lParams.add(new Long(hDiscId));
        if(accId>0)
            lParams.add(new Long(accId));
        else
            lParams.add(new Long(folId));
        
        lParams.add(new String(Constants.APLICADO));
        lParams.add(new Long(hDiscId));
        if(accId>0)
            lParams.add(new Long(accId));
        else
            lParams.add(new Long(folId));
        lParams.add(new String(Constants.APLICADO));
        lParams.add(new Long(hDiscId));
        if(accId>0)
            lParams.add(new Long(accId));
        else
            lParams.add(new Long(folId));
        lParams.add(new String(Constants.RFC_COMPANY));
        lParams.add(new String(Constants.NOMBRE_EMPRESA));
        lParams.add(new String(Constants.COMPANY_STREET));
        lParams.add(new String(Constants.COMPANY_EXT_NUMBER));
        lParams.add(new String(Constants.COMPANY_REZID_ZONE));
        lParams.add(new String(Constants.EXECUTE_CITY));
        lParams.add(new String(Constants.COMPANY_STATE));
        lParams.add(new String(Constants.COMPANY_COUNTRY));
        lParams.add(new String(Constants.COMPANY_CP2));
        
        lParams.add(new Long(cNoteId));
        lParams.add(new Long(cNoteId));
        lParams.add(new Long(cNoteId));
        lParams.add(new Long(cNoteId));
        lParams.add(new Long(cNoteId));
        lParams.add(new Long(cNoteId));
        lParams.add(new Long(cNoteId));
        lParams.add(new Long(cNoteId));
        lParams.add(new Long(cNoteId));
        String sSQL = "";
        if(accId>0)
            sSQL = GET_DATOS_HEADER_FOOTER_ACCOUNT;
        else
            sSQL = GET_DATOS_HEADER_FOOTER_FOLIO;
        List lTmp = DataAccessObject.select(sSQL, lParams, conGlobal, new ConnectorVO());
        if(lTmp.size() != 0){
            for (Iterator i = lTmp.iterator(); i.hasNext(); ){
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
            return lRet;
        } else
            return new ArrayList();
    }
    
    private static final String GET_HEADER_FOOTER_ACCOUNT_FE =
        "    SELECT   \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC CLN_RFC,\n" + 
        //"        replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME, \n" + 
        "        replace(replace(replace(replace(replace((C.CLN_NAME ||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2)),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(C.CLN_NAME ||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2)) CLN_NAME, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET CLN_FISC_STREET,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM CLN_FISC_STREET_NUM,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM CLN_FISC_INT_NUM,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE CLN_FISC_RESID_ZONE,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY CLN_FISC_CITY,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE CLN_FISC_STATE,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE CLN_FISC_ZIP_CODE,C.CFDI_USE,\n" + 
        "        replace(replace(replace(replace(replace(C.CFDI_REGIMEN,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CFDI_REGIMEN CFDI_REGIMEN,\n" + 
        "    (  \n" + 
        "      SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(SUBTOTAL,0)),2),'99999990.00')) SUBTOTAL FROM  \n" + 
        "      ( \n" + 
        "       SELECT       \n" + 
        "       M.MOV_AMOUNT_DISCOUNT  SUBTOTAL, \n" + 
        "       ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES, \n" + 
        "       M.MOV_AMOUNT_DISCOUNT + ROUND((M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)),2) TOTAL,C.CFDI_USE,M.MOV_PERCENT_TAX1 +  M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES \n" + 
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
        "               AND HD.HDISC_STATUS IN (?)\n" + 
        "               AND HD.HDISC_ID = ? AND HD.ACC_ID= ? \n" + 
        "    ) \n" + 
        "    )SUBTOTAL, \n" + 
        "    ( \n" + 
        "     SELECT TRIM(TO_CHAR(0,'99999990.00')) AMOUNT_DISCOUNT FROM DUAL \n" + 
        "    )AMOUNT_DISCOUNT, \n" + 
        "    (  \n" + 
        "    SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM  \n" + 
        "    ( \n" + 
        "       SELECT       \n" + 
        "       M.MOV_AMOUNT_DISCOUNT SUBTOTAL, \n" + 
        "       ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES, \n" + 
        "       M.MOV_AMOUNT_DISCOUNT + ROUND((M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)),2) TOTAL,C.CFDI_USE,M.MOV_PERCENT_TAX1 +  M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES \n" + 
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
        "               AND HD.HDISC_STATUS IN (?)\n" + 
        "               AND HD.HDISC_ID = ? AND HD.ACC_ID= ? \n" + 
        "    ) \n" + 
        "    )TOTAL, \n" + 
        "    ( \n" + 
        "    SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES FROM  \n" + 
        "    ( \n" + 
        "       SELECT       \n" + 
        "       M.MOV_AMOUNT_DISCOUNT  SUBTOTAL, \n" + 
        "       ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES, \n" + 
        "       M.MOV_AMOUNT_DISCOUNT + (M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)) TOTAL,C.CFDI_USE,M.MOV_PERCENT_TAX1 +  M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES \n" + 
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
        "               AND HD.HDISC_STATUS IN (?)\n" + 
        "               AND HD.HDISC_ID = ? AND HD.ACC_ID= ? \n" + 
        "    ) \n" + 
        "    )TAXES\n" + 
        "    FROM HIS_DISCOUNTS HD, ACCOUNTS A, CLIENTS C\n" + 
        "    WHERE 1=1\n" + 
        "    AND HD.ACC_ID = A.ACC_ID    \n" + 
        "    AND A.CLN_ID = C.CLN_ID \n" + 
        "    AND HD.CNOTE_ID = ? ";
    
    private static final String GET_HEADER_FOOTER_FOLIO_FE =
        "SELECT\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_RFC,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_RFC CLN_RFC,\n" + 
        //"        replace(replace(replace(replace(replace((DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(DECODE(C.CLN_LNAME_1,NULL,NULL,C.CLN_LNAME_1||' ') || DECODE(C.CLN_LNAME_2,NULL,NULL,C.CLN_LNAME_2||' ')|| C.CLN_NAME) CLN_NAME, \n" + 
        "        replace(replace(replace(replace(replace((C.CLN_NAME ||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2)),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||(C.CLN_NAME ||DECODE(C.CLN_LNAME_1,NULL,NULL,' '||C.CLN_LNAME_1) || DECODE(C.CLN_LNAME_2,NULL,NULL,' '||C.CLN_LNAME_2)) CLN_NAME, \n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STREET,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET CLN_FISC_STREET,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STREET_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STREET_NUM CLN_FISC_STREET_NUM,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_INT_NUM,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_INT_NUM CLN_FISC_INT_NUM,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_RESID_ZONE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_RESID_ZONE CLN_FISC_RESID_ZONE,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_CITY,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_CITY CLN_FISC_CITY,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_STATE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_STATE CLN_FISC_STATE,\n" + 
        "        replace(replace(replace(replace(replace(C.CLN_FISC_ZIP_CODE,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CLN_FISC_ZIP_CODE CLN_FISC_ZIP_CODE,C.CFDI_USE,\n" + 
        "        replace(replace(replace(replace(replace(C.CFDI_REGIMEN,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||C.CFDI_REGIMEN CFDI_REGIMEN,\n" + 
        "      (  \n" + 
        "      SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(SUBTOTAL,0)),2),'99999990.00')) SUBTOTAL FROM  \n" + 
        "      ( \n" + 
        "       SELECT       \n" + 
        "       M.MOV_AMOUNT_DISCOUNT SUBTOTAL, \n" + 
        "       ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES, \n" + 
        "       M.MOV_AMOUNT_DISCOUNT + ROUND((M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)),2) TOTAL,C.CFDI_USE,M.MOV_PERCENT_TAX1 +  M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES \n" + 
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
        "               AND HD.HDISC_ID = ? AND HD.FOL_ID= ? \n" + 
        "     ) \n" + 
        "    )SUBTOTAL, \n" + 
        "    ( \n" + 
        "     SELECT TRIM(TO_CHAR(0,'99999990.00')) AMOUNT_DISCOUNT FROM DUAL \n" + 
        "    )AMOUNT_DISCOUNT, \n" + 
        "    (  \n" + 
        "    SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TOTAL,0)),2),'99999990.00')) TOTAL FROM  \n" + 
        "    ( \n" + 
        "       SELECT       \n" + 
        "       M.MOV_AMOUNT_DISCOUNT SUBTOTAL, \n" + 
        "       ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES, \n" + 
        "       M.MOV_AMOUNT_DISCOUNT + ROUND((M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)),2) TOTAL,C.CFDI_USE,M.MOV_PERCENT_TAX1 +  M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES \n" + 
        "       FROM    MOVEMENTS M,  \n" + 
        "               FOLIOS F, \n" + 
        "               CLIENTS C,   \n" + 
        "               CAT_CONCEPTS CC, \n" + 
        "               HIS_DISCOUNTS HD  \n" + 
        "       WHERE \n" + 
        "               M.FOL_ID = F.FOL_ID \n" + 
        "               AND M.FOL_ID = HD.FOL_ID \n" + 
        "               AND F.FOL_ID = HD.FOL_ID \n" + 
        "               AND C.CLN_ID = F.CLN_ID \n" + 
        "               AND M.CON_ID = CC.CON_ID \n" + 
        "               AND HD.CNOTE_ID = M.CNOTE_ID \n" + 
        "               AND HD.HDISC_STATUS IN (?) \n" + 
        "               AND HD.HDISC_ID = ? AND HD.FOL_ID= ? \n" + 
        "    ) \n" + 
        "    )TOTAL, \n" + 
        "    ( \n" + 
        "    SELECT TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES FROM  \n" + 
        "    ( \n" + 
        "       SELECT       \n" + 
        "       M.MOV_AMOUNT_DISCOUNT  SUBTOTAL, \n" + 
        "       M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100) TAXES, \n" + 
        "       M.MOV_AMOUNT_DISCOUNT + (M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100)) TOTAL,C.CFDI_USE,M.MOV_PERCENT_TAX1 +  M.MOV_PERCENT_TAX2 + M.MOV_PERCENT_TAX3 PERC_TAXES \n" + 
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
        "    ) \n" + 
        "    )TAXES\n" + 
        "    FROM HIS_DISCOUNTS HD, FOLIOS F, CLIENTS C    \n" + 
        "    WHERE 1=1\n" + 
        "    AND HD.FOL_ID = F.FOL_ID    \n" + 
        "    AND F.CLN_ID = C.CLN_ID \n" + 
        "    AND HD.CNOTE_ID = ? ";
    
    public static List getDatosHeaderFooterFE(long cNoteId, long hDiscId, long accId, long folId, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();

        lParams.add(new String(Constants.APLICADO));
        lParams.add(new Long(hDiscId));
        if(accId>0)
            lParams.add(new Long(accId));
        else
            lParams.add(new Long(folId));
        
        lParams.add(new String(Constants.APLICADO));
        lParams.add(new Long(hDiscId));
        if(accId>0)
            lParams.add(new Long(accId));
        else
            lParams.add(new Long(folId));
        lParams.add(new String(Constants.APLICADO));
        lParams.add(new Long(hDiscId));
        if(accId>0)
            lParams.add(new Long(accId));
        else
            lParams.add(new Long(folId));
        lParams.add(new Long(cNoteId));
        
        String sSQL = "";
        if(accId>0)
            sSQL = GET_HEADER_FOOTER_ACCOUNT_FE;
        else
            sSQL = GET_HEADER_FOOTER_FOLIO_FE;
        List lTmp = DataAccessObject.select(sSQL, lParams, conGlobal, new ConnectorVO());
        if(lTmp.size() != 0){
            for (Iterator i = lTmp.iterator(); i.hasNext(); ){
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
            return lRet;
        } else
            return new ArrayList();
    }
    
    private static final String GET_PERC_X_TAXES_ACCOUNT = 
    "    SELECT MOV_ID,TRIM(TO_CHAR(SUM(NVL(SUBTOTAL,0)),'99999990.00'))SUBTOTAL,TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES, TRIM(TO_CHAR(ROUND(NVL(PERC_TAXES,0),2),'99999990.00')) PERC_TAXES,TRIM(TO_CHAR(SUM(NVL(TOTAL,0)),'99999990.00'))TOTAL FROM \n" + 
    "    ( \n" + 
    "       SELECT  M.MOV_ID,\n" + 
    "       M.MOV_AMOUNT_DISCOUNT  SUBTOTAL, \n" + 
    "       M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100) TAXES,\n" + 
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
    "               AND M.MOV_ID IN (? \n";
    
    
    private static final String GET_PERC_X_TAXES_ACCOUNT_GRP =
    "    )\n" + 
    "    GROUP BY MOV_ID, SUBTOTAL,PERC_TAXES ORDER BY PERC_TAXES";
    
    private static final String GET_PERC_X_TAXES_FOLIO =
    
    "    SELECT MOV_ID,TRIM(TO_CHAR(SUM(NVL(SUBTOTAL,0)),'99999990.00'))SUBTOTAL,TRIM(TO_CHAR(ROUND(SUM(NVL(TAXES,0)),2),'99999990.00')) TAXES, TRIM(TO_CHAR(ROUND(NVL(PERC_TAXES,0),2),'99999990.00')) PERC_TAXES,TRIM(TO_CHAR(SUM(NVL(TOTAL,0)),'99999990.00'))TOTAL FROM  \n" + 
    "    ( \n" + 
    "       SELECT M.MOV_ID,\n" + 
    "       M.MOV_AMOUNT_DISCOUNT  SUBTOTAL, \n" + 
    "       M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100) TAXES,\n" + 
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
    "               AND M.MOV_ID IN (? \n";

    public static List getTaxesXPerc(long hDiscId, long accId, long folId,String Movs, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        String[] MovIds = Movs.split(",");
        String sTmp="";
        List lParams = new ArrayList();
        lParams.add(new String(Constants.APLICADO));
        lParams.add(new Long(hDiscId));
        if(accId>0)
            lParams.add(new Long(accId));
        else
            lParams.add(new Long(folId));
        for(int i = 0; i < MovIds.length; i++){
            sTmp += ",?";
            lParams.add(MovIds[i]); //aqui me quede checar query dinaica EN IN
        }
        sTmp = sTmp.substring(0, sTmp.length() - 2);
        sTmp += ")";
        String sSQL = "";
        if(accId>0)
            sSQL = GET_PERC_X_TAXES_ACCOUNT + sTmp + GET_PERC_X_TAXES_ACCOUNT_GRP;
        else
            sSQL = GET_PERC_X_TAXES_FOLIO + sTmp + GET_PERC_X_TAXES_ACCOUNT_GRP;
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
    "SELECT '1' MOV_QUANTITY, TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE, TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL, replace(replace(replace(replace(replace(TRIM(CON_DESCRIPTION),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CON_DESCRIPTION CON_DESCRIPTION,replace(replace(replace(replace(replace(TRIM(to_char(CONG_DESCRIPTION)),'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CONG_DESCRIPTION CONG_DESCRIPTION,PROD_SERV_CVE, UNIT_CVE,TRIM(TO_CHAR(ROUND((NVL(PERC_TAXES,0)),2),'99999990.00')) PERC_TAXES,unit_description,TRIM(TO_CHAR(TAXES,'999999990.00'))TAXES,CON_ID\n" + 
    "FROM\n" + 
    "(\n" + 
    "   SELECT MOV_ID, NVL(MOV_PRICE,0) MOV_PRICE, NVL(MOV_SUBTOTAL,0) MOV_SUBTOTAL, CON_DESCRIPTION,CONG_DESCRIPTION, PROD_SERV_CVE, UNIT_CVE,PERC_TAXES,unit_description,TAXES,CON_ID FROM\n" + 
    "   ( \n" + 
    "       SELECT   MOV_ID,   \n" + 
    "               (NVL(SUM(M.MOV_AMOUNT_DISCOUNT),0)) MOV_PRICE, \n" + 
    "               (NVL(SUM(M.MOV_AMOUNT_DISCOUNT),0)) MOV_SUBTOTAL, \n" + 
    "               CC.CON_DESCRIPTION, \n" +
    "               TRIM(to_char(cg.cong_description)) CONG_DESCRIPTION, \n" + 
    "               HD.HDISC_ID NUMDESCUENTO,\n" + 
    "               HD.ACC_ID,\n" + 
    "               HD.CNOTE_ID,\n" + 
    "               HD.CREATED_DATETIME FECHA_NOTA,\n" + 
    "               CC.PROD_SERV_CVE, CC.UNIT_CVE,NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0) PERC_TAXES,un.unit_description,\n" +
    "               TRIM(TO_CHAR(NVL(M.MOV_AMOUNT_DISCOUNT,0) * SUM(NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100 )) TAXES,\n" +
    "               CC.CON_ID \n" +
    "       FROM    MOVEMENTS M, \n" + 
    "               ACCOUNTS A,\n" + 
    "               CLIENTS C,  \n" + 
    "               CAT_CONCEPTS CC,\n" + 
    "               HIS_DISCOUNTS HD, \n" + 
    "               cat_concept_unit un, \n" + 
    "               cat_concepts_groups cg \n" +
    "       WHERE           \n" + 
    "               M.ACC_ID=A.ACC_ID \n" + 
    "               AND M.ACC_ID=HD.ACC_ID\n" + 
    "               AND A.ACC_ID=HD.ACC_ID\n" + 
    "               AND C.CLN_ID=A.CLN_ID\n" + 
    "               AND M.CON_ID=CC.CON_ID\n" + 
    "               AND un.unit_id = cc.unit_id\n" +
    "               AND cg.cong_id = cc.cong_id\n" +
    "               AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "               AND HD.HDISC_STATUS IN (?)\n" +
    "               AND HD.HDISC_ID=?\n" +
    "               AND M.MOV_ID IN (? \n" ;
    
    
    private static final String GET_DATOS_BODY_ACCOUNT_GRP=
    "       GROUP BY\n" + 
    "               MOV_ID, " +
    "               CON_DESCRIPTION,\n" + 
    "               HD.HDISC_ID, \n" + 
    "               HD.ACC_ID,\n" + 
    "               HD.CNOTE_ID,\n" + 
    "               C.CLN_NAME||' '||C.CLN_LNAME_1||' '||C.CLN_LNAME_2, \n" + 
    "               C.CLN_FISCAL_ADDR,\n" + 
    "               C.CLN_FISC_STREET||' No.'||C.CLN_FISC_STREET_NUM||DECODE(C.CLN_FISC_INT_NUM, NULL,'',' Int.'||C.CLN_FISC_INT_NUM)||' Col. '||C.CLN_FISC_RESID_ZONE||' C.P. '||C.CLN_FISC_ZIP_CODE||' '||C.CLN_FISC_CITY||', '||C.CLN_FISC_STATE,\n" + 
    "               C.CLN_RFC, \n" + 
    "               HD.CREATED_DATETIME, MOV_PERCENT_TAX1, MOV_PERCENT_TAX2, MOV_PERCENT_TAX3,PROD_SERV_CVE, UNIT_CVE,unit_description,CONG_DESCRIPTION,M.MOV_AMOUNT_DISCOUNT,CC.CON_ID \n" + 
    "   )\n" + 
    "   GROUP BY MOV_ID, MOV_PRICE, MOV_SUBTOTAL, CON_DESCRIPTION,PROD_SERV_CVE, UNIT_CVE,PERC_TAXES,unit_description,TAXES,CONG_DESCRIPTION,CON_ID\n" + 
    ")";
    
    private static final String GET_DATOS_BODY_FOLIO_GRP=
    "   GROUP BY\n" +
    "           MOV_ID, " +    
    "           CON_DESCRIPTION,\n" + 
    "           HD.HDISC_ID, \n" + 
    "           HD.FOL_ID,\n" + 
    "           HD.CNOTE_ID,\n" + 
    "           HD.CREATED_DATETIME, MOV_PERCENT_TAX1, MOV_PERCENT_TAX2, MOV_PERCENT_TAX3,PROD_SERV_CVE, UNIT_CVE,unit_description,CONG_DESCRIPTION,M.MOV_AMOUNT_DISCOUNT\n" + 
    "   )\n" + 
    "   GROUP BY MOV_ID, MOV_PRICE, MOV_SUBTOTAL, CON_DESCRIPTION,PROD_SERV_CVE, UNIT_CVE,PERC_TAXES,unit_description,TAXES,CONG_DESCRIPTION\n" + 
    ")";
    
    private static final String GET_DATOS_BODY_FOLIO = 
    "SELECT '1' MOV_QUANTITY, TRIM(to_char(ROUND(nvl(MOV_PRICE,0),2),'999999990.00')) MOV_PRICE, TRIM(to_char(ROUND(nvl(MOV_SUBTOTAL,0),2),'999999990.00')) MOV_SUBTOTAL, replace(replace(replace(replace(replace(CON_DESCRIPTION,'&','&amp;'),'\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CON_DESCRIPTION CON_DESCRIPTION,replace(replace(replace(replace(replace(TRIM(CONG_DESCRIPTION),'&','&amp;'),'\\\"','&quot;'),'<','&lt;'),'>','&gt;'),'''','&apos;')||'_ident_'||CONG_DESCRIPTION CONG_DESCRIPTION,PROD_SERV_CVE, UNIT_CVE,TRIM(TO_CHAR(ROUND((NVL(PERC_TAXES,0)),2),'99999990.00')) PERC_TAXES,unit_description,TRIM(TO_CHAR(TAXES,'999999990.00'))TAXES\n" + 
    "FROM\n" + 
    "( \n" + 
    "   SELECT MOV_ID, NVL(MOV_PRICE,0) MOV_PRICE, NVL(MOV_SUBTOTAL,0) MOV_SUBTOTAL, CON_DESCRIPTION, CONG_DESCRIPTION, PROD_SERV_CVE, UNIT_CVE,PERC_TAXES,unit_description,TAXES FROM\n" + 
    "   (\n" + 
    "   SELECT   MOV_ID,   \n" + 
    "           (NVL(SUM(M.MOV_AMOUNT_DISCOUNT),0)) MOV_PRICE, \n" + 
    "           (NVL(SUM(M.MOV_AMOUNT_DISCOUNT),0)) MOV_SUBTOTAL, \n" + 
    "           CC.CON_DESCRIPTION, " +
    "           TRIM(cg.cong_description) CONG_DESCRIPTION, \n" +
    "           HD.HDISC_ID NUMDESCUENTO,\n" + 
    "           HD.FOL_ID,\n" + 
    "           HD.CNOTE_ID,\n" + 
    "           HD.CREATED_DATETIME FECHA_NOTA,\n" +
    "           CC.PROD_SERV_CVE, CC.UNIT_CVE,NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0) PERC_TAXES,un.unit_description,\n" +
    "           TRIM(TO_CHAR(NVL(M.MOV_AMOUNT_DISCOUNT,0) * SUM(NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100 )) TAXES\n" +
    "   FROM    MOVEMENTS M,\n" + 
    "           FOLIOS F,\n" + 
    "           CLIENTS C,\n" + 
    "           CAT_CONCEPTS CC,\n" + 
    "           HIS_DISCOUNTS HD,\n" + 
    "           cat_concept_unit un, \n" + 
    "           cat_concepts_groups cg \n" +
    "   WHERE           \n" + 
    "           M.FOL_ID = F.FOL_ID\n" + 
    "           AND M.FOL_ID = HD.FOL_ID\n" + 
    "           AND F.FOL_ID = HD.FOL_ID\n" + 
    "           AND F.CLN_ID = C.CLN_ID \n" + 
    "           AND M.CON_ID=CC.CON_ID\n" +
    "           AND un.unit_id = cc.unit_id\n" +
    "           AND cg.cong_id = cc.cong_id\n" +
    "           AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "           AND HD.HDISC_STATUS IN (?)\n" + 
    "           AND HD.HDISC_ID=?\n" + 
    "           AND M.MOV_ID IN (? \n" ;
    

    public static List getDatosBody(long hDiscId, long accId,String Movs,Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        String[] MovIds = Movs.split(",");
        String sTmp="";
        List lParams = new ArrayList();
        lParams.add(new String(Constants.APLICADO));
        lParams.add(new Long(hDiscId));
        for(int i = 0; i < MovIds.length; i++){
            sTmp += ",?";
            lParams.add(MovIds[i]); //aqui me quede checar query dinaica EN IN
        }
        sTmp = sTmp.substring(0, sTmp.length() - 2);
        sTmp += ")";
        String sSQL="";
        if(accId>0)
            sSQL=GET_DATOS_BODY_ACCOUNT + sTmp + GET_DATOS_BODY_ACCOUNT_GRP;
        else
            sSQL=GET_DATOS_BODY_FOLIO + sTmp + GET_DATOS_BODY_FOLIO_GRP;
        List lTmp = DataAccessObject.select(sSQL, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
    
            return lRet;
        } else
            return new ArrayList();
    }
    
    private static String SQL_REIMPRESION_NOTA_CREDITO_FOLIO = 
    "SELECT FOL_ID,  ACC_ID, CNOTE_ID, ROUND(SUM(NVL(TOTAL,0)),2) MOV_TOTAL FROM \n" + 
    "(\n" + 
    "   SELECT F.FOL_ID, HD.ACC_ID,  HD.CNOTE_ID,      \n" + 
    //"   M.MOV_AMOUNT_DISCOUNT - (ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2)) SUBTOTAL,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT SUBTOTAL,\n" + 
    "   ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT + (ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2)) TOTAL\n" + 
    "   FROM    MOVEMENTS M, \n" + 
    "           FOLIOS F,\n" + 
    "           CLIENTS C,  \n" + 
    "           CAT_CONCEPTS CC,\n" + 
    "           HIS_DISCOUNTS HD \n" + 
    "   WHERE\n" + 
    "           M.FOL_ID = F.FOL_ID\n" + 
    "           AND M.FOL_ID = HD.FOL_ID\n" + 
    "           AND F.FOL_ID = HD.FOL_ID\n" + 
    "           AND C.CLN_ID = F.CLN_ID\n" + 
    "           AND M.CON_ID = CC.CON_ID\n" + 
    "           AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "           AND HD.HDISC_STATUS IN (?) AND HD.FOL_ID= ?\n";
    
    private static String SQL_REIMPRESION_NOTA_CREDITO_CUENTA = 
    "SELECT ACC_ID, FOL_ID, CNOTE_ID, ROUND(SUM(NVL(TOTAL,0)),2) MOV_TOTAL FROM \n" + 
    "(\n" + 
    "   SELECT A.ACC_ID, HD.FOL_ID, HD.CNOTE_ID, \n" + 
    //"   M.MOV_AMOUNT_DISCOUNT - (ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2)) SUBTOTAL,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT SUBTOTAL,\n" + 
    "   ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2) TAXES,\n" + 
    "   M.MOV_AMOUNT_DISCOUNT + (ROUND(M.MOV_AMOUNT_DISCOUNT * ((NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))/100),2)) TOTAL\n" + 
    "   FROM    MOVEMENTS M, \n" + 
    "           ACCOUNTS A,\n" + 
    "           CLIENTS C,  \n" + 
    "           CAT_CONCEPTS CC,\n" + 
    "           HIS_DISCOUNTS HD \n" + 
    "   WHERE\n" + 
    "           M.ACC_ID=A.ACC_ID \n" + 
    "           AND M.ACC_ID=HD.ACC_ID\n" + 
    "           AND A.ACC_ID=HD.ACC_ID\n" + 
    "           AND C.CLN_ID=A.CLN_ID\n" + 
    "           AND M.CON_ID=CC.CON_ID\n" + 
    "           AND HD.CNOTE_ID = M.CNOTE_ID\n" + 
    "           AND HD.HDISC_STATUS IN (?) AND HD.ACC_ID= ?\n";

    public static List notaCreditoReimpresion(MovementsVO doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = "";
        lParams.add(new String(Constants.APLICADO));
        if (doFilter.getAccId() > 0) {
            sSQL = SQL_REIMPRESION_NOTA_CREDITO_CUENTA;
            lParams.add(new Long(doFilter.getAccId()));
        }
        else{
            sSQL = SQL_REIMPRESION_NOTA_CREDITO_FOLIO;
            lParams.add(new Long(doFilter.getFolId()));
        }
        if(doFilter.getCNoteId() > 0){
            sSQL += " AND HD.CNOTE_ID = ?";
            lParams.add(new Long(doFilter.getCNoteId()));
        }
        sSQL+=") GROUP BY ACC_ID, FOL_ID, CNOTE_ID ORDER BY CNOTE_ID DESC ";
        try {
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lRet.add(MovementsDO.buildFromDO(hmTmp));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    public static String reImpresionCreditNote(String cNoteId,
                                          UserSession user,
                                          Connection con) throws SQLException{
        long seq;
                
        String sTmp = "P_NOTA=" + cNoteId + "&USER_ID=" + user.getUserId();
        List lParam = new ArrayList();
        try {
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));
            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, new ConnectorVO());
            con.commit();
        } catch (SQLException e) {
            throw e;
        }
        return Long.toString(seq);
    }
    
    private static final String FECHA_CREACION_CREDIT_NOTE = 
        "SELECT TO_CHAR(TO_DATE(SUBSTR(XML_NAME,5,8),'YYYYMMDD'),'DD/MM/YYYY') FECHA_CREACION FROM HIS_INVOICE_X_XML WHERE CNOTE_ID = ?";
    
    private static final String FECHA_CREACION_CREDIT_NOTE_CFDI =
        "SELECT TO_CHAR(TO_DATE(SUBSTR(DATETIME_EMISSION,1,10),'YYYY-MM-DD'),'DD/MM/YYYY') FECHA_CREACION FROM HIS_INVOICE_X_XML WHERE CNOTE_ID = ?";

    public static String getFechaCreacionCreditNote(long cNoteId, boolean isCNoteCFDI) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(cNoteId));
        String sSQL = FECHA_CREACION_CREDIT_NOTE;
        if(isCNoteCFDI)
            sSQL = FECHA_CREACION_CREDIT_NOTE_CFDI;
        List lTmp = 
            DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("FECHA_CREACION");
        } else
            return null;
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
         
    private static final String GET_INVOICE_DOC_TYPE = 
        "    SELECT HIXML.DOCUMENT_TYPE \n" + 
        "    FROM HIS_INVOICE_X_XML HIXML\n" + 
        "    WHERE 1=1 \n" + 
        "    AND HIXML.CNOTE_ID = ? ";
    
    public static String isCNoteCFDI(String cnoteId)throws SQLException{
        //Function now returns string of the version of a report, used for validation.
        boolean bRet = false;
        String version = "";
        List lParams = new ArrayList();
        lParams.add( cnoteId );
        for(Iterator it = DataAccessObject.select(GET_INVOICE_DOC_TYPE, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            HashMap hmTmp = (HashMap) it.next();
            if( hmTmp.get("DOCUMENT_TYPE") != null && ( ((String)hmTmp.get("DOCUMENT_TYPE")).equals(Constants.CFDI_DOC_TYPE) || ((String)hmTmp.get("DOCUMENT_TYPE")).equals(Constants.CFDI_DOC_TYPE_33) || ((String)hmTmp.get("DOCUMENT_TYPE")).equals(Constants.CFDI_VERSION_40) )){
                bRet = true;
                version = (String)hmTmp.get("DOCUMENT_TYPE");
            }
        }
        
        return version;
    }

    public static String getStatusById(String discId, 
                                       String status) throws SCAException {
        try {
            HashMap hmTmp = discountType(discId);
            String type = "";
            String id = "";
            if (hmTmp.size() > 0) {
                id = String.valueOf((Double)hmTmp.get("ID"));
                type = (String)hmTmp.get("TYPE");
            }
            if(id.indexOf(".") > 0)
                id = id.substring(0, id.indexOf("."));
            if (type.equals("ACCOUNT"))
                return getStatus(id, "", status);
            else if (type.equals("FOLIO"))
                return getStatus("", id, status);
            return "ERROR";
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }
    
    public static String getIdById(String discId) throws SCAException {
        String id = "";
        HashMap hmTmp;
        try {
            hmTmp = discountType(discId);
            if (hmTmp.size() > 0) 
                id = String.valueOf((Double)hmTmp.get("ID"));
            if(id.indexOf(".") > 0)
                id = id.substring(0, id.indexOf("."));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return id;
    }
    
    public static String getTypeById(String discId) throws SCAException {
        String sRet = "";
        HashMap hmTmp;
        try {
            hmTmp = discountType(discId);
            if (hmTmp.size() > 0) 
                sRet = String.valueOf(hmTmp.get("TYPE"));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return sRet;
    }

    public static String getStatus(String cuenta, String folio, 
                                   String status) throws SCAException {
        String sRet = "ERROR";
        if (cuenta != null && cuenta.length() > 0)
            sRet = CfdiControlStatusDAO.getStatus(cuenta, "", status);
        else if (folio != null && folio.length() > 0)
            sRet = CfdiControlStatusDAO.getStatus("",folio, status);
        return sRet;
    }

    private static final String ACCOUNT_FOLIO_DISCOUNT = 
        " SELECT \n" + 
        " CASE WHEN hd.ACC_ID is not null THEN \n" + 
        " 'ACCOUNT' \n" + 
        " ELSE \n" + 
        " 'FOLIO' \n" + 
        " END AS TYPE, \n" + 
        " CASE WHEN hd.ACC_ID is not null THEN \n" + 
        " hd.ACC_ID \n" + 
        " ELSE \n" + 
        " hd.FOL_ID \n" + 
        " END AS ID \n" + 
        " FROM HIS_DISCOUNTS hd WHERE hd.HDISC_ID= ?";

    public static HashMap discountType(String descId) throws SQLException {
        List lParams = new ArrayList();
        HashMap hmRet = new HashMap();
        lParams.add(descId);
        List lTmp = 
            HisDiscountsDAO.select(ACCOUNT_FOLIO_DISCOUNT, lParams, null, 
                                   new ConnectorVO());
        if (lTmp.size() > 0)
            hmRet = (HashMap)lTmp.get(0);
        return hmRet;
    }

    public static void insertStatusById(String discId,String status) throws SCAException {
        try {
            HashMap hmTmp = discountType(discId);
            String type = "";
            String id = "";
            if (hmTmp.size() > 0) {
                type = (String)hmTmp.get("TYPE");
                id = String.valueOf((Double)hmTmp.get("ID"));
            }
            if(id.indexOf(".") > 0)
                id = id.substring(0, id.indexOf("."));
            if (type.equals("ACCOUNT"))
                CfdiControlStatusDAO.insertaEstado(status, id, "");
            else if (type.equals("FOLIO"))
                CfdiControlStatusDAO.insertaEstado(status, "", id);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }

    public static void deleteStatusById(String discId,String status) throws SCAException {
        try {
            HashMap hmTmp = discountType(discId);
            String type = "";
            String id = "";
            if (hmTmp.size() > 0) {
                type = (String)hmTmp.get("TYPE");
                id = String.valueOf((Double)hmTmp.get("ID"));
            }
            if(id.indexOf(".") > 0)
                id = id.substring(0, id.indexOf("."));
            if (type.equals("ACCOUNT"))
                CfdiControlStatusDAO.borrarEstado(id, status, "");
            else if (type.equals("FOLIO"))
                CfdiControlStatusDAO.borrarEstado("", status, id);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }
    private static final String GET_UUID_CFDI = 
    "SELECT DISTINCT HXML.UUID UUID FROM CFDI_HIS_DISC_X_MOVID_TMP HDM \n" + 
    "INNER JOIN HIS_MOVEMENTS HM ON HDM.MOV_ID = HM.MOV_ID\n" + 
    "INNER JOIN HIS_INVOICE_X_XML HXML ON HM.APPLY_INVOICE_ID = HXML.INVOICE_ID\n" + 
    "WHERE 1=1 \n" +
    "  AND HM.MOV_APPLY_PERIOD = HM.INVOICE_PERIOD \n " +
    "  AND HDM.HDISC_ID = ? \n" +
    "  AND HXML.UUID IS NOT NULL ";

    
    private static final String GET_UUID_CFDI_FOLIO = 
    "SELECT DISTINCT HIXML.UUID UUID \n" + 
    "        FROM CFDI_HIS_DISC_X_MOVID_TMP HDM \n" + 
    "        INNER JOIN MOVEMENTS HM ON HDM.MOV_ID = HM.MOV_ID\n" + 
    "        INNER JOIN HIS_INVOICE_FOLIOS HIF ON HM.FOL_ID = HIF.FOL_ID\n" + 
    "        INNER JOIN HIS_INVOICE_X_XML HIXML ON (HIXML.INVOICE_ID = HIF.INVOICE_ID)\n" + 
    "        WHERE 1=1 \n" + 
    "           AND HDM.HDISC_ID = ? \n" +
    "           AND HIXML.UUID IS NOT NULL ";
    
    public static List getUUIDCFDI(long HdiscId, String tipo, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add( new Long(HdiscId));
        
        String sSQL = "";
        if(tipo.equals("cuenta")){
            sSQL = GET_UUID_CFDI;
        }else{
            sSQL = GET_UUID_CFDI_FOLIO;
        }
        
        List lTmp = DataAccessObject.select(sSQL, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
        
            return lRet;
        } else
            return new ArrayList();
    }
    private static final String GET_MOVS_X_UUID_CFDI = 
    "SELECT DISTINCT HDM.MOV_ID MOV_ID FROM CFDI_HIS_DISC_X_MOVID_TMP HDM \n" + 
    "INNER JOIN HIS_MOVEMENTS HM ON HDM.MOV_ID = HM.MOV_ID\n" + 
    "INNER JOIN HIS_INVOICE_X_XML HXML ON HM.APPLY_INVOICE_ID = HXML.INVOICE_ID\n" + 
    "WHERE 1=1 \n" +
    "  AND HM.MOV_APPLY_PERIOD = HM.INVOICE_PERIOD \n " +
    "  AND HXML.UUID = ?  \n " +
    "  AND HDM.HDISC_ID = ?";

    private static final String GET_MOVS_X_UUID_CFDI_FOLIO = 
    "SELECT DISTINCT HDM.MOV_ID MOV_ID \n" + 
    "FROM CFDI_HIS_DISC_X_MOVID_TMP HDM \n" + 
    "INNER JOIN MOVEMENTS HM ON HDM.MOV_ID = HM.MOV_ID\n" + 
    "INNER JOIN HIS_INVOICE_FOLIOS HIF ON HM.FOL_ID = HIF.FOL_ID\n" + 
    "INNER JOIN HIS_INVOICE_X_XML HIXML ON (HIXML.INVOICE_ID = HIF.INVOICE_ID)\n" + 
    "WHERE 1=1 \n" + 
    "  AND HIXML.UUID = ? \n" + 
    "  AND HDM.HDISC_ID = ? ";

    public static List getMOVS_X_UUIDCFDI(long HdiscId, String tipo, String UUID, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(UUID);
        lParams.add( new Long(HdiscId));
        
        String sSQL = "";
        if(tipo.equals("cuenta")){
            sSQL = GET_MOVS_X_UUID_CFDI;
        } else{
            sSQL = GET_MOVS_X_UUID_CFDI_FOLIO;
        }
        
        List lTmp = DataAccessObject.select(sSQL, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
        
            return lRet;
        } else
            return new ArrayList();
    }
    
    private static final String GET_MAIN_UUID = 
    "SELECT DISTINCT HXML.UUID FROM MOVEMENTS MOV \n" + 
    "INNER JOIN HIS_MOVEMENTS HM ON MOV.MOV_ID = HM.MOV_ID\n" + 
    "INNER JOIN HIS_INVOICE_X_XML HXML ON HM.APPLY_INVOICE_ID = HXML.INVOICE_ID\n" + 
    "WHERE 1=1 \n" +
    "  AND HM.MOV_APPLY_PERIOD = HM.INVOICE_PERIOD \n " +
    "  AND HM.MOV_ID IN (? ";
    
    public static String getMainUUID(String Movs) throws SQLException {
        List lParams = new ArrayList();
        String[] MovIds = Movs.split(",");
        String sTmp="";
        for(int i = 0; i < MovIds.length; i++){
            sTmp += ",?";
            lParams.add(MovIds[i]); //aqui me quede checar query dinaica EN IN
        }
        sTmp = sTmp.substring(0, sTmp.length() - 2);
        sTmp += ")";
        String sSQL = GET_MAIN_UUID + sTmp;
        
        List lTmp = 
            DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("UUID");
        } else
            return null;
    }
    public static String getXMLComprobante2Node(FacturacionVO voTmp,List lPercTaxes,HashMap map, String tipoDeComprobante,String SubTotal,String Total) throws SQLException {
        String xml="";
        String sDescuento=voTmp.getAmountDiscount();
        String sRFC=map.get(Constants.RFC_COMPANY).toString();
        String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE).toString();
        double Descuento = Double.parseDouble(sDescuento);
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
        
        xml+= "\" \n"+ sTipoCambio+sCurrency+" TipoCambio=\""+Constants.TipoCambio+"\""+sDescuento+" SubTotal=\""+SubTotal+"\""+" Total=\""+Total+"\" "+"MetodoPago=\"" + sMetodoDePago + "\" FormaPago=\""+Constants.FORMA_PAGO_POR_DEFINIR+"\"" + " TipoDeComprobante=\"" + tipoDeComprobante + "\"" + sUbicacion + " Exportacion=\"" + Constants.CFDI_EXPORTACION_NO + "\"" +
        " NoCertificado=\""+ voTmp.getNumberCertificate() +"\" " +
        ">\n"; 
        
        return xml;
    }
    public static String getCadenaOriginalComprobanteString(FacturacionVO voTmp,List lPercTaxes,String formatoFecha,HashMap map, String tipoDeComprobante, String sFolioFactura,String SubTotal,String Total) throws SQLException {
        String sCadenaOriginal="";
        String sDescuento=voTmp.getAmountDiscount();
        String sRFC=map.get(Constants.RFC_COMPANY).toString();;
        String sUbicacion=map.get(Constants.UBICACION_FACTURA_CVE ).toString();
        String sFormaPago = Constants.FORMA_PAGO_POR_DEFINIR;
        String sTCambio = Constants.TipoCambio;
        double Descuento = Double.parseDouble(sDescuento);
        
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
        "|"+SubTotal+sCurrency+"|"+sTCambio+"|"+Total+"|"+
        tipoDeComprobante + "|" + Constants.CFDI_EXPORTACION_NO +
        "|"+sMetodoDePago+
        sDescuento+sTipoCambio+sUbicacion ;
        return sCadenaOriginal;
    }
    
    
    private static final String MERGE_UPD_DISCOUNTS = 
    " MERGE INTO HIS_DISCOUNTS HD " +
    "       USING ( " +
    "            SELECT HD.HDISC_ID ,SUM(M.MOV_AMOUNT_DISCOUNT) MONTO_DESCONTADO "+
    "            FROM MOVEMENTS M " +
    "            INNER JOIN HIS_DISCOUNTS HD ON (HD.HDISC_ID = M.HDISC_ID) " +
    "            WHERE 1=1" + 
    "            AND M.HDISC_ID = ?" +
    "            GROUP BY  HD.HDISC_ID " +
    "            ) D " +
    "       ON (HD.HDISC_ID  = D.HDISC_ID)" +
    " WHEN MATCHED THEN " + 
    "        UPDATE SET HD.HDISC_AMOUNT = D.MONTO_DESCONTADO, HD.HDISC_PERCENT = ROUND((D.MONTO_DESCONTADO * HD.HDISC_PERCENT) / HD.HDISC_AMOUNT,2)" +
    "                   WHERE 1= 1";

    
    /*Función para actualizar el monto total de los descuentos y el porcentaje de descuento en HIS_DISCOUNTS*/
    public static int mergeUpdateHisDiscountsAmount(long HdiscId, Connection con)throws SQLException{
        List lParams = new ArrayList(); 
        lParams.add(new Long(HdiscId)); 
        String sSQL = MERGE_UPD_DISCOUNTS;
        return DataAccessObject.executeUpdate(sSQL,lParams, con, new ConnectorVO());
    }
    
    private static final String GET_UUID_CFDI_PAR = 
    "SELECT DISTINCT HXML.UUID UUID, HDM.MOV_ID FROM CFDI_HIS_DISC_X_MOVID_TMP HDM \n" + 
    "    INNER JOIN MOVEMENTS M ON (M.MOV_ID = (SELECT MOV.MOV_ID_PAR FROM MOVEMENTS MOV WHERE 1=1 AND MOV_ID = HDM.MOV_ID))\n" + 
    "    INNER JOIN HIS_MOVEMENTS HM ON(HM.MOV_ID = M.MOV_ID)\n" + 
    "    INNER JOIN HIS_INVOICE_X_XML HXML ON HM.APPLY_INVOICE_ID = HXML.INVOICE_ID\n" + 
    "    WHERE 1=1 \n" + 
    "    AND HM.MOV_APPLY_PERIOD = HM.INVOICE_PERIOD \n" + 
    "     AND HDM.HDISC_ID = ? \n" +
    "     AND HXML.UUID IS NOT NULL ";
    
    private static final String GET_UUID_CFDI_FOLIO_PAR = 
    "SELECT DISTINCT HIXML.UUID UUID \n" + 
    "            FROM CFDI_HIS_DISC_X_MOVID_TMP HDM \n" + 
    "            INNER JOIN MOVEMENTS HM ON (HM.MOV_ID = (SELECT MOV.MOV_ID_PAR FROM MOVEMENTS MOV WHERE 1=1 AND MOV_ID = HDM.MOV_ID))\n" + 
    "            INNER JOIN HIS_INVOICE_FOLIOS HIF ON HM.FOL_ID = HIF.FOL_ID \n" + 
    "            INNER JOIN HIS_INVOICE_X_XML HIXML ON (HIXML.INVOICE_ID = HIF.INVOICE_ID) \n" + 
    "            WHERE 1=1 \n" + 
    "               AND HDM.HDISC_ID = ? \n" +
    "               AND HIXML.UUID IS NOT NULL ";
    
    public static List getUUIDCFDIPar(long HdiscId, String tipo, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add( new Long(HdiscId));
        
        String sSQL = "";
        if(tipo.equals("cuenta")){
            sSQL = GET_UUID_CFDI_PAR;
        }else{
            sSQL = GET_UUID_CFDI_FOLIO_PAR;
        }
        
        List lTmp = DataAccessObject.select(sSQL, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
        
            return lRet;
        } else
            return new ArrayList();
    }
    private static final String GET_CANCELLED_STATUS_INVOICE_CTA = 
    "select distinct hxml.invoice_id, hxml.cancelled_status \n" + 
    "from his_invoice_x_xml hxml \n" + 
    "inner join movements m on (m.INVOICE_ID = HXML.INVOICE_ID)\n" + 
    "where 1=1\n" + 
    "and hxml.cancelled_status = ?\n" + 
    "and m.mov_id in (?";
    
    private static final String GET_CANCELLED_STATUS_INVOICE_FOLIO = 
    "select distinct hif.invoice_id, HIXML.cancelled_status\n" + 
    "from his_invoice_folios hif\n" + 
    "inner join movements m on (m.FOL_ID = hif.FOL_ID)\n" + 
    "inner join his_invoice_x_xml hixml on (hif.INVOICE_ID = HIXML.INVOICE_ID)\n" + 
    "where 1=1\n" + 
    "and hixml.cancelled_status = ?\n" + 
    "and m.mov_id in (?";
       
    /**
    * Joel Guajardo
    * Método que valida en descuentos: No permitir realizar descuento a factura en proceso de cancelación.
    * Cuenta y Folio.
    **/     
    public static List ValidaInvoiceDisc(String MovIds, String tipo)throws SQLException, SCAException{
       String[] MovIdsTmp = MovIds.split(",");
       String sTmp = "";
       String sSQL = "";
       List lRet = new ArrayList();
       List lParams = new ArrayList();
       lParams.add(Constants.EN_PROCESO_DE_CANCELACION);
       //lParams.add(Constants.RECHAZADA);
       
        for(int i = 0; i < MovIdsTmp.length; i++){
            sTmp += ",?";
            lParams.add(MovIdsTmp[i]); 
        }
        sTmp = sTmp.substring(0, sTmp.length() - 2);
        sTmp += ")";
        
        if(tipo.equals("cuenta")){
            sSQL = GET_CANCELLED_STATUS_INVOICE_CTA + sTmp;
        }else{
            sSQL = GET_CANCELLED_STATUS_INVOICE_FOLIO + sTmp;
        }
        
        
       List lTmp = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());
       if(lTmp.size() != 0){
           for (Iterator i = lTmp.iterator(); i.hasNext(); ){
               lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
           }
           return lRet;
       } else
           return new ArrayList();
    }
    
    private static final String GET_NOTE_CART_TIMBRADOS = 
    "SELECT DXM.*,HI.INVOICE_ID, HI.CCC_PERIOD, CP.CCC_PERIOD\n" + 
    "FROM CFDI_HIS_DISC_X_MOVID_TMP DXM\n" + 
    "INNER JOIN HIS_MOVEMENTS HM ON (DXM.MOV_ID = HM.MOV_ID AND HM.MOV_APPLY_PERIOD = HM.INVOICE_PERIOD) \n" + 
    "INNER JOIN HIS_INVOICE HI ON (HM.INVOICE_ID = HI.INVOICE_ID)\n" + 
    "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = HI.SUB_ID AND CP.SEC_ID = HI.SEC_ID) \n" + 
    "WHERE 1=1 \n" + 
    "AND DXM.HDISC_ID = ? \n" + 
    "AND HI.CCC_PERIOD = CP.CCC_PERIOD\n" + 
    "AND NOT EXISTS\n" + 
    "(\n" + 
    "    SELECT * FROM HIS_INVOICE_X_XML HIX\n" + 
    "    WHERE HI.INVOICE_ID = HIX.INVOICE_ID\n" + 
    ")";
       
    /**
    * Eduardo Garcia
    * Método que valida en descuentos: No permitir realizar descuento a factura no timbrada..
    **/ 
    public static void validateDiscountsHdisc(long HdiscId,Connection conGlobal)throws SQLException, SCAException, 
                                                                           Exception {
        //List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add( new Long(HdiscId));
        //boolean flag = false; 
        
        String sSQL = "";
        sSQL = GET_NOTE_CART_TIMBRADOS;
        
        List lTmp = DataAccessObject.select(sSQL, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
               flagnoTimbrado = true;
        }
        if(flagnoTimbrado){
            //request.setAttribute("errorStatus", 
             //                    "No se puede aplicar descuentos a pagos no timbrados");
            throw new Exception("NO APLICADO: Imposible generar descuento de cargos no timbrados");
        }
        //return flag;
    }
}

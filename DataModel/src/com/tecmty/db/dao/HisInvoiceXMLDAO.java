package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.HisInvoiceXMLDO;
import com.tecmty.db.bean.HisInvoiceXMLVO;
import com.tecmty.db.bean.HisPaymentsXMLDO;
import com.tecmty.util.XML;

import java.io.Reader;
import java.io.StringWriter;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class HisInvoiceXMLDAO extends DataAccessObject{
    private static Log log = LogFactory.getLog(HisInvoiceXMLDAO.class);
    private static final HisInvoiceXMLDO HisInvoice = new HisInvoiceXMLDO();

    public HisInvoiceXMLDAO() {
    }
    
    private static final String IN_NAME_XML =
        " SELECT hixml.XML_NAME, hixml.XML_TEXT\n" + 
        " FROM HIS_INVOICE_X_XML hixml\n" + 
        " INNER JOIN HIS_INVOICE hi\n" + 
        " ON hixml.INVOICE_ID = hi.INVOICE_ID\n" + 
        " WHERE 1=1 AND\n" + 
        " hi.ACC_ID=? AND\n" + 
        " hi.CCC_PERIOD=?";
    private static final String CN_NAME_XML =
        " SELECT hixml.XML_NAME, hixml.XML_TEXT\n" + 
        " FROM HIS_INVOICE_X_XML hixml\n" + 
        " WHERE hixml.CNOTE_ID = ?";
    public static List getXmlNameXML(String accId,String cccPeriod,String tipo) throws SQLException {
            Connection con = null;
            List lRet=new ArrayList();
            lRet=Collections.EMPTY_LIST;
                    try {
                        con = 
                DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                                      Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                                      Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                        PreparedStatement pstmt = con.prepareStatement(tipo.equals("CN") ? CN_NAME_XML : IN_NAME_XML );
                        pstmt.setString(1, accId);
                        if(!tipo.equals("CN"))
                        pstmt.setString(2, cccPeriod);
                        ResultSet rs = pstmt.executeQuery();
                        if (rs.next()) {
                            Reader read = rs.getCharacterStream(2);
                            StringWriter write = new StringWriter();
                            int c = -1;
                            while ((c = read.read()) != -1){
                                write.write(c);
                            }
                            write.flush();
                            String contenido = write.toString();
                            write.close();
                            String name = rs.getString(1);
                            List lTmp = new ArrayList();
                            lTmp.add(new XML(name,contenido));
                            return lTmp;
                        } else {
                            throw new SQLException("Error al leerl el archivo XML");
                        }
                    } catch (Exception e) {
                        log.debug("<<<< ERROR LECTURA DE XML : " + e.getMessage());
                    } finally {
                        try {
                            if (con != null)
                                con.close();
                        } catch (SQLException e) {
                            log.error(e.getMessage());
                        }
                    }
                return lRet;
            
        }
    
    private static final String XML_NAME_CNOTE =
    " SELECT HIXX.XML_NAME\n " + 
    " FROM HIS_INVOICE_X_XML HIXX, HIS_DISCOUNTS HI \n " + 
    " WHERE 1=1 \n " + 
    " AND HI.CNOTE_ID = HIXX.CNOTE_ID \n " + 
    " AND HI.CNOTE_ID = ? ";
    
    public static String getNameXMLByCNote(String cNoteId) throws SQLException{
        List lParams = new ArrayList();
        lParams.add(cNoteId);
        List lRet= select(XML_NAME_CNOTE, lParams,null, new ConnectorVO());
        return ((HisInvoiceXMLDO)lRet.get(0)).getXmlName();
    }
    
    private static final String XML_NAME_INVOICE_ACC =
    " SELECT HIXX.XML_NAME\n " + 
    " FROM HIS_INVOICE_X_XML HIXX, HIS_INVOICE HI,ACCOUNTS A \n " + 
    " WHERE 1=1 \n " + 
    " AND HIXX.INVOICE_ID=HI.INVOICE_ID \n " + 
    " AND A.ACC_ID = HI.ACC_ID \n " + 
    " AND A.ACC_ID = ? \n " + 
    " AND HI.CCC_PERIOD = ?";
    
    public static String getNameXMLByInvoiceAcc(String accId,String cccPeriod) throws SQLException{
        List lParams = new ArrayList();
        lParams.add(accId);
        lParams.add(cccPeriod);
        List lRet= select(XML_NAME_INVOICE_ACC, lParams,null, new ConnectorVO());
        return ((HisInvoiceXMLDO)lRet.get(0)).getXmlName();
    }
    
    private static final String XML_NAME_INVOICE_FOLIO =
    " SELECT HIXX.XML_NAME \n" + 
    " FROM HIS_INVOICE_X_XML HIXX, HIS_INVOICE_FOLIOS HF \n" + 
    " WHERE 1=1 \n" + 
    " AND HF.FOL_ID = HIXX.FOL_ID \n" + 
    " AND HF.INVOICE_ID = HIXX.INVOICE_ID \n" + 
    " AND HF.FOL_ID = ? \n" + 
    " AND HF.INVOICE_ID = ?";
    
    public static String getNameXMLByInvoiceFolio(String folId,String invoiceId) throws SQLException{
        List lParams = new ArrayList();
        lParams.add(folId);
        lParams.add(invoiceId);
        List lRet= select(XML_NAME_INVOICE_FOLIO, lParams,null, new ConnectorVO());
        return ((HisInvoiceXMLDO)lRet.get(0)).getXmlName();
    }
    
    private static final String XML_BY_FOLID =
    " SELECT HIX.XML_NAME, HIX.XML_TEXT \n" + 
    "  FROM HIS_INVOICE_FOLIOS HIF JOIN HIS_INVOICE_X_XML HIX \n" + 
    "       ON (HIF.INVOICE_ID = HIX.INVOICE_ID) \n" + 
    " WHERE HIF.FOL_ID = ? ";
    public static List getNameAndContentXMLByInvoiceFolio(String folId) throws SQLException{
        Connection con = null;
        List lRet=new ArrayList();
        lRet=Collections.EMPTY_LIST;
                try {
                    con = 
            DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                                  Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                                  Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                    PreparedStatement pstmt = con.prepareStatement(XML_BY_FOLID);
                    pstmt.setString(1, folId);
                    ResultSet rs = pstmt.executeQuery();
                    if (rs.next()) {
                        Reader read = rs.getCharacterStream(2);
                        StringWriter write = new StringWriter();
                        int c = -1;
                        while ((c = read.read()) != -1){
                            write.write(c);
                        }
                        write.flush();
                        String contenido = write.toString();
                        write.close();
                        String name = rs.getString(1);
                        List lTmp = new ArrayList();
                        lTmp.add(new XML(name,contenido));
                        return lTmp;
                    } else {
                        throw new SQLException("Error al leerl el archivo XML");
                    }
                } catch (Exception e) {
                    log.debug("<<<< ERROR LECTURA DE XML : " + e.getMessage());
                } finally {
                    try {
                        if (con != null)
                            con.close();
                    } catch (SQLException e) {
                        log.error(e.getMessage());
                    }
                }
            return lRet;
    }
    
    private static final String XML_NAME_INVOICE_SUB_SEC =
    " SELECT HIXX.XML_NAME \n" + 
    " FROM HIS_INVOICE_X_XML HIXX, HIS_INVOICE HI, ACCOUNTS A, LOTS L \n" + 
    " WHERE 1=1 \n" + 
    " AND HIXX.INVOICE_ID=HI.INVOICE_ID \n" + 
    " AND (HI.SUB_ID = L.SUB_ID AND HI.SEC_ID = L.SEC_ID) \n" + 
    " AND A.ACC_ID = HI.ACC_ID \n" + 
    " AND A.LOT_ID = L.LOT_ID \n" + 
    " AND HI.SUB_ID = ? \n" + 
    " AND HI.SEC_ID = ? \n" + 
    " AND HI.CCC_PERIOD = ? ";
    
    public static String getNameXMLByInvoiceSubSec(String subId, String secId, String period) throws SQLException{
        List lParams = new ArrayList();
        lParams.add(subId);
        lParams.add(secId);
        lParams.add(period);
        List lRet= select(XML_NAME_INVOICE_SUB_SEC, lParams,null, new ConnectorVO());
        return ((HisInvoiceXMLDO)lRet.get(0)).getXmlName();
    }
    
    private static final String UPDATE_SEND_DATE = 
        "UPDATE HIS_INVOICE_X_XML " +
        "SET SEND_DATE = sysdate " +
        "WHERE INVOICE_ID = ? ";

    public static String updateSendDate(String invoiceId) throws SCAException {
        String sRet = "";
        try {
            Connection con;
            con = 
    DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            try {
                ArrayList lParams = new ArrayList();
                lParams.add(invoiceId);
                DataAccessObject.executeUpdate(UPDATE_SEND_DATE, lParams, 
                                               con, new ConnectorVO());
                con.commit();
                //con.rollback();
                sRet = "OK";
            } catch (Exception e) {
                log.error(e.getMessage());
                log.debug(e.getMessage());
                con.rollback();
                sRet = "ERROR";
            } finally {
                if (con != null)
                    con.close();
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return sRet;
    }
    
    private static final String UPDATE_SEND_STATUS = 
        "UPDATE HIS_INVOICE_X_XML " +
        "SET SEND_STATUS = ? " +
        "WHERE INVOICE_ID IN (? ";
        
    private static final String UPDATE_SEND_STATUS_EXITOSO = 
        "UPDATE HIS_INVOICE_X_XML " +
        "SET SEND_STATUS = ?, SEND_DATE = sysdate " +
        "WHERE INVOICE_ID IN (? ";

    public static String updateStatus(String invoiceId,String status) throws SCAException {
        String sRet = "";
        try {
            Connection con;
            String[] invoice=invoiceId.split(",");
            String sTmp="";
            
            con = 
    DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            try {
                ArrayList lParams = new ArrayList();
                lParams.add(status);
                for(int i = 0; i < invoice.length; i++){
                    sTmp += ",?";
                    lParams.add(invoice[i]);
                }
                sTmp = sTmp.substring(0, sTmp.length() - 2);
                sTmp += ")";
                DataAccessObject.executeUpdate( (status.equals("E")? UPDATE_SEND_STATUS_EXITOSO:UPDATE_SEND_STATUS) + sTmp, lParams, 
                                               con, new ConnectorVO());
                con.commit();
                //con.rollback();
                sRet = "OK";
            } catch (Exception e) {
                log.error(e.getMessage());
                log.debug(e.getMessage());
                con.rollback();
                sRet = "ERROR";
            } finally {
                if (con != null)
                    con.close();
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return sRet;
    }
    
    private static final String UPDATE_SEND_ERROR = 
        "UPDATE HIS_INVOICE_X_XML " +
        "SET SEND_ERROR = ? " +
        "WHERE INVOICE_ID IN (? ";
    
    public static String updateSendError(String invoiceId,String error) throws SCAException {
        String sRet = "";
        try {
            Connection con;
            String[] invoice=invoiceId.split(",");
            String sTmp="";
            
            con = 
    DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            try {
                ArrayList lParams = new ArrayList();
                lParams.add(error);
                for(int i = 0; i < invoice.length; i++){
                    sTmp += ",?";
                    lParams.add(invoice[i]);
                }
                sTmp = sTmp.substring(0, sTmp.length() - 2);
                sTmp += ")";
                DataAccessObject.executeUpdate( UPDATE_SEND_ERROR + sTmp, lParams, 
                                               con, new ConnectorVO());
                con.commit();
                //con.rollback();
                sRet = "OK";
            } catch (Exception e) {
                log.error(e.getMessage());
                log.debug(e.getMessage());
                con.rollback();
                sRet = "ERROR";
            } finally {
                if (con != null)
                    con.close();
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return sRet;
    }
    
    // En el Servidor

    private static final String INVOICE_CORREOS_SQL =
    "SELECT cli.CLN_EMAIL, cli.CLN_NAME, cli.CLN_LNAME_1, cli.CLN_LNAME_2, his.ACC_ID, hixml.XML_NAME, hixml.INVOICE_ID, hixml.FOLIO, \n" + 
    "        (SELECT gp.VALUE\n" + 
    "		FROM GENERAL_PARAMETERS gp\n" + 
    "		WHERE gp.NAME='FACT_INVOICES_PATH' )||\n" + 
    "		TO_CHAR(TO_DATE (his.CCC_PERIOD,'YYYYMM'),'YYYY')||\n" + 
    "		'/'||\n" + 
    "		TO_CHAR(TO_DATE (his.CCC_PERIOD,'YYYYMM'),'MM')||\n" + 
    "		'/'||\n" + 
    "		his.SUB_ID||\n" + 
    "		'/'||\n" + 
    "		his.SEC_ID||\n" + 
    "		'/'||\n" + 
    "		his.CCC_PERIOD||\n" + 
    "		'_'||\n" + 
    "		LPAD(his.acc_id,6,'0')||\n" + 
    "		'.pdf' PATH" +
    " FROM HIS_INVOICE his\n" + 
    "INNER JOIN HIS_INVOICE_X_XML hixml\n" + 
    "ON his.INVOICE_ID =hixml.INVOICE_ID\n" + 
    "INNER JOIN CLIENTS cli\n" + 
    "ON his.CLN_ID = cli.CLN_ID\n" + 
    "WHERE (his.SUB_ID=?) AND (his.SEC_ID=?) AND (his.CCC_PERIOD=?) AND(cli.CLN_EMAIL like '%@%') AND (hixml.SEND_STATUS != ? OR hixml.SEND_STATUS is null)";
    
    /**
     * Regresa una lista de correos de un sistema de un periodo y sector dado
     * @author Leopoldo Benavente Cadena
     * @param  periodo      Perido de la empresa
     * @param  sector       Sector de la empresa
     * @param  subsistema   Subsistema de la empresa
     * @return              Lista de Correos para enviarlos
     * @throws SQLException Si regresa una excepcion de ese tipo
     */
    public static List getInvoiceCorreos(String periodo,String sector,String subsistema, String param) throws SQLException{
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        List lParams = new ArrayList();
        lParams.add(subsistema);
        lParams.add(sector);    
        lParams.add(periodo);
        lParams.add(param);
        try {
            lTmp = DataAccessObject.select(INVOICE_CORREOS_SQL, lParams, null, connectorVO);
            if (lTmp.size() != 0) {
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    lRet.add(HisInvoiceXMLVO.buildFromDO((HashMap)i.next()));
                }
            }
        } catch (SQLException e) {
            return Collections.EMPTY_LIST;
        }
        return lRet;
    }
    
    private static final String SUB_SEC="SELECT lt.SUB_ID SUBSISTEMA, lt.SEC_ID SECTOR FROM HIS_INVOICE hi\n" + 
    " JOIN LOTS lt\n" + 
    " ON(hi.LOT_ID=lt.LOT_ID )\n" + 
    " WHERE hi.ACC_ID = ?";
    
    public static List getSubSec(String accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(accId);
        return select(SUB_SEC, lParams,null, new ConnectorVO());
    }
    
    private static final String CORREOS_HORA_SQL = 
        "SELECT COUNT(INVOICE_ID) " +
        "FROM HIS_INVOICE_X_XML " +
        "WHERE SEND_DATE+1/24 > sysdate";
    public static List getEnviadosHaceUnaHora() throws SQLException{
        List lParams = new ArrayList();
        return select(CORREOS_HORA_SQL, lParams,null, new ConnectorVO());
    }
    
    private static final String CORREOS_PENDIENTE_SQL = 
        "SELECT COUNT(INVOICE_ID) " +
        "FROM HIS_INVOICE_X_XML " +
        "WHERE SEND_STATUS = 'P' ";
    public static List getCorreosPendientes() throws SQLException{
        List lParams = new ArrayList();
        return select(CORREOS_PENDIENTE_SQL, lParams,null, new ConnectorVO());
    }
    
    private static final String CORREOS_HORA_MAS_PENDIENTE_SQL = 
        "SELECT COUNT(INVOICE_ID) TOTAL\n" + 
        "FROM HIS_INVOICE_X_XML\n" + 
        "WHERE 1=1\n" + 
        "AND (SEND_STATUS = 'P'and SEND_DATE IS NULL)\n" + 
        "OR (SEND_STATUS = 'E' AND SEND_DATE BETWEEN sysdate-(1/24) AND sysdate)";
    public static List getCorreosPorEnviar() throws SQLException{
        List lParams = new ArrayList();
        return select(CORREOS_HORA_MAS_PENDIENTE_SQL, lParams,null, new ConnectorVO());
    }
    
    private static final String GENPARAMS_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static List getParameters(String parametro) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(parametro);
        return select(GENPARAMS_SQL, lParams,null, new ConnectorVO());
    }
    
    private static final String GET_STATUS_PDF_SQL = 
        "SELECT STATUS FROM PDF_CONTROL WHERE SUB_ID = ? AND SEC_ID=? AND CCC_PERIOD = ? ";

    public static List getStatusPDF(String sub,String sec, String period) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(sub);
        lParams.add(sec);
        lParams.add(period);
        return select(GET_STATUS_PDF_SQL, lParams,null, new ConnectorVO());
    }
    
    public static List select(HisInvoiceXMLDO doFilter, HisInvoiceDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisInvoice, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisInvoiceXMLDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static final String NAME_XML_SQL =
    "SELECT hixml.XML_NAME " +
    "FROM HIS_INVOICE hi " +
    "JOIN HIS_INVOICE_X_XML hixml " +
    "ON(hi.INVOICE_ID = hixml.INVOICE_ID) " +
    "WHERE hi.INVOICE_ID = ?";
    public static List getNameXML(String invoiceId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(invoiceId);
        return select(NAME_XML_SQL, lParams,null, new ConnectorVO());
    }
    
    private static final String UPDATE_SEND_DATE_LOTES = 
        "UPDATE HIS_INVOICE_X_XML " +
        "SET SEND_DATE = sysdate " +
        "WHERE INVOICE_ID IN (? ";

    public static void updateDateLotes(String invoiceId) throws SCAException {
        String sRet = "";
        try {
            Connection con;
            String[] invoice=invoiceId.split(",");
            String sTmp="";
            
            con = 
        DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            try {
                ArrayList lParams = new ArrayList();
                for(int i = 0; i < invoice.length; i++){
                    sTmp += ",?";
                    lParams.add(invoice[i]);
                }
                sTmp = sTmp.substring(0, sTmp.length() - 2);
                sTmp += ")";
                DataAccessObject.executeUpdate(UPDATE_SEND_DATE_LOTES + sTmp, lParams, 
                                               con, new ConnectorVO());
                con.commit();
                //con.rollback();
                sRet = "OK";
            } catch (Exception e) {
                log.error(e.getMessage());
                log.debug(e.getMessage());
                con.rollback();
                sRet = "ERROR";
            } finally {
                if (con != null)
                    con.close();
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }
    private static final String GET_SERIE_FOLIO_INFO=
        
        "SELECT HIXML.DATETIME_EMISSION, HIXML.XML_NAME, HI.ACC_ID, HIF.FOL_ID, \n" + 
        "       CASE WHEN HI.INVOICE_ID IS NOT NULL\n" + 
        "        THEN 'FACTURA_CUENTA'\n" + 
        "        ELSE\n" + 
        "            CASE WHEN HIF.INVOICE_ID IS NOT NULL\n" + 
        "                THEN 'FACTURA_CLIENTE'\n" + 
        "                ELSE CASE WHEN HD.CNOTE_ID IS NOT NULL AND HD.ACC_ID IS NOT NULL\n" + 
        "                        THEN 'NOTA_CREDITO_CUENTA'\n" + 
        "                        ELSE CASE WHEN HD.CNOTE_ID IS NOT NULL AND HD.FOL_ID IS NOT NULL\n" + 
        "                                THEN 'NOTA_CREDITO_CLIENTE'\n" + 
        "                                ELSE 'NA'\n" + 
        "                             END\n" + 
        "                     END\n" + 
        "            END \n" + 
        "       END TIPO_DOC_FISCAL, \n" + 
        "       HI.INVOICE_ID INVOICE_ID_CUENTA, \n" + 
        "       HIF.INVOICE_ID INVOICE_ID_CLIENTE, \n" + 
        "       HD.CNOTE_ID,\n" + 
        "       CA.CLN_ID CLN_FACT_CUENTA, CA.CLN_EMAIL EMAIL_FACT_CUENTA,\n" + 
        "       CA.CLN_LNAME_1||' '||CA.CLN_LNAME_2||' '||CA.CLN_NAME  NOMBRE_FACT_CUENTA,\n" + 
        "       CF.CLN_ID CLN_FACT_CLIENTE, CF.CLN_EMAIL EMAIL_FACT_CLIENTE,\n" + 
        "       CF.CLN_LNAME_1||' '||CF.CLN_LNAME_2||' '||CF.CLN_NAME NOMBRE_FACT_CLIENTE,\n" + 
        "       CDA.CLN_ID CLN_DESC_CUENTA, CDA.CLN_EMAIL EMAIL_DESC_CUENTA,\n" + 
        "       CDA.CLN_LNAME_1||' '||CDA.CLN_LNAME_2||' '||CDA.CLN_NAME NOMBRE_DESC_CUENTA,\n" + 
        "       CDF.CLN_ID CLN_DESC_CLIENTE, CDF.CLN_EMAIL EMAIL_DESC_CLIENTE,\n" + 
        "       CDF.CLN_LNAME_1||' '||CDF.CLN_LNAME_2||' '||CDF.CLN_NAME NOMBRE_DESC_CLIENTE,\n" +
        "       HIXML.SERIE, HIXML.FOLIO \n" + 
        "  FROM HIS_INVOICE_X_XML HIXML \n" + 
        "LEFT JOIN HIS_INVOICE HI ON (HIXML.INVOICE_ID = HI.INVOICE_ID)\n" + 
        "LEFT JOIN HIS_INVOICE_FOLIOS HIF ON (HIXML.INVOICE_ID = HIF.INVOICE_ID)\n" + 
        "LEFT JOIN HIS_DISCOUNTS HD ON (HIXML.CNOTE_ID = HD.CNOTE_ID)\n" + 
        "LEFT JOIN CLIENTS CA ON (HI.CLN_ID = CA.CLN_ID)\n" + 
        "LEFT JOIN CLIENTS CF ON (HIF.CLN_INVOICE_ID = CF.CLN_ID)\n" + 
        "LEFT JOIN ACCOUNTS DA ON (HD.ACC_ID = DA.ACC_ID)\n" + 
        "LEFT JOIN CLIENTS CDA ON (CDA.CLN_ID = DA. CLN_ID)\n" + 
        "LEFT JOIN FOLIOS DF ON (DF.FOL_ID = HD.FOL_ID)\n" + 
        "LEFT JOIN CLIENTS CDF ON (CDF.CLN_ID = DF.CLN_ID)\n" + 
        " WHERE 1=1\n" +
        " AND (HD.HDISC_STATUS IS NULL OR (HD.HDISC_STATUS IS NOT NULL AND HD.HDISC_STATUS != 'CANCELADO POR SISTEMA'))\n" + 
        " AND (HIF.INVOICE_STATUS IS NULL OR (HIF.INVOICE_STATUS IS NOT NULL AND HIF.INVOICE_STATUS != 'CANCELADO'))\n" + 
        " AND DOCUMENT_TYPE in (?,?,?) \n" + 
        " AND HIXML.SERIE = ? AND HIXML.FOLIO = ? ";
           
        public static HisInvoiceXMLVO getInfoCFDI(String serie, String folio, Connection con) throws SQLException{
            HisInvoiceXMLVO voRet = null;
            List lParams = new ArrayList();
            lParams.add( Constants.CFDI_DOC_TYPE );
            lParams.add( Constants.CFDI_DOC_TYPE_33 );
            lParams.add( Constants.CFDI_VERSION_40);
            lParams.add(serie);
            lParams.add( folio );
            for(Iterator i = DataAccessObject.select( GET_SERIE_FOLIO_INFO , lParams, con, new ConnectorVO()).iterator(); i.hasNext();){
                //TODO llenar el bean con la info necesaria
                HashMap hmTmp = (HashMap)i.next();
                HisInvoiceXMLVO voTmp = (HisInvoiceXMLVO)HisInvoiceXMLVO.buildFromDO(hmTmp);
                if(voTmp.getTipoDocFiscal().equals("FACTURA_CUENTA")){
                    voTmp.setInvoiceId( ((Double)hmTmp.get("INVOICE_ID_CUENTA")).longValue() );
                    voTmp.setNombre( (String)hmTmp.get("NOMBRE_FACT_CUENTA") );
                    voTmp.setEmail( (String)hmTmp.get("EMAIL_FACT_CUENTA") );
                }
                if(voTmp.getTipoDocFiscal().equals("FACTURA_CLIENTE")){
                    voTmp.setInvoiceId( ((Double)hmTmp.get("INVOICE_ID_CLIENTE")).longValue() );
                    voTmp.setNombre( (String)hmTmp.get("NOMBRE_FACT_CLIENTE") );
                    voTmp.setClnInvoiceId(((Double)hmTmp.get("CLN_FACT_CLIENTE")).longValue() );
                    voTmp.setEmail( (String)hmTmp.get("EMAIL_FACT_CLIENTE") );
                }
                if(voTmp.getTipoDocFiscal().equals("NOTA_CREDITO_CUENTA")){
                    voTmp.setCnoteId( ((Double)hmTmp.get("CNOTE_ID")).longValue() );
                    voTmp.setNombre( (String)hmTmp.get("NOMBRE_DESC_CUENTA") );
                    voTmp.setEmail( (String)hmTmp.get("EMAIL_DESC_CUENTA") );
                }
                if(voTmp.getTipoDocFiscal().equals("NOTA_CREDITO_CLIENTE")){
                    voTmp.setCnoteId( ((Double)hmTmp.get("CNOTE_ID")).longValue() );
                    voTmp.setNombre( (String)hmTmp.get("NOMBRE_DESC_CLIENTE") );
                    voTmp.setEmail( (String)hmTmp.get("EMAIL_DESC_CLIENTE") );
                }
                //En caso de que sea NA el valor en Tipo de Documento Fiscal, significa que
                //no es un CFDI válido (esta cancelado)
                if(!voTmp.getTipoDocFiscal().equals("NA"))
                    voRet = voTmp;
            }
            return voRet;
        }
    private static final String CORREO_SQL =
    " SELECT hixml.SERIE AS SERIE, hixml.FOLIO AS FOLIO, cl.CLN_EMAIL AS EMAIL, hixml.SEND_ERROR AS ERROR\n" + 
    "    FROM HIS_INVOICE_X_XML hixml \n" + 
    "    JOIN HIS_INVOICE hi\n" + 
    "    ON(hixml.INVOICE_ID = hi.INVOICE_ID)\n" + 
    "    JOIN CLIENTS cl\n" + 
    "    ON ( hi.CLN_ID=cl.CLN_ID )\n" + 
    "    WHERE hixml.INVOICE_ID = ?";    
    
    
    public static List getInfoCorreo(String invoiceId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(invoiceId);
        return select(CORREO_SQL, lParams,null, new ConnectorVO());
    }
    
    private static final String CORREO_SQL_REGISTRO_LECTURAS =
    " SELECT hixml.SERIE AS SERIE, hixml.FOLIO AS FOLIO, cl.CLN_EMAIL AS EMAIL, hixml.SEND_ERROR AS ERROR\n" + 
    "    FROM HIS_INVOICE_X_XML hixml \n" + 
    "    JOIN HIS_INVOICE hi\n" + 
    "    ON(hixml.INVOICE_ID = hi.INVOICE_ID)\n" + 
    "    JOIN CLIENTS cl\n" + 
    "    ON ( hi.CLN_ID=cl.CLN_ID )\n" + 
    "    WHERE hixml.SEND_STATUS LIKE 'F' \n" +
    "    AND hi.SUB_ID = ? \n" +
    "    AND hi.SEC_ID = ? \n" +
    "    AND hi.CCC_PERIOD = ? ";  
    
    
    public static List getInfoCorreos(String subId, String subSec, String cccPeriod) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        List lRet = new ArrayList();
        lParams.add(new Long(Long.parseLong(subId)));
        lParams.add(new Long(Long.parseLong(subSec)));
        lParams.add(new Long(Long.parseLong(cccPeriod)));
        try {
            lTmp = DataAccessObject.select(CORREO_SQL_REGISTRO_LECTURAS, lParams, null, connectorVO);
            if (lTmp.size() != 0) {
                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    lRet.add(HisInvoiceXMLVO.buildFromDO((HashMap)i.next()));
                }
            }
        } catch (SQLException e) {
            return Collections.EMPTY_LIST;
            //throw e;
        }
        return lRet;
    
        //return select(CORREO_SQL_REGISTRO_LECTURAS, lParams,null, new ConnectorVO());        
    }
    
    public static int update(HisInvoiceXMLDO doNewVal, HisInvoiceXMLDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       connectorVO);
    }
}
package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisInvoiceFoliosDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisInvoiceFoliosDAO extends DataAccessObject {
    private static final HisInvoiceFoliosDO HIFolios = new HisInvoiceFoliosDO();
    public HisInvoiceFoliosDAO() {
    }
    
    public static List select(HisInvoiceFoliosDO doFilter, HisInvoiceFoliosDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HIFolios, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisInvoiceFoliosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(HisInvoiceFoliosDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HIFolios, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisInvoiceFoliosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisInvoiceFoliosDO doNewVal, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doNewVal, conGlobal, new ConnectorVO());
    }

    public static int delete(HisInvoiceFoliosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(HIFolios, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(HIFolios, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(HisInvoiceFoliosDO doNewVal, HisInvoiceFoliosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    
    
    private static final String UPDATE_NAME_INVOICE =
        "UPDATE HIS_INVOICE_X_XML SET XML_NAME = ? WHERE INVOICE_ID = ?";
        
    public static int updateN(String name, String invoice, 
                             Connection con) throws SQLException {
        List params = new ArrayList();
        params.add(name);
        params.add(invoice);
        return DataAccessObject.executeUpdate(UPDATE_NAME_INVOICE, params, con, new ConnectorVO());
    }
    
    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";
    
    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, con, new ConnectorVO()).get(0)).get("VAL"))).longValue();
    }
    
    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";
    
    public static String printFact(long folId, long clnInvoiceId,UserSession user, 
                                  Connection con) throws SQLException {
         long seq;
         String sTmp = "";

         sTmp = "USER_ID=" + user.getUserId() + "&p_FOL_ID=" + folId + "&p_CLN_INVOICE_ID=" + clnInvoiceId;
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
    
    private static final String GET_INVOICE_DOC_TYPE = 
    "SELECT HIXML.DOCUMENT_TYPE\n" + 
    "FROM FOLIOS F\n" + 
    "INNER JOIN HIS_INVOICE_FOLIOS HIF ON (F.FOL_ID = HIF.FOL_ID)\n" + 
    "INNER JOIN HIS_INVOICE_X_XML HIXML ON (HIF.INVOICE_ID = HIXML.INVOICE_ID)\n" + 
    "WHERE 1=1\n" + 
    "AND F.FOL_ID = ? \n" + 
    "AND HIF.INVOICE_STATUS IN( ?, ? ) ";
    
    public static boolean isCFDI(String folId)throws SQLException{
        boolean bRet = false;
        List lParams = new ArrayList();
        lParams.add( folId );
        lParams.add( Constants.FACTURADO );
        lParams.add( Constants.POR_IMPRIMIR );
        for(Iterator it = DataAccessObject.select(GET_INVOICE_DOC_TYPE, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            HashMap hmTmp = (HashMap) it.next();
            if( hmTmp.get("DOCUMENT_TYPE") != null && ( ((String)hmTmp.get("DOCUMENT_TYPE")).equals(Constants.CFDI_DOC_TYPE) || ((String)hmTmp.get("DOCUMENT_TYPE")).equals(Constants.CFDI_DOC_TYPE_33) || ((String)hmTmp.get("DOCUMENT_TYPE")).equals(Constants.CFDI_VERSION_40) ) ){
                bRet = true;
            }
        }
        return bRet;
    }
}

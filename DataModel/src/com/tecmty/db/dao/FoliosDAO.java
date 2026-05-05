package com.tecmty.db.dao;

import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FoliosDO;
import com.tecmty.db.bean.FoliosVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class FoliosDAO extends DataAccessObject {
    private static final FoliosDO Folios = new FoliosDO();

    public FoliosDAO() {
    }

    public static List select(FoliosDO doFilter, FoliosDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Folios, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(FoliosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(FoliosDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Folios, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(FoliosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(FoliosDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(FoliosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Folios, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Folios, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(FoliosDO doNewVal, FoliosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String voSQL = 
        "SELECT F.FOL_ID, F.CLN_ID, C.CLN_NAME, C.CLN_LNAME_1, C.CLN_LNAME_2, " + 
        "C.CLN_FISCAL_ADDR, C.CLN_RFC, C.CLN_CURP, C.CLN_TEL, C.CLN_TEL_2, C.CLN_TEL_CEL, " + 
        "C.CLN_EMAIL, F.CREATED_DATETIME " + 
        "  FROM FOLIOS F INNER JOIN CLIENTS C ON (F.CLN_ID = " + " C.CLN_ID) ";

    public static List getVO(DataObject doFilter, 
                             String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        
        for (Iterator i = 
             select(voSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(FoliosVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        FoliosVO doTmp = (FoliosVO)doFilter;
        if (doTmp.getFolId() > 0)
            hmRet.put("a.acc_id", new Long(doTmp.getFolId()));
        if (doTmp.getClnId() > 0)
            hmRet.put("a.cln_id", new Long(doTmp.getClnId()));
        if (doTmp.getCreatedDateTime() != null)
            hmRet.put("f.created_datetime", (doTmp.getCreatedDateTime()));
        if (doTmp.getClnName() != null && !doTmp.getClnName().equals(""))
            hmRet.put("c.cln_name", new String(doTmp.getClnName()));
        if (doTmp.getClnApPat() != null && !doTmp.getClnApPat().equals(""))
            hmRet.put("c.cln_lname_1", new String(doTmp.getClnApPat()));
        if (doTmp.getClnApMat() != null && !doTmp.getClnApMat().equals(""))
            hmRet.put("c.cln_lname_2", new String(doTmp.getClnApMat()));
        if (doTmp.getClnDirFis() != null && !doTmp.getClnDirFis().equals(""))
            hmRet.put("c.cln_fiscal_addr", new String(doTmp.getClnDirFis()));
        if (doTmp.getClnRFC() != null && !doTmp.getClnRFC().equals(""))
            hmRet.put("c.cln_rfc", new String(doTmp.getClnRFC()));
        if (doTmp.getClnCURP() != null && !doTmp.getClnCURP().equals(""))
            hmRet.put("c.cln_curp", new String(doTmp.getClnCURP()));
        if (doTmp.getClnTel() != null && !doTmp.getClnTel().equals(""))
            hmRet.put("c.cln_tel", new String(doTmp.getClnTel()));
        if (doTmp.getClnTel2() != null && !doTmp.getClnTel2().equals(""))
            hmRet.put("c.cln_tel_2", new String(doTmp.getClnTel2()));
        if (doTmp.getClnTelCel() != null && !doTmp.getClnTelCel().equals(""))
            hmRet.put("c.cln_tel_cel", new String(doTmp.getClnTelCel()));
        if (doTmp.getClnEMail() != null && !doTmp.getClnEMail().equals(""))
            hmRet.put("c.cln_email", new String(doTmp.getClnEMail()));
        return hmRet;
    }

    private static final String CLIENT_ID_FOLIOS_SQL = 
        "SELECT CLN_ID FROM FOLIOS WHERE FOL_ID = ?";

    public static long getClientIdFolios(long lFolId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lFolId));
        return ((Double)((HashMap)select(CLIENT_ID_FOLIOS_SQL, lParams, null, 
                                         new ConnectorVO()).get(0)).get("CLN_ID")).longValue();
    }

    private static final String CLIENT_ID_FOLIOS_NOTI_SQL = 
        "SELECT CLN_ID FROM FOLIOS F INNER JOIN INSPECTIONS I ON (I.FOL_ID=F.FOL_ID) WHERE I.INS_ID = ?";

    public static long getClientIdFoliosNOTI(long lNotiId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lNotiId));
        List lTmp = 
            select(CLIENT_ID_FOLIOS_NOTI_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CLN_ID")).longValue();
        } else
            return 0L;

    }
    private static final String SQL_GET_FOLIO_ID = 
        "SELECT SEQ_FOLIOS.NEXTVAL FOLIO_ID FROM DUAL";

    public static long getFolioID() throws SQLException {
        return ((Double)((HashMap)select(SQL_GET_FOLIO_ID, null, 
                                         new ConnectorVO()).get(0)).get("FOLIO_ID")).longValue();
    }

    private static final String FOLIOS_VO_SQL = 
        "SELECT C.CLN_EMAIl, F.FOL_ID, C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' '|| C.CLN_NAME AS CLN_NAME, C.CLN_FISCAL_ADDR, C.CLN_RFC," +
        "DECODE(CCR.CVE_CFDI_REGIMEN,NULL,NULL,CCR.CVE_CFDI_REGIMEN || ' - ' || CCR.DESCRIPTION)CFDI_REGIMEN, "+
        "DECODE(CCR.CVE_CFDI_REGIMEN,NULL,NULL,CCR.CVE_CFDI_REGIMEN|| ' - ' ||CCR.DESCRIPTION)CFDI_REGIMEN, "+
        "DECODE(CCR.CVE_CFDI_REGIMEN,NULL,NULL,CCR.CVE_CFDI_REGIMEN|| ' - ' ||CCR.DESCRIPTION)CFDI_REGIMEN, "+
        "       F.CREATED_DATETIME " + 
        "FROM FOLIOS F INNER JOIN CLIENTS C ON (F.CLN_ID = C.CLN_ID) "+
        "LEFT JOIN CAT_CFDI_REGIMEN CCR ON(C.CFDI_REGIMEN = CCR.CVE_CFDI_REGIMEN)";

    public static FoliosVO getFolioVO(FoliosVO voFilter) throws SQLException {
        FoliosVO voRet = null;
        HashMap hmFilter = do2hmFilterFolio(voFilter);
        List lTmp = 
            select(FOLIOS_VO_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (FoliosVO)FoliosVO.buildFromDO(hmRow);
        }
        return voRet;
    }

    private static HashMap do2hmFilterFolio(FoliosVO voFilter) {
        HashMap hmRet = new HashMap();
        FoliosVO doTmp = voFilter;
        if (doTmp.getFolId() > -1)
            hmRet.put("F.FOL_ID", new Long(doTmp.getFolId()));
        return hmRet;
    }
    
   
    
    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";
    
    
    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, con, new ConnectorVO()).get(0)).get("VAL"))).longValue();
    }
    

        
    private static final String INSERT_KEY_VALUES = 
        "INSERT INTO REPORT_KEY_VALUES (KEY_VALUE, DTR_ID) VALUES (?, ?)";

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
             con.commit();
         } catch (SQLException e) {
             throw e;
         }
         return Long.toString(seq);
    }
        

    


}

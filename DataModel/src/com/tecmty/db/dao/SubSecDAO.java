package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CfdiLogErrorVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.SubSecCtasVO;
import com.tecmty.db.bean.SubSecDO;
import com.tecmty.db.bean.SubSecVO;

import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class SubSecDAO extends DataAccessObject {
    private static final SubSecDO SubSec = new SubSecDO();

    public SubSecDAO() {
    
    }

    public static List select(SubSecDO doFilter, SubSecDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(SubSec, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(SubSecDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(SubSecDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(SubSecDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(SubSec, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(SubSec, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(SubSecDO doNewVal, SubSecDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String SUBSEC_VO_SQL = 
        "SELECT SXS.SUB_ID, SXS.SUB_ID,SXS.SXS_BILL_STATUS, S.SUB_ID, S.SUB_NAME, SEC.SEC_ID, SEC.SEC_NAME, SXS.INSYS_ID, ISYS.INSYS_DESCRIPTION " + 
        "FROM SUB_X_SEC SXS " + 
        "INNER JOIN SUBSYSTEM S ON (S.SUB_ID = SXS.SUB_ID) " + 
        "INNER JOIN SECTORS SEC ON (SEC.SEC_ID = SXS.SEC_ID) "+
        "INNER JOIN INVOICE_SYSTEM ISYS ON (ISYS.INSYS_ID = SXS.INSYS_ID) ";

    public static List getSubSecVO(DataObject doFilter, 
                                   String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(SUBSEC_VO_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(SubSecVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
   
    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        SubSecDO doTmp = (SubSecDO)doFilter;
     
        if (doTmp.getSubId() > 0)
            hmRet.put("SXS.SUB_ID", new Long(doTmp.getSubId()));
        if (doTmp.getSecId() > 0)
            hmRet.put("SXS.SEC_ID", new Long(doTmp.getSecId()));
        if (doTmp.getInsysId() > 0)
            hmRet.put("SXS.INSYS_ID", new Long(doTmp.getInsysId()));
        if (doTmp.getBillPeriod() != null)
            hmRet.put("SXS.SXS_BILL_STATUS", 
                      new String(doTmp.getBillPeriod()));
        return hmRet;
    }
    
    
    private static final String busq = 
    "select sub_id, sec_id, sxs_status, insys_id from sub_x_sec\n" + 
    "where sub_id= ? \n" + 
    "and sec_id= ? ";
    
    public static List getBusq (SubSecVO voFilter) throws SQLException, 
                                                     SCAException {
        String sSQL = busq;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        lFilter.add(new Long(voFilter.getSubId()));
        lFilter.add(new Long(voFilter.getSecId()));
       
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(SubSecVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }
    
    private static final String BUSCARPERIODO=
    "SELECT CFDI_LOG_ERROR.PROCESS_INVOICE_NUM,CFDI_LOG_ERROR.ACC_ID,CFDI_LOG_ERROR.ERROR_DATE,CFDI_LOG_ERROR.ERROR_MESSAGE, NVL(XML_ID,'')XML_ID \n" + 
    "     FROM CFDI_LOG_ERROR \n" + 
    "     INNER JOIN  HIS_INVOICE ON CFDI_LOG_ERROR.ACC_ID=HIS_INVOICE.ACC_ID  AND CFDI_LOG_ERROR.ccc_period = HIS_INVOICE.ccc_period \n" + 
    "     WHERE (HIS_INVOICE.CCC_PERIOD= ? ) AND( HIS_INVOICE.SUB_ID= ? ) AND(HIS_INVOICE.SEC_ID= ? )" +
    "     ORDER BY CFDI_LOG_ERROR.ERROR_DATE DESC";
    
    public static List regresarPrint(String subId, String secId,String cccPeriodo, Connection con) throws SQLException{
        
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(cccPeriodo);
        lParams.add( subId );
        lParams.add( secId );
        
        for(Iterator i = DataAccessObject.select(BUSCARPERIODO, lParams, con, new ConnectorVO()).iterator(); i.hasNext();){
            
            lRet.add(CfdiLogErrorVO.buildFromDO((HashMap)i.next()));
            
        }
        return lRet;
    }
    
    
    public static List getBusq2(DataObject doFilter) throws SQLException {
        // String cadena="";   
        List lRet = new ArrayList();
        List lfilter = new ArrayList();
        SubSecVO doTmp = (SubSecVO)doFilter;
        lfilter.add(new Long(doTmp.getSubId()));
        lfilter.add(new Long(doTmp.getSecId()));
        for (Iterator i = 
             DataAccessObject.select(busq, lfilter, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(SubSecVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static final String GET_SUBROUTES_TO_PRINT =
    "SELECT   sub_id, route_id sec_id, subroute_id\n" + 
    "    FROM routes r\n" + 
    "   WHERE sub_id = ? \n" + 
    "     AND route_id = ? \n" + 
    "     AND NOT EXISTS (SELECT *\n" + 
    "                       FROM print_invoice_subroute pr\n" + 
    "                      WHERE r.sub_id = pr.sub_id \n" + 
    "                        AND r.route_id = pr.sec_id \n" + 
    "                        AND r.subroute_id = pr.subroute_id)\n" +
    "GROUP BY sub_id, route_id, subroute_id\n" +
    "ORDER BY subroute_id";
    
    public static List getSubroutesToPrint(String subId, String secId, Connection con) throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add( subId );
        lParams.add( secId );
        for(Iterator it = DataAccessObject.select(GET_SUBROUTES_TO_PRINT, lParams, con, new ConnectorVO()).iterator(); it.hasNext(); ){
            String sTmp = String.valueOf( ((Double)((HashMap)it.next()).get("SUBROUTE_ID")).longValue() );
            ComboBean cbTmp = new ComboBean( sTmp, sTmp );
            lRet.add( cbTmp );
        }
        return lRet;
    }
    
    private static final String INSERT_INVOICE_SUBROUTE = 
    "insert into print_invoice_subroute (SUB_ID, SEC_ID, SUBROUTE_ID) VALUES (?,?,?) ";
    
    public static int insertInvoiceSubroute(String subId, String secId, String subrouteId, Connection con)throws SQLException{
        int iRet = 0;
        List lParams = new ArrayList();
        lParams.add( subId );
        lParams.add( secId );
        lParams.add( subrouteId );
        iRet = DataAccessObject.executeUpdate( INSERT_INVOICE_SUBROUTE, lParams, con, new ConnectorVO() );
        return iRet;
    }
    
    public static final String GET_CUENTAS_TOTALES_PRINT =
    "SELECT  COUNT(A.ACC_ID) CUENTAS_TOTALES, COUNT(R.ACC_ID) EN_RUTA,  (COUNT(A.ACC_ID)-COUNT(R.ACC_ID))FUERA_RUTA,\n" + 
           "COUNT(LE.ACC_ID) LECTURAS_REGISTRADAS, (COUNT(A.ACC_ID)- COUNT(LE.ACC_ID))LECTURAS_PENDIENTES\n" +  
    "FROM ACCOUNTS A\n" + 
    "INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)\n" + 
    "LEFT JOIN ROUTES R ON (A.ACC_ID = R.ACC_ID)\n" + 
    "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = L.SUB_ID AND CP.SEC_ID = L.SEC_ID)\n" + 
    "LEFT JOIN LECTURES LE ON (LE.ACC_ID = A.ACC_ID AND LE.CCAL_ID = CP.CCC_PERIOD)\n" + 
    "WHERE 1=1\n" + 
    "AND L.SUB_ID = ?\n" + 
    "AND L.SEC_ID = ?\n" + 
    "AND A.ACC_STATUS = 'ACTIVO'\n" + 
    "GROUP BY L.SUB_ID, L.SEC_ID";
    
    public static List getCuentasToPrint(String subId, String secId, Connection con) throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add( subId );
        lParams.add( secId );
            for (Iterator i = 
                 DataAccessObject.select(GET_CUENTAS_TOTALES_PRINT, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(SubSecCtasVO.buildFromDO((HashMap)i.next()));
            
        return lRet;
    }
}

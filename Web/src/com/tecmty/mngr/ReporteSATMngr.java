package com.tecmty.mngr;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.ReportSATLogDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import oracle.jdbc.OracleCallableStatement;
import oracle.jdbc.OracleTypes;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class ReporteSATMngr {
    private static Log log = 
        LogFactory.getLog(GeneracionFacturacionMngr.class);

    private static final String SQL_GENERATE_REPORT_SAT  = "BEGIN GENERATE_REPORT_SAT(?,?,?);END;";
    
    public static String generateReporteSAT(String m,String a, Connection con)throws SQLException {
        String sRes="";
        try {   
            OracleCallableStatement cs = (OracleCallableStatement)con.prepareCall(SQL_GENERATE_REPORT_SAT);
            
            cs.setString(1,m);
            cs.setString(2,a);
            //cs.registerOutParameter(3, OracleTypes.VARCHAR, "P_RES");
            cs.registerOutParameter(3, OracleTypes.VARCHAR);
            cs.execute();
            sRes = cs.getString(3);
            log.debug("sRes->"+sRes);
            cs.close();
        }catch (SQLException e) {
              throw e;
        }
        return sRes;
    }
    
    private static final String nReporte = 
    "SELECT FILE_NAME FROM REPORT_SAT_LOG WHERE FILE_NAME= ?";
    
    public static List getName(DataObject doFilter) throws SQLException {
       // String cadena="";   
        List lRet = new ArrayList();
        List lfilter= new ArrayList();
        ReportSATLogDO doTmp = (ReportSATLogDO)doFilter;
        lfilter.add(new String(doTmp.getFileName()));
        for (Iterator i = 
             DataAccessObject.select(nReporte, lfilter, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ReportSATLogDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
}

package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class ConstantsMngr {
    private static Log log = LogFactory.getLog(ConstantsMngr.class);
    
    private static final String GET_SERVICE_PATH =
    "SELECT  (SELECT VALUE PATH1 FROM GENERAL_PARAMETERS WHERE NAME = ?)|| " + 
    "        (SELECT VALUE PATH2 FROM GENERAL_PARAMETERS WHERE NAME = ?) VALUE " + 
    "FROM DUAL";
    
    public static String getApplicationPath(Connection con)throws SQLException{
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(Constants.SERVICE_PATH);
        lParams.add(Constants.IMAGES_PATH);
        for(Iterator it=DataAccessObject.select(GET_SERVICE_PATH, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            sRet = (String)((HashMap)it.next()).get("VALUE");
        }
        return sRet;
    }

    private static final String GET_SERVICE_REPORTS_PATH =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
    
    public static String getServiceReportsPath(Connection con)throws SQLException{
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(Constants.SERVICE_REPORTS_PATH);
        for(Iterator it=DataAccessObject.select(GET_SERVICE_REPORTS_PATH, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            sRet = (String)((HashMap)it.next()).get("VALUE");
        }
        return sRet;
    }
    public static String getServiceReportsPathInt(Connection con)throws SQLException{
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(Constants.INT_SERVICE_PATH);
        for(Iterator it=DataAccessObject.select(GET_SERVICE_REPORTS_PATH, lParams, con, new ConnectorVO()).iterator(); it.hasNext();)
            sRet = (String)((HashMap)it.next()).get("VALUE");
        return sRet;
    }
    
    public static String getGeneralParameter(String sNameGeneralParameter)throws SQLException{
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(sNameGeneralParameter);
        for(Iterator it=DataAccessObject.select(GET_SERVICE_REPORTS_PATH, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
            sRet = (String)((HashMap)it.next()).get("VALUE");
        }
        return sRet;
    }
    
    private static final String GET_CURRENT_PERIOD = 
        "SELECT CCC_PERIOD FROM CURRENT_PERIOD WHERE SUB_ID = ? AND SEC_ID = ?";
    public static String getCurrentPeriod(String sub, String sec) {
        List lParams =new ArrayList();
        lParams.add(sub);
        lParams.add(sec);
        try {
            return (String)((HashMap)DataAccessObject.select(GET_CURRENT_PERIOD,
                                                                      lParams, null,
                                                                      new ConnectorVO()).get(0)).get("CCC_PERIOD");
        } catch (SQLException e) {
             return "fail";
        }
    }
    
    public static boolean isInternOrExtern(String domain,Connection con) throws SCAException {
        String sTmp = "";
        boolean flag=false;
        List lParams = new ArrayList();
        lParams.add(Constants.INTERNAL_PATHS);
        List lTmp;
        log.debug("dominio: "+domain);
        try {
            lTmp = DataAccessObject.select(GET_SERVICE_REPORTS_PATH, lParams, con, new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException("Error al obtener las IP's",e);
        }
        for(Iterator it=lTmp.iterator(); it.hasNext();)
            sTmp = (String)((HashMap)it.next()).get("VALUE");
        String[] aTmp= sTmp.split(",");
        for(int i = 0; i < aTmp.length; i++){
            log.debug(aTmp[i] +" = "+domain);
            if(aTmp[i].equals(domain)){
                flag=true;
                break;
            }
        }
        return flag;
    }
}

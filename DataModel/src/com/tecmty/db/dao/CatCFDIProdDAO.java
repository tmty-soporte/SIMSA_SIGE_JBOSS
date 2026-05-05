package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CFDIPaymentsStatusVO;
import com.tecmty.db.bean.CatCFDIProdDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class CatCFDIProdDAO extends DataAccessObject {
    
    public CatCFDIProdDAO() {
    }    
    
    public static List getProdCveName(Connection con) throws SQLException {
        List lRet = new ArrayList();
        /*List lParams = new ArrayList();
        lParams.add( Constants.ACTIV );*/
        for (Iterator i = DataAccessObject.select(GET_PROD_CVE_NAME, /*lParams,*/ con, new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatCFDIProdDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    private static final String GET_PROD_CVE_NAME =
    "SELECT CVE_PROD_SERV, DESCRIPTION \n" + 
    "FROM CAT_CFDI_PROD_SERVICE \n" +
    "WHERE ROWNUM <= 50 AND STATUS = 'ACTIVO' ORDER BY CVE_PROD_SERV ASC";
    

    public static List getProdCveNameSearch(String cadena) throws SQLException{ 
        List lRet = new ArrayList();
        List lParams = new ArrayList();
           String sSql = GET_PROD_CVE_NAME_SEARCH + "ROWNUM <= 50 AND STATUS = 'ACTIVO' AND UPPER(DESCRIPTION) LIKE '" + cadena + "%' ORDER BY CVE_PROD_SERV ASC";   
        
                for (Iterator i = DataAccessObject.select(sSql, lParams, null, new ConnectorVO()).iterator(); i.hasNext(); )
                lRet.add( (HashMap)i.next() );
                return lRet;
            }
         
        
        private static final String GET_PROD_CVE_NAME_SEARCH =
        "SELECT CVE_PROD_SERV, DESCRIPTION \n" + 
        "FROM CAT_CFDI_PROD_SERVICE \n" +
        "WHERE ";
        
        public static List getProdCveSearch(String cadena) throws SQLException{ 
            List lRet = new ArrayList();
            List lParams = new ArrayList();
               String sSql = GET_PROD_CVE_SEARCH + "CVE_PROD_SERV = " + cadena + " ORDER BY CVE_PROD_SERV ASC";   
              
            //System.out.println("blavla");
                    for (Iterator i = DataAccessObject.select(sSql, lParams, null, new ConnectorVO()).iterator(); i.hasNext(); )
                    lRet.add( (HashMap)i.next() );
                    return lRet;
                }
             
            
            private static final String GET_PROD_CVE_SEARCH =
            "SELECT CVE_PROD_SERV, DESCRIPTION \n" + 
            "FROM CAT_CFDI_PROD_SERVICE \n" +
            "WHERE ";
    }
    
   
 



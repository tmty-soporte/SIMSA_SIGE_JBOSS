package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatCFDIUnitCveDO;

import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class CatCFDIUnitCveDAO extends DataAccessObject  {

    private static Log log = LogFactory.getLog(CatCFDIUnitCveDAO.class);
    private static final CatCFDIUnitCveDO CatCFDIUnitCve = new CatCFDIUnitCveDO();
    
    
    public CatCFDIUnitCveDAO() {
    }
    
    public static List getUnitCveName(Connection con) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add( Constants.ACTIV );
        for (Iterator i = DataAccessObject.select(GET_UNIT_CVE_NAME, lParams, con, new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatCFDIUnitCveDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    private static final String GET_UNIT_CVE_NAME =
    "SELECT UNIT_CVE, UNIT_CVE_NAME \n" + 
    "  FROM "+Constants.DO_SCHEMA+"."+"CAT_CFDI_UNIT_CVE \n" +
    "WHERE UNIT_CVE_STATUS = ? order by UNIT_CVE_NAME asc";
    
}

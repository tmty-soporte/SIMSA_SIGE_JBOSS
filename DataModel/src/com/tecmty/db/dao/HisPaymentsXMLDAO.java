package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;

import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisPaymentsXMLDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class HisPaymentsXMLDAO extends DataAccessObject{

    private static final HisPaymentsXMLDO HisPaymentsXML = new HisPaymentsXMLDO();
    private static Log log = LogFactory.getLog(HisPaymentsXMLDO.class);
    
    public HisPaymentsXMLDAO() {
    
    }
    
    public static List select(HisPaymentsXMLDO doFilter, HisPaymentsXMLDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             select(HisPaymentsXML, doFilter, doOrder, conGlobal, connectorVO).iterator(); 
             i.hasNext(); )
            lRet.add(HisPaymentsXMLDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisPaymentsXMLDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, connectorVO);
    }

    public static int delete(HisPaymentsXMLDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return delete(HisPaymentsXML, doFilter, conGlobal, connectorVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return deleteMany(HisPaymentsXML, doFilter, conGlobal, connectorVO);
    }

    public static int update(HisPaymentsXMLDO doNewVal, HisPaymentsXMLDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       connectorVO);
    }
}

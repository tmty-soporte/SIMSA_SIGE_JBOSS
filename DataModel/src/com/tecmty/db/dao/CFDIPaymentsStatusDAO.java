package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CFDIPaymentsStatusDO;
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

public class CFDIPaymentsStatusDAO extends DataAccessObject {
    private static final CFDIPaymentsStatusDO CFDIPaymentsStatus = new CFDIPaymentsStatusDO();
    private static Log log = LogFactory.getLog(CFDIPaymentsStatusDO.class);

    public CFDIPaymentsStatusDAO() {
    }
    
    public static List select(CFDIPaymentsStatusDO doFilter, HisPaymentsXMLDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             select(CFDIPaymentsStatus, doFilter, doOrder, conGlobal, connectorVO).iterator(); 
             i.hasNext(); )
            lRet.add(CFDIPaymentsStatusDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CFDIPaymentsStatusDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, connectorVO);
    }

    public static int delete(HisPaymentsXMLDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return delete(CFDIPaymentsStatus, doFilter, conGlobal, connectorVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return deleteMany(CFDIPaymentsStatus, doFilter, conGlobal, connectorVO);
    }

    public static int update(CFDIPaymentsStatusDO doNewVal, CFDIPaymentsStatusDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       connectorVO);
    }
    
}

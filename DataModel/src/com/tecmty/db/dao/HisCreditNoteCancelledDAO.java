package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisCreditNoteCancelledDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisCreditNoteCancelledDAO extends DataAccessObject {
    private static final HisCreditNoteCancelledDO HisCreditNoteCancelled = 
        new HisCreditNoteCancelledDO();

    public HisCreditNoteCancelledDAO() {
    }

    public static List select(HisCreditNoteCancelledDO doFilter, 
                              HisCreditNoteCancelledDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             select(HisCreditNoteCancelled, doFilter, doOrder, conGlobal, 
                    connectorVO).iterator(); i.hasNext(); )
            lRet.add(HisCreditNoteCancelledDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisCreditNoteCancelledDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, connectorVO);
    }

    public static int delete(HisCreditNoteCancelledDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return delete(HisCreditNoteCancelled, doFilter, conGlobal, connectorVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return deleteMany(HisCreditNoteCancelled, doFilter, conGlobal, connectorVO);
    }

    public static int update(HisCreditNoteCancelledDO doNewVal, 
                             HisCreditNoteCancelledDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       connectorVO);
    }
}
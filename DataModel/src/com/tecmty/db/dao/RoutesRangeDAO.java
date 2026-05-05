package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.RoutesRangeDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class RoutesRangeDAO extends DataAccessObject {
    private static final RoutesRangeDO RoutesRange = new RoutesRangeDO();

    public RoutesRangeDAO() {
    }

    public static List select(RoutesRangeDO doFilter, RoutesRangeDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(RoutesRange, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(RoutesRangeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(RoutesRangeDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(RoutesRangeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(RoutesRange, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(RoutesRange, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(RoutesRangeDO doNewVal, RoutesRangeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

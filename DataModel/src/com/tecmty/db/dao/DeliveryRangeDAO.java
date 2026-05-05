package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.DeliveryRangeDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class DeliveryRangeDAO extends DataAccessObject {
    private static final DeliveryRangeDO DeliveryRange = new DeliveryRangeDO();

    public DeliveryRangeDAO() {
    }

    public static List select(DeliveryRangeDO doFilter, 
                              DeliveryRangeDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(DeliveryRange, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(DeliveryRangeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(DeliveryRangeDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(DeliveryRangeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(DeliveryRange, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(DeliveryRange, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(DeliveryRangeDO doNewVal, 
                             DeliveryRangeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

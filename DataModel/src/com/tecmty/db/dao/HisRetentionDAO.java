package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisRetentionDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisRetentionDAO extends DataAccessObject {
    private static final HisRetentionDO hisRetention = new HisRetentionDO();

    public HisRetentionDAO() {
    }

    public static List select(HisRetentionDO doFilter, HisRetentionDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(hisRetention, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisRetentionDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisRetentionDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisRetentionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(hisRetention, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(hisRetention, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(HisRetentionDO doNewVal, HisRetentionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());

    }
}

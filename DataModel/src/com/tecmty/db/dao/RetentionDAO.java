package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.RetentionDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class RetentionDAO extends DataAccessObject {
    private static final RetentionDO retention = new RetentionDO();

    public RetentionDAO() {
    }

    public static List select(RetentionDO doFilter, RetentionDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(retention, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(RetentionDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(RetentionDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(RetentionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(retention, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(retention, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(RetentionDO doNewVal, RetentionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());

    }
}

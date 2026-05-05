package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConditioningsDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ConditioningsDAO extends DataAccessObject {
    private static final ConditioningsDO conditional = new ConditioningsDO();

    public ConditioningsDAO() {
    }

    public static List select(ConditioningsDO doFilter, 
                              ConditioningsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(conditional, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ConditioningsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(ConditioningsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(ConditioningsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(conditional, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(conditional, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(ConditioningsDO doNewVal, 
                             ConditioningsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());

    }
}

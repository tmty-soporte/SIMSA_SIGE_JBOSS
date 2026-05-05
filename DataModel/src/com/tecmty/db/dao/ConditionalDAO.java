package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConditionalDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ConditionalDAO extends DataAccessObject {
    private static final ConditionalDO conditional = new ConditionalDO();

    public ConditionalDAO() {
    }

    public static List select(ConditionalDO doFilter, ConditionalDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(conditional, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ConditionalDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(ConditionalDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(ConditionalDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(conditional, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(conditional, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(ConditionalDO doNewVal, ConditionalDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());

    }

    private static String QUERY_UPDATE_OLD_CONDITIONS = 
        "UPDATE CONDITIONAL SET COND_END_DATE = TRUNC(SYSDATE) " + 
        "WHERE ACC_ID = ? AND COND_END_DATE > TRUNC(SYSDATE)";


    public static int updateOldConditional(long acc_id) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(acc_id));
        return DataAccessObject.executeUpdate(QUERY_UPDATE_OLD_CONDITIONS, 
                                              lParams, null, 
                                              new ConnectorVO());
    }

}

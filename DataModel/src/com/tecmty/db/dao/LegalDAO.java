package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LegalDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class LegalDAO extends DataAccessObject {
    private static final LegalDO Legal = new LegalDO();

    public LegalDAO() {
    }

    public static List select(LegalDO doFilter, LegalDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Legal, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(LegalDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(LegalDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(LegalDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Legal, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Legal, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(LegalDO doNewVal, LegalDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

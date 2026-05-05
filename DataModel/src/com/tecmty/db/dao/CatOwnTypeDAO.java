package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatOwnTypeDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatOwnTypeDAO extends DataAccessObject {
    private static final CatOwnTypeDO CatOwnType = new CatOwnTypeDO();

    public CatOwnTypeDAO() {

    }

    public static List select(CatOwnTypeDO doFilter, CatOwnTypeDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatOwnType, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatOwnTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatOwnTypeDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatOwnType, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatOwnTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatOwnTypeDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatOwnTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatOwnType, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatOwnType, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatOwnTypeDO doNewVal, CatOwnTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

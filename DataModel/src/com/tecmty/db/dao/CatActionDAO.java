package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatActionDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatActionDAO extends DataAccessObject {
    private static final CatActionDO CatAction = new CatActionDO();

    public CatActionDAO() {
    }

    public static List select(CatActionDO doFilter, CatActionDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator i = 
             select(CatAction, doFilter, doOrder, conGlobal, conVO).iterator(); 
             i.hasNext(); )
            lRet.add(CatActionDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatActionDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, conVO);
    }

    public static int delete(CatActionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return delete(CatAction, doFilter, conGlobal, conVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return deleteMany(CatAction, doFilter, conGlobal, conVO);
    }

    public static int update(CatActionDO doNewVal, CatActionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, conVO);
    }
}

package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatMovStatusDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatMovStatusDAO extends DataAccessObject {
    private static final CatMovStatusDO CatMovStatus = new CatMovStatusDO();

    public CatMovStatusDAO() {
    }

    public static List select(CatMovStatusDO doFilter, CatMovStatusDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMovStatus, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMovStatusDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatMovStatusDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatMovStatusDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatMovStatus, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatMovStatus, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatMovStatusDO doNewVal, CatMovStatusDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

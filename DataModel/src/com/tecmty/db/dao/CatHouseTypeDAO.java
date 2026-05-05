package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatHouseTypeDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatHouseTypeDAO extends DataAccessObject {
    private static final CatHouseTypeDO CatHouseType = new CatHouseTypeDO();

    public CatHouseTypeDAO() {

    }

    public static List select(CatHouseTypeDO doFilter, CatHouseTypeDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatHouseType, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatHouseTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatHouseTypeDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatHouseType, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatHouseTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatHouseTypeDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatHouseTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatHouseType, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatHouseType, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatHouseTypeDO doNewVal, CatHouseTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}

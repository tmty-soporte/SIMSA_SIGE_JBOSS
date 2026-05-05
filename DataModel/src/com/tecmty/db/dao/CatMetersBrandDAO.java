package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatMetersBrandsDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatMetersBrandDAO extends DataAccessObject {
    private static final CatMetersBrandsDO CatMetersBrands = 
        new CatMetersBrandsDO();

    public CatMetersBrandDAO() {
    }

    public static List select(CatMetersBrandsDO doFilter, 
                              CatMetersBrandsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMetersBrands, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMetersBrandsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatMetersBrandsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatMetersBrandsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatMetersBrands, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatMetersBrands, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatMetersBrandsDO doNewVal, 
                             CatMetersBrandsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

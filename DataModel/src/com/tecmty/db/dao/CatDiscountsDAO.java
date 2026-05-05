package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatDiscountsDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatDiscountsDAO extends DataAccessObject {
    private static final CatDiscountsDO CatDiscounts = new CatDiscountsDO();

    public CatDiscountsDAO() {
    }

    public static List select(CatDiscountsDO doFilter, CatDiscountsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatDiscounts, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatDiscountsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatDiscountsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatDiscountsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatDiscounts, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatDiscounts, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatDiscountsDO doNewVal, CatDiscountsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

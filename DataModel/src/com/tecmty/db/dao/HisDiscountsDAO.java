package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisDiscountsDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisDiscountsDAO extends DataAccessObject {
    private static final HisDiscountsDO HisCashDesk = new HisDiscountsDO();

    public HisDiscountsDAO() {
    }

    public static List select(HisDiscountsDO doFilter, HisDiscountsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisCashDesk, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisDiscountsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisDiscountsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisDiscountsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(HisCashDesk, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(HisCashDesk, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(HisDiscountsDO doNewVal, HisDiscountsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

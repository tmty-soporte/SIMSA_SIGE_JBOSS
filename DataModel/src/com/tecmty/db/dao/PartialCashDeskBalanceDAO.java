package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.PartialCashDeskBalanceDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class PartialCashDeskBalanceDAO extends DataAccessObject {
    private static final PartialCashDeskBalanceDO PartialCashDeskBalance = 
        new PartialCashDeskBalanceDO();

    public PartialCashDeskBalanceDAO() {
    }

    public static List select(PartialCashDeskBalanceDO doFilter, 
                              PartialCashDeskBalanceDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(PartialCashDeskBalance, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(PartialCashDeskBalanceDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(PartialCashDeskBalanceDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(PartialCashDeskBalanceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(PartialCashDeskBalance, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(PartialCashDeskBalance, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(PartialCashDeskBalanceDO doNewVal, 
                             PartialCashDeskBalanceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

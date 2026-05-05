package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CfdiConfServiceDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CfdiConfServiceDAO extends DataAccessObject {
    private static final CfdiConfServiceDO Accounts = new CfdiConfServiceDO();

    public CfdiConfServiceDAO() {
    }

    public static List select(CfdiConfServiceDO doFilter, CfdiConfServiceDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Accounts, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CfdiConfServiceDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CfdiConfServiceDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Accounts, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CfdiConfServiceDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CfdiConfServiceDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CfdiConfServiceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Accounts, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Accounts, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CfdiConfServiceDO doNewVal, CfdiConfServiceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

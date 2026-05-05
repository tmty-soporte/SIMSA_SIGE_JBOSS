package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatBanksDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatBanksDAO extends DataAccessObject {
    private static final CatBanksDO CatBanks = new CatBanksDO();

    public CatBanksDAO() {
    }

    public static List select(CatBanksDO doFilter, CatBanksDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatBanks, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatBanksDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatBanksDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatBanksDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatBanks, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatBanks, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatBanksDO doNewVal, CatBanksDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

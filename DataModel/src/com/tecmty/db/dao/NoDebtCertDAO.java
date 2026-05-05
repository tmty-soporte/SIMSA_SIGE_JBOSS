package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.NoDebtCertDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class NoDebtCertDAO extends DataAccessObject {
    private static final NoDebtCertDO NoDebtCert = new NoDebtCertDO();


    public NoDebtCertDAO() {
    }

    public static List select(NoDebtCertDO doFilter, NoDebtCertDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(NoDebtCert, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(NoDebtCertDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(NoDebtCertDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(NoDebtCert, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(NoDebtCertDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(NoDebtCertDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(NoDebtCertDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(NoDebtCert, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(NoDebtCert, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(NoDebtCertDO doNewVal, NoDebtCertDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}


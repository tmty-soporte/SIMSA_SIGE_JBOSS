/*
package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LimpiezaDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class LimpiezaDAO extends DataAccessObject {

    private static final LimpiezaDO Lotes = new LimpiezaDO();

    public LimpiezaDAO() {
    }

    public static List select(LimpiezaDO doFilter, LimpiezaDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Lotes, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(LimpiezaDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(LimpiezaDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Lotes, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(LimpiezaDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(LimpiezaDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(LimpiezaDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Lotes, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Lotes, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(LimpiezaDO doNewVal, LimpiezaDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}
*/
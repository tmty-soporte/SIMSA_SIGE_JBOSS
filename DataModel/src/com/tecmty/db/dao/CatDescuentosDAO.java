package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatDescuentosDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatDescuentosDAO extends DataAccessObject {
    private static final CatDescuentosDO CatDescuentos = new CatDescuentosDO();

    public CatDescuentosDAO() {
    }

    public static List select(CatDescuentosDO doFilter, 
                              CatDescuentosDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatDescuentos, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatDescuentosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatDescuentosDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatDescuentos, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatDescuentosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatDescuentosDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatDescuentosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatDescuentos, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatDescuentos, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatDescuentosDO doNewVal, 
                             CatDescuentosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}


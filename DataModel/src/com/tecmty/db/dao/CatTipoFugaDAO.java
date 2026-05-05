package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatTipoFugaDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatTipoFugaDAO extends DataAccessObject {
    private static final CatTipoFugaDO CatTipoFuga = new CatTipoFugaDO();

    public CatTipoFugaDAO() {

    }

    public static List select(CatTipoFugaDO doFilter, CatTipoFugaDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTipoFuga, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTipoFugaDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatTipoFugaDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTipoFuga, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTipoFugaDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatTipoFugaDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatTipoFugaDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatTipoFuga, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatTipoFuga, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatTipoFugaDO doNewVal, CatTipoFugaDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}

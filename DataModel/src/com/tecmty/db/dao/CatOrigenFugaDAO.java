package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatOrigenFugaDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatOrigenFugaDAO extends DataAccessObject {
    private static final CatOrigenFugaDO CatOrigenFuga = new CatOrigenFugaDO();

    public CatOrigenFugaDAO() {

    }

    public static List select(CatOrigenFugaDO doFilter, CatOrigenFugaDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatOrigenFuga, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatOrigenFugaDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatOrigenFugaDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatOrigenFuga, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatOrigenFugaDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatOrigenFugaDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatOrigenFugaDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatOrigenFuga, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatOrigenFuga, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatOrigenFugaDO doNewVal, CatOrigenFugaDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}

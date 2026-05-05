package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatClaseFugaDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatClaseFugaDAO extends DataAccessObject {
    private static final CatClaseFugaDO CatClaseFuga = new CatClaseFugaDO();

    public CatClaseFugaDAO() {

    }

    public static List select(CatClaseFugaDO doFilter, CatClaseFugaDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatClaseFuga, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatClaseFugaDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatClaseFugaDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatClaseFuga, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatClaseFugaDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatClaseFugaDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatClaseFugaDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatClaseFuga, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatClaseFuga, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatClaseFugaDO doNewVal, CatClaseFugaDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}

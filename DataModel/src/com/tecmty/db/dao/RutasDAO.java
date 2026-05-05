package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.RutasDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class RutasDAO extends DataAccessObject {
    private static final RutasDO Rutas = new RutasDO();

    public RutasDAO() {
    }

    public static List select(RutasDO doFilter, RutasDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Rutas, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(RutasDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(RutasDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(RutasDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Rutas, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Rutas, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(RutasDO doNewVal, RutasDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

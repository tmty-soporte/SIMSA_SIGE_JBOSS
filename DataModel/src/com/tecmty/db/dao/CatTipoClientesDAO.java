package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatTipoClientesDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatTipoClientesDAO extends DataAccessObject {
    private static final CatTipoClientesDO CatTipoClientes = 
        new CatTipoClientesDO();

    public CatTipoClientesDAO() {
    }

    public static List select(CatTipoClientesDO doFilter, 
                              CatTipoClientesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTipoClientes, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTipoClientesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatTipoClientesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatTipoClientesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatTipoClientes, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatTipoClientes, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatTipoClientesDO doNewVal, 
                             CatTipoClientesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatClaseClientesDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatClaseClientesDAO extends DataAccessObject {
    private static final CatClaseClientesDO CatClaseClientes = 
        new CatClaseClientesDO();

    public CatClaseClientesDAO() {
    }

    public static List select(CatClaseClientesDO doFilter, 
                              CatClaseClientesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatClaseClientes, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatClaseClientesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatClaseClientesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatClaseClientesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatClaseClientes, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatClaseClientes, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatClaseClientesDO doNewVal, 
                             CatClaseClientesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

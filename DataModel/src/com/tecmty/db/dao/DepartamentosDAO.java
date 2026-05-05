package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.DepartamentosDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class DepartamentosDAO extends DataAccessObject {
    private static final DepartamentosDO Departamentos = new DepartamentosDO();

    public DepartamentosDAO() {
    }

    public static List select(DepartamentosDO doFilter, 
                              DepartamentosDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Departamentos, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(DepartamentosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(DepartamentosDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(DepartamentosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Departamentos, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Departamentos, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(DepartamentosDO doNewVal, 
                             DepartamentosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

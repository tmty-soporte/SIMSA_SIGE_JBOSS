package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatMedidoresDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatMedidoresDAO extends DataAccessObject {
    private static final CatMedidoresDO CatMedidores = new CatMedidoresDO();

    public CatMedidoresDAO() {
    }

    public static List select(CatMedidoresDO doFilter, CatMedidoresDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMedidores, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMedidoresDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatMedidoresDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatMedidoresDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatMedidores, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatMedidores, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatMedidoresDO doNewVal, CatMedidoresDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatAlmacenesDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatAlmacenesDAO extends DataAccessObject {
    private static final CatAlmacenesDO CatAlmacenes = new CatAlmacenesDO();

    public CatAlmacenesDAO() {
    }

    public static List select(CatAlmacenesDO doFilter, CatAlmacenesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator i = 
             select(CatAlmacenes, doFilter, doOrder, conGlobal, conVO).iterator(); 
             i.hasNext(); )
            lRet.add(CatAlmacenesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatAlmacenesDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, conVO);
    }

    public static int delete(CatAlmacenesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return delete(CatAlmacenes, doFilter, conGlobal, conVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return deleteMany(CatAlmacenes, doFilter, conGlobal, conVO);
    }

    public static int update(CatAlmacenesDO doNewVal, CatAlmacenesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, conVO);
    }
}

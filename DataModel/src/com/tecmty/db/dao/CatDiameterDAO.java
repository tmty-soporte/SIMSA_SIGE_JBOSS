package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatDiameterDAO extends DataAccessObject {
    private static final CatDiameterDO CatDiameter = new CatDiameterDO();

    public CatDiameterDAO() {
    }

    public static List select(CatDiameterDO doFilter, CatDiameterDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatDiameter, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatDiameterDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatDiameterDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatDiameterDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatDiameter, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatDiameter, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatDiameterDO doNewVal, CatDiameterDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

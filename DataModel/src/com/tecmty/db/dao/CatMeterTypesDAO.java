package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatMeterTypesDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatMeterTypesDAO extends DataAccessObject {
    private static final CatMeterTypesDO CatMeterTypes = new CatMeterTypesDO();

    public CatMeterTypesDAO() {
    }

    public static List select(CatMeterTypesDO doFilter, 
                              CatMeterTypesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMeterTypes, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMeterTypesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static List select(CatMeterTypesDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMeterTypes, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMeterTypesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatMeterTypesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatMeterTypesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatMeterTypes, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatMeterTypes, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatMeterTypesDO doNewVal, 
                             CatMeterTypesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
        }

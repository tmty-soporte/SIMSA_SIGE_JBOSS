package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatMeterStatusDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatMeterStatusDAO extends DataAccessObject {
    private static final CatMeterStatusDO CatMeterStatus = new CatMeterStatusDO();

    public CatMeterStatusDAO() {
    }

    public static List select(CatMeterStatusDO doFilter, 
                              CatMeterStatusDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMeterStatus, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMeterStatusDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static List select(CatMeterStatusDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMeterStatus, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMeterStatusDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatMeterStatusDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

        public static int delete(CatMeterStatusDO doFilter, 
                                 Connection conGlobal) throws SQLException {
            return delete(CatMeterStatus, doFilter, conGlobal, new ConnectorVO());
        }

        public static int deleteMany(List doFilter, 
                                     Connection conGlobal) throws SQLException {
            return deleteMany(CatMeterStatus, doFilter, conGlobal, 
                              new ConnectorVO());
        }

    public static int update(CatMeterStatusDO doNewVal, 
                             CatMeterStatusDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    }
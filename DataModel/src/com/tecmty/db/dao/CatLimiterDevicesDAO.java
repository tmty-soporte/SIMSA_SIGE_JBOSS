package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatLimiterDevicesDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatLimiterDevicesDAO extends DataAccessObject {
    private static final CatLimiterDevicesDO CatLimiterDevices = new CatLimiterDevicesDO();

    public CatLimiterDevicesDAO() {
    }

    public static List select(CatLimiterDevicesDO doFilter, CatLimiterDevicesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatLimiterDevices, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatLimiterDevicesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatLimiterDevicesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatLimiterDevicesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatLimiterDevices, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatLimiterDevices, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatLimiterDevicesDO doNewVal, CatLimiterDevicesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

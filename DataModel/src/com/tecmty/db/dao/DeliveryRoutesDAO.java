package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.DeliveryRoutesDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class DeliveryRoutesDAO extends DataAccessObject {
    private static final DeliveryRoutesDO DeliveryRoutes = 
        new DeliveryRoutesDO();

    public DeliveryRoutesDAO() {
    }

    public static List select(DeliveryRoutesDO doFilter, 
                              DeliveryRoutesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(DeliveryRoutes, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(DeliveryRoutesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(DeliveryRoutesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(DeliveryRoutesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(DeliveryRoutes, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(DeliveryRoutes, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(DeliveryRoutesDO doNewVal, 
                             DeliveryRoutesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.NotificadorDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class NotificadorDAO extends DataAccessObject {

    private static final NotificadorDO notificador = new NotificadorDO();
    
    public NotificadorDAO() {}
    
    public static List select(NotificadorDO doFilter, NotificadorDO doOrder,
        Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i =
        select(notificador, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); i.hasNext();)
        lRet.add(NotificadorDO.buildFromDO((HashMap) i.next()));
        return lRet;
    }
    
    public static int insert(NotificadorDO doRow,
        Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }
    
    public static int delete(NotificadorDO doFilter,
        Connection conGlobal) throws SQLException {
        return delete(notificador, doFilter, conGlobal, new ConnectorVO());
    }
    
    public static int deleteMany(List doFilter,
        Connection conGlobal) throws SQLException {
        return deleteMany(notificador, doFilter, conGlobal, new ConnectorVO());
    }
    
    public static int update(NotificadorDO doNewVal, NotificadorDO doFilter,
        Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal,
        new ConnectorVO());
    }

}
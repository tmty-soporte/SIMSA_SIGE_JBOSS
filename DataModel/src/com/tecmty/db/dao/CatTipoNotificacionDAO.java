package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatTipoNotificacionDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatTipoNotificacionDAO extends DataAccessObject {
    private static final CatTipoNotificacionDO CatTipoNotificacion = new CatTipoNotificacionDO();

    public CatTipoNotificacionDAO() {

    }

    public static List select(CatTipoNotificacionDO doFilter, CatTipoNotificacionDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTipoNotificacion, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTipoNotificacionDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatTipoNotificacionDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTipoNotificacion, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTipoNotificacionDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatTipoNotificacionDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatTipoNotificacionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatTipoNotificacion, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatTipoNotificacion, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatTipoNotificacionDO doNewVal, CatTipoNotificacionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}

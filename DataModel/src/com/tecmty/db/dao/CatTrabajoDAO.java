package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatTrabajoDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatTrabajoDAO extends DataAccessObject {
    private static final CatTrabajoDO CatTrabajo = new CatTrabajoDO();

    public CatTrabajoDAO() {
    }

    public static List select(CatTrabajoDO doFilter, CatTrabajoDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTrabajo, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTrabajoDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatTrabajoDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTrabajo, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTrabajoDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatTrabajoDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatTrabajoDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatTrabajo, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatTrabajo, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatTrabajoDO doNewVal, CatTrabajoDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

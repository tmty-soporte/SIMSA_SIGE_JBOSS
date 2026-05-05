package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatTipoTelefonoDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatTipoTelefonoDAO extends DataAccessObject {
    private static final CatTipoTelefonoDO CatTipoTelefono = new CatTipoTelefonoDO();

    public CatTipoTelefonoDAO() {

    }

    public static List select(CatTipoTelefonoDO doFilter, CatTipoTelefonoDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTipoTelefono, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTipoTelefonoDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatTipoTelefonoDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTipoTelefono, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTipoTelefonoDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatTipoTelefonoDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatTipoTelefonoDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatTipoTelefono, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatTipoTelefono, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatTipoTelefonoDO doNewVal, CatTipoTelefonoDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}

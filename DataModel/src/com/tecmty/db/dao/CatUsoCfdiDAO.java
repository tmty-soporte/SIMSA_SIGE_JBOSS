package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatTipoClientesDO;
import com.tecmty.db.bean.CatUsoCfdiDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatUsoCfdiDAO extends DataAccessObject {
    private static final CatUsoCfdiDO CatUsoCfdi = 
        new CatUsoCfdiDO();

    public CatUsoCfdiDAO() {
    }

    public static List select(CatUsoCfdiDO doFilter, 
                              CatUsoCfdiDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatUsoCfdi, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatUsoCfdiDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatUsoCfdiDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatUsoCfdiDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatUsoCfdi, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatUsoCfdi, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatUsoCfdiDO doNewVal, 
                             CatUsoCfdiDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

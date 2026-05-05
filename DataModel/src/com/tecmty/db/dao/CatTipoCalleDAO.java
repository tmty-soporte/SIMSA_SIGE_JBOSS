package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatTipoCalleDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatTipoCalleDAO extends DataAccessObject {

    private static final CatTipoCalleDO CatTipoCalle = new CatTipoCalleDO();

    public CatTipoCalleDAO() {
    }

    public static List select(CatTipoCalleDO doFilter, CatTipoCalleDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTipoCalle, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTipoCalleDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatTipoCalleDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatTipoCalleDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatTipoCalle, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatTipoCalle, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatTipoCalleDO doNewVal, CatTipoCalleDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }


}

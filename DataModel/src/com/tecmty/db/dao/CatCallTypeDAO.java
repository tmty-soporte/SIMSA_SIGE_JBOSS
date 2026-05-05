package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatCallTypeDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatCallTypeDAO extends DataAccessObject {
    private static final CatCallTypeDO CatCallType = new CatCallTypeDO();

    public CatCallTypeDAO() {

    }

    public static List select(CatCallTypeDO doFilter, CatCallTypeDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatCallType, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatCallTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatCallTypeDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatCallType, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatCallTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatCallTypeDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatCallTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatCallType, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatCallType, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatCallTypeDO doNewVal, CatCallTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}

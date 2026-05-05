package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatAnomaliasDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatAnomaliasDAO extends DataAccessObject {
    private static final CatAnomaliasDO CatAnomalias = new CatAnomaliasDO();

    public CatAnomaliasDAO() {
    }

    public static List select(CatAnomaliasDO doFilter, CatAnomaliasDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO conVO = new ConnectorVO();
        for (Iterator i = 
             select(CatAnomalias, doFilter, doOrder, conGlobal, conVO).iterator(); 
             i.hasNext(); )
            lRet.add(CatAnomaliasDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatAnomaliasDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, conVO);
    }

    public static int delete(CatAnomaliasDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return delete(CatAnomalias, doFilter, conGlobal, conVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatAnomalias, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatAnomaliasDO doNewVal, CatAnomaliasDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, conVO);
    }
}

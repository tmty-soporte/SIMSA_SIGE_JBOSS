package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatObservacionPredDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatObservacionPredDAO extends DataAccessObject {
    private static final CatObservacionPredDO CatObservacionPred = 
        new CatObservacionPredDO();

    public CatObservacionPredDAO() {
    }

    public static List select(CatObservacionPredDO doFilter, 
                              CatObservacionPredDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatObservacionPred, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatObservacionPredDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatObservacionPredDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatObservacionPred, doFilter, sOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatObservacionPredDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatObservacionPredDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatObservacionPredDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatObservacionPred, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatObservacionPred, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatObservacionPredDO doNewVal, 
                             CatObservacionPredDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

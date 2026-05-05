package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatConditionalMotiveDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatConditionalMotiveDAO extends DataAccessObject {
    private static final CatConditionalMotiveDO CatConditionalMotive = 
        new CatConditionalMotiveDO();

    public CatConditionalMotiveDAO() {
    }

    public static List select(CatConditionalMotiveDO doFilter, 
                              CatConditionalMotiveDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatConditionalMotive, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatConditionalMotiveDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static List select(CatConditionalMotiveDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatConditionalMotive, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatConditionalMotiveDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatConditionalMotiveDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatConditionalMotiveDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatConditionalMotive, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatConditionalMotive, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatConditionalMotiveDO doNewVal, 
                             CatConditionalMotiveDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());

    }

}

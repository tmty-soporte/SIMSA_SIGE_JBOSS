package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatMovementDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatMovementDAO extends DataAccessObject {
    private static final CatMovementDO CatMovement = new CatMovementDO();

    public CatMovementDAO() {
    }

    public static List select(CatMovementDO doFilter, CatMovementDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMovement, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMovementDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatMovementDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatMovementDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatMovement, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatMovement, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatMovementDO doNewVal, CatMovementDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

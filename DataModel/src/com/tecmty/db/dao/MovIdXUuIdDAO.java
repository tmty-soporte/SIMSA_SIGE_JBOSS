package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.RelationShipUuidDO;
import com.tecmty.db.bean.ConnectorVO;

import com.tecmty.db.bean.HisDicsXMovIdTmpDO;

import com.tecmty.db.bean.MovIdXUuIdDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class MovIdXUuIdDAO extends DataAccessObject {
    private static final HisDicsXMovIdTmpDO MovIdXUuIdId = new HisDicsXMovIdTmpDO();

    public MovIdXUuIdDAO() {
    }

    public static List select(MovIdXUuIdDO doFilter, MovIdXUuIdDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(MovIdXUuIdId, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(MovIdXUuIdDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(MovIdXUuIdDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(MovIdXUuIdDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(MovIdXUuIdId, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(MovIdXUuIdId, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(MovIdXUuIdDO doNewVal, MovIdXUuIdDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
}

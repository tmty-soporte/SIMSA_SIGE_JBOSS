package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.RelationShipUuidDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class RelationShipUUIDDAO extends DataAccessObject {
    private static final RelationShipUuidDO RelationShipUuid = new RelationShipUuidDO();

    public RelationShipUUIDDAO() {
    }

    public static List select(RelationShipUuidDO doFilter, RelationShipUuidDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(RelationShipUuid, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(RelationShipUuidDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(RelationShipUuidDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(RelationShipUuidDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(RelationShipUuid, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(RelationShipUuid, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(RelationShipUuidDO doNewVal, RelationShipUuidDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
}

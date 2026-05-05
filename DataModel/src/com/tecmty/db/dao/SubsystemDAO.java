package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.SubsystemDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class SubsystemDAO extends DataAccessObject {
    private static final SubsystemDO Subsystem = new SubsystemDO();

    public SubsystemDAO() {
    }

    public static List select(SubsystemDO doFilter, SubsystemDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Subsystem, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(SubsystemDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(SubsystemDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(SubsystemDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Subsystem, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Subsystem, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(SubsystemDO doNewVal, SubsystemDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.RegisterLogDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class RegisterLogDAO extends DataAccessObject {
    private static final RegisterLogDO RegisterLog = new RegisterLogDO();

    public RegisterLogDAO() {
    }

    public static List select(RegisterLogDO doFilter, RegisterLogDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(RegisterLog, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(RegisterLogDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(RegisterLogDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(RegisterLog, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(RegisterLogDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(RegisterLogDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(RegisterLogDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(RegisterLog, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(RegisterLog, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(RegisterLogDO doNewVal, RegisterLogDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

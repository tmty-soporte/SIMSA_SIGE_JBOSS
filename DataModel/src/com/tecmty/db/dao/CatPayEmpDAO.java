package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatPayEmpDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatPayEmpDAO extends DataAccessObject {
    private static final CatPayEmpDO CatPayEmp = new CatPayEmpDO();

    public CatPayEmpDAO() {
    }

    public static List select(CatPayEmpDO doFilter, 
                              CatPayEmpDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatPayEmp, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatPayEmpDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatPayEmpDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatPayEmpDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatPayEmp, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatPayEmp, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatPayEmpDO doNewVal, 
                             CatPayEmpDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

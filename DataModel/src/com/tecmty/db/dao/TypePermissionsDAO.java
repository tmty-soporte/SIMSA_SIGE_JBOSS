package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.TypePermissionsDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class TypePermissionsDAO extends DataAccessObject {
    private static final TypePermissionsDO TypePermissions = 
        new TypePermissionsDO();

    public TypePermissionsDAO() {
    }

    public static List select(TypePermissionsDO doFilter, 
                              TypePermissionsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(TypePermissions, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(TypePermissionsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(TypePermissionsDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(TypePermissions, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(TypePermissionsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(TypePermissionsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(TypePermissionsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(TypePermissions, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(TypePermissions, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(TypePermissionsDO doNewVal, 
                             TypePermissionsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}


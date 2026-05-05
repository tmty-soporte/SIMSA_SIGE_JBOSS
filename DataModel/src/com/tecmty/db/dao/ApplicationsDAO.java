package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ApplicationsDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ApplicationsDAO extends DataAccessObject {
    private static final ApplicationsDO Applications = new ApplicationsDO();

    public ApplicationsDAO() {
    }

    public static List select(ApplicationsDO doFilter, ApplicationsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             select(Applications, doFilter, doOrder, conGlobal, connectorVO).iterator(); 
             i.hasNext(); )
            lRet.add(ApplicationsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(ApplicationsDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, connectorVO);
    }

    public static int delete(ApplicationsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return delete(Applications, doFilter, conGlobal, connectorVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return deleteMany(Applications, doFilter, conGlobal, connectorVO);
    }

    public static int update(ApplicationsDO doNewVal, ApplicationsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       connectorVO);
    }
}

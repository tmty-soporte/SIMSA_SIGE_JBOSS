package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.Payment2MasterDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class Payment2MasterDAO extends DataAccessObject {
    private static final Payment2MasterDO Payment2Master = 
        new Payment2MasterDO();

    public Payment2MasterDAO() {
    }

    public static List select(Payment2MasterDO doFilter, 
                              Payment2MasterDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Payment2Master, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(Payment2MasterDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(Payment2MasterDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(Payment2MasterDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Payment2Master, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Payment2Master, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(Payment2MasterDO doNewVal, 
                             Payment2MasterDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}

package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;

import com.tecmty.db.bean.PaymentsOuterDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class PaymentsOuterDAO extends DataAccessObject{
    public PaymentsOuterDAO() {
    }
    
    private static final PaymentsOuterDO PaymentsOuter = new PaymentsOuterDO();
    
    
    public static List select(PaymentsOuterDO doFilter, PaymentsOuterDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(PaymentsOuter, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(PaymentsOuterDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(PaymentsOuterDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(PaymentsOuterDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(PaymentsOuter, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(PaymentsOuter, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(PaymentsOuterDO doNewVal, PaymentsOuterDO doFilter, 
                             Connection conGlobal, String localidad) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO(localidad));
    }
}

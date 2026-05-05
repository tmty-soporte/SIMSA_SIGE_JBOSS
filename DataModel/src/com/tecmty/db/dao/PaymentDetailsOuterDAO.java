package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.PayDetailsDO;

import com.tecmty.db.bean.PaymentDetailsOuterDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class PaymentDetailsOuterDAO extends DataAccessObject{
    
    private static final PaymentDetailsOuterDO PaymentDatailsOuter = new PaymentDetailsOuterDO();
    
    public static List select(PaymentDetailsOuterDO doFilter, PaymentDetailsOuterDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(PaymentDatailsOuter, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(PaymentDetailsOuterDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(PaymentDetailsOuterDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(PaymentDetailsOuterDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(PaymentDatailsOuter, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(PaymentDatailsOuter, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(PaymentDetailsOuterDO doNewVal, PaymentDetailsOuterDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

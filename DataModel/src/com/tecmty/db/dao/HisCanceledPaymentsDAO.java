package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisCanceledPaymentsDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class HisCanceledPaymentsDAO extends DataAccessObject{
    private static final HisCanceledPaymentsDO HisCanceledPayments = 
        new HisCanceledPaymentsDO();
    public HisCanceledPaymentsDAO() {
    }
    
    public static List select(HisCanceledPaymentsDO doFilter, 
                              HisCanceledPaymentsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             select(HisCanceledPayments, doFilter, doOrder, conGlobal, 
                    connectorVO).iterator(); i.hasNext(); )
            lRet.add(HisCanceledPaymentsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisCanceledPaymentsDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, connectorVO);
    }

    public static int delete(HisCanceledPaymentsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return delete(HisCanceledPayments, doFilter, conGlobal, connectorVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return deleteMany(HisCanceledPayments, doFilter, conGlobal, connectorVO);
    }

    public static int update(HisCanceledPaymentsDO doNewVal, 
                             HisCanceledPaymentsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       connectorVO);
    }
}

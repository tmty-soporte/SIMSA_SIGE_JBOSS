package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.PaymentMasterDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class PaymentMasterDAO extends DataAccessObject {
    private static final PaymentMasterDO PaymentMaster = new PaymentMasterDO();

    public PaymentMasterDAO() {
    }

    public static List select(PaymentMasterDO doFilter, 
                              PaymentMasterDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(PaymentMaster, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(PaymentMasterDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(PaymentMasterDO doRow, 
                             Connection conGlobal, String localidad) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO(localidad));
    }

    public static int delete(PaymentMasterDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(PaymentMaster, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(PaymentMaster, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(PaymentMasterDO doNewVal, 
                             PaymentMasterDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}

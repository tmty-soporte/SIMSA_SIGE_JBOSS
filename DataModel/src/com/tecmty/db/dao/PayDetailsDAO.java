package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.PayDetailsDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class PayDetailsDAO extends DataAccessObject {
    private static final PayDetailsDO PayDetails = new PayDetailsDO();

    public PayDetailsDAO() {
    }

    public static List select(PayDetailsDO doFilter, PayDetailsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(PayDetails, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(PayDetailsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(PayDetailsDO doRow, 
                             Connection conGlobal, String localidad) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO(localidad));
    }

    public static int delete(PayDetailsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(PayDetails, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(PayDetails, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(PayDetailsDO doNewVal, PayDetailsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

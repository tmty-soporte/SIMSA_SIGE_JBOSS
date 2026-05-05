package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.HisInvoiceFoliosCancelledDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisInvoiceFoliosCancelledDAO extends DataAccessObject {
    private static final HisInvoiceFoliosCancelledDO HisInvoiceFoliosCancelled = new HisInvoiceFoliosCancelledDO();

    public HisInvoiceFoliosCancelledDAO() {
    }

    public static List select(HisInvoiceFoliosCancelledDO doFilter, HisInvoiceFoliosCancelledDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisInvoiceFoliosCancelled, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisInvoiceFoliosCancelledDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(HisInvoiceFoliosCancelledDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisInvoiceFoliosCancelled, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisInvoiceFoliosCancelledDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisInvoiceFoliosCancelledDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisInvoiceFoliosCancelledDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(HisInvoiceFoliosCancelled, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(HisInvoiceFoliosCancelled, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(HisInvoiceFoliosCancelledDO doNewVal, HisInvoiceFoliosCancelledDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

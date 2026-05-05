package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.PendingInvoiceDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class PendingInvoiceDAO extends DataAccessObject {
    private static final PendingInvoiceDO PendingInvoice = new PendingInvoiceDO();

    public PendingInvoiceDAO() {
    }

    public static List select(PendingInvoiceDO doFilter, PendingInvoiceDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(PendingInvoice, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(PendingInvoiceDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(PendingInvoiceDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(PendingInvoice, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(PendingInvoiceDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(PendingInvoiceDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(PendingInvoiceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(PendingInvoice, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(PendingInvoice, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(PendingInvoiceDO doNewVal, PendingInvoiceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}
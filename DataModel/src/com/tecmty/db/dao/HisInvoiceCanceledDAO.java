package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisInvoiceCanceledDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisInvoiceCanceledDAO extends DataAccessObject {
    private static final HisInvoiceCanceledDO HisInvoiceCanceled = new HisInvoiceCanceledDO();

    public HisInvoiceCanceledDAO() {
    }

    public static List select(HisInvoiceCanceledDO doFilter, HisInvoiceCanceledDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisInvoiceCanceled, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisInvoiceCanceledDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisInvoiceCanceledDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisInvoiceCanceledDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(HisInvoiceCanceled, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(HisInvoiceCanceled, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(HisInvoiceCanceledDO doNewVal, HisInvoiceCanceledDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    
    
    public static final String INVOICE_PERIODS_SQL = "SELECT ccc_period FROM HIS_INVOICE GROUP BY ccc_period ORDER BY ccc_period DESC";
    
    public static List getInvoicePeriods() throws SQLException {
        List lRet = new ArrayList();
        for(Iterator i = select(INVOICE_PERIODS_SQL, null, new ConnectorVO()).iterator();i.hasNext();){
            lRet.add(HisInvoiceCanceledDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }    

}
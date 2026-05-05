package com.tecmty.db.dao;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;

import com.tecmty.db.bean.SaveXmlInvoiceDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class SaveXmlInvoiceDAO extends DataAccessObject {
    private static final SaveXmlInvoiceDO SaveXmlInvoice = new SaveXmlInvoiceDO();

    public SaveXmlInvoiceDAO() {
    }
    public static List select(SaveXmlInvoiceDO doFilter, SaveXmlInvoiceDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(SaveXmlInvoice, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(SaveXmlInvoiceDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(SaveXmlInvoiceDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(SaveXmlInvoiceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(SaveXmlInvoice, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(SaveXmlInvoice, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(SaveXmlInvoiceDO doNewVal, SaveXmlInvoiceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

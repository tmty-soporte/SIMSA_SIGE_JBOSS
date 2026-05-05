package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisInvoiceVO;
import com.tecmty.db.bean.ReportSATLogDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ReportSATLogDAO extends DataAccessObject{
    public ReportSATLogDAO() {
    }
    
    public static int insert(ReportSATLogDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }
    
    public static final String INVOICE_ANOS_SQL = "select distinct SUBSTR(CCC_PERIOD,0,4) from HIS_INVOICE order by SUBSTR(CCC_PERIOD,0,4) desc";
    
    public static List getInvoiceAnos() throws SQLException {
        List lRet = new ArrayList();
        for(Iterator i = select(INVOICE_ANOS_SQL, null, new ConnectorVO()).iterator();i.hasNext();){
            lRet.add(HisInvoiceVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }    
}

package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.DtReportsDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class DtReportsDAO extends DataAccessObject {
    private static final DtReportsDO DtReports = new DtReportsDO();

    public DtReportsDAO() {
    }

    public static List select(DtReportsDO doFilter, DtReportsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(DtReports, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(DtReportsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(DtReportsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(DtReportsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(DtReports, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(DtReports, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(DtReportsDO doNewVal, DtReportsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

}

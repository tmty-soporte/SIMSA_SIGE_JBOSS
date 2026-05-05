package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.ReasonCancellationDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ReasonCancellationDAO extends DataAccessObject {
    private static final ReasonCancellationDO ReasonCancellation = new ReasonCancellationDO();

    public ReasonCancellationDAO() {
    }

    public static List select(ReasonCancellationDO doFilter, ReasonCancellationDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(ReasonCancellation, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ReasonCancellationDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(ReasonCancellationDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(ReasonCancellationDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(ReasonCancellation, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(ReasonCancellation, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(ReasonCancellationDO doNewVal, ReasonCancellationDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}
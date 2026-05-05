package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisCanceledTicketDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisCanceledTicketDAO extends DataAccessObject {
    private static final HisCanceledTicketDO hisCanceledTicket = 
        new HisCanceledTicketDO();

    public HisCanceledTicketDAO() {
    }

    public static List select(HisCanceledTicketDO doFilter, 
                              HisCanceledTicketDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(hisCanceledTicket, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(HisCanceledTicketDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisCanceledTicketDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisCanceledTicketDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(hisCanceledTicket, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(hisCanceledTicket, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(HisCanceledTicketDO doNewVal, 
                             HisCanceledTicketDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

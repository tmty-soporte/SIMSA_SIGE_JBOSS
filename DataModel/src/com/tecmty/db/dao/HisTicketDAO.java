package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisTicketDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisTicketDAO extends DataAccessObject {
    private static final HisTicketDO HisTicket = new HisTicketDO();

    public HisTicketDAO() {
    }

    public static List select(HisTicketDO doFilter, HisTicketDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisTicket, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisTicketDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisTicketDO doRow, 
                             Connection conGlobal, String localidad) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO(localidad));
    }

    public static int delete(HisTicketDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(HisTicket, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(HisTicket, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(HisTicketDO doNewVal, HisTicketDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    public static String getRteDescriptionRates(long lRteId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lRteId));
        List lTmp = 
            select("SELECT RTE_DESCRIPTION FROM CAT_RATES WHERE RTE_ID = ?", 
                   lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("RTE_DESCRIPTION");
        } else
            return null;
    }
}

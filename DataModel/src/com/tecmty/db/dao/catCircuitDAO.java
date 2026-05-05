package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.catCircuitDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class catCircuitDAO extends DataAccessObject {
    private static final catCircuitDO catCircuit = new catCircuitDO();

    public catCircuitDAO() {
    }

    public static List select(catCircuitDO doFilter, catCircuitDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(catCircuit, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(catCircuitDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(catCircuitDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(catCircuitDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(catCircuit, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(catCircuit, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(catCircuitDO doNewVal, catCircuitDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    private static final String CAT_CIRCUIT_INFO_DO_SQL = 
        "SELECT CIRCUIT_ID, CIRCUIT_EQUIV, CIRCUIT_DESCRIPTION, CIRCUIT_STATUS\n" + 
        "FROM CAT_CIRCUIT ";


    public static List getcatCircuitVO(DataObject doFilter, 
                                     String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(CAT_CIRCUIT_INFO_DO_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(catCircuitDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        catCircuitDO doTmp = (catCircuitDO)doFilter;
        if (doTmp.getCircuitId() > 0)
            hmRet.put("CIRCUIT_ID", new Long(doTmp.getCircuitId()));
        if (doTmp.getCircuitEquiv() != null && !doTmp.getCircuitEquiv().equals(""))
            hmRet.put("CIRCUIT_EQUIV", new String(doTmp.getCircuitEquiv()));
        if (doTmp.getCircuitDescription() != null && !doTmp.getCircuitDescription().equals(""))
            hmRet.put("CIRCUIT_DESCRIPTION", new String(doTmp.getCircuitDescription()));
        if (doTmp.getCircuitStatus() != null && !doTmp.getCircuitStatus().equals(""))
            hmRet.put("CIRCUIT_STATUS", new String(doTmp.getCircuitStatus()));
        return hmRet;
    }
}

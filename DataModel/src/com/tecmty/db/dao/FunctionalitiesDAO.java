package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FunctionalitiesDO;
import com.tecmty.db.bean.FunctionalitiesVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class FunctionalitiesDAO extends DataAccessObject {
    private static final FunctionalitiesDO Functionalities = 
        new FunctionalitiesDO();

    public FunctionalitiesDAO() {
    }

    public static List select(FunctionalitiesDO doFilter, 
                              FunctionalitiesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Functionalities, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(FunctionalitiesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(FunctionalitiesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(FunctionalitiesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Functionalities, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Functionalities, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(FunctionalitiesDO doNewVal, 
                             FunctionalitiesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String FUNCTIONALITIES_VO_SQL = 
        "SELECT F.SCR_ID, S.SCR_NAME, F.FUN_ID, F.FUN_NAME, F.FUN_STATUS " + 
        "FROM FUNCTIONALITIES F INNER JOIN SCREENS S ON (S.SCR_ID = " + 
        "F.SCR_ID) ";

    public static List getFunctionalitiesVO(DataObject doFilter, 
                                            String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(FUNCTIONALITIES_VO_SQL, hmFilter, sOrder, null, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(FunctionalitiesVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        FunctionalitiesDO doTmp = (FunctionalitiesDO)doFilter;
        if (doTmp.getScrId() > 0)
            hmRet.put("F.SCR_ID", new Long(doTmp.getScrId()));
        if (doTmp.getFunName() != null && !doTmp.getFunName().equals(""))
            hmRet.put("F.FUN_NAME", new String(doTmp.getFunName()));
        if (doTmp.getFunStatus() != null && !doTmp.getFunStatus().equals(""))
            hmRet.put("F.FUN_STATUS", new String(doTmp.getFunStatus()));
        return hmRet;
    }
}

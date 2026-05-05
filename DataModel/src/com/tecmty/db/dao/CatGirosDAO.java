package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatGirosDO;
import com.tecmty.db.bean.CatGirosVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatGirosDAO extends DataAccessObject {
    private static final CatGirosDO CatGiros = new CatGirosDO();

    public CatGirosDAO() {
    }

    public static List select(CatGirosDO doFilter, CatGirosDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatGiros, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatGirosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatGirosDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatGirosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatGiros, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatGiros, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatGirosDO doNewVal, CatGirosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String CAT_GIROS_VO_SQL = 
        "SELECT CI.IND_ID, CR.RTE_DESCRIPTION, CI.RTE_ID, CI.IND_DESCRIPTION, CI.IND_STATUS " + 
        "FROM CAT_INDUSTRIES CI INNER JOIN CAT_RATES CR ON (CR.RTE_ID = " + 
        "CI.RTE_ID) ";


    public static List getCatGirosVO(DataObject doFilter, 
                                     String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(CAT_GIROS_VO_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatGirosVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatGirosDO doTmp = (CatGirosDO)doFilter;
        if (doTmp.getRteId() > 0)
            hmRet.put("CI.RTE_ID", new Long(doTmp.getRteId()));
        if (doTmp.getIndDescription() != null && 
            !doTmp.getIndDescription().equals(""))
            hmRet.put("CI.IND_DESCRIPTION", 
                      new String(doTmp.getIndDescription()));
        if (doTmp.getIndStatus() != null && !doTmp.getIndStatus().equals(""))
            hmRet.put("CI.IND_STATUS", new String(doTmp.getIndStatus()));
        return hmRet;
    }


    private static final String GET_GIRO_TARIFA_SQL_WITH_FILTERS =
        // "SELECT RTE_ID || '_' ||  IND_ID RTE_IND, IND_DESCRIPTION FROM CAT_INDUSTRIES";
        "SELECT TO_CHAR(RTE_ID || '_' || IND_ID) RTE_IND, IND_DESCRIPTION FROM CAT_INDUSTRIES WHERE RTE_ID = ? AND IND_STATUS IN (?) ORDER BY IND_DESCRIPTION";

    private static final String GET_GIRO_TARIFA_SQL_WITHOUT_FILTERS = 
        "SELECT TO_CHAR(RTE_ID || '_' || IND_ID) RTE_IND, IND_DESCRIPTION FROM CAT_INDUSTRIES WHERE IND_STATUS IN (?) ORDER BY IND_DESCRIPTION";

    public static List getGiroEdicion(String rteId) throws SQLException {
        List lRet = new ArrayList();
        if (rteId == null) {
            List lParams = new ArrayList();
            lParams.add(Constants.ACTIV);
            for (Iterator i = 
                 DataAccessObject.select(GET_GIRO_TARIFA_SQL_WITHOUT_FILTERS, 
                                         lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CatGirosVO.buildFromDO((HashMap)i.next()));
            }
        } else {
            List lParams = new ArrayList();
            lParams.add(rteId);
            lParams.add(Constants.ACTIV);
            for (Iterator i = 
                 DataAccessObject.select(GET_GIRO_TARIFA_SQL_WITH_FILTERS, 
                                         lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CatGirosVO.buildFromDO((HashMap)i.next()));
            }
        }


        return lRet;
    }
}

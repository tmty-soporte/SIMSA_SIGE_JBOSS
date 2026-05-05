package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatAnomaliesInfoDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatAnomaliesInfoDAO extends DataAccessObject {
    private static final CatAnomaliesInfoDO CatAnomaliesInfo = new CatAnomaliesInfoDO();

    public CatAnomaliesInfoDAO() {
    }

    public static List select(CatAnomaliesInfoDO doFilter, CatAnomaliesInfoDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatAnomaliesInfo, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatAnomaliesInfoDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatAnomaliesInfoDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatAnomaliesInfoDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatAnomaliesInfo, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatAnomaliesInfo, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatAnomaliesInfoDO doNewVal, CatAnomaliesInfoDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    private static final String CAT_ANOMALIES_INFO_DO_SQL = 
        "SELECT ANM_INFO_ID, ANM_INFO_EQUIV, ANM_INFO_DESCRIPTION, ANM_INFO_STATUS\n" + 
        "FROM CAT_ANOMALIES_INFO ";


    public static List getCatAnomaliesInfoVO(DataObject doFilter, 
                                     String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(CAT_ANOMALIES_INFO_DO_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatAnomaliesInfoDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatAnomaliesInfoDO doTmp = (CatAnomaliesInfoDO)doFilter;
        if (doTmp.getAnmInfoId() > 0)
            hmRet.put("ANM_INFO_ID", new Long(doTmp.getAnmInfoId()));
        if (doTmp.getAnmInfoEquiv() != null && !doTmp.getAnmInfoEquiv().equals(""))
            hmRet.put("ANM_INFO_EQUIV", new String(doTmp.getAnmInfoEquiv()));
        if (doTmp.getAnmInfoDescription() != null && !doTmp.getAnmInfoDescription().equals(""))
            hmRet.put("ANM_INFO_DESCRIPTION", new String(doTmp.getAnmInfoDescription()));
        if (doTmp.getAnmInfoStatus() != null && !doTmp.getAnmInfoStatus().equals(""))
            hmRet.put("ANM_INFO_STATUS", new String(doTmp.getAnmInfoStatus()));
        return hmRet;
    }
}

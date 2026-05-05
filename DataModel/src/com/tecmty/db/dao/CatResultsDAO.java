package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatResultsDO;
import com.tecmty.db.bean.CatResultsVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatResultsDAO extends DataAccessObject {
    private static final CatResultsDO CatResults = new CatResultsDO();

    public CatResultsDAO() {
    }

    public static List select(CatResultsDO doFilter, CatResultsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatResults, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatResultsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatResultsDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatResults, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatResultsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatResultsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatResultsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatResults, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatResults, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatResultsDO doNewVal, CatResultsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String CAT_RESULTS_VO_SQL = 
        "SELECT CR.MOD_ID, M.MOD_NAME, CR.RES_ID, CR.RES_EQUIV, CR.RES_STATUS,RES_DESCRIPTION " + 
        "FROM CAT_RESULTS CR INNER JOIN MODULES M ON (M.MOD_ID = " + 
        "CR.MOD_ID) ";

    public static List getCatResultsVO(DataObject doFilter, 
                                       String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(CAT_RESULTS_VO_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatResultsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatResultsDO doTmp = (CatResultsDO)doFilter;
        if (doTmp.getModId() > 0)
            hmRet.put("CR.MOD_ID", new Long(doTmp.getModId()));
        if (doTmp.getResEquiv() != null)
            hmRet.put("CR.RES_EQUIV", doTmp.getResEquiv());
        if (doTmp.getResDescription() != null)
            hmRet.put("CR.RES_DESCRIPTION", doTmp.getResDescription());
        if (doTmp.getResStatus() != null)
            hmRet.put("CR.RES_STATUS", doTmp.getResStatus());
        return hmRet;
    }

    private static final String GET_RESULTS_INS_CONTRATO = 
        "SELECT RES_ID, RES_DESCRIPTION FROM CAT_RESULTS WHERE RES_ID IN (?,?) AND RES_STATUS = ? ";

    public static List getResultsInsContrato() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.INS_RESULT_PREP_CORRECT));
        lParams.add(new Long(Constants.INS_RESULT_PREP_INCORRECT));
        lParams.add(Constants.ACTIV);
        for (Iterator it = 
             select(GET_RESULTS_INS_CONTRATO, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet.add(CatResultsDO.buildFromDO((HashMap)it.next()));
        }
        return lRet;
    }
}

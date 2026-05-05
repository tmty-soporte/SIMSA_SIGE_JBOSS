package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCommercialCalendarVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LecturesSummaryDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class LecturesSummaryDAO extends DataAccessObject {
    private static final LecturesSummaryDO LecturesSummary = 
        new LecturesSummaryDO();

    public LecturesSummaryDAO() {
    }

    public static List select(LecturesSummaryDO doFilter, 
                              LecturesSummaryDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(LecturesSummary, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(LecturesSummaryDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(LecturesSummaryDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(LecturesSummaryDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(LecturesSummary, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(LecturesSummary, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(LecturesSummaryDO doNewVal, 
                             LecturesSummaryDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String LECTURES_SUMMARY_SQL = 
        "SELECT LS.CCAL_ID,LS.SUB_ID,LS.SEC_ID,SEC.SEC_NAME,LS.LS_PDA,LS.LS_MANUAL,NVL(LS.LS_PDA,0)+NVL(LS.LS_MANUAL,0) TOTAL_REG," + 
        "   LS.LS_ACCEPTED,LS.LS_MODIFIED,LS.LS_IN_INSPECTION,NVL(LS.LS_ACCEPTED,0)+NVL(LS.LS_MODIFIED,0)+NVL(LS.LS_IN_INSPECTION,0)TOTAL_VAL,LS.LS_IN_MICROMED,LS.LS_INVOICED " + 
        "   FROM LECTURES_SUMMARY LS " + 
        "   INNER JOIN SECTORS SEC ON (SEC.SEC_ID = LS.SEC_ID) ";

    public static List getLectSummaryVO(DataObject doFilter, 
                                        String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(LECTURES_SUMMARY_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(LecturesSummaryDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    //////////////////inicio
    private static final String COMERCIAL_CALENDAR_SQL = 
        "SELECT CCC_PERIOD, CCC_READ," + 
        "CCC_VALIDATION, CCC_INVOICE, CCC_DELIVERY, CCC_DUE_DATE, CCC_CUT_DATE, CCC_DOMICILIATION_DATE " + 
        "FROM CAT_COMMERCIAL_CALENDAR WHERE SUB_ID = ? AND SEC_ID = ? AND CCC_PERIOD = ? AND CCC_STATUS = ? ";

    public static List getComercialCalendarVO(DataObject doFilter) throws SQLException {
        List lRet = new ArrayList();
        LecturesSummaryDO doTmp = (LecturesSummaryDO)doFilter;
        long subsistema = 0;
        long sector = 0;
        String periodo = null;
        if (doTmp.getSubId() > 0 && doTmp.getSecId() > 0 && 
            doTmp.getComercialCal() != null) {
            List lParams = new ArrayList();
            subsistema = doTmp.getSubId();
            sector = doTmp.getSecId();
            periodo = doTmp.getComercialCal();
            lParams.add(new Long(subsistema));
            lParams.add(new Long(sector));
            lParams.add(new String(periodo));
            lParams.add(new String(Constants.ACTIV));

            for (Iterator i = 
                 select(COMERCIAL_CALENDAR_SQL, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(CatCommercialCalendarVO.buildFromDO((HashMap)i.next()));
            return lRet;
        } else
            return null;


    }


    /////////////////

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        LecturesSummaryDO doTmp = (LecturesSummaryDO)doFilter;
        if (doTmp.getSubId() > 0)
            hmRet.put("LS.SUB_ID", new Long(doTmp.getSubId()));
        if (doTmp.getSecId() > 0)
            hmRet.put("LS.SEC_ID", new Long(doTmp.getSecId()));
        if (doTmp.getComercialCal() != null)
            hmRet.put("LS.CCAL_ID", new String(doTmp.getComercialCal()));

        return hmRet;
    }
}

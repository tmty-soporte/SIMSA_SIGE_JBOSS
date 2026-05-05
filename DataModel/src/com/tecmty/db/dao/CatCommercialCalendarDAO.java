package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCommercialCalendarDO;
import com.tecmty.db.bean.CatCommercialCalendarVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatCommercialCalendarDAO extends DataAccessObject {
    private static final CatCommercialCalendarDO CatCommercialCalendar = 
        new CatCommercialCalendarDO();
    private static Log log = LogFactory.getLog(LotesDAO.class);

    public CatCommercialCalendarDAO() {
    }

    public static List select(CatCommercialCalendarDO doFilter, 
                              CatCommercialCalendarDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatCommercialCalendar, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatCommercialCalendarDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatCommercialCalendarDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatCommercialCalendarDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatCommercialCalendar, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatCommercialCalendar, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatCommercialCalendarDO doNewVal, 
                             CatCommercialCalendarDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }


    private static final String GET_COMERCIAL_CALENDAR_SQL = 
        "SELECT cc.sub_id,cc.sec_id,ss.sub_name,s.sec_name,cc.ccc_period,cc.ccc_read,cc.ccc_validation,cc.CCC_INVOICE,cc.ccc_print_invoice, " + 
        "cc.ccc_delivery,cc.ccc_due_date,cc.ccc_cut_date,cc.ccc_domiciliation_date,cc.ccc_status " + 
        "FROM CAT_COMMERCIAL_CALENDAR cc  " + 
        "INNER JOIN SUBSYSTEM ss ON (cc.sub_id = ss.sub_id)  " + 
        "INNER JOIN SECTORS s ON (cc.sec_id = s.sec_id) ";

    public static List getCalendarioComercial(DataObject doFilter, 
                                              String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(GET_COMERCIAL_CALENDAR_SQL, hmFilter, sOrder, null, 
                    getMaxNumRegs(), new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatCommercialCalendarVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatCommercialCalendarVO voTmp = (CatCommercialCalendarVO)doFilter;
        if (voTmp.getSubId() > 0)
            hmRet.put("cc.sub_id", new Long(voTmp.getSubId()));
        if (voTmp.getSecId() > 0)
            hmRet.put("cc.sec_id", new Long(voTmp.getSecId()));
        if (voTmp.getCccPeriod() != null)
            hmRet.put("cc.ccc_period", new String(voTmp.getCccPeriod()));

        return hmRet;

    }

    private static final String GET_MAX_NUM_REGS_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MAX_NUM_REGS'";

    public static int getMaxNumRegs() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_MAX_NUM_REGS_SQL, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el MAX_NUM_REGS", e);
        }

        return (int)valor;
    }


    ////////////////////
    private static final String GET_VALIDACION_COMERCIAL_CALENDAR_SQL = 
        "SELECT SUB_ID FROM CAT_COMMERCIAL_CALENDAR WHERE SUB_ID = ? AND SEC_ID = ? AND CCC_PERIOD = ? ";

    public static long getValidaCalendario(long subId, long secId, 
                                           String periodo) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(subId));
        lParams.add(new Long(secId));
        lParams.add(new String(periodo));
        lRet = 
DataAccessObject.select(GET_VALIDACION_COMERCIAL_CALENDAR_SQL, lParams, null, 
                        new ConnectorVO());
        if (lRet.size() > 0) {
            return 0;
        } else
            return 1;

        /*for (Iterator i = select(GET_VALIDACION_COMERCIAL_CALENDAR_SQL, lParams, null, new ConnectorVO()).iterator(); i.hasNext();){
		 lRet.add(CatCommercialCalendarDO.buildFromDO((HashMap)i.next()));
		 if(lRet.size()>0)
			return 0;
	 }
	 return 1;*/
    }

    public static final String GETCALEDARIOCOMERCIALSQL = 
        "SELECT SUB_ID, SEC_ID, CCC_PERIOD, CCC_READ, CCC_VALIDATION, CCC_INVOICE, CCC_PRINT_INVOICE, CCC_DELIVERY, " + 
        "CCC_DUE_DATE, CCC_CUT_DATE, CCC_STATUS, CCC_DOMICILIATION_DATE " + 
        "FROM CAT_COMMERCIAL_CALENDAR ";

    public static CatCommercialCalendarDO getCalendarioRow(HashMap hmFilter) throws SQLException {
        HashMap hmRow = 
            (HashMap)select(GETCALEDARIOCOMERCIALSQL, hmFilter, null, null, 
                            new ConnectorVO()).get(0);
        CatCommercialCalendarDO voRet = 
            (CatCommercialCalendarDO)CatCommercialCalendarDO.buildFromDO(hmRow);
        return voRet;
    }
    
    public static final String ALL_PERIOD_SQL = "SELECT ccc_period FROM CAT_COMMERCIAL_CALENDAR GROUP BY ccc_period  ORDER BY ccc_period DESC";
    
    public static List getAllPeriods() throws SQLException {
        List lRet = new ArrayList();
        for(Iterator i = select(ALL_PERIOD_SQL, null, new ConnectorVO()).iterator();i.hasNext();){
            lRet.add(CatCommercialCalendarDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }    
    


    ////////////////////

}



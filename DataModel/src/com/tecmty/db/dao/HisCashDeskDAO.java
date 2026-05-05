package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisCashDeskDO;
import com.tecmty.db.bean.HisCashDeskVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisCashDeskDAO extends DataAccessObject {
    private static final HisCashDeskDO HisCashDesk = new HisCashDeskDO();

    public HisCashDeskDAO() {
    }

    public static List select(HisCashDeskDO doFilter, HisCashDeskDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisCashDesk, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisCashDeskDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisCashDeskDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisCashDeskDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(HisCashDesk, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(HisCashDesk, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(HisCashDeskDO doNewVal, HisCashDeskDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String PAYLOCALIZATIONS_ROW_SQL = 
        "SELECT * FROM HIS_CASH_DESK ";


    public static DataObject getPayLocalizationRow(HisCashDeskDO doFilter) throws SCAException {
        List lRet = new ArrayList();
        String sSQL = PAYLOCALIZATIONS_ROW_SQL;
        List lFilter = new ArrayList();
        long lTmp = 0;
        String sWhereAnd = "WHERE ";
        lTmp = doFilter.getCdskId();
        sSQL += sWhereAnd + "CDSK_ID = ? ";
        lFilter.add(new Long(lTmp));
        try {
            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(HisCashDeskDO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lRet.size() != 0) {
            doFilter = (HisCashDeskDO)lRet.get(0);
            return doFilter;
        } else
            return null;
    }

    private static final String CAJAS_CERRADAS_SQL = 
        "SELECT A.HCDSK_ID, A.HCDSK_STATUS, A.HCDSK_DATE, A.HCDSK_AMOUNT, A.CDSK_ID, B.PAYMENT_LOC_DESCRIPTION, " + 
        "CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME AS USUARIO FROM  HIS_CASH_DESK A " + 
        "INNER JOIN  PAYMENT_LOCALIZATION B ON (B.PAYMENT_LOC_ID = A.PAYMENT_LOC_ID) " + 
        "INNER JOIN CASH_DESK CD ON (CD.CDSK_ID = A.CDSK_ID) " + 
        "INNER JOIN CAT_USERS CU ON (CD.USER_ID = CU.USER_ID)";

    public static List getCajasCerradas(HisCashDeskDO doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        StringBuffer sbuffer = new StringBuffer(CAJAS_CERRADAS_SQL);
        sbuffer.append(" WHERE A.HCDSK_STATUS=?");
        lFilter.add(doFilter.getHcdskStatus());
        if (doFilter.getCdskId() > 0) {
            sbuffer.append("AND A.CDSK_ID =?");
            lFilter.add(new Long(doFilter.getCdskId()));
        }
        if (doFilter.getHcdskDate() != null) {
            sbuffer.append("AND TRUNC(A.HCDSK_DATE) = ?");
            lFilter.add(doFilter.getHcdskDate());
        }
        if (doFilter.getPaylocId() != 0) {
            sbuffer.append("AND A.PAYMENT_LOC_ID = ?");
            lFilter.add(new Long(doFilter.getPaylocId()));
        }
        try {
            for (Iterator i = 
                 select(sbuffer.toString(), lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(HisCashDeskVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

}

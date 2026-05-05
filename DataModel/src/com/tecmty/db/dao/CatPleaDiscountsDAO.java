package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatPleaDiscountsDO;
import com.tecmty.db.bean.CatPleaDiscountsVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatPleaDiscountsDAO extends DataAccessObject {
    private static final CatPleaDiscountsDO CatPlea = new CatPleaDiscountsDO();
    private static Log log = LogFactory.getLog(CatPleaDiscountsDAO.class);

    public CatPleaDiscountsDAO() {

    }

    public static List select(CatPleaDiscountsDO doFilter, CatPleaDiscountsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatPlea, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatPleaDiscountsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatPleaDiscountsDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatPlea, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatPleaDiscountsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatPleaDiscountsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatPleaDiscountsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatPlea, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatPlea, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatPleaDiscountsDO doNewVal, CatPleaDiscountsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String SHOW_QUERY= 
        "SELECT CPD.PDISC_ID, CPD.PDISC_DESCRIPTION, CPD.PDISC_STATUS, CPD.PDISC_EQUIV " + 
        "FROM CAT_PLEA_DISCOUNTS CPD ";
        

    public static List getPdiscDescription(DataObject doFilter, 
                                          String sOrder) throws SQLException {
                                                                               
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        for (Iterator i = 
             select(SHOW_QUERY, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatPleaDiscountsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatPleaDiscountsDO doTmp = (CatPleaDiscountsDO)doFilter;
        if (doTmp.getPdiscId() > 0)
            hmRet.put("CPD.PDISC_ID", new Double(doTmp.getPdiscId()));
        if (doTmp.getPdiscDescription() != null)
            hmRet.put("CPD.PDISC_DESCRIPTION", doTmp.getPdiscDescription());
        if (doTmp.getPdiscEquiv() != null)
            hmRet.put("CPD.PDISC_EQUIV", doTmp.getPdiscEquiv());
        if (doTmp.getPdiscStatus() != null)
            hmRet.put("CPD.PDISC_STATUS", doTmp.getPdiscStatus());
        return hmRet;
    }/*

    private static final String COMPLAINT_SQL = 
        "SELECT CMPT.CMPT_ID, CMPT.CT_ID, CMPT.CMP_DESCRIPTION, CCT.CT_DESCRIPTION " + 
        "FROM CAT_CALL_TYPE CCT INNER JOIN CAT_COMPLAINT_TYPE CMPT ON (CMPT.CT_ID = CCT.CT_ID) ";

    private static final String COMPLAINT_OREERBY_SQL = 
        "ORDER BY CMPT.CMPT_ID ";
    private static final String COMPLAINT_QUEJAS_ACTIVAS_SQL = 
        "AND CMPT.CMPT_STATUS = ? ";

    public static List getComplaintType(DataObject doFilter) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = COMPLAINT_SQL;
        boolean bandWhere = false;
        if (((CatPleaDiscountsVO)doFilter).getCtDescription() != null) {
            if (!bandWhere)
                sSQL += "WHERE ";
            else 
                sSQL += "AND ";
            sSQL += "upper(CMPT_DESCRIPTION) like upper(?) ";
            lParams.add(((CatPleaDiscountsDO)doFilter).getCmptDescription());
        }
        sSQL += COMPLAINT_QUEJAS_ACTIVAS_SQL;
        lParams.add(Constants.ACTIV);
        sSQL += COMPLAINT_OREERBY_SQL;
        for (Iterator i = 
             select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatPleaDiscountsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static final String getComboSQL = 
        "SELECT to_char(CMPT.CMPT_ID) CMPT_ID, to_char(CMPT.CT_ID) CT_ID,CMPT.CMPT_DESCRIPTION FROM CAT_COMPLAINTS CMPT " + 
        "INNER JOIN CAT_CALL_TYPE CCT ON (CMPT.CT_ID = CCT.CT_ID) ";

    public static List getcongDescXGruConId(String ctId, 
                                            String sOrder) throws SQLException {
        HashMap hmTmp = new HashMap();
        hmTmp.put("CMPT.CT_ID", ctId);
        return select(getComboSQL, hmTmp, sOrder, null, new ConnectorVO());
    }*/
}

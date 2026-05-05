package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatMeterPriceDO;
import com.tecmty.db.bean.CatMeterPriceVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatMeterPriceDAO extends DataAccessObject {
    private static final CatMeterPriceDO CatMeterPrice = new CatMeterPriceDO();
    private static Log log = LogFactory.getLog(CatMeterPriceDAO.class);

    public CatMeterPriceDAO() {

    }

    public static List select(CatMeterPriceDO doFilter, CatMeterPriceDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMeterPrice, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMeterPriceDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatMeterPriceDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatMeterPrice, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMeterPriceDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatMeterPriceDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatMeterPriceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatMeterPrice, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatMeterPrice, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatMeterPriceDO doNewVal, CatMeterPriceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String CMP_DESCRIPTIONSQL = 
    "SELECT CMP.*, ( " +
        "SELECT CON_DESCRIPTION FROM CAT_CONCEPTS CON WHERE CON.CON_ID = CMP.CON_ID AND CON.CON_STATUS = 'ACTIVO') CON_DESCRIPTION, (" +
        "SELECT MTYP_DESCRIPTION FROM CAT_METER_TYPES CM WHERE CM.MTYP_ID = CMP.MTYP_ID) MTYP_DESCRIPTION, ( " +
        "SELECT DMT_DESCRIPTION FROM CAT_DIAMETER D WHERE D.DMT_ID = CMP.DMT_ID) DMT_DESCRIPTION FROM CAT_METER_PRICE CMP "; 
   
    public static List getCmpDescription(DataObject doFilter,
                                          String sOrder) throws SQLException {
                                                                               
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        for (Iterator i = 
             select(CMP_DESCRIPTIONSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatMeterPriceVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatMeterPriceDO doTmp = (CatMeterPriceDO)doFilter;
        if (doTmp.getDmtId() > -1)
            hmRet.put("cmp.dmt_id", new Long(doTmp.getDmtId()));
        if (doTmp.getMtypId() > 0)
            hmRet.put("cmp.mtyp_id", new Long(doTmp.getMtypId()));
        if (doTmp.getConId() > 0)
            hmRet.put("cmp.con_id", new Long(doTmp.getConId()));
        return hmRet;
    }
}

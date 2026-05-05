package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatResidentialZoneTypeDO;
import com.tecmty.db.bean.CatResidentialZoneTypeVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatResidentialZoneTypeDAO extends DataAccessObject {
    private static final CatResidentialZoneTypeDO CatRes = new CatResidentialZoneTypeDO();
    private static Log log = LogFactory.getLog(CatResidentialZoneTypeDAO.class);

    public CatResidentialZoneTypeDAO() {

    }

    public static List select(CatResidentialZoneTypeDO doFilter, CatResidentialZoneTypeDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatRes, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatResidentialZoneTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatResidentialZoneTypeDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatRes, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatResidentialZoneTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatResidentialZoneTypeDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatResidentialZoneTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatRes, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatRes, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatResidentialZoneTypeDO doNewVal, CatResidentialZoneTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String SHOW_QUERY= 
        "SELECT RZN_TYPE_ID, RZN_TYPE_DESCRIPTION\n " + 
        "FROM CAT_RESIDENTIAL_ZONE_TYPE ";
        

    public static List getRznDescription(DataObject doFilter, 
                                          String sOrder) throws SQLException {
                                                                               
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        for (Iterator i = 
             select(SHOW_QUERY, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatResidentialZoneTypeVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatResidentialZoneTypeDO doTmp = (CatResidentialZoneTypeDO)doFilter;
        if (doTmp.getRznId() > 0)
            hmRet.put("RZN_TYPE_ID", new Double(doTmp.getRznId()));
        if (doTmp.getRznDescription() != null)
            hmRet.put("RZN_TYPE_DESCRIPTION", doTmp.getRznDescription());        
        return hmRet;
    }
}

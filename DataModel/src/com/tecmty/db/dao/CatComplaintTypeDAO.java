package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatComplaintTypeDO;
import com.tecmty.db.bean.CatComplaintTypeVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatComplaintTypeDAO extends DataAccessObject {
    private static final CatComplaintTypeDO CatComplaint = new CatComplaintTypeDO();
    private static Log log = LogFactory.getLog(CatComplaintTypeDAO.class);

    public CatComplaintTypeDAO() {

    }

    public static List select(CatComplaintTypeDO doFilter, CatComplaintTypeDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatComplaint, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatComplaintTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatComplaintTypeDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatComplaint, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatComplaintTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatComplaintTypeDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatComplaintTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatComplaint, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatComplaint, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatComplaintTypeDO doNewVal, CatComplaintTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String CMPDESCRIPTIONSQL = 
        "SELECT CMPT.CMPT_ID,CMPT.CT_ID ,CMPT.CMPT_DESCRIPTION, CCT.CT_DESCRIPTION, CMPT.CMPT_STATUS FROM CAT_CALL_TYPE CCT INNER JOIN CAT_COMPLAINT_TYPE CMPT ON (CMPT.CT_ID=CCT.CT_ID) ";

    public static List getCmptDescription(DataObject doFilter, 
                                          String sOrder) throws SQLException {
                                                                               
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        for (Iterator i = 
             select(CMPDESCRIPTIONSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatComplaintTypeVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatComplaintTypeDO doTmp = (CatComplaintTypeDO)doFilter;
        if (doTmp.getCtId() > 0)
            hmRet.put("cmpt.ct_id", new Long(doTmp.getCtId()));
        if (doTmp.getCmptDescription() != null)
            hmRet.put("cmpt.cmpt_description", doTmp.getCmptDescription());
        if (doTmp.getCmptStatus() != null)
            hmRet.put("cmpt.cmpt_status", doTmp.getCmptStatus());
        return hmRet;
    }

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
        if (((CatComplaintTypeVO)doFilter).getCtDescription() != null) {
            if (!bandWhere)
                sSQL += "WHERE ";
            else 
                sSQL += "AND ";
            sSQL += "upper(CMPT_DESCRIPTION) like upper(?) ";
            lParams.add(((CatComplaintTypeDO)doFilter).getCmptDescription());
        }
        sSQL += COMPLAINT_QUEJAS_ACTIVAS_SQL;
        lParams.add(Constants.ACTIV);
        sSQL += COMPLAINT_OREERBY_SQL;
        for (Iterator i = 
             select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatComplaintTypeVO.buildFromDO((HashMap)i.next()));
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
    }
}

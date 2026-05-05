package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatComplaintType2DO;
import com.tecmty.db.bean.CatComplaintType2VO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatComplaintType2DAO extends DataAccessObject {
    private static final CatComplaintType2DO CatComplaint2 = new CatComplaintType2DO();
    private static Log log = LogFactory.getLog(CatComplaintType2DAO.class);

    public CatComplaintType2DAO() {

    }

    public static List select(CatComplaintType2DO doFilter, CatComplaintType2DO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatComplaint2, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatComplaintType2DO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatComplaintType2DO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatComplaint2, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatComplaintType2DO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatComplaintType2DO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatComplaintType2DO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatComplaint2, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatComplaint2, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatComplaintType2DO doNewVal, CatComplaintType2DO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String CMPDESCRIPTIONSQL = 
    "SELECT CMPT2.*, (" +
    "SELECT CMPT_DESCRIPTION FROM CAT_COMPLAINT_TYPE CMPT WHERE CMPT2.CMPT_ID = CMPT.CMPT_ID AND CMPT2.CT_ID = CMPT.CT_ID) cmpt_description, (" +
    "SELECT CT_DESCRIPTION FROM CAT_CALL_TYPE CT WHERE CMPT2.CT_ID = CT.CT_ID) ct_description FROM CAT_COMPLAINT_TYPE_2 CMPT2 "; 
    public static List getCmpt2Description(DataObject doFilter,
                                          String sOrder) throws SQLException {
                                                                               
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        for (Iterator i = 
             select(CMPDESCRIPTIONSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatComplaintType2VO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatComplaintType2DO doTmp = (CatComplaintType2DO)doFilter;
        if (doTmp.getCtId() > 0)
            hmRet.put("cmpt2.ct_id", new Long(doTmp.getCtId()));
        if (doTmp.getCmptId() > 0)
            hmRet.put("cmpt2.cmpt_id", new Long(doTmp.getCmptId()));
        if (doTmp.getCmpt2Description() != null)
            hmRet.put("cmpt2.cmpt2_description", doTmp.getCmpt2Description());
        if (doTmp.getCmpt2Status() != null)
            hmRet.put("cmpt2.cmpt2_status", doTmp.getCmpt2Status());
        return hmRet;
    }

    private static final String COMPLAINT_SQL = 
    "SELECT CMPT2.*,  (" +
    "SELECT CMPT_DESCRIPTION FROM CAT_COMPLAINT_TYPE CMPT WHERE CMPT2.CMPT_ID = CMPT.CMPT_ID AND CMPT2.CT_ID = CMPT.CT_ID) cmpt_description, (" +
    "SELECT CT_DESCRIPTION FROM CAT_CALL_TYPE CT WHERE CMPT2.CT_ID = CT.CT_ID) ct_description FROM CAT_COMPLAINT_TYPE_2 CMPT2 "; 
    private static final String COMPLAINT_OREERBY_SQL = 
        "ORDER BY CMPT2.CMPT2_ID ";
    private static final String COMPLAINT_QUEJAS_ACTIVAS_SQL = 
        "AND CMPT2.CMPT2_STATUS = ? ";

    public static List getComplaint2Type(DataObject doFilter) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = COMPLAINT_SQL;
        boolean bandWhere = false;
        if (((CatComplaintType2VO)doFilter).getCtDescription() != null) {
            if (!bandWhere)
                sSQL += "WHERE ";
            else 
                sSQL += "AND ";
            sSQL += "upper(CMPT2_DESCRIPTION) like upper(?) ";
            lParams.add(((CatComplaintType2DO)doFilter).getCmpt2Description());
        }
        sSQL += COMPLAINT_QUEJAS_ACTIVAS_SQL;
        lParams.add(Constants.ACTIV);
        sSQL += COMPLAINT_OREERBY_SQL;
        for (Iterator i = 
             select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatComplaintType2VO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

}
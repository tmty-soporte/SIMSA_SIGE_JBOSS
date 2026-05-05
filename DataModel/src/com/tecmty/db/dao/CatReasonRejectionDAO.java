package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatReasonRejectionDO;
import com.tecmty.db.bean.CatReasonRejectionVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatReasonRejectionDAO extends DataAccessObject {
    private static final CatReasonRejectionDO CatReason = new CatReasonRejectionDO();
    private static Log log = LogFactory.getLog(CatReasonRejectionDAO.class);

    public CatReasonRejectionDAO() {

    }

    public static List select(CatReasonRejectionDO doFilter, CatReasonRejectionDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatReason, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatReasonRejectionDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static int insert(CatReasonRejectionDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatReasonRejectionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatReason, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatReason, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatReasonRejectionDO doNewVal, CatReasonRejectionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String SHOW_QUERY= 
        "SELECT CRR.RSNR_ID, CRR.RSNR_DESCRIPTION, CRR.RSNR_STATUS\n " + 
        "FROM CAT_REASON_REJECTION CRR ";
        

    public static List getRsnrDescription(DataObject doFilter, 
                                          String sOrder) throws SQLException {
                                                                               
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        for (Iterator i = 
             select(SHOW_QUERY, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatReasonRejectionVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatReasonRejectionVO doTmp = (CatReasonRejectionVO)doFilter;
        if (doTmp.getRsnrId() != null)
            hmRet.put("CRR.RSNR_ID", new String(doTmp.getRsnrId()));
        if (doTmp.getRsnrDescription() != null)
            hmRet.put("CRR.RSNR_DESCRIPTION", doTmp.getRsnrDescription());
        if (doTmp.getRsnrStatus() != null)
            hmRet.put("CRR.RSNR_STATUS", doTmp.getRsnrStatus());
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
        if (((CatReasonRejectionVO)doFilter).getCtDescription() != null) {
            if (!bandWhere)
                sSQL += "WHERE ";
            else 
                sSQL += "AND ";
            sSQL += "upper(CMPT_DESCRIPTION) like upper(?) ";
            lParams.add(((CatReasonRejectionDO)doFilter).getCmptDescription());
        }
        sSQL += COMPLAINT_QUEJAS_ACTIVAS_SQL;
        lParams.add(Constants.ACTIV);
        sSQL += COMPLAINT_OREERBY_SQL;
        for (Iterator i = 
             select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatReasonRejectionVO.buildFromDO((HashMap)i.next()));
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

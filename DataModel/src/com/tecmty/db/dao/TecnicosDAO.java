package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatConceptPriceDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.TecnicosDO;
import com.tecmty.db.bean.TecnicosVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class TecnicosDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(TecnicosDAO.class);
    private static final TecnicosDO Tecnicos = new TecnicosDO();

    public TecnicosDAO() {
    }

    public static List select(TecnicosDO doFilter, TecnicosDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Tecnicos, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(TecnicosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(TecnicosDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Tecnicos, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(TecnicosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(TecnicosDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(TecnicosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Tecnicos, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Tecnicos, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(TecnicosDO doNewVal, TecnicosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
 
   
   
   
    private static final String DESCRIPTIONSQL = 
        "SELECT C.NAME||' '||C.LASTNAME1||' '|| C.LASTNAME2 NAME, C.USER_ID, C.STATUS, TE.TCHN_ID, TE.TCHN_STATUS,TE.USER_ID, D.DEPT_NAME " + 
        "FROM TECHNICIANS TE " + 
        "INNER JOIN CAT_USERS C ON (C.USER_ID = TE.USER_ID)" +
        "INNER JOIN CAT_DEPARTMENTS D ON (D.DEPT_ID = TE.DEPT_ID) ";
        
        
    public static List getDescription(DataObject doFilter, 
                                          String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        for (Iterator i = 
             select(DESCRIPTIONSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(TecnicosVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        TecnicosVO doTmp = (TecnicosVO)doFilter;
        
        if (doTmp.getUserId() != null)
            hmRet.put("te.user_id", doTmp.getUserId());
        if (doTmp.getName() != null)
            hmRet.put("c.name", doTmp.getName());
        if (doTmp.getLastName1() != null)
            hmRet.put("c.lastname1", doTmp.getLastName1());
        if (doTmp.getLastName2() != null)
            hmRet.put("c.lastname2", doTmp.getLastName2());
        if (doTmp.getTchnStatus() != null)
            hmRet.put("te.tchn_status", doTmp.getTchnStatus());
        if (doTmp.getDeptId() > 0)
            hmRet.put("te.dept_id", String.valueOf(doTmp.getDeptId()));
         
       
        return hmRet;
    }

    
     public static void insertMany(List lRows, 
                                  Connection conGlobal) throws SQLException {
        for (Iterator i = lRows.iterator(); i.hasNext(); ) {
            CatConceptPriceDO doRow = (CatConceptPriceDO)i.next();
            DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
        }
    }
}

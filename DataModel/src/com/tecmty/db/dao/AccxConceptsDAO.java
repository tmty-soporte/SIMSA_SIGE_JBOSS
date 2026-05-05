package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.AccxConceptsDO;
import com.tecmty.db.bean.AccxConceptsVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class AccxConceptsDAO extends DataAccessObject {
    private static final AccxConceptsDO AccxConcepts = new AccxConceptsDO();

    public AccxConceptsDAO() {
    }

    public static List select(AccxConceptsDO doFilter, AccxConceptsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(AccxConcepts, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(AccxConceptsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(AccxConceptsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(AccxConceptsDO doFilter, 
                             Connection conGlobal) throws SQLException {

        return delete(AccxConcepts, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {

        return deleteMany(AccxConcepts, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(AccxConceptsDO doNewVal, AccxConceptsDO doFilter, 
                             Connection conGlobal) throws SQLException {

        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String GET_ACC_CON_SQL = 
        "SELECT AC.ACC_ID, AC.CON_ID, CC.CON_DESCRIPTION, AC.CREATED_DATETIME, AC.CREATED_USER, " + 
        "AC.LAST_UPDATE_DATETIME, AC.LAST_UPDATE_USER, AC.ACC_X_CON_STATUS " + 
        "FROM ACC_X_CONCEPT AC " + 
        "INNER JOIN CAT_CONCEPTS CC ON(AC.CON_ID = CC.CON_ID)";

    public static List getConceptosCuentaVO(AccxConceptsVO voFilter) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterCuenta(voFilter);
        for (Iterator i = 
             select(GET_ACC_CON_SQL, hmFilter, null, null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add((AccxConceptsVO)AccxConceptsVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    private static HashMap do2hmFilterCuenta(AccxConceptsVO voFilter) {
        HashMap hmRet = new HashMap();
        AccxConceptsVO voTmp = voFilter;
        if (voTmp.getAccId() > -1)
            hmRet.put("AC.ACC_ID", new Long(voTmp.getAccId()));
        return hmRet;
    }
}

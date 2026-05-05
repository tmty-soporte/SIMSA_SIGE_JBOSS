package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.ScreensDO;
import com.tecmty.db.bean.ScreensVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ScreensDAO extends DataAccessObject {
    private static final ScreensDO Screens = new ScreensDO();

    public ScreensDAO() {
    }

    public static List select(ScreensDO doFilter, ScreensDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Screens, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ScreensDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(ScreensDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(ScreensDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Screens, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Screens, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(ScreensDO doNewVal, ScreensDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String SCREENS_VO_SQL = 
        "SELECT S.MOD_ID, M.MOD_NAME, S.SCR_ID, S.SCR_NAME, S.SCR_STATUS, S.SCR_TITLE " + 
        "FROM SCREENS S INNER JOIN MODULES M ON (M.MOD_ID = " + "S.MOD_ID) ";

    public static List getScreensVO(DataObject doFilter, 
                                    String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(SCREENS_VO_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ScreensVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        ScreensDO doTmp = (ScreensDO)doFilter;
        if (doTmp.getModId() > 0)
            hmRet.put("S.MOD_ID", new Long(doTmp.getModId()));
        if (doTmp.getScrName() != null && !doTmp.getScrName().equals(""))
            hmRet.put("S.SCR_NAME", new String(doTmp.getScrName()));
        if (doTmp.getScrStatus() != null && !doTmp.getScrStatus().equals(""))
            hmRet.put("S.SCR_STATUS", new String(doTmp.getScrStatus()));
        if (doTmp.getScrTitle() != null && !doTmp.getScrTitle().equals(""))
            hmRet.put("S.SCR_TITLE", new String(doTmp.getScrTitle()));
        return hmRet;
    }
    
    public static final String SCREENSSQL = 
    "SELECT DISTINCT " + 
    "       S.SCR_ID, " + 
    "       S.SCR_TITLE " + 
    "FROM MODULES M, " + 
    "     SCREENS S, " + 
    "     FUNCTIONALITIES F, " + 
    "     FUNC_X_PERMISSIONS FXP, " + 
    "     PERMISSIONS P, " + 
    "     ROLES R " + 
    "WHERE 1=1 " + 
    "    AND M.MOD_ID=S.MOD_ID " + 
    "    AND S.SCR_ID=F.SCR_ID " + 
    "    AND F.FUN_ID=FXP.FUN_ID " + 
    "    AND FXP.FUN_ID=P.FUN_ID " + 
    "    AND R.ROL_ID=P.ROL_ID  " + 
    "    AND M.MOD_ID=? " + 
    "    AND R.ROL_ID=?  " + 
    "    ORDER BY S.SCR_ID";
    
    public static List getScr(String x,String y) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        List lParams = new ArrayList();
        lParams.add(new Long(y));   
        lParams.add(new Long(x));  
        return DataAccessObject.select(SCREENSSQL, lParams, null, connectorVO);
    }
}

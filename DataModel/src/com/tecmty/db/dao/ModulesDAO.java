package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.ModulesDO;
import com.tecmty.db.bean.ModulesVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ModulesDAO extends DataAccessObject {
    private static final ModulesDO Modules = new ModulesDO();

    public ModulesDAO() {
    }

    public static List select(ModulesDO doFilter, ModulesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Modules, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ModulesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(ModulesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(ModulesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Modules, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Modules, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(ModulesDO doNewVal, ModulesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String MODULES_VO_SQL = 
        "SELECT M.APP_ID, A.APP_NAME, M.MOD_ID, M.MOD_NAME, M.MOD_STATUS " + 
        "FROM MODULES M INNER JOIN APPLICATIONS A ON (A.APP_ID = " + 
        "M.APP_ID) ";

    public static List getModulesVO(DataObject doFilter, 
                                    String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(MODULES_VO_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ModulesVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        ModulesDO doTmp = (ModulesDO)doFilter;
        if (doTmp.getAppId() > 0)
            hmRet.put("M.APP_ID", new Long(doTmp.getAppId()));
        if (doTmp.getModName() != null && !doTmp.getModName().equals(""))
            hmRet.put("M.MOD_NAME", new String(doTmp.getModName()));
        if (doTmp.getModStatus() != null && !doTmp.getModStatus().equals(""))
            hmRet.put("M.MOD_STATUS", new String(doTmp.getModStatus()));
        return hmRet;
    }
    
    public static final String MODULESSQL = 
    "SELECT DISTINCT " + 
    "       M.MOD_ID, " + 
    "       M.MOD_NAME " + 
    "FROM MODULES M, " + 
    "     SCREENS S," + 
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
    "    AND R.ROL_ID=? " + 
    "    ORDER BY M.MOD_NAME";
    
    public static List getMod(long rolId) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        List lParams = new ArrayList();
        lParams.add(new Long(rolId));    
        return DataAccessObject.select(MODULESSQL, lParams, null, connectorVO);
    }


    
}

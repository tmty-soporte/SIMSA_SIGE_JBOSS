package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FuncPermissionsDO;
import com.tecmty.db.bean.FuncPermissionsVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class FuncPermissionsDAO extends DataAccessObject {
    private static final FuncPermissionsDO funcPermissions = 
        new FuncPermissionsDO();

    public FuncPermissionsDAO() {
    }

    public static List select(FuncPermissionsDO doFilter, 
                              FuncPermissionsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(funcPermissions, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(FuncPermissionsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(FuncPermissionsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(FuncPermissionsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(funcPermissions, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(funcPermissions, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(FuncPermissionsDO doNewVal, 
                             FuncPermissionsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String perxfuncSQL = 
        "SELECT fp.fun_id, fp.tper_id, tp.tper_id, tp.tper_description, f.fun_id, f.fun_description, tp.tper_name, f.fun_name " + 
        "FROM func_x_permissions fp INNER JOIN type_permissions tp ON (tp.tper_id = " + 
        "fp.tper_id " + ") " + 
        "INNER JOIN functionalities f ON (f.fun_id = fp.fun_id) ";

    public static List getPerXFun(DataObject doFilter, 
                                  String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(perxfuncSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(FuncPermissionsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    private static final String getComboSQL = 
        "SELECT to_char(tp.tper_id) tper_id, tp.tper_description, f.fun_description " + 
        "FROM func_x_permissions fp INNER JOIN type_permissions tp ON (tp.tper_id = fp.tper_id) " + 
        "INNER JOIN functionalities f ON (f.fun_id = fp.fun_id) ";

    public static List getPerXFunc(String funId, 
                                   String sOrder) throws SQLException {
        HashMap hmTmp = new HashMap();
        hmTmp.put("fp.fun_id", funId);
        return select(getComboSQL, hmTmp, sOrder, null, new ConnectorVO());
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        FuncPermissionsDO doTmp = (FuncPermissionsDO)doFilter;
        if (doTmp.getFunId() > 0)
            hmRet.put("fp.fun_id", new Long(doTmp.getFunId()));
        if (doTmp.getTperId() > 0)
            hmRet.put("fp.tper_id", new Long(doTmp.getTperId()));
        return hmRet;
    }
}

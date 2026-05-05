package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LegalDepartmentDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class LegalDepartmentDAO extends DataAccessObject {
    private static final LegalDepartmentDO LegalDepartment = 
        new LegalDepartmentDO();
    private static Log log = LogFactory.getLog(LegalDepartmentDAO.class);

    public LegalDepartmentDAO() {
    }

    public static List select(LegalDepartmentDO doFilter, 
                              LegalDepartmentDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(LegalDepartment, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(LegalDepartmentDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(LegalDepartmentDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(LegalDepartmentDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(LegalDepartment, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(LegalDepartment, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(LegalDepartmentDO doNewVal, 
                             LegalDepartmentDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String QUERY_JOBTITLE_SQL = 
        "SELECT JOBTITLE_ID FROM CAT_JOBTITLE WHERE JOBTITLE_NAME = ?";

    public static long getIdJobTitle(String nombre) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(nombre));
        long lRet = 0L;
        for (Iterator it = 
             select(QUERY_JOBTITLE_SQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet = 
(((Double)((HashMap)it.next()).get("JOBTITLE_ID")).longValue());
        }
        return lRet;
    }

    private static final String QUERY_CAT_DEPARTMENTS_DEPT_ID_SQL = 
        "SELECT DEPT_ID FROM CAT_DEPARTMENTS WHERE DEPT_NAME = ? ";

    public static long getIdDeptfromCDepartments(String nombre) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(nombre));
        long lRet = 0L;
        for (Iterator it = 
             select(QUERY_CAT_DEPARTMENTS_DEPT_ID_SQL, lParams, null, 
                    new ConnectorVO()).iterator(); it.hasNext(); ) {
            lRet = (((Double)((HashMap)it.next()).get("DEPT_ID")).longValue());
        }
        return lRet;
    }

    private static final String QUERY_GET_ROL_ID_SQL = 
        "SELECT ROL_ID FROM ROLES WHERE ROL_NAME = ? ";

    public static long getRolIdFromRoles(String nombre) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(nombre));
        long lRet = 0L;
        for (Iterator it = 
             select(QUERY_GET_ROL_ID_SQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet = (((Double)((HashMap)it.next()).get("ROL_ID")).longValue());
        }
        return lRet;
    }

    private static final String QUERY_DISTINTO_USUARIO_SQL = 
        "SELECT USER_ID FROM CAT_USERS WHERE USER_ID = ?  ";

    public static boolean validateUserId(String user) {
        List lParams = new ArrayList();
        lParams.add(new String(user));
        List lTmp = new ArrayList();
        try {
            lTmp = 
select(QUERY_DISTINTO_USUARIO_SQL, lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if (lTmp.size() > 0)
            return true;

        return false;
    }
}

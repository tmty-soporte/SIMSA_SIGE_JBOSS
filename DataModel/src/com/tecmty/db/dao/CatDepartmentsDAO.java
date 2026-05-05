package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatDepartmentsDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatDepartmentsDAO extends DataAccessObject {
    private static final CatDepartmentsDO CatDepartments = new CatDepartmentsDO();
    private static Log log = LogFactory.getLog(CatDepartmentsDAO.class);

    public CatDepartmentsDAO() {

    }

    public static List select(CatDepartmentsDO doFilter, CatDepartmentsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatDepartments, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatDepartmentsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatDepartmentsDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatDepartments, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatDepartmentsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatDepartmentsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }


    public static int delete(CatDepartmentsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatDepartments, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatDepartments, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatDepartmentsDO doNewVal, CatDepartmentsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static String deptNameValidacion = "SELECT DEPT_NAME " + 
    "FROM CAT_DEPARTMENTS " + 
    "WHERE  DEPT_NAME  = UPPER ( ? ) AND DEPT_STATUS = ? ";
    
    public static boolean getValidacionDepartamentos(String deptName, String deptStatus){
        List lParams = new ArrayList();
        lParams.add(new String(deptName));
        lParams.add(new String(deptStatus));
        boolean band = false;
      try{  List lTmp = 
            DataAccessObject.select(deptNameValidacion,lParams,null,new ConnectorVO());
        if (lTmp.size() != 0) {
            band = true;
        } else
            band = false;
        } catch (SQLException e) {
        log.error("Error al validar los nombres de los departamentos, e");
        }
        return band;
        
    }
    
}

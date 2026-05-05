package com.tecmty.mariadb.dao;

import com.tecmty.db.DBConnector;
import com.tecmty.mariadb.bean.LectureDO;
import com.tecmty.mariadb.MariaConnectorVO;
import com.tecmty.mariadb.MariaDataAccessObject;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class LecturesDAO extends MariaDataAccessObject {
    private static Log log = LogFactory.getLog(LecturesDAO.class);
    public LecturesDAO() {
    }
    public static int insert(LectureDO doRow, 
                             Connection conGlobal) throws SQLException {
        return MariaDataAccessObject.insert(doRow, conGlobal, new MariaConnectorVO());
    }
    
    public static List select(LectureDO doRow, LectureDO doFilter,LectureDO doOrder,
                             Connection conGlobal) throws SQLException {
        return MariaDataAccessObject.select(doRow, doFilter, doOrder, conGlobal, new MariaConnectorVO());
    }
    
    public static List select(String sSQL,List lParams,
                             Connection conGlobal, String url) throws SQLException {
        List lRet=new ArrayList();
        for(Iterator i=MariaDataAccessObject.select(sSQL,lParams,conGlobal, new MariaConnectorVO(url)).iterator(); i.hasNext();)
            lRet.add(LectureDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static int update(LectureDO doRow, LectureDO doFilter,
                             Connection conGlobal) throws SQLException { 
        return MariaDataAccessObject.update(doRow, doFilter, conGlobal, new MariaConnectorVO());
    }
    
    public static int updateExecute(String sSQL,List lParams,
                             Connection conGlobal, String url) throws SQLException {
        return MariaDataAccessObject.executeUpdate(sSQL,lParams,conGlobal, new MariaConnectorVO(url));
    }
    
    public static int delete(LectureDO doRow, 
                             Connection conGlobal) throws SQLException {
        return MariaDataAccessObject.delete(doRow,doRow, conGlobal, new MariaConnectorVO());
    }
    
    private final static String MARIADB_EXISTS = "SELECT CUENTA_ID FROM LECTURA WHERE PERIODO = ? AND SUB_ID = ? AND SEC_ID = ? AND SUBROUTE_ID = ? AND FH_LECTURA is not null";
    public static boolean exists(List lParams,String url){
        try {
            return select(MARIADB_EXISTS,lParams,null,new MariaConnectorVO(url)).size()>0;
        } catch (SQLException e) {
            log.error("Error en MariaDB",e);
            return false;
        }
    }
}

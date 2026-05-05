package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatJobTitleDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatJobTitleDAO extends DataAccessObject {
    private static final CatJobTitleDO CatJobTitle = new CatJobTitleDO();
    private static Log log = LogFactory.getLog(CatJobTitleDAO.class);

    public CatJobTitleDAO() {

    }

    public static List select(CatJobTitleDO doFilter, CatJobTitleDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatJobTitle, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatJobTitleDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatJobTitleDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatJobTitle, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatJobTitleDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatJobTitleDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }


    public static int delete(CatJobTitleDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatJobTitle, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatJobTitle, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatJobTitleDO doNewVal, CatJobTitleDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static String jobValidation = "SELECT JOBTITLE_NAME " + 
    "FROM CAT_JOBTITLE " + 
    "WHERE  JOBTITLE_NAME  = UPPER ( ? ) ";
    
    public static boolean getValidationJob(String jobTitleName){
        List lParams = new ArrayList();
        lParams.add(new String(jobTitleName));
        boolean band = false;
      try{  List lTmp = 
            DataAccessObject.select(jobValidation,lParams,null,new ConnectorVO());
        if (lTmp.size() != 0) {
            band = true;
        } else
            band = false;
        } catch (SQLException e) {
        log.error("Error al validar los nombres de los titulos de empleo, e");
        }
        return band;
        
    }
    
}

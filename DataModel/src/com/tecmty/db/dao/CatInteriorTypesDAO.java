package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatInteriorTypesDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatInteriorTypesDAO extends DataAccessObject {
    private static final CatInteriorTypesDO CatInteriorTypes = new CatInteriorTypesDO();
    private static Log log = LogFactory.getLog(CatInteriorTypesDAO.class);

    public CatInteriorTypesDAO() {

    }

    public static List select(CatInteriorTypesDO doFilter, CatInteriorTypesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatInteriorTypes, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatInteriorTypesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatInteriorTypesDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatInteriorTypes, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatInteriorTypesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatInteriorTypesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }


    public static int delete(CatInteriorTypesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatInteriorTypes, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatInteriorTypes, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatInteriorTypesDO doNewVal, CatInteriorTypesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static String citNameValidacion = "SELECT CIT_NAME " + 
    "FROM CAT_INTERIOR_TYPES " + 
    "WHERE  CIT_NAME  = UPPER ( ? ) ";
    
    public static boolean getValidacionInteriores(String citName){
        List lParams = new ArrayList();
        lParams.add(new String(citName));
        boolean band = false;
      try{  List lTmp = 
            DataAccessObject.select(citNameValidacion,lParams,null,new ConnectorVO());
        if (lTmp.size() != 0) {
            band = true;
        } else
            band = false;
        } catch (SQLException e) {
        log.error("Error al validar los nombres de los tipos de interiores, e");
        }
        return band;
        
    }
    
}

package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatStreetTypesDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatStreetTypesDAO extends DataAccessObject {
    private static final CatStreetTypesDO CatStreetTypes = new CatStreetTypesDO();
  

    public CatStreetTypesDAO() {

    }

    public static List select(CatStreetTypesDO doFilter, CatStreetTypesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatStreetTypes, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatStreetTypesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatStreetTypesDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatStreetTypes, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatStreetTypesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatStreetTypesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }


    public static int delete(CatStreetTypesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatStreetTypes, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatStreetTypes, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatStreetTypesDO doNewVal, CatStreetTypesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

   
        
    
    
}

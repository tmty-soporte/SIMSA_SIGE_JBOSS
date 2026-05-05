package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatClassPhotoDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class CatClassPhotoDAO extends DataAccessObject {

    private static final CatClassPhotoDO CatClassPhoto0b =  new CatClassPhotoDO();
    
    public CatClassPhotoDAO() {
    }
    
    public static List select(CatClassPhotoDO doFilter, CatClassPhotoDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatClassPhoto0b, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatClassPhotoDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    
    
    public static List select(CatClassPhotoDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatClassPhoto0b, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatClassPhotoDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static int insert(CatClassPhotoDO doRow, 
                                 Connection conGlobal) throws SQLException {
            return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
        }

        public static int delete(CatClassPhotoDO doFilter, 
                                 Connection conGlobal) throws SQLException {
            return delete(CatClassPhoto0b, doFilter, conGlobal, new ConnectorVO());
        }

        public static int deleteMany(List doFilter, 
                                     Connection conGlobal) throws SQLException {
            return deleteMany(CatClassPhoto0b, doFilter, conGlobal, new ConnectorVO());
        }

        public static int update(CatClassPhotoDO doNewVal, CatClassPhotoDO doFilter, 
                                 Connection conGlobal) throws SQLException {
            return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                           new ConnectorVO());
        }
        
        
}
package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatConceptUnitDO;
import com.tecmty.db.bean.CatTipoFacturacionDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class CatConceptUnitDAO extends DataAccessObject {

    private static final CatConceptUnitDO CatConceptUnitOb =  new CatConceptUnitDO();
    
    public CatConceptUnitDAO() {
    }
    
    public static List select(CatConceptUnitDO doFilter, CatConceptUnitDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatConceptUnitOb, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatConceptUnitDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    
    
    public static List select(CatConceptUnitDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatConceptUnitOb, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatConceptUnitDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }


   
    public static int insert(CatConceptUnitDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

   
    public static int update(CatConceptUnitDO doNewVal, CatConceptUnitDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    
    
}

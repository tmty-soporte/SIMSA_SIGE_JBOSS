package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatTipoCalleVO;
import com.tecmty.db.bean.CatTipoDeInteriorDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatTipoDeInteriorDAO extends DataAccessObject {
    private static final CatTipoDeInteriorDO CatTipoDeInterior = 
        new CatTipoDeInteriorDO();
    private static Log log = LogFactory.getLog(CatTipoDeInteriorDAO.class);


    public CatTipoDeInteriorDAO() {
    }

    public static List select(CatTipoDeInteriorDO doFilter, 
                              CatTipoDeInteriorDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTipoDeInterior, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatTipoDeInteriorDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatTipoDeInteriorDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatTipoDeInteriorDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatTipoDeInterior, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatTipoDeInterior, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatTipoDeInteriorDO doNewVal, 
                             CatTipoDeInteriorDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    private static String TIPO_STREETS_SQL = 
        "SELECT STT_ID||'_'|| STT_DESCRIPTION STT_ID_DESCRIPTION,  STT_DESCRIPTION  FROM CAT_STREET_TYPES";

    public static List getStreets() {
       
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 DataAccessObject.select(TIPO_STREETS_SQL, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CatTipoCalleVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
    
}

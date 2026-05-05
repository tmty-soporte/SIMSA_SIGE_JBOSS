package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatConceptsGroupsDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatConceptsGroupsDAO extends DataAccessObject {
    private static final CatConceptsGroupsDO CatConceptsGroups = 
        new CatConceptsGroupsDO();

    public CatConceptsGroupsDAO() {
    }

    public static List select(CatConceptsGroupsDO doFilter, 
                              CatConceptsGroupsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatConceptsGroups, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatConceptsGroupsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatConceptsGroupsDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatConceptsGroups, doFilter, sOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatConceptsGroupsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatConceptsGroupsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatConceptsGroupsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatConceptsGroups, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatConceptsGroups, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatConceptsGroupsDO doNewVal, 
                             CatConceptsGroupsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }


    private static final String GET_GRUPO = 
        "SELECT CONG_ID,CONG_DESCRIPTION FROM CAT_CONCEPTS_GROUPS " + 
        "WHERE CONG_DESCRIPTION =  'OTROS CARGOS' OR CONG_DESCRIPTION = 'PRODUCTO AHORRADOR' ";

    public static List getGrupo() throws SQLException {
        List lRet = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_GRUPO, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(CatConceptsGroupsDO.buildFromDO((HashMap)i.next()));
            }
            return lRet;
        } else
            return null;
    }


}


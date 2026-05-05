package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.NeighborhoodDO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class NeighborhoodDAO extends DataAccessObject {
    public NeighborhoodDAO() {
    }

    private static final NeighborhoodDO Neighborhood = new NeighborhoodDO();

    public static List select(NeighborhoodDO doFilter, NeighborhoodDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Neighborhood, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(NeighborhoodDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(NeighborhoodDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Neighborhood, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(NeighborhoodDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(NeighborhoodDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(NeighborhoodDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Neighborhood, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Neighborhood, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(NeighborhoodDO doNewVal, NeighborhoodDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String SQL_TIPO_COLONIA = 
        "SELECT RZN_TYPE_ID,RZN_TYPE_DESCRIPTION FROM CAT_RESIDENTIAL_ZONE_TYPE ORDER BY RZN_TYPE_DESCRIPTION";

    public static List getTipoColonia() throws SQLException {
        List lTmp = 
            DataAccessObject.select(SQL_TIPO_COLONIA, null, new ConnectorVO());
        List lRet = new ArrayList();
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            HashMap hmTmp = (HashMap)i.next();
            long loTmp = ((Double)hmTmp.get("RZN_TYPE_ID")).longValue();
            String sTmp = (String)hmTmp.get("RZN_TYPE_DESCRIPTION");
            ComboBean cbTmp = new ComboBean(Long.toString(loTmp), sTmp);
            lRet.add(cbTmp);
        }
        return lRet;
    }
}

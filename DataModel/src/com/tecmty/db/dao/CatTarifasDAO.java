package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatTarifasDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatTarifasDAO extends DataAccessObject {
    private static final CatTarifasDO CatTarifas = new CatTarifasDO();

    public CatTarifasDAO() {
    }

    public static List select(CatTarifasDO doFilter, CatTarifasDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatTarifas, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTarifasDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatTarifasDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatTarifasDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatTarifas, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatTarifas, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatTarifasDO doNewVal, CatTarifasDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    public static String getRteDescriptionRates(long lRteId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lRteId));
        List lTmp = 
            select("SELECT RTE_DESCRIPTION FROM CAT_RATES WHERE RTE_ID = ?", 
                   lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("RTE_DESCRIPTION");
        } else
            return null;
    }
}

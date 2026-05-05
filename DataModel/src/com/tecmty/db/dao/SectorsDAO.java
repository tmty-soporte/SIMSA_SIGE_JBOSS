package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.SectorsDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class SectorsDAO extends DataAccessObject {
    private static final SectorsDO Sectors = new SectorsDO();

    public SectorsDAO() {
    }

    public static List select(SectorsDO doFilter, SectorsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Sectors, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(SectorsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(SectorsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(SectorsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Sectors, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Sectors, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(SectorsDO doNewVal, SectorsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.PayLocalizationsDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class PayLocalizationsDAO extends DataAccessObject {
    private static final PayLocalizationsDO PayLocalizations = 
        new PayLocalizationsDO();

    public PayLocalizationsDAO() {
    }

    public static List select(PayLocalizationsDO doFilter, 
                              PayLocalizationsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(PayLocalizations, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(PayLocalizationsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(PayLocalizationsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(PayLocalizationsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(PayLocalizations, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(PayLocalizations, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(PayLocalizationsDO doNewVal, 
                             PayLocalizationsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String GET_PAYLOCALIZATIONS_ROW_SQL = 
        "SELECT PAYMENT_LOC_ID, PAYMENT_LOC_DESCRIPTION, PAYMENT_LOC_SUBNET, " + 
        "PAYMENT_LOC_SUBNET_MASK  FROM PAYMENT_LOCALIZATION " +
        "WHERE 1=1 AND PAYMENT_LOC_STATUS = 'ACTIVO' ";


    public static DataObject getPayLocalizationRow(PayLocalizationsDO voFilter) throws SCAException {
        List lRet = new ArrayList();
        String sSQL = GET_PAYLOCALIZATIONS_ROW_SQL;
        List lFilter = new ArrayList();
        long lTmp = 0;
        String sWhereAnd = "AND ";
        lTmp = voFilter.getPaylocId();
        if (lTmp != -1) {
            sSQL += sWhereAnd + "PAYMENT_LOC_ID = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        try {
            
            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(PayLocalizationsDO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lRet.size() != 0) {
            voFilter = (PayLocalizationsDO)lRet.get(0);
            return voFilter;
        } else
            return null;
    }

    public static List getPayLocalizations() throws SCAException {
        List lRet = new ArrayList();
        String sSQL = GET_PAYLOCALIZATIONS_ROW_SQL;
        List lFilter = new ArrayList();
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(PayLocalizationsDO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    public static List getPayLocalizations(Connection con) throws SCAException {
        List lRet = new ArrayList();
        String sSQL = GET_PAYLOCALIZATIONS_ROW_SQL;
        List lFilter = new ArrayList();
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, con, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(PayLocalizationsDO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
}

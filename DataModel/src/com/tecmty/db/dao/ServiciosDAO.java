package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FeasibilitiesDO;
import com.tecmty.db.bean.FeasibilitiesHeaderDO;
import com.tecmty.db.bean.MovementsDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class ServiciosDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(ServiciosDAO.class);
    private static final FeasibilitiesHeaderDO FeasibilitiesHeader = 
        new FeasibilitiesHeaderDO();


    public ServiciosDAO() {
    }

    public static List select(FeasibilitiesHeaderDO doFilter, 
                              FeasibilitiesHeaderDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(FeasibilitiesHeader, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(FeasibilitiesHeaderDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(FeasibilitiesDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(FeasibilitiesHeader, doFilter, sOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(FeasibilitiesHeaderDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(FeasibilitiesHeaderDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(FeasibilitiesHeaderDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(FeasibilitiesHeader, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(FeasibilitiesHeader, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(FeasibilitiesHeaderDO doNewVal, 
                             FeasibilitiesHeaderDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    public static int insertMany(List lRows, 
                                 Connection conGlobal) throws SQLException {
        int iRet = 0;
        if (conGlobal == null)
            conGlobal = 
                    DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                                              Constants.PASSWORD, 
                                              Constants.DATASOURCE_NAME, 
                                              Constants.DATA_SOURCE_CONNECTION, 
                                              Constants.DRIVER);

        for (Iterator i = lRows.iterator(); i.hasNext(); ) {
            MovementsDO doRow = (MovementsDO)i.next();
            try {
                iRet += 
                        DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
                conGlobal.commit();
            } catch (SQLException e) {
                log.error(e.getMessage());
            }

        }
        conGlobal.close();
        return iRet;
    }
    public static String getState() throws SCAException {

        List lcpcol = null;

        try {
           
            lcpcol = 
                    select("select INSYS.SERVICE_STATE from invoice_system insys where 1 = 1 and INSYS.INSYS_ID = "+Constants.PROC_INVOICE_FLAG+"", 
                            null, new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lcpcol.size() != 0) {

            HashMap hmRow = (HashMap)lcpcol.get(0);
            return (String)(hmRow).get("SERVICE_STATE");
        } else
            return null;
    }
    public static String getCity() throws SCAException {

        List lcpcol = null;

        try {
           
            lcpcol = 
                    select("select INSYS.SERVICE_CITY from invoice_system insys where 1 = 1 and INSYS.INSYS_ID = "+Constants.PROC_INVOICE_FLAG+"", 
                            null, new ConnectorVO());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lcpcol.size() != 0) {

            HashMap hmRow = (HashMap)lcpcol.get(0);
            return (String)(hmRow).get("SERVICE_CITY");
        } else
            return null;
    }
    
}


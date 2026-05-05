package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatBillingTypeDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class CatBillingTypeDAO extends DataAccessObject {
    private static final CatBillingTypeDO CatBillingType = new CatBillingTypeDO();

    public CatBillingTypeDAO() {
    }

    public static List select(CatBillingTypeDO doFilter, CatBillingTypeDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatBillingType, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatBillingTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatBillingTypeDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatBillingType, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatBillingTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatBillingTypeDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatBillingTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatBillingType, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatBillingType, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatBillingTypeDO doNewVal, CatBillingTypeDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    

    private static final String GET_TIPO_FACTURACION =
    "SELECT BILLING_TYPE_ID, BILLING_TYPE_DESCRIPTION \n" + 
    "  FROM "+Constants.DO_SCHEMA+"."+"CAT_BILLING_TYPE \n" +
    "WHERE BILLING_TYPE_STATUS = ? ";
    
    public static List getTipoFacturacion(Connection con) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add( Constants.ACTIV );
        for (Iterator i = DataAccessObject.select(GET_TIPO_FACTURACION, lParams, con, new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatBillingTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
}

package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatTipoFacturacionDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class CatTipoFacturacionDAO extends DataAccessObject {
    private static final CatTipoFacturacionDO CatBillingType = new CatTipoFacturacionDO();

    public CatTipoFacturacionDAO() {
    }

    public static List select(CatTipoFacturacionDO doFilter, CatTipoFacturacionDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatBillingType, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTipoFacturacionDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatTipoFacturacionDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatBillingType, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatTipoFacturacionDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatTipoFacturacionDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatTipoFacturacionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatBillingType, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatBillingType, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatTipoFacturacionDO doNewVal, CatTipoFacturacionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    

    private static final String FACTURACION =
    "SELECT BILLING_TYPE_ID\n" + 
    "  FROM "+Constants.DO_SCHEMA+"."+" SCG_CAT_BILLING_TYPE";
    
    public static List getFacturacion(Connection con) throws SQLException {
    List lRet = new ArrayList(); 
    /*for (Iterator i = 
           DataAccessObject.select(FACTURACION,con).iterator(); 
            i.hasNext(); )
            lRet.add(CatBillingTypeDO.buildFromDO((HashMap)i.next()));*/
        return lRet;
    }
}

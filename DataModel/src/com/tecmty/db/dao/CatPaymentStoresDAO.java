package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatPaymentStoresDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatPaymentStoresDAO extends DataAccessObject {
    private static final CatPaymentStoresDO CatPaymentStores = 
        new CatPaymentStoresDO();

    public CatPaymentStoresDAO() {

    }

    public static List select(String sSQL, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(sSQL, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatPaymentStoresDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatPaymentStoresDO doFilter, 
                              CatPaymentStoresDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatPaymentStores, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatPaymentStoresDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatPaymentStoresDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatPaymentStores, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatPaymentStoresDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatPaymentStoresDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatPaymentStoresDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatPaymentStores, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatPaymentStores, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatPaymentStoresDO doNewVal, 
                             CatPaymentStoresDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String CARGA_FILE_COMBO_QUERY = 
        "SELECT STORE_ID,STORE_DESCRIPTION FROM CAT_PAYMENT_STORES WHERE STORE_STATUS = '" + 
        Constants.ACTIVO_FILE + "'";

    public static List getCargaFileCombo() throws SQLException {
        List list = select(CARGA_FILE_COMBO_QUERY, null);
        return list;
    }
}

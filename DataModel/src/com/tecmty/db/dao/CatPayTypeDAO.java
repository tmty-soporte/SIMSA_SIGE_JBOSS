package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatPayTypeDO;
import com.tecmty.db.bean.CatPaymentStoresDO;
import com.tecmty.db.bean.ConnectorVO;

import com.tecmty.db.bean.PaysDO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class CatPayTypeDAO extends DataAccessObject {

    private static final CatPayTypeDO CatPayTypeOb =  new CatPayTypeDO();
    
    public CatPayTypeDAO() {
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
    public static List select(CatPayTypeDO doFilter, CatPayTypeDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatPayTypeOb, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatPayTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    
    public static List select(CatPayTypeDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatPayTypeOb, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatPayTypeDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static int insert(CatPayTypeDO doRow, 
                                 Connection conGlobal) throws SQLException {
            return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
        }

        public static int delete(CatPayTypeDO doFilter, 
                                 Connection conGlobal) throws SQLException {
            return delete(CatPayTypeOb, doFilter, conGlobal, new ConnectorVO());
        }

        public static int deleteMany(List doFilter, 
                                     Connection conGlobal) throws SQLException {
            return deleteMany(CatPayTypeOb, doFilter, conGlobal, new ConnectorVO());
        }

        public static int update(CatPayTypeDO doNewVal, CatPayTypeDO doFilter, 
                                 Connection conGlobal) throws SQLException {
            return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                           new ConnectorVO());
        }
        private static final String GET_PAYMENT_ACCOUNT =
       "select PAYTYPE_ID FROM CAT_PAYMENT_TYPE where PAYTYPE_STATUS = 'ACTIVO' AND PAYING_ACCOUNT = 1";
    
        public static String getPayingAccount() throws SQLException {
            String sRet = "";
            /*
            List lRet = DataAccessObject.select(GET_PAYMENT_ACCOUNT, null, null, null, new ConnectorVO());
            String[] sRet = new String [lRet.size()];                         
            for (int i = 0; i<lRet.size(); i++) {
                HashMap hmTmp = (HashMap)lRet.get(i);
                sRet[i] = String.valueOf( ((Double)hmTmp.get("PAYTYPE_ID")).longValue() );
            }
            return sRet;
*/
            for (Iterator i = DataAccessObject.select(GET_PAYMENT_ACCOUNT, null, null, null, new ConnectorVO()).iterator(); i.hasNext();){
                HashMap hmTmp = (HashMap)i.next();
                sRet += String.valueOf( ((Double)hmTmp.get("PAYTYPE_ID")).longValue() );
                if(i.hasNext())
                    sRet += ",";
            }
            return sRet;
        }
        private static final String CARGA_FILE_COMBO_QUERY = 
            "SELECT PAYTYPE_ID, PAYTYPE_ID||' '||PAYTYPE_DESCRIPTION PAYTYPE_DESCRIPTION FROM CAT_PAYMENT_TYPE WHERE PAYTYPE_STATUS = '" + 
            Constants.ACTIV + "' order by PAYTYPE_ID asc";
    
        public static List getCargaFileCombo() throws SQLException {
            List lRet = new ArrayList();
         
               for (Iterator iterator = 
                    DataAccessObject.select(CARGA_FILE_COMBO_QUERY, null, null, null, 
                                            new ConnectorVO()).iterator(); 
                    iterator.hasNext(); ) {
                   HashMap hmTmp = (HashMap)iterator.next();
                   String key = 
                       Long.toString(((Double)hmTmp.get("PAYTYPE_ID")).longValue());
                   ComboBean cbTmp = 
                       new ComboBean(key, (String)hmTmp.get("PAYTYPE_DESCRIPTION"));
                   lRet.add(cbTmp);
               }
               //lRet.add(0, new ComboBean("-1", ""));
            return lRet;
        }
       

      /* private static final String FACTURACION =
        "SELECT BILLING_TYPE_ID\n" + 
        "  FROM "+Constants.DO_SCHEMA+"."+" SCG_CAT_BILLING_TYPE";
        
        public static List getFacturacion(Connection con) throws SQLException {
        List lRet = new ArrayList(); 
        /*for (Iterator i = 
               DataAccessObject.select(FACTURACION,con).iterator(); 
                i.hasNext(); )
                lRet.add(CatBillingTypeDO.buildFromDO((HashMap)i.next()));*/
           /* return lRet;
        }*/
}
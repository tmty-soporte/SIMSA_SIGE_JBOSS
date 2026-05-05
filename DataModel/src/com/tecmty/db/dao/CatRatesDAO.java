package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.bean.CatRatesVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatRatesDAO extends DataAccessObject {
    private static final CatRatesDO CatRates = new CatRatesDO();

    public CatRatesDAO() {
    }

    public static List select(CatRatesDO doFilter, CatRatesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatRates, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatRatesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatRatesDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatRates, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatRatesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatRatesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatRatesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatRates, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatRates, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatRatesDO doNewVal, CatRatesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    
    private static final String GET_RATES =
    "SELECT RTE_ID,RTE_DESCRIPTION,RTE_STATUS,RTE_JURIDIC_MONTHS,RTE_PERCENT_FEE,RTE_PERCENT_FEE_TAX,RTE_PRIORITY,RTE_ACC_FLAG,RTE_CORRECTION_FACTOR , cr.billing_type_id, cbt.BILLING_TYPE_DESCRIPTION\n" + 
    "  FROM cat_rates cr, cat_billing_type cbt\n" + 
    " WHERE 1 = 1 AND cr.billing_type_id = cbt.billing_type_id ";
    
    public static List getRates(CatRatesVO voFilter)throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = GET_RATES;
        
        if(voFilter.getRteId() >0){
            sSQL += " AND cr.RTE_ID = ? ";
            lParams.add( new Double( voFilter.getRteId() ) );
        }
        if(voFilter.getMesMax()  != null){
            sSQL += " AND cr.RTE_JURIDIC_MONTHS = ? ";
            lParams.add( new Double( voFilter.getRteJuridicMonths() ) );
        }
        
        if(voFilter.getPorRec()  != null){
            sSQL += " AND cr.RTE_PERCENT_FEE = ? ";
            lParams.add( new Double( voFilter.getRtePercentFEE() ) );
        }
        if(voFilter.getIvaRec() != null){
            sSQL += " AND cr.RTE_PERCENT_FEE_TAX = ? ";
            lParams.add( new Double( voFilter.getRtePercentFEETax() ) );
        }
        
        if(voFilter.getRtePriority()>0){
            sSQL += " AND cr.RTE_PRIORITY = ? ";
            lParams.add( new Double( voFilter.getRtePriority() ) );
        }
        if(voFilter.getRteAccFlag() >0){
            sSQL += " AND cr.RTE_ACC_FLAG = ? ";
            lParams.add( new Double( voFilter. getRteAccFlag() ) );
        }
       
        if(voFilter.getRteCorrectionFactor() >0){
            sSQL += " AND cr.RTE_CORRECTION_FACTOR = ? ";
            lParams.add( new Double( voFilter.getRteCorrectionFactor() ) );
        }
        
        if(voFilter.getRteDescription() != null){
            sSQL += " AND cr.RTE_DESCRIPTION = ? ";
            lParams.add( voFilter.getRteDescription() );
        }
        if(voFilter.getRteStatus() != null ){
            sSQL += " AND cr.RTE_STATUS = ? ";
            lParams.add( voFilter.getRteStatus() );
        }
        if(voFilter.getBillingTypeId() != -1 ){
            sSQL += " AND cr.billing_type_id = ? ";
            lParams.add(new Long( voFilter.getBillingTypeId() ) );
        }
        
        
        sSQL += " ORDER BY rte_id ";
        for(Iterator it = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); )
            lRet.add( CatRatesVO.buildFromDO( (HashMap)it.next() ) );
        return lRet;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

}

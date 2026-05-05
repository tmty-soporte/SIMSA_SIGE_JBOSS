package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatRangesDO;
import com.tecmty.db.bean.CatRangesVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatRangesDAO extends DataAccessObject {
    private static final CatRangesDO CatRanges = new CatRangesDO();

    public CatRangesDAO() {

    }

    public static List select(CatRangesDO doFilter, CatRangesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatRanges, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatRangesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatRangesDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatRanges, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatRangesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatRangesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatRangesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatRanges, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatRanges, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatRangesDO doNewVal, CatRangesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String GET_RANGES =
    "SELECT ran_id, ran_min_val, ran_max_val, ran_description, ran_status, cr.billing_type_id, cbt.BILLING_TYPE_DESCRIPTION\n" + 
    "  FROM cat_ranges cr, cat_billing_type cbt\n" + 
    " WHERE 1 = 1 AND cr.billing_type_id = cbt.billing_type_id ";
    
    public static List getRanges(CatRangesVO voFilter)throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = GET_RANGES;
        
        if(voFilter.getMinValue() != null){
            sSQL += " AND cr.ran_min_val = ? ";
            lParams.add( new Double( voFilter.getRanMinVal() ) );
        }
        if(voFilter.getMaxValue() != null){
            sSQL += " AND cr.ran_max_val = ? ";
            lParams.add( new Double( voFilter.getRanMaxVal() ) );
        }
        if(voFilter.getRanDescription() != null){
            sSQL += " AND cr.ran_description = ? ";
            lParams.add( voFilter.getRanDescription() );
        }
        if(voFilter.getRanStatus() != null ){
            sSQL += " AND cr.ran_status = ? ";
            lParams.add( voFilter.getRanStatus() );
        }
        if(voFilter.getBillingTypeId() != -1 ){
            sSQL += " AND cr.billing_type_id = ? ";
            lParams.add(new Long( voFilter.getBillingTypeId() ) );
        }
        
        sSQL += " ORDER BY ran_id ";
        for(Iterator it = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); it.hasNext(); )
            lRet.add( CatRangesVO.buildFromDO( (HashMap)it.next() ) );
        return lRet;
    }
}

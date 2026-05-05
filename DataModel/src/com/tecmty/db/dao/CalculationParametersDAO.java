package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CalculationParametersDO;
import com.tecmty.db.bean.CalculationParametersVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CalculationParametersDAO extends DataAccessObject {
    private static final CalculationParametersDO CalculationParameters = new CalculationParametersDO();

    public CalculationParametersDAO() {
    }
    private static final String SQLCP = 
    "  SELECT INS.INSYS_ID, ? CCC_PERIOD,CP.CORRECTION_FACTOR,CP.CALORIFIC_POWER,INS.INSYS_DESCRIPTION \n" + 
    "   FROM CALCULATION_PARAMETERS CP, INVOICE_SYSTEM INS WHERE INS.INSYS_ID = CP.INSYS_ID (+)" +
    "   AND INS.INSYS_ID = ? AND CP.CCC_PERIOD (+) = ?" ;

    public static List select(CalculationParametersDO doFilter, String doOrder, 
                              Connection conGlobal) throws SQLException {
                              
        List lRet = new ArrayList();
        List lParam= new ArrayList();
        lParam.add(new String(doFilter.getCccPeriod()));
        lParam.add(new Long(doFilter.getInsysId()));
        lParam.add(new String(doFilter.getCccPeriod()));
        ConnectorVO connectorVO = new ConnectorVO();
     
            for (Iterator i = 
                    select(SQLCP,lParam, conGlobal, connectorVO).iterator(); 
                 i.hasNext(); )
                lRet.add(CalculationParametersVO.buildFromDO((HashMap)i.next()));

        return lRet;
    }

    public static int insert(CalculationParametersDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, connectorVO);
    }

    public static int delete(CalculationParametersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return delete(CalculationParameters, doFilter, conGlobal, connectorVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return deleteMany(CalculationParameters, doFilter, conGlobal, connectorVO);
    }

    public static int update(CalculationParametersDO doNewVal, CalculationParametersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       connectorVO);
    }
    
    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CalculationParametersDO doTmp = (CalculationParametersDO)doFilter;
        if (doTmp.getInsysId() > 0)
            hmRet.put("INSYS_ID", new Long (doTmp.getInsysId()));
        if (doTmp.getCccPeriod() != null)
            hmRet.put("CCC_PERIOD", doTmp.getCccPeriod());
        if (doTmp.getCalorificPower() > 0)
            hmRet.put("CALORIFIC_POWER", new Double(doTmp.getCalorificPower()));
        if (doTmp.getCorrectionFactor() > 0)
            hmRet.put("CORRECTION_FACTOR", new Double(doTmp.getCorrectionFactor()));
        return hmRet;
    }
    
    public static boolean currentPeriod(String period,
                              Connection conGlobal) throws SQLException {
        boolean bRet = false;
        ConnectorVO connectorVO = new ConnectorVO();
        List lParams = new ArrayList();
        lParams.add(period);
        List lTmp = 
             select("SELECT CCC_PERIOD FROM current_period WHERE ccc_period <= ? ",lParams, conGlobal, connectorVO);
        
        if(lTmp.size() > 0){
            bRet = true;
        }
        return bRet;
    }
    

}

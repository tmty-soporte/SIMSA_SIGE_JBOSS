package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CalculationParametersDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CalculationParametersDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CALCULATION_PARAMETERS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String CORRECTION_FACTOR = "CORRECTION_FACTOR";
    private static final String CALORIFIC_POWER = "CALORIFIC_POWER";
    private static final String INSYS_ID = "INSYS_ID";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";

    private static final String[] fields = 
    { CCC_PERIOD, CORRECTION_FACTOR, CALORIFIC_POWER, INSYS_ID, CREATED_DATETIME, CREATED_USER, LAST_UPDATE_DATETIME, 
      LAST_UPDATE_USER};

    private HashMap pk;

    public CalculationParametersDO() {
    }

    public String getDOSchema() {
        return DO_SCHEMA;
    }

    public String getDOTable() {
        return DO_TABLE;
    }

    public String getDOScTab() {
        return DO_SCTAB;
    }

    public String getClassName() {
        return CLASS_NAME;
    }

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    protected void setPk(HashMap pk) {
        setCccPeriod((String)pk.get(CCC_PERIOD));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CCC_PERIOD, new Long(getCccPeriod()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CalculationParametersDO());
    }
    
    public String getCccPeriod() {
        return (String)get(CCC_PERIOD);
    }

    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
    }

    public double getCorrectionFactor() {
        Double lTmp = (Double)get(CORRECTION_FACTOR);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public double getCalorificPower() {
        Double lTmp = (Double)get(CALORIFIC_POWER);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCorrectionFactor(double subId) {
        put(CORRECTION_FACTOR, new Double(subId));
    }

    public void setCalorificPower(double secId) {
        put(CALORIFIC_POWER, new Double(secId));
    }

    public long getInsysId() {
        Double lTmp = (Double)get(INSYS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setInsysId(long insysId) {
        put(INSYS_ID, new Double(insysId));
    }
    
    public Date getCreatedDateTime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDateTime(Date createdDateTime) {
        put(CREATED_DATETIME, createdDateTime);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public Date getLastUpdateDateTime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDateTime(Date lastUpdateDateTime) {
        put(LAST_UPDATE_DATETIME, lastUpdateDateTime);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);

    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }
}

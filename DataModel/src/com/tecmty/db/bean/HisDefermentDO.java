package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisDefermentDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.HisDefermentDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_DEFERMENT";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String HDEF_ID = "HDEF_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String HDEF_PERIOD = "HDEF_PERIOD";
    private static final String HDEF_AMOUNT = "HDEF_AMOUNT";
    private static final String HDEF_DUE_DATE = "HDEF_DUE_DATE";
    private static final String HDEF_DEFERMENT_DATE = "HDEF_DEFERMENT_DATE";
    private static final String HDEF_DAYS = "HDEF_DAYS";
    private static final String HDEF_LOC_ID = "HDEF_LOC_ID";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String HDEF_STATUS = "HDEF_STATUS";

    private static final String[] fields = 
    {   HDEF_ID, ACC_ID, HDEF_PERIOD, HDEF_AMOUNT, HDEF_DUE_DATE, HDEF_DEFERMENT_DATE, HDEF_DAYS, HDEF_LOC_ID, 
        CREATED_DATETIME, CREATED_USER, LAST_UPDATE_DATETIME, LAST_UPDATE_USER, HDEF_STATUS};

    private HashMap pk;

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
        setHdefId(Long.parseLong((String)pk.get(HDEF_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(HDEF_ID, new Long(getHdefId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisDefermentDO());
    }

    public void setHdefId(long hdefId) {
        put(HDEF_ID, new Double(hdefId));
    }

    public long getHdefId() {
        Double lTmp = (Double)get(HDEF_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHdefPeriod(String hdefPeriod) {
        put(HDEF_PERIOD, hdefPeriod);
    }

    public String getHdefPeriod() {
        return (String)get(HDEF_PERIOD);
    }

    public void setHdefAmount(double hdefAmount) {
        put(HDEF_AMOUNT, new Double(hdefAmount));
    }

    public double getHdefAmount() {
        Double lTmp = (Double)get(HDEF_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setHdefDueDate(Date hdefDueDate) {
        put(HDEF_DUE_DATE, hdefDueDate);
    }

    public Date getHdefDueDate() {
        Date lTmp = (Date)get(HDEF_DUE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public void setHdefDefermentDate(Date hdefDefermentDate) {
        put(HDEF_DEFERMENT_DATE, hdefDefermentDate);
    }

    public Date getHdefDefermentDate() {
        Date lTmp = (Date)get(HDEF_DEFERMENT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public void setHdefDays(long hdefDays) {
        put(HDEF_DAYS, new Double(hdefDays));
    }

    public long getHdefDays() {
        Double lTmp = (Double)get(HDEF_DAYS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setHdefLocId(long hdefLocId) {
        put(HDEF_LOC_ID, new Double(hdefLocId));
    }

    public long getHdefLocId() {
        Double lTmp = (Double)get(HDEF_LOC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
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
    
    public String getHdefStatus() {
        return (String)get(HDEF_STATUS);

    }

    public void setHdefStatus(String hdefStatus) {
        put(HDEF_STATUS, hdefStatus);
    }
}
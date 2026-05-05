package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisRetentionDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.HisRetentionDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_RETENTION";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String HIS_RETN_ID = "HIS_RETN_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String USER_ID = "USER_ID";
    private static final String HIS_RETN_STATUS = "HIS_RETN_STATUS";
    private static final String HIS_RETN_MOTIVE = "HIS_RETN_MOTIVE";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String PAYMENT_LOC_ID = "PAYMENT_LOC_ID";

    private static final String[] fields = 
    { HIS_RETN_ID, ACC_ID, CREATED_DATETIME, CREATED_USER, 
      LAST_UPDATE_DATETIME, LAST_UPDATE_USER, USER_ID, HIS_RETN_STATUS, 
      HIS_RETN_MOTIVE, PAYMENT_LOC_ID };

    private HashMap pk;

    public HisRetentionDO() {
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
        setHisRetnId(Long.parseLong((String)pk.get(HIS_RETN_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(HIS_RETN_ID, new Long(getHisRetnId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisRetentionDO());
    }

    public long getHisRetnId() {
        Double lTmp = (Double)get(HIS_RETN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisRetnId(long val) {
        put(HIS_RETN_ID, new Double(val));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long val) {
        put(ACC_ID, new Double(val));
    }

    public String getUserId() {
        return (String)get(USER_ID);
    }

    public void setUserId(String val) {
        put(USER_ID, val);
    }

    public String getHisRetnStatus() {
        return (String)get(HIS_RETN_STATUS);
    }

    public void setHisRetnStatus(String val) {
        put(HIS_RETN_STATUS, val);
    }

    public String getHisRetnMotive() {
        return (String)get(HIS_RETN_MOTIVE);
    }

    public void setHisRetnMotive(String val) {
        put(HIS_RETN_MOTIVE, val);
    }

    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDatetime(Date date) {
        put(CREATED_DATETIME, date);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String val) {
        put(CREATED_USER, val);
    }

    public Date getLastUpdateDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDatetime(Date date) {
        put(LAST_UPDATE_DATETIME, date);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setLastUpdateUser(String val) {
        put(LAST_UPDATE_USER, val);
    }

    public void setPaymentLocId(long paymentLocId) {
        put(PAYMENT_LOC_ID, new Double(paymentLocId));
    }

    public long getPaymentLocId() {
        Double lTmp = (Double)get(PAYMENT_LOC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}

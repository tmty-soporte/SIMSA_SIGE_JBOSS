package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisCanceledTicketDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.HisCanceledTicketDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_CANCELED_TICKET";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CANCELED_PAYMENT_MASTER_ID = 
        "CANCELED_PAYMENT_MASTER_ID";
    private static final String CANCELED_ACC_ID = "CANCELED_ACC_ID";
    private static final String CANCELED_FOL_ID = "CANCELED_FOL_ID";
    private static final String PAID_PAYMENT_MASTER_ID = 
        "PAID_PAYMENT_MASTER_ID";
    private static final String PAID_ACC_ID = "PAID_ACC_ID";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String CANCELED_TYPE_FLAG = "CANCELED_TYPE_FLAG";

    private static final String[] fields = 
    { CANCELED_PAYMENT_MASTER_ID, CANCELED_ACC_ID, PAID_PAYMENT_MASTER_ID, 
      PAID_ACC_ID, CREATED_DATETIME, CREATED_USER, LAST_UPDATE_DATETIME, 
      LAST_UPDATE_USER, CANCELED_TYPE_FLAG, CANCELED_FOL_ID };

    private HashMap pk;


    public HisCanceledTicketDO() {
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
        setCanceledPaymentMasterId(Long.parseLong((String)pk.get(CANCELED_PAYMENT_MASTER_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CANCELED_PAYMENT_MASTER_ID, 
               new Long(getCanceledPaymentMasterId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisCanceledTicketDO());
    }

    public long getCanceledPaymentMasterId() {
        Double lTmp = (Double)get(CANCELED_PAYMENT_MASTER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCanceledPaymentMasterId(long val) {
        put(CANCELED_PAYMENT_MASTER_ID, new Double(val));
    }

    public long getCanceledAccId() {
        Double lTmp = (Double)get(CANCELED_ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCanceledAccId(long val) {
        put(CANCELED_ACC_ID, new Double(val));
    }

    public long getCanceledFolId() {
        Double lTmp = (Double)get(CANCELED_FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCanceledFolId(long val) {
        put(CANCELED_FOL_ID, new Double(val));
    }

    public long getPaidPaymentMasterId() {
        Double lTmp = (Double)get(PAID_PAYMENT_MASTER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaidPaymentMasterId(long val) {
        put(PAID_PAYMENT_MASTER_ID, new Double(val));
    }

    public long getPaidAccId() {
        Double lTmp = (Double)get(PAID_ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaidAccId(long val) {
        put(PAID_ACC_ID, new Double(val));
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

    public void setCanceledTypeFlag(long val) {
        put(CANCELED_TYPE_FLAG, new Double(val));
    }

    public long getCanceledTypeFlag() {
        Double lTmp = (Double)get(CANCELED_TYPE_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class ConditioningsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.ConditioningsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CONDITIONINGS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CDT_ID = "CDT_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String CDT_DATE = "CDT_DATE";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";

    private static final String[] fields = 
    { CDT_ID, ACC_ID, CDT_DATE, CREATED_DATETIME, CREATED_USER };

    private HashMap pk;

    public ConditioningsDO() {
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
        setCdtId(Long.parseLong((String)pk.get(CDT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CDT_ID, new Long(getCdtId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ConditioningsDO());
    }

    public long getCdtId() {
        Double lTmp = (Double)get(CDT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCdtId(long val) {
        put(CDT_ID, new Double(val));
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

    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDatetime(Date date) {
        put(CREATED_DATETIME, date);
    }

    public Date getCdtDate() {
        Date lTmp = (Date)get(CDT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCdtDate(Date date) {
        put(CDT_DATE, date);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String val) {
        put(CREATED_USER, val);
    }

}

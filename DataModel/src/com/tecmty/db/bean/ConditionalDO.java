package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class ConditionalDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.ConditionalDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CONDITIONAL";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String COND_ID = "COND_ID";
    private static final String COND_MONTHS = "COND_MONTHS";
    private static final String COND_END_DATE = "COND_END_DATE";
    private static final String ACC_ID = "ACC_ID";
    private static final String COND_MOTIVE = "COND_MOTIVE";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";

    private static final String[] fields = 
    { ACC_ID, CREATED_DATETIME, CREATED_USER, COND_MOTIVE, COND_ID, 
      COND_MONTHS, COND_END_DATE };

    private HashMap pk;

    public ConditionalDO() {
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
        setCondId(Long.parseLong((String)pk.get(COND_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(COND_ID, new Long(getCondId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ConditionalDO());
    }

    public long getCondId() {
        Double lTmp = (Double)get(COND_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCondId(long val) {
        put(COND_ID, new Double(val));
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


    public String getCondMotive() {
        return (String)get(COND_MOTIVE);
    }

    public void setCondMotive(String val) {
        put(COND_MOTIVE, val);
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

    public long getCondMonths() {
        Double lTmp = (Double)get(COND_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCondMonths(long val) {
        put(COND_MONTHS, new Double(val));
    }

    public Date getCondEndDate() {
        Date lTmp = (Date)get(COND_END_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCondEndDate(Date date) {
        put(COND_END_DATE, date);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class SubsystemDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.SubsystemDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "SUBSYSTEM";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String SUB_ID = "SUB_ID";
    private static final String SUB_NAME = "SUB_NAME";

    private static final String[] fields = { SUB_ID, SUB_NAME };

    private HashMap pk;

    public SubsystemDO() {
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
        setSubId(Long.parseLong((String)pk.get(SUB_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(SUB_ID, new Long(getSubId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new SubsystemDO());
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public void setSubName(String subName) {
        put(SUB_NAME, subName);
    }

    public String getSubName() {
        return (String)get(SUB_NAME);
    }
}

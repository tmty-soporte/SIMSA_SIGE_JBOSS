package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class SectorsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.SectorsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "SECTORS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String SEC_ID = "SEC_ID";
    private static final String SEC_NAME = "SEC_NAME";

    private static final String[] fields = { SEC_ID, SEC_NAME };

    private HashMap pk;

    public SectorsDO() {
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
        setSecId(Long.parseLong((String)pk.get(SEC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(SEC_ID, new Long(getSecId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new SectorsDO());
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public void setSecName(String secName) {
        put(SEC_NAME, secName);
    }

    public String getSecName() {
        return (String)get(SEC_NAME);
    }
}

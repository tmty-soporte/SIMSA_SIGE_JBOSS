package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatMeterStatusDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatMeterStatusDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_METER_STATUS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String MTS_ID = "MTS_ID";
    private static final String MTS_DESCRIPTION = "MTS_DESCRIPTION";

    private static final String[] fields = { MTS_ID, MTS_DESCRIPTION };

    private HashMap pk;

    public CatMeterStatusDO() {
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
        setMtsId(Long.parseLong((String)pk.get(MTS_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(MTS_ID, new Long(getMtsId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatMeterStatusDO());
    }

    public long getMtsId() {
        Double lTmp = (Double)get(MTS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMtsId(long artId) {
        put(MTS_ID, new Double(artId));
    }

    public String getMtsDescription() {
        return (String)get(MTS_DESCRIPTION);
    }


    public void setMtsDescription(String mtsDescription) {
        put(MTS_DESCRIPTION, mtsDescription);
    }
}
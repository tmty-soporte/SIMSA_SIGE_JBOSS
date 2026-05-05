package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatMetersBrandsDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatMetersBrandsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_METER_BRANDS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String MBR_ID = "MBR_ID";
    private static final String MBR_DESCRIPTION = "MBR_DESCRIPTION";
    private static final String MBR_STATUS = "MBR_STATUS";

    private static final String[] fields = 
    { MBR_ID, MBR_DESCRIPTION, MBR_STATUS };


    private HashMap pk;

    public CatMetersBrandsDO() {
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
        setMbrId(Long.parseLong((String)pk.get(MBR_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(MBR_ID, new Long(getMbrId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatMetersBrandsDO());
    }

    public long getMbrId() {
        Double lTmp = (Double)get(MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getMbrStatus() {
        return (String)get(MBR_STATUS);
    }

    public String getMbrDescription() {
        return (String)get(MBR_DESCRIPTION);
    }

    public void setMbrId(long mbrId) {
        put(MBR_ID, new Double(mbrId));
    }

    public void setMbrStatus(String mbrStatus) {
        put(MBR_STATUS, mbrStatus);
    }

    public void setMbrDescription(String mbrDescription) {
        put(MBR_DESCRIPTION, mbrDescription);
    }
}

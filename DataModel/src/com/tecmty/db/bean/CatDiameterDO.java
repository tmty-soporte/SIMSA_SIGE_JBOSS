package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatDiameterDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatDiameterDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_DIAMETER";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String DMT_ID = "DMT_ID";
    private static final String DMT_DESCRIPTION = "DMT_DESCRIPTION";
    private static final String DMT_DES_2 = "DMT_DES2";
    private static final String DMT_DES_3 = "DMT_DES3";
    private static final String DMT_STATUS = "DMT_STATUS";
    private static final String DMT_VALUE = "DMT_VALUE";

    private static final String[] fields = 
    { DMT_ID, DMT_DESCRIPTION, DMT_DES_2, DMT_DES_3, DMT_STATUS, DMT_VALUE };

    private HashMap pk;

    public CatDiameterDO() {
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
        setDmtId(Long.parseLong((String)pk.get(DMT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(DMT_ID, new Long(getDmtId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatDiameterDO());
    }

    public long getDmtId() {
        Double lTmp = (Double)get(DMT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getDmtDescription() {
        return (String)get(DMT_DESCRIPTION);
    }

    public String getDmtDes2() {
        return (String)get(DMT_DES_2);
    }

    public String getDmtDes3() {
        return (String)get(DMT_DES_3);
    }

    public String getDmtStatus() {
        return (String)get(DMT_STATUS);
    }

    public void setDmtId(long dmtId) {
        put(DMT_ID, new Double(dmtId));
    }

    public void setDmtDescription(String dmtDescription) {
        put(DMT_DESCRIPTION, dmtDescription);
    }

    public void setDmtDes2(String dmtDes2) {
        put(DMT_DES_2, dmtDes2);
    }

    public void setDmtDes3(String dmtDes3) {
        put(DMT_DES_3, dmtDes3);
    }

    public void setDmtStatus(String dmtStatus) {
        put(DMT_STATUS, dmtStatus);
    }

    public double getDmtValue() {
        Double lTmp = (Double)get(DMT_VALUE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setDmtValue(double dmtValue) {
        put(DMT_VALUE, new Double(dmtValue));
    }
}

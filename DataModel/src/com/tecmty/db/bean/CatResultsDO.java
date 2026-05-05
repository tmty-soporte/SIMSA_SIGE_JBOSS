package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatResultsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatResultsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_RESULTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String RES_ID = "RES_ID";
    private static final String RES_EQUIV = "RES_EQUIV";
    private static final String RES_DESCRIPTION = "RES_DESCRIPTION";
    private static final String RES_STATUS = "RES_STATUS";
    private static final String MOD_ID = "MOD_ID";

    private static final String[] fields = 
    { RES_ID, RES_EQUIV, RES_DESCRIPTION, RES_STATUS, MOD_ID };

    private HashMap pk;

    public CatResultsDO() {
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
        setResId(Long.parseLong((String)pk.get(RES_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(RES_ID, new Long(getResId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatResultsDO());
    }

    public long getResId() {
        Double lTmp = (Double)get(RES_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getModId() {
        Double lTmp = (Double)get(MOD_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getResEquiv() {
        return (String)get(RES_EQUIV);
    }

    public String getResDescription() {
        return (String)get(RES_DESCRIPTION);
    }

    public String getResStatus() {
        return (String)get(RES_STATUS);
    }

    public void setResId(long resId) {
        put(RES_ID, new Double(resId));
    }

    public void setModId(long modId) {
        put(MOD_ID, new Double(modId));
    }

    public void setResEquiv(String resEqv) {
        put(RES_EQUIV, resEqv);
    }

    public void setResDescription(String resDescription) {
        put(RES_DESCRIPTION, resDescription);
    }

    public void setResStatus(String resStatus) {
        put(RES_STATUS, resStatus);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class ModulesDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.ModulesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "MODULES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String MOD_ID = "MOD_ID";
    private static final String APP_ID = "APP_ID";
    private static final String MOD_NAME = "MOD_NAME";
    private static final String MOD_STATUS = "MOD_STATUS";


    private static final String[] fields = 
    { MOD_ID, APP_ID, MOD_NAME, MOD_STATUS };

    private HashMap pk;

    public ModulesDO() {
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
        setModId(Long.parseLong((String)pk.get(MOD_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(MOD_ID, new Long(getModId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ModulesDO());
    }

    public long getModId() {
        Double lTmp = (Double)get(MOD_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getAppId() {
        Double lTmp = (Double)get(APP_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getModStatus() {
        return (String)get(MOD_STATUS);
    }

    public String getModName() {
        return (String)get(MOD_NAME);
    }

    public void setModId(long modId) {
        put(MOD_ID, new Double(modId));
    }

    public void setAppId(long appId) {
        put(APP_ID, new Double(appId));
    }


    public void setModStatus(String modStatus) {
        put(MOD_STATUS, modStatus);
    }

    public void setModName(String modName) {
        put(MOD_NAME, modName);
    }
}

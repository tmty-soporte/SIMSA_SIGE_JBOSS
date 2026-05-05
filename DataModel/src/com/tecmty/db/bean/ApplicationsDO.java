package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class ApplicationsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.ApplicationsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "APPLICATIONS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String APP_ID = "APP_ID";
    private static final String APP_NAME = "APP_NAME";
    private static final String APP_STATUS = "APP_STATUS";

    private static final String[] fields = { APP_ID, APP_NAME, APP_STATUS };

    private HashMap pk;

    public ApplicationsDO() {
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
        setAppId(Long.parseLong((String)pk.get(APP_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(APP_ID, new Long(getAppId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ApplicationsDO());
    }

    public long getAppId() {
        Double lTmp = (Double)get(APP_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getAppStatus() {
        return (String)get(APP_STATUS);
    }

    public String getAppName() {
        return (String)get(APP_NAME);
    }

    public void setAppId(long appId) {
        put(APP_ID, new Double(appId));
    }

    public void setAppStatus(String appStatus) {
        put(APP_STATUS, appStatus);
    }

    public void setAppName(String appName) {
        put(APP_NAME, appName);
    }
}

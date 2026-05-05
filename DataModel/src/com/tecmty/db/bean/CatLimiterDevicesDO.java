package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatLimiterDevicesDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatLimiterDevicesDO";
    
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_LIMITER_DEVICES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String DEV_ID = "DEV_ID";
    private static final String DEV_DESCRIPTION = "DEV_DESCRIPTION";
    private static final String DEV_ESTATUS = "DEV_ESTATUS";
    private static final String CON_ID = "CON_ID";
    
    private static final String[] fields = {DEV_ID,DEV_DESCRIPTION,DEV_ESTATUS,CON_ID};
    
    private HashMap pk;

    public CatLimiterDevicesDO() {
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
        setDevId(Long.parseLong((String)pk.get(DEV_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(DEV_ID, new Long(getDevId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatLimiterDevicesDO());
    }
    
    public void setDevId(long devId) {
        put(DEV_ID, new Double(devId));
    }

    public long getDevId() {
        Double lTmp = (Double)get(DEV_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDevDescription(String devDescription) {
        put(DEV_DESCRIPTION, devDescription);
    }

    public String getDevDescription() {
        return (String)get(DEV_DESCRIPTION);
    }

    public void setDevEstatus(String devStatus) {
        put(DEV_ESTATUS, devStatus);
    }

    public String getDevEstatus() {
        return (String)get(DEV_ESTATUS);
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatAlmacenesDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatAlmacenesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_WAREHOUSES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String WRH_ID = "WRH_ID";
    private static final String WRH_DESCRIPTION = "WRH_DESCRIPTION";
    private static final String WRH_STATUS = "WRH_STATUS";

    private static final String[] fields = 
    { WRH_ID, WRH_DESCRIPTION, WRH_STATUS };

    private HashMap pk;

    public CatAlmacenesDO() {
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
        setWrhId(Long.parseLong((String)pk.get(WRH_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(WRH_ID, new Double(getWrhId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatAlmacenesDO());
    }

    public long getWrhId() {
        Double lTmp = (Double)get(WRH_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getWrhDescription() {
        return (String)get(WRH_DESCRIPTION);
    }

    public String getWrhStatus() {
        return (String)get(WRH_STATUS);
    }

    public void setWrhId(long wrhId) {
        put(WRH_ID, new Double(wrhId));
    }

    public void setWrhDescription(String wrhDescription) {
        put(WRH_DESCRIPTION, wrhDescription);
    }

    public void setWrhStatus(String wrhStatus) {
        put(WRH_STATUS, wrhStatus);
    }
}

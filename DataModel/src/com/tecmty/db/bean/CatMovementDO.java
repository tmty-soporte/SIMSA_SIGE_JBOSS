package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatMovementDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatMovementDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_MOVEMENT";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String MOV_ID = "MOV_ID";
    private static final String MOV_DESCRIPTION = "MOV_DESCRIPTION";
    private static final String MOV_STATUS = "MOV_STATUS";

    private static final String[] fields = 
    { MOV_ID, MOV_DESCRIPTION, MOV_STATUS };

    private HashMap pk;

    public CatMovementDO() {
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
        setMovId(Long.parseLong((String)pk.get(MOV_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(MOV_ID, new Long(getMovId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatMovementDO());
    }

    public long getMovId() {
        Double lTmp = (Double)get(MOV_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getMovDescription() {
        return (String)get(MOV_DESCRIPTION);
    }

    public String getMovStatus() {
        return (String)get(MOV_STATUS);
    }

    public void setMovId(long movId) {
        put(MOV_ID, new Double(movId));
    }

    public void setMovDescription(String movDescription) {
        put(MOV_DESCRIPTION, movDescription);
    }

    public void setMovStatus(String movStatus) {
        put(MOV_STATUS, movStatus);
    }
}

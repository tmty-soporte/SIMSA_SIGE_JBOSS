package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatResidentialZoneTypeDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatResidentialZoneTypeDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_RESIDENTIAL_ZONE_TYPE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String RZN_TYPE_ID = "RZN_TYPE_ID";
    private static final String RZN_TYPE_DESCRIPTION = "RZN_TYPE_DESCRIPTION";
    
    private static final String[] fields = 
    { RZN_TYPE_ID, RZN_TYPE_DESCRIPTION};


    private HashMap pk;

    public CatResidentialZoneTypeDO() {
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
        setRznId(Long.parseLong((String)pk.get(RZN_TYPE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(RZN_TYPE_ID, new Long(getRznId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatResidentialZoneTypeDO());
    }

    public long getRznId() {
        Double lTmp = (Double)get(RZN_TYPE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRznId(long rznId) {
        put(RZN_TYPE_ID, new Double(rznId));
    }
   
    public String getRznDescription() {
        return (String)get(RZN_TYPE_DESCRIPTION);
    }

    public void setRznDescription(String rznDescription) {
        put(RZN_TYPE_DESCRIPTION, rznDescription);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatSectorxResidentialZoneDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatSectorxResidentialZoneDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "SECTOR_X_RESIDENTIAL_ZONE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String RZN_ID = "RZN_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";

    private static final String[] fields = { RZN_ID, SUB_ID, SEC_ID };

    private HashMap pk;

    public CatSectorxResidentialZoneDO() {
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
        setRznId(Long.parseLong((String)pk.get(RZN_ID)));
        setSubID(Long.parseLong((String)pk.get(SUB_ID)));
        setSecID(Long.parseLong((String)pk.get(SEC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(RZN_ID, new Long(getRznId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatResidentialZoneDO());
    }

    public long getRznId() {
        Double lTmp = (Double)get(RZN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public void setRznId(long rznId) {
        put(RZN_ID, new Double(rznId));
    }

    public long getSubID() {
        Double dTmp = (Double)get(SUB_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSubID(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public long getSecID() {
        Double dTmp = (Double)get(SEC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSecID(long secId) {
        put(SEC_ID, new Double(secId));
    }

}



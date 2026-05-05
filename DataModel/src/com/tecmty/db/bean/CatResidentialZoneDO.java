package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatResidentialZoneDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatResidentialZoneDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_RESIDENTIAL_ZONE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;


    private static final String RZN_ID = "RZN_ID";
    private static final String RZN_NAME = "RZN_NAME";
    private static final String RZN_ZIP_CODE = "RZN_ZIP_CODE";
    private static final String RZN_CARDINAL = "RZN_CARDINAL";
    private static final String RZN_STATUS = "RZN_STATUS";
    private static final String RZN_TYPE_ID = "RZN_TYPE_ID";

    private static final String[] fields = 
    { RZN_ID, RZN_NAME, RZN_ZIP_CODE, RZN_CARDINAL, RZN_STATUS, RZN_TYPE_ID };

    private HashMap pk;

    public CatResidentialZoneDO() {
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
        return -1;
    }


    public void setRznId(long rznId) {
        put(RZN_ID, new Double(rznId));
    }

    public String getRznName() {
        return (String)get(RZN_NAME);
    }
    /*Agregado por selene*/

    public String getRznCardinal() {
        return (String)get(RZN_CARDINAL);
    }

    public void setRznCardinal(String rznCardinal) {
        put(RZN_CARDINAL, rznCardinal);
    }

    public String getRznStatus() {
        return (String)get(RZN_STATUS);
    }

    public void setRznStatus(String rznStatus) {
        put(RZN_STATUS, rznStatus);
    }
    /*Termina */

    public void setRznName(String rznName) {
        put(RZN_NAME, rznName);
    }

    public String getRznZipCode() {
        return (String)get(RZN_ZIP_CODE);
    }

    public void setRznZipCode(String rznZipCode) {
        put(RZN_ZIP_CODE, rznZipCode);
    }

    public long getRznTypeId() {
        Double lTmp = (Double)get(RZN_TYPE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public void setRznTypeId(long rznTypeId) {
        put(RZN_TYPE_ID, new Double(rznTypeId));
    }
}


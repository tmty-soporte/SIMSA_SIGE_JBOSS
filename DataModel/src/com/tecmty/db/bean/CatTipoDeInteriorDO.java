package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatTipoDeInteriorDO extends DataObject {

    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatTipoDeInteriorDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_INTERIOR_TYPES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CIT_ID = "CIT_ID";
    private static final String CIT_NAME = "CIT_NAME";


    private static final String[] fields = { CIT_ID, CIT_NAME };

    private HashMap pk;

    public CatTipoDeInteriorDO() {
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
        setCitId(Long.parseLong((String)pk.get(CIT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CIT_ID, new Long(getCitId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatTipoDeInteriorDO());
    }

    public long getCitId() {
        Double dTmp = (Double)get(CIT_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public String getCitName() {
        return (String)get(CIT_NAME);
    }


    public void setCitId(long citId) {
        put(CIT_ID, new Double(citId));
    }

    public void setCitName(String citName) {
        put(CIT_NAME, citName);
    }


}

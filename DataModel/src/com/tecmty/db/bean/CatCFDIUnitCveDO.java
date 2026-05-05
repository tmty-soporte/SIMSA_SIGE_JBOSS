package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.lang.Integer;

public class CatCFDIUnitCveDO extends DataObject{
    private static final String CLASS_NAME = "com.tecmty.bean.CatCFDIUnitCveDO";
    
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CFDI_UNIT_CVE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String UNIT_CVE_ID = "UNIT_CVE_ID";
    private static final String UNIT_CVE = "UNIT_CVE";
    private static final String UNIT_CVE_NAME = "UNIT_CVE_NAME";
    private static final String UNIT_CVE_DESCRIPTION = "UNIT_CVE_DESCRIPTION";
    private static final String UNIT_CVE_STATUS = "UNIT_CVE_STATUS";
   
    private static final String[] fields = 
    { UNIT_CVE_ID, UNIT_CVE, UNIT_CVE_NAME, UNIT_CVE_DESCRIPTION, UNIT_CVE_STATUS};

    private HashMap pk;
    
    public CatCFDIUnitCveDO() {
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
        setUnitCveId(Long.parseLong((String)pk.get(UNIT_CVE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(UNIT_CVE, new Long(getUnitCveId()));
    }

    public HashMap getPk() {
        return pk;
    }
    
    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatCFDIUnitCveDO());
    }

    public long getUnitCveId() {
        Double lTmp = (Double)get(UNIT_CVE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setUnitCveId(long unitCveId) {
        put(UNIT_CVE, new Double(unitCveId));
    }
    public String getUnitCve() {
        return (String)get(UNIT_CVE);
    }
    public void setUnitCve(String unitCve) {
        put(UNIT_CVE, unitCve);
    }
    public String getUnitCveName() {
        return (String)get(UNIT_CVE_NAME);
    }
    public void setUnitCveName(String unitCveName) {
        put(UNIT_CVE_NAME, unitCveName);
    }

    

}

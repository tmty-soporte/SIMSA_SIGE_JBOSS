package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CatConceptUnitDO extends DataObject{
    private static final String CLASS_NAME = "com.tecmty.bean.CatConceptUnitDO";
    
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CONCEPT_UNIT";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
        
    private static final String UNIT_ID = "UNIT_ID";
    private static final String UNIT_DESCRIPTION = "UNIT_DESCRIPTION";
    private static final String UNIT_STATUS = "UNIT_STATUS";
    
    private static final String[] fields = 
    { UNIT_ID, UNIT_DESCRIPTION, UNIT_STATUS };
    
    private HashMap pk;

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
        setUnitId(Long.parseLong((String)pk.get(UNIT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(UNIT_ID, new Long(getUnitId()));
    }

    public HashMap getPk() {
        return pk;
    }
    public void setUnitId(long biltf) {
        put(UNIT_ID, new Double(biltf));
    }

    public long getUnitId() {
        Double lTmp = (Double)get(UNIT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setUnitDescription(String unit_description) {
        put(UNIT_DESCRIPTION, unit_description);
    }

    public String getUnitDescription() {
        return (String)get(UNIT_DESCRIPTION);
    }
    public void setUnitStatus(String unit_status) {
        put(UNIT_STATUS, unit_status);
    }

    public String getUnitStatus() {
        return (String)get(UNIT_STATUS);
    }
    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatConceptUnitDO());
    }
}

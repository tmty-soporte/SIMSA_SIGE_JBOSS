package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class FunctionalitiesDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.FunctionalitiesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "FUNCTIONALITIES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String FUN_ID = "FUN_ID";
    private static final String FUN_NAME = "FUN_NAME";
    private static final String FUN_STATUS = "FUN_STATUS";
    private static final String SCR_ID = "SCR_ID";
    private static final String FUN_DESCRIPTION = "FUN_DESCRIPTION";

    private static final String[] fields = 
    { FUN_ID, FUN_NAME, FUN_STATUS, SCR_ID, FUN_DESCRIPTION };

    private HashMap pk;

    public FunctionalitiesDO() {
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
        setFunId(Long.parseLong((String)pk.get(FUN_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(FUN_ID, new Long(getFunId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new FunctionalitiesDO());
    }

    public long getFunId() {
        Double lTmp = (Double)get(FUN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getScrId() {
        Double lTmp = (Double)get(SCR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getFunStatus() {
        return (String)get(FUN_STATUS);
    }

    public String getFunName() {
        return (String)get(FUN_NAME);
    }

    public void setFunId(long funId) {
        put(FUN_ID, new Double(funId));
    }

    public void setFunStatus(String funStatus) {
        put(FUN_STATUS, funStatus);
    }

    public void setFunName(String funName) {
        put(FUN_NAME, funName);
    }

    public void setScrId(long scrId) {
        put(SCR_ID, new Double(scrId));
    }
    
    public void setFunDescription(String funDescription) {
        put(FUN_DESCRIPTION, funDescription);
    }
    
    public String getFunDescription() {
        return (String)get(FUN_DESCRIPTION);
    }
}

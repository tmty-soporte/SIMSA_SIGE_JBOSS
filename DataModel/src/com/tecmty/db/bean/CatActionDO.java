package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatActionDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatActionDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_ACTION";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CACT_ID = "CACT_ID";
    private static final String CACT_DESCRIPTION = "CACT_DESCRIPTION";
    private static final String CACT_SORT = "CACT_SORT";
    private static final String CACT_STATUS = "CACT_STATUS";
    private static final String CACT_CORTE = "CACT_CORTE";

    private static final String[] fields = 
    { CACT_ID, CACT_DESCRIPTION, CACT_SORT, CACT_STATUS, CACT_CORTE };


    private HashMap pk;

    public CatActionDO() {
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
        setCactId(Long.parseLong((String)pk.get(CACT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CACT_ID, new Long(getCactId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatActionDO());
    }

    public long getCactId() {
        Double lTmp = (Double)get(CACT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCactId(long cactId) {
        put(CACT_ID, new Double(cactId));
    }

    public String getCactDescription() {
        return (String)get(CACT_DESCRIPTION);
    }

    public void setCactDescription(String cactDescription) {
        put(CACT_DESCRIPTION, cactDescription);

    }

    public long getCactSort() {
        Double lTmp = (Double)get(CACT_SORT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCactSort(long cactSort) {
        put(CACT_SORT, new Double(cactSort));
    }

    public String getCactStatus() {
        return (String)get(CACT_STATUS);
    }

    public void setCactStatus(String cactStatus) {
        put(CACT_STATUS, cactStatus);

    }
    
    public long getCactCorte() {
        Double lTmp = (Double)get(CACT_CORTE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCactCorte(long cactCorte) {
        put(CACT_CORTE, new Double(cactCorte));
    }
}

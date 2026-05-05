package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatClaseClientesDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatClaseClientesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CLASS_ACCOUNTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CAC_ID = "CAC_ID";
    private static final String CAC_DESCRIPTION = "CAC_DESCRIPTION";
    private static final String CAC_STATUS = "CAC_STATUS";

    private static final String[] fields = 
    { CAC_ID, CAC_DESCRIPTION, CAC_STATUS };

    private HashMap pk;

    public CatClaseClientesDO() {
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
        setCacId(Long.parseLong((String)pk.get(CAC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CAC_ID, new Long(getCacId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatClaseClientesDO());
    }

    public long getCacId() {
        Double lTmp = (Double)get(CAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getCacDescription() {
        return (String)get(CAC_DESCRIPTION);
    }

    public String getCacStatus() {
        return (String)get(CAC_STATUS);
    }

    public void setCacId(long cacId) {
        put(CAC_ID, new Double(cacId));
    }

    public void setCacDescription(String cacDescription) {
        put(CAC_DESCRIPTION, cacDescription);
    }

    public void setCacStatus(String cacStatus) {
        put(CAC_STATUS, cacStatus);
    }
}

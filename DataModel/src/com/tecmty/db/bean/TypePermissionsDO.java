package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class TypePermissionsDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.TypePermissionsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "TYPE_PERMISSIONS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String TPER_ID = "TPER_ID";
    private static final String TPER_NAME = "TPER_NAME";
    private static final String TPER_DESCRIPTION = "TPER_DESCRIPTION";

    private static final String[] fields = 
    { TPER_ID, TPER_NAME, TPER_DESCRIPTION };

    private HashMap pk;


    public TypePermissionsDO() {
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
        setTperId(Long.parseLong((String)pk.get(TPER_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(TPER_ID, new Long(getTperId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new TypePermissionsDO());
    }

    public long getTperId() {
        Double lTmp = (Double)get(TPER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getTperName() {
        return (String)get(TPER_NAME);
    }

    public String getTperDescription() {
        return (String)get(TPER_DESCRIPTION);
    }

    public void setTperId(long tperId) {
        put(TPER_ID, new Double(tperId));
    }

    public void seTperName(String tperName) {
        put(TPER_NAME, tperName);
    }

    public void setTperDescription(String tperDescription) {
        put(TPER_DESCRIPTION, tperDescription);
    }
}

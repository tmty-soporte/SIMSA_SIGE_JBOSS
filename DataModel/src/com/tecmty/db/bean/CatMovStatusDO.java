package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatMovStatusDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatMovStatusDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CONCEPTS_GROUPS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String MOVS_ID = "MOVS_ID";
    private static final String MOVS_DESCRIPTION = "MOVS_DESCRIPTION";

    private static final String[] fields = { MOVS_ID, MOVS_DESCRIPTION };

    private HashMap pk;

    public CatMovStatusDO() {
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
        setMovsId(Long.parseLong((String)pk.get(MOVS_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(MOVS_ID, new Long(getMovsId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatMovStatusDO());
    }

    public void setMovsId(long movsId) {
        put(MOVS_ID, new Double(movsId));
    }

    public long getMovsId() {
        Double lTmp = (Double)get(MOVS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMovsDescription(String movsDescription) {
        put(MOVS_DESCRIPTION, movsDescription);
    }

    public String getMovsDescription() {
        return (String)get(MOVS_DESCRIPTION);
    }

}

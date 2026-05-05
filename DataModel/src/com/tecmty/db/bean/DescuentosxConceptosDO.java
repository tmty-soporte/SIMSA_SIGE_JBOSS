package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class DescuentosxConceptosDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.DescuentosxConceptosDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "DISCOUNTS_X_CONCEPTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String DISC_ID = "DISC_ID";
    private static final String CON_ID = "CON_ID";

    private static final String[] fields = { DISC_ID, CON_ID };

    private HashMap pk;

    public DescuentosxConceptosDO() {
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
        setDiscId(Long.parseLong((String)pk.get(DISC_ID)));
        setConId(Long.parseLong((String)pk.get(CON_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(DISC_ID, new Long(getDiscId()));
        pk.put(CON_ID, new Long(getConId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new DescuentosxConceptosDO());
    }

    public long getDiscId() {
        Double lTmp = (Double)get(DISC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDiscId(long discId) {
        put(DISC_ID, new Double(discId));
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

}

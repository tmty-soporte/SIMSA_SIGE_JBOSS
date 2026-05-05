package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatDiscountsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatDiscountsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_DISCOUNTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String DISC_ID = "DISC_ID";
    private static final String DISC_DESCRIPTION = "DISC_DESCRIPTION";

    private static final String[] fields = { DISC_ID, DISC_DESCRIPTION };

    private HashMap pk;

    public CatDiscountsDO() {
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
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(DISC_ID, new Long(getDiscId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatDiscountsDO());
    }

    public void setDiscId(long discId) {
        put(DISC_ID, new Double(discId));
    }

    public long getDiscId() {
        Double dTmp = (Double)get(DISC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setDiscDescription(String discDescription) {
        put(DISC_DESCRIPTION, discDescription);
    }

    public String getDiscDescription() {
        return (String)get(DISC_DESCRIPTION);
    }

}

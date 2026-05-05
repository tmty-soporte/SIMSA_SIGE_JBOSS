package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatPleaDiscountsDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatPleaDiscountsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_PLEA_DISCOUNTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PDISC_ID = "PDISC_ID";
    private static final String PDISC_DESCRIPTION = "PDISC_DESCRIPTION";
    private static final String PDISC_EQUIV = "PDISC_EQUIV";
    private static final String PDISC_STATUS = "PDISC_STATUS";

    private static final String[] fields = 
    { PDISC_ID, PDISC_DESCRIPTION, PDISC_EQUIV, PDISC_STATUS };


    private HashMap pk;

    public CatPleaDiscountsDO() {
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
        setPdiscId(Long.parseLong((String)pk.get(PDISC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PDISC_ID, new Long(getPdiscId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatPleaDiscountsDO());
    }

    public long getPdiscId() {
        Double lTmp = (Double)get(PDISC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPdiscId(long pdiscId) {
        put(PDISC_ID, new Double(pdiscId));
    }

    public void setPdiscStatus(String pdiscStatus) {
        put(PDISC_STATUS, pdiscStatus);
    }

    public String getPdiscStatus() {
        return (String)get(PDISC_STATUS);
    }

    public String getPdiscDescription() {
        return (String)get(PDISC_DESCRIPTION);
    }

    public void setPdiscDescription(String pdiscDescription) {
        put(PDISC_DESCRIPTION, pdiscDescription);
    }

    public String getPdiscEquiv() {
        return (String)get(PDISC_EQUIV);
    }

    public void setPdiscEquiv(String pdiscEquiv) {
        put(PDISC_EQUIV, pdiscEquiv);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class ReasonCancellationDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.ReasonCancellationDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "REASON_CANCELLATION";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String RCAN_ID = "RCAN_ID";
    private static final String RCAN_NAME = "RCAN_NAME";
    private static final String RCAN_STATUS = "RCAN_STATUS";

    private static final String[] fields = { RCAN_ID, RCAN_NAME, RCAN_STATUS };


    private HashMap pk;

    public ReasonCancellationDO() {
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
        setRcanId(Long.parseLong((String)pk.get(RCAN_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(RCAN_ID, new Long(getRcanId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ReasonCancellationDO());
    }

    public long getRcanId() {
        Double lTmp = (Double)get(RCAN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getRcanStatus() {
        return (String)get(RCAN_STATUS);
    }

    public String getRcanName() {
        return (String)get(RCAN_NAME);
    }

    public void setRcanId(long rcanId) {
        put(RCAN_ID, new Double(rcanId));
    }

    public void setRcanStatus(String rcanStatus) {
        put(RCAN_STATUS, rcanStatus);
    }

    public void setRcanName(String rcanName) {
        put(RCAN_NAME, rcanName);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ReasonCancellationWODO extends DataObject  {

    private static final String CLASS_NAME = "com.tecmty.bean.ReasonCancellationWODO";
    
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "REASON_CANCELLATION_WO";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String RCAN_WO_ID = "RCAN_WO_ID";
    private static final String RCAN_WO_NAME = "RCAN_WO_NAME";
    private static final String RCAN__WO_STATUS = "RCAN__WO_STATUS";
    
    private static final String[] fields = {RCAN_WO_ID,RCAN_WO_NAME,RCAN__WO_STATUS};
    
    private HashMap pk;

    public ReasonCancellationWODO() {
    }

    public String getClassName() {
        return CLASS_NAME;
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

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    public HashMap getPk() {
        return pk;
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(RCAN_WO_ID, new Long(getRcanWOId()));
    }

    protected void setPk(HashMap pk) {
        setRcanWOId(Long.parseLong((String)pk.get(RCAN_WO_ID)));
        setPk();
    }
    
    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ReasonCancellationWODO());
    }
    
    public void setRcanWOId(long rcanWOId) {
        put(RCAN_WO_ID, new Double(rcanWOId));
    }

    public long getRcanWOId() {
        Double lTmp = (Double)get(RCAN_WO_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setRcanWOName(String rcanWOName) {
        put(RCAN_WO_NAME, rcanWOName);
    }

    public String getRcanWOName() {
        return (String)get(RCAN_WO_NAME);
    }
    
    public void setRcanWOStatus(String rcanWOStatus) {
        put(RCAN__WO_STATUS, rcanWOStatus);
    }

    public String getRcanWOStatus() {
        return (String)get(RCAN__WO_STATUS);
    }
}

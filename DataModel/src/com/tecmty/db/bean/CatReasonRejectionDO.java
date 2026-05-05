package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatReasonRejectionDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatReasonRejectionDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_REASON_REJECTION";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String RSNR_ID = "RSNR_ID";
    private static final String RSNR_DESCRIPTION = "RSNR_DESCRIPTION";    
    private static final String RSNR_STATUS = "RSNR_STATUS";

    private static final String[] fields = 
    { RSNR_ID, RSNR_DESCRIPTION, RSNR_STATUS };


    private HashMap pk;

    public CatReasonRejectionDO() {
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
        setRsnrId(String.valueOf((String)pk.get(RSNR_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(RSNR_ID, new String(getRsnrId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatReasonRejectionDO());
    }

    public String getRsnrId() {
        return (String)get(RSNR_ID);
    }

    public void setRsnrId(String rsnrId) {
        put(RSNR_ID, new String(rsnrId));
    }

    public void setRsnrStatus(String rsnrStatus) {
        put(RSNR_STATUS, rsnrStatus);
    }

    public String getRsnrStatus() {
        return (String)get(RSNR_STATUS);
    }

    public String getRsnrDescription() {
        return (String)get(RSNR_DESCRIPTION);
    }

    public void setRsnrDescription(String rsnrDescription) {
        put(RSNR_DESCRIPTION, rsnrDescription);
    }

}


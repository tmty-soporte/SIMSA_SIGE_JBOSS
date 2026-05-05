package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatConditionalMotiveDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatConditionalMotiveDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CONDITIONAL_MOTIVE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CCM_ID = "CCM_ID";
    private static final String CCM_DESCRIPTION = "CCM_DESCRIPTION";
    private static final String CCM_STATUS = "CCM_STATUS";

    private static final String[] fields = 
    { CCM_ID, CCM_DESCRIPTION, CCM_STATUS };

    private HashMap pk;

    public CatConditionalMotiveDO() {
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
        setCcmId(Long.parseLong((String)pk.get(CCM_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CCM_ID, new Long(getCcmId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatConditionalMotiveDO());
    }

    public long getCcmId() {
        Double lTmp = (Double)get(CCM_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCcmId(long ccmId) {
        put(CCM_ID, new Double(ccmId));
    }


    public String getCcmDescription() {
        return (String)get(CCM_DESCRIPTION);
    }

    public void setCcmDescription(String ccmDescription) {
        put(CCM_DESCRIPTION, ccmDescription);
    }

    public String getCcmStatus() {
        return (String)get(CCM_STATUS);
    }

    public void setCcmStatus(String ccmStatus) {
        put(CCM_STATUS, ccmStatus);
    }

}

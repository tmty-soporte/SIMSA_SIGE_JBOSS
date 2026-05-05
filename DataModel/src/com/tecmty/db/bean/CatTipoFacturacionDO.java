package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatTipoFacturacionDO extends DataObject{
    private static final String CLASS_NAME = "com.tecmty.bean.CatTipoFacturacionDO";
    
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_BILLING_TYPE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
        
    private static final String BILLING_TYPE_ID = "BILLING_TYPE_ID";
    private static final String BILLING_TYPE_DESCRIPTION = "BILLING_TYPE_DESCRIPTION";
    private static final String BILLING_TYPE_STATUS = "BILLING_TYPE_STATUS";
    
    private static final String[] fields = 
    { BILLING_TYPE_ID, BILLING_TYPE_DESCRIPTION, BILLING_TYPE_STATUS };
    
    private HashMap pk;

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
        setBillingTypeId(Long.parseLong((String)pk.get(BILLING_TYPE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(BILLING_TYPE_ID, new Long(getBillingTypeId()));
    }

    public HashMap getPk() {
        return pk;
    }
    public void setBillingTypeId(long biltf) {
        put(BILLING_TYPE_ID, new Double(biltf));
    }

    public long getBillingTypeId() {
        Double lTmp = (Double)get(BILLING_TYPE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setBillingTypeDescription(String billing_type_description) {
        put(BILLING_TYPE_DESCRIPTION, billing_type_description);
    }

    public String getBillingTypeDescription() {
        return (String)get(BILLING_TYPE_DESCRIPTION);
    }
    public void setBillingTypeStatus(String billing_type_status) {
        put(BILLING_TYPE_STATUS, billing_type_status);
    }

    public String getBillingTypeStatus() {
        return (String)get(BILLING_TYPE_STATUS);
    }
    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatTipoFacturacionDO());
    }
}

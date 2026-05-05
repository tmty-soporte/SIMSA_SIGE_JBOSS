package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CatPayTypeDO extends DataObject{
    private static final String CLASS_NAME = "com.tecmty.bean.CatPayTypeDO";
    
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_PAYMENT_TYPE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
        
    private static final String PAYTYPE_ID = "PAYTYPE_ID";
    private static final String PAYTYPE_DESCRIPTION = "PAYTYPE_DESCRIPTION";
    private static final String PAYTYPE_STATUS = "PAYTYPE_STATUS";
    private static final String PAYTYPE_KEY = "PAYTYPE_KEY";
    private static final String PAYING_ACCOUNT = "PAYING_ACCOUNT";
    
    private static final String[] fields = 
    { PAYTYPE_ID, PAYTYPE_DESCRIPTION, PAYTYPE_STATUS, PAYTYPE_KEY,  PAYING_ACCOUNT};
    
    private HashMap pk;

    public CatPayTypeDO() {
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
        setPayTypeId(Long.parseLong((String)pk.get(PAYTYPE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PAYTYPE_ID, new Long(getPayTypeId()));
    }

    public HashMap getPk() {
        return pk;
    }
    public void setPayTypeId(long biltf) {
        put(PAYTYPE_ID, new Double(biltf));
    }

    public long getPayTypeId() {
        Double lTmp = (Double)get(PAYTYPE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setPayTypeDescription(String payType_description) {
        put(PAYTYPE_DESCRIPTION, payType_description);
    }

    public String getPayTypeDescription() {
        return (String)get(PAYTYPE_DESCRIPTION);
    }
    public void setPayTypeStatus(String payType_status) {
        put(PAYTYPE_STATUS, payType_status);
    }

    public String getPayTypeStatus() {
        return (String)get(PAYTYPE_STATUS);
    }
    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatPayTypeDO());
    }
    public void setPayingAccount(long payingAccount) {
        put(PAYING_ACCOUNT, new Double( payingAccount));
    }

    public long getPayingAccount() {
        Double lTmp = (Double)get(PAYING_ACCOUNT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setPayTypeName(String payType_key) {
        put(PAYTYPE_KEY, payType_key);
    }

    public String getPayTypeName() {
        return (String)get(PAYTYPE_KEY);
    }
    
}
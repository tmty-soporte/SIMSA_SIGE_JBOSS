package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatPaymentStoresDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatPaymentStoresDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_PAYMENT_STORES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String STORE_ID = "STORE_ID";
    private static final String STORE_DESCRIPTION = "STORE_DESCRIPTION";
    private static final String STORE_STATUS = "STORE_STATUS";

    private static final String[] fields = 
    { STORE_ID, STORE_DESCRIPTION, STORE_STATUS };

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
        setStoreId(Long.parseLong((String)pk.get(STORE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(STORE_ID, new Long(getStoreId()));
    }

    /**
     * @return
     */
    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatPaymentStoresDO());
    }


    //------------------------------------------------------------------------

    public long getStoreId() {
        Double lTmp = (Double)get(STORE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setStoreId(long value) {
        put(STORE_ID, new Double(value));
    }

    public String getStoreDescription() {
        return (String)get(STORE_DESCRIPTION);
    }

    public void setStoreDescription(String valor) {
        put(STORE_DESCRIPTION, valor);
    }

    public String getStoreStatus() {
        return (String)get(STORE_STATUS);
    }

    public void setStoreStatus(String valor) {
        put(STORE_STATUS, valor);
    }
}

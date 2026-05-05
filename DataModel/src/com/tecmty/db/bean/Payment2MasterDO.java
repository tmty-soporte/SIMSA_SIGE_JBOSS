package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class Payment2MasterDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.Payment2MasterDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "PAYMENT2_MASTER";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PAYMENT2_MASTER_ID = "PAYMENT2_MASTER_ID";
    private static final String PAYMENT_ID = "PAYMENT_ID";

    private static final String[] fields = { PAYMENT2_MASTER_ID, PAYMENT_ID };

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
        setPayment2MasterId(Long.parseLong((String)pk.get(PAYMENT2_MASTER_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PAYMENT2_MASTER_ID, new Long(getPayment2MasterId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new Payment2MasterDO());
    }

    public void setPayment2MasterId(long payment2MasterId) {
        put(PAYMENT2_MASTER_ID, new Double(payment2MasterId));
    }

    public long getPayment2MasterId() {
        Double lTmp = (Double)get(PAYMENT2_MASTER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentId(long paymentId) {
        put(PAYMENT_ID, new Double(paymentId));
    }

    public long getPaymentId() {
        Double lTmp = (Double)get(PAYMENT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}

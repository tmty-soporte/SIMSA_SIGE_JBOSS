package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class PaymentMasterDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.PaymentMasterDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "PAYMENT_MASTER";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PAYMENT_MASTER_ID = "PAYMENT_MASTER_ID";
    private static final String PAYMENT_ID = "PAYMENT_ID";
    private static final String PAYMENT_OUTER_ID = "PAYMENT_OUTER_ID";

    private static final String[] fields = { PAYMENT_MASTER_ID, PAYMENT_ID, PAYMENT_OUTER_ID };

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
        setPaymentMasterId(Long.parseLong((String)pk.get(PAYMENT_MASTER_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PAYMENT_MASTER_ID, new Long(getPaymentMasterId()));
    }

    public HashMap getPk() {
        return pk;
    }


    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PaymentMasterDO());
    }

    public void setPaymentMasterId(long paymentMasterId) {
        put(PAYMENT_MASTER_ID, new Double(paymentMasterId));
    }

    public long getPaymentMasterId() {
        Double lTmp = (Double)get(PAYMENT_MASTER_ID);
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
    
    public void setPaymentOuterId(long paymentOuterId) {
        put(PAYMENT_OUTER_ID, new Double(paymentOuterId));
    }

    public long getPaymentOuter() {
        Double lTmp = (Double)get(PAYMENT_OUTER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}

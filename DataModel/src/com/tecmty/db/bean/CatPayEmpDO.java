package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatPayEmpDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatPayEmpDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_PAY_EMP";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PAYMENT_FREQ_ID = "PAYMENT_FREQ_ID";
    private static final String EMP_TYPE = "EMP_TYPE";
    private static final String MAX_CONSUMPTION = "MAX_CONSUMPTION";

    private static final String[] fields = { PAYMENT_FREQ_ID, EMP_TYPE,MAX_CONSUMPTION };

    private HashMap pk;

    public CatPayEmpDO() {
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
        setPaymentFreqId(Long.parseLong((String)pk.get(PAYMENT_FREQ_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PAYMENT_FREQ_ID, new Long(getPaymentFreqId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatPayEmpDO());
    }

    public long getPaymentFreqId() {
        Double lTmp = (Double)get(PAYMENT_FREQ_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public String getEmpType() {
        return (String)get(EMP_TYPE);
    }
    
    public long getMaxConsumption() {
        Double lTmp = (Double)get(MAX_CONSUMPTION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentFreqId(long paymentFreqId) {
        put(PAYMENT_FREQ_ID, new Double(paymentFreqId));
    }


    public void setEmpType(String empType) {
        put(EMP_TYPE, empType);
    }
    
    public void setMaxConsumption(long maxConsumption) {
        put(MAX_CONSUMPTION, new Double(maxConsumption));
    }
  
}

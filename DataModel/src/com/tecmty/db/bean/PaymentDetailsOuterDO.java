package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class PaymentDetailsOuterDO extends DataObject{
    
    private static final String CLASS_NAME = "com.tecmty.bean.PaymentDetailsOuterDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "PAYMENT_DETAILS_OUTER";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PAY_ID = "PAYMENT_ID";
    private static final String MOV_ID = "MOV_ID";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String PAYDET_AMOUNT_APPLIED = 
        "PAYMENT_DET_AMOUNT_APPLIED";
    private static final String PAYMENT_DET_DATE = "PAYMENT_DET_DATE";
    private static final String PAYMENT_BALANCE_TYPE = "PAYMENT_BALANCE_TYPE";

    private static final String[] fields = 
    { PAY_ID, MOV_ID, PAYDET_AMOUNT_APPLIED, PAYMENT_DET_DATE, CREATED_USER, PAYMENT_BALANCE_TYPE };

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
        this.setPayId(Long.parseLong((String)pk.get(PAY_ID)));
        this.setMovId(Long.parseLong((String)pk.get(MOV_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PAY_ID, new Long(getPayId()));
        pk.put(MOV_ID, new Long(getMovId()));
    }


    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PaymentDetailsOuterDO());
    }

    public void setPayId(long payId) {
        put(PAY_ID, new Double(payId));
    }

    public long getPayId() {
        Double lTmp = (Double)get(PAY_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMovId(long movId) {
        put(MOV_ID, new Double(movId));
    }

    public long getMovId() {
        Double lTmp = (Double)get(MOV_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setPaydetAmountApplied(double paydetAmountApplied) {
        put(PAYDET_AMOUNT_APPLIED, new Double(paydetAmountApplied));
    }

    public double getPaydetAmountApplied() {
        Double lTmp = (Double)get(PAYDET_AMOUNT_APPLIED);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPaymentDetDate(Date paymentDetDate) {
        put(PAYMENT_DET_DATE, paymentDetDate);
    }

    public Date getPaymentDetDate() {
        Date lTmp = (Date)get(PAYMENT_DET_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public void setPaymentBalanceType(String paymentBalanceType) {
        put(PAYMENT_BALANCE_TYPE, paymentBalanceType);
    }

    public String getPaymentBalanceType() {
        return (String)get(PAYMENT_BALANCE_TYPE);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class Payments2DO extends DataObject {


    private static final String CLASS_NAME = "com.tecmty.bean.Payments2DO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "PAYMENTS2";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PAYMENT_ID = "PAYMENT_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String USER_ID = "USER_ID";
    private static final String PAYMENTLOC_ID = "PAYMENT_LOC_ID";
    private static final String PAYMENT_DATE = "PAYMENT_DATE";
    private static final String PAYMENT_AMOUNT = "PAYMENT_AMOUNT";
    private static final String PAYMENT_AMOUNT_APPLIED = 
        "PAYMENT_AMOUNT_APPLIED";
    private static final String PAYMENT_STATUS = "PAYMENT_STATUS";
    private static final String STORE_ID = "STORE_ID";
    private static final String MOV_ID = "MOV_ID";
    private static final String PAYMENT_TYPE = "PAYMENT_TYPE";
    private static final String BANK_ID = "BANK_ID";
    private static final String VOUCHER_NUMBER = "VOUCHER_NUMBER";
    private static final String CHECK_ACCOUNT_NUMBER = "CHECK_ACCOUNT_NUMBER";


    private static final String[] fields = 
    { PAYMENT_ID, ACC_ID, USER_ID, PAYMENTLOC_ID, PAYMENT_DATE, PAYMENT_AMOUNT, 
      PAYMENT_AMOUNT_APPLIED, PAYMENT_STATUS, STORE_ID, MOV_ID, PAYMENT_TYPE, 
      BANK_ID, VOUCHER_NUMBER, CHECK_ACCOUNT_NUMBER };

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
        setPaymentId(Long.parseLong((String)pk.get(PAYMENT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PAYMENT_ID, new Long(getPaymentId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new Payments2DO());
    }

    public void setPaymentId(long value) {
        put(PAYMENT_ID, new Double(value));
    }

    public long getPaymentId() {
        Double lTmp = (Double)get(PAYMENT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setUserId(String userId) {
        put(USER_ID, userId);
    }

    public String getUserId() {
        return (String)get(USER_ID);
    }

    public void setPaymentlocId(long paylocId) {
        put(PAYMENTLOC_ID, new Double(paylocId));
    }

    public long getPaymentlocId() {
        Double lTmp = (Double)get(PAYMENTLOC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentDate(Date payDate) {
        put(PAYMENT_DATE, payDate);
    }

    public Date getPaymentDate() {
        Date lTmp = (Date)get(PAYMENT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setPaymentAmount(double paymentAmount) {
        put(PAYMENT_AMOUNT, new Double(paymentAmount));
    }

    public double getPaymentAmount() {
        Double lTmp = (Double)get(PAYMENT_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPaymentAmountApplied(double paymentAmountApplied) {
        put(PAYMENT_AMOUNT_APPLIED, new Double(paymentAmountApplied));
    }

    public double getPaymentAmountApplied() {
        Double lTmp = (Double)get(PAYMENT_AMOUNT_APPLIED);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public String getPaymentStatus() {
        return (String)get(PAYMENT_STATUS);
    }

    public void setPaymentStatus(String valor) {
        put(PAYMENT_STATUS, valor);
    }

    public void setStoreId(long value) {
        put(STORE_ID, new Double(value));
    }

    public long getStoreId() {
        Double lTmp = (Double)get(STORE_ID);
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

    public void setPaymentType(String paymentType) {
        put(PAYMENT_TYPE, paymentType);
    }

    public String getPaymentType() {
        return (String)get(PAYMENT_TYPE);
    }

    public void setBankId(long bankId) {
        put(BANK_ID, new Double(bankId));
    }

    public long getBankId() {
        Double lTmp = (Double)get(BANK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setVoucherNumber(String voucherNumber) {
        put(VOUCHER_NUMBER, voucherNumber);
    }

    public String getVoucherNumber() {
        return (String)get(VOUCHER_NUMBER);
    }

    public void setCheckAccountNumber(String checkAccountNumber) {
        put(CHECK_ACCOUNT_NUMBER, checkAccountNumber);
    }

    public String getCheckAccountNumber() {
        return (String)get(CHECK_ACCOUNT_NUMBER);
    }
}

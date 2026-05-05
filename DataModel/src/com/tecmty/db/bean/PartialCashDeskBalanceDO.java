package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class PartialCashDeskBalanceDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.PartialCashDeskBalanceDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "PARTIAL_CASH_DESK_BALANCE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PCDSKB_ID = "PCDSKB_ID";
    private static final String PCDSKB_STATUS = "PCDSKB_STATUS";
    private static final String PCDSKB_DATE = "PCDSKB_DATE";
    private static final String PCDSKB_COINS_AMOUNT = "PCDSKB_COINS_AMOUNT";
    private static final String PCDSKB_BILLS_AMOUNT = "PCDSKB_BILLS_AMOUNT";
    //private static final String PCDSKB_BONDS_AMOUNT = "PCDSKB_BONDS_AMOUNT";
    //private static final String PCDSKB_BONDS_QUANTITY = "PCDSKB_BONDS_QUANTITY";
    private static final String PCDSKB_VOUCHER_AMOUNT = 
        "PCDSKB_VOUCHER_AMOUNT";
    private static final String PCDSKB_VOUCHER_QUANTITY = 
        "PCDSKB_VOUCHER_QUANTITY";
    private static final String PCDSKB_CHECK_AMOUNT = "PCDSKB_CHECK_AMOUNT";
    private static final String PCDSKB_CHECK_QUANTITY = 
        "PCDSKB_CHECK_QUANTITY";
    private static final String CDSK_ID = "CDSK_ID";
    private static final String PAYLOC_ID = "PAYMENT_LOC_ID";

    private static final String[] fields = /*PCDSKB_BONDS_AMOUNT,
        PCDSKB_BONDS_QUANTITY,*/ { PCDSKB_ID, PCDSKB_STATUS, PCDSKB_DATE, 
                                   PCDSKB_COINS_AMOUNT, PCDSKB_BILLS_AMOUNT, 
                                   PCDSKB_VOUCHER_AMOUNT, 
                                   PCDSKB_VOUCHER_QUANTITY, 
                                   PCDSKB_CHECK_AMOUNT, PCDSKB_CHECK_QUANTITY, 
                                   CDSK_ID, PAYLOC_ID };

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
        setPcdskbId(Long.parseLong((String)pk.get(PCDSKB_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PCDSKB_ID, new Long(getPcdskbId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PartialCashDeskBalanceDO());
    }

    public void setPcdskbId(long pcdskbId) {
        put(PCDSKB_ID, new Double(pcdskbId));
    }

    public long getPcdskbId() {
        Double dTmp = (Double)get(PCDSKB_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public long getCdskId() {
        Double lTmp = (Double)get(CDSK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCdskId(long cdskId) {
        put(CDSK_ID, new Double(cdskId));
    }

    public void setPcdskbStatus(String pcdskbStatus) {
        put(PCDSKB_STATUS, pcdskbStatus);
    }

    public String getPcdskbStatus() {
        return (String)get(PCDSKB_STATUS);
    }

    public void setPcdskbDate(Date pcdskbDate) {
        put(PCDSKB_DATE, pcdskbDate);
    }

    public Date getPcdskbDate() {
        Date dTmp = (Date)get(PCDSKB_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setPcdskbCoinsAmount(double pcdskbCoinsAmount) {
        put(PCDSKB_COINS_AMOUNT, new Double(pcdskbCoinsAmount));
    }

    public double getPcdskbCoinsAmount() {
        Double lTmp = (Double)get(PCDSKB_COINS_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPcdskbBillsAmount(double pcdskbBillsAmount) {
        put(PCDSKB_BILLS_AMOUNT, new Double(pcdskbBillsAmount));
    }

    public double getPcdskbBillsAmount() {
        Double lTmp = (Double)get(PCDSKB_BILLS_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    /*
    public void setPcdskbBondsAmount(double pcdskbBondsAmount) {
        put(PCDSKB_BONDS_AMOUNT, new Double(pcdskbBondsAmount));
    }

    public double getPcdskbBondsAmount() {
        Double lTmp = (Double)get(PCDSKB_BONDS_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPcdskbBondsQuantity(long pcdskbBondsQuantity) {
        put(PCDSKB_BONDS_QUANTITY, new Double(pcdskbBondsQuantity));
    }

    public long getPcdskbBondsQuantity() {
        Double lTmp = (Double)get(PCDSKB_BONDS_QUANTITY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    */

    public void setPcdskbVoucherAmount(double pcdskbVoucherAmount) {
        put(PCDSKB_VOUCHER_AMOUNT, new Double(pcdskbVoucherAmount));
    }

    public double getPcdskbVoucherAmount() {
        Double lTmp = (Double)get(PCDSKB_VOUCHER_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPcdskbVoucherQuantity(long pcdskbVoucherQuantity) {
        put(PCDSKB_VOUCHER_QUANTITY, new Double(pcdskbVoucherQuantity));
    }

    public long getPcdskbVoucherQuantity() {
        Double lTmp = (Double)get(PCDSKB_VOUCHER_QUANTITY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPcdskbCheckAmount(double pcdskbCheckAmount) {
        put(PCDSKB_CHECK_AMOUNT, new Double(pcdskbCheckAmount));
    }

    public double getPcdskbCheckAmount() {
        Double lTmp = (Double)get(PCDSKB_CHECK_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPcdskbCheckQuantity(long pcdskbCheckQuantity) {
        put(PCDSKB_CHECK_QUANTITY, new Double(pcdskbCheckQuantity));
    }

    public long getPcdskbCheckQuantity() {
        Double lTmp = (Double)get(PCDSKB_CHECK_QUANTITY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentLocId(long paymentLocId) {
        put(PAYLOC_ID, new Double(paymentLocId));
    }

    public long getPaymentLocId() {
        Double lTmp = (Double)get(PAYLOC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}

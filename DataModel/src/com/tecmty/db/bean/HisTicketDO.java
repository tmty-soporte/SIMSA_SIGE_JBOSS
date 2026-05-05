package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisTicketDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.HisTicketDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_TICKET";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PAYMENT_MASTER_ID = "PAYMENT_MASTER_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String FOL_ID = "FOL_ID";
    private static final String CDSK_ID = "CDSK_ID";
    private static final String CLN_ID = "CLN_ID";
    private static final String USER_ID = "USER_ID";
    private static final String TOTAL_AMOUNT = "TOTAL_AMOUNT";
    private static final String PAYMENT_AMOUNT = "PAYMENT_AMOUNT";
    private static final String PAYMENT_AMOUNT_APPLIED = 
        "PAYMENT_AMOUNT_APPLIED";
    private static final String PAYMENT_DATE = "PAYMENT_DATE";
    private static final String PAYLOC_ID = "PAYMENT_LOC_ID";
    private static final String STATUS = "STATUS";
    private static final String PERIOD_BEGIN = "PERIOD_BEGIN";
    private static final String PERIOD_END = "PERIOD_END";
    private static final String CASH_AMOUNT = "CASH_AMOUNT";
    private static final String CARD_AMOUNT = "CARD_AMOUNT";
    private static final String CHECK_AMOUNT = "CHECK_AMOUNT";
    private static final String PAYMENT_TYPE = "PAYMENT_TYPE";
    private static final String AMOUNT = "AMOUNT";

    private static final String[] fields = 
    { PAYMENT_MASTER_ID, ACC_ID, FOL_ID, CDSK_ID, CLN_ID, USER_ID, 
      TOTAL_AMOUNT, PAYMENT_AMOUNT, PAYMENT_AMOUNT_APPLIED, PAYMENT_DATE, 
      PAYLOC_ID, STATUS, PERIOD_BEGIN, PERIOD_END, CASH_AMOUNT, CARD_AMOUNT, 
      CHECK_AMOUNT, PAYMENT_TYPE, AMOUNT };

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
        return buildFromDO(hmOrg, new HisTicketDO());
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

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }

    public long getFolId() {
        Double lTmp = (Double)get(FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }

    public long getClnId() {
        Double lTmp = (Double)get(CLN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCdskId(long cdskId) {
        put(CDSK_ID, new Double(cdskId));
    }

    public long getCdskId() {
        Double lTmp = (Double)get(CDSK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaylocId(long paylocId) {
        put(PAYLOC_ID, new Double(paylocId));
    }

    public long getPaylocId() {
        Double lTmp = (Double)get(PAYLOC_ID);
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

    public void setPaymentDate(Date paymentDate) {
        put(PAYMENT_DATE, paymentDate);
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

    public void setTotalAmount(double totalAmount) {
        put(TOTAL_AMOUNT, new Double(totalAmount));
    }

    public double getTotalAmount() {
        Double lTmp = (Double)get(TOTAL_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setStatus(String status) {
        put(STATUS, status);
    }

    public String getStatus() {
        return (String)get(STATUS);
    }

    public void setPeriodBegin(Date periodBegin) {
        put(PERIOD_BEGIN, periodBegin);
    }

    public Date getPeriodBegin() {
        Date lTmp = (Date)get(PERIOD_BEGIN);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setPeriodEnd(Date periodEnd) {
        put(PERIOD_END, periodEnd);
    }

    public Date getPeriodEnd() {
        Date lTmp = (Date)get(PERIOD_END);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCashAmount(double cashAmount) {
        put(CASH_AMOUNT, new Double(cashAmount));
    }

    public double getCashAmount() {
        Double lTmp = (Double)get(CASH_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCardAmount(double cardAmount) {
        put(CARD_AMOUNT, new Double(cardAmount));
    }

    public double getCardAmount() {
        Double lTmp = (Double)get(CARD_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCheckAmount(double checkAmount) {
        put(CHECK_AMOUNT, new Double(checkAmount));
    }

    public double getCheckAmount() {
        Double lTmp = (Double)get(CHECK_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    public void setPaymentType(long paymentType) {
        put(PAYMENT_TYPE, new Double( paymentType));
    }

    public long getPaymentType() {
        Double lTmp = (Double)get(PAYMENT_TYPE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setAmount(double amount) {
        put(AMOUNT, new Double(amount));
    }

    public double getAmount() {
        Double lTmp = (Double)get(AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
}

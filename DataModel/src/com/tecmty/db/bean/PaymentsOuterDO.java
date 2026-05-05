package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class PaymentsOuterDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.PaysOuterDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "PAYMENTS_OUTER";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PAY_ID = "PAYMENT_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String FOL_ID = "FOL_ID";
    private static final String USER_ID = "USER_ID";
    private static final String PAYLOC_ID = "PAYMENT_LOC_ID";
    private static final String PAY_DATE = "PAYMENT_DATE";
    private static final String PAY_AMOUNT = "PAYMENT_AMOUNT";
    private static final String PAY_AMOUNT_APPLIED = "PAYMENT_AMOUNT_APPLIED";
    private static final String PAY_STATUS = "PAYMENT_STATUS";
    private static final String STORE_ID = "STORE_ID";
    private static final String PAYMENT_TYPE = "PAYMENT_TYPE";
    private static final String BANK_ID = "BANK_ID";
    private static final String VOUCHER_NUMBER = "VOUCHER_NUMBER";
    private static final String CHECK_ACCOUNT_NUMBER = "CHECK_ACCOUNT_NUMBER";
    private static final String CFDI_PAYMENT_PROC_FLAG = "CFDI_PAYMENT_PROC_FLAG";
    private static final String CFDI_PRE_PAYMENT_PROC_FLAG = "CFDI_PRE_PAYMENT_PROC_FLAG";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String PAYING_ACCOUNT = "PAYING_ACCOUNT";
    private static final String OPERATION_NUMBER = "OPERATION_NUMBER";
    private static final String PAYMENT_SOURCE = "PAYMENT_SOURCE";
    private static final String PAYMENT_SEND_OUTER = "PAYMENT_SEND_OUTER";

    private static final String[] fields = 
    { PAY_ID, ACC_ID, USER_ID, PAYLOC_ID, PAY_DATE, PAY_AMOUNT, 
      PAY_AMOUNT_APPLIED, PAY_STATUS, STORE_ID, FOL_ID, PAYMENT_TYPE, BANK_ID, 
      VOUCHER_NUMBER, CHECK_ACCOUNT_NUMBER, CCC_PERIOD, PAYING_ACCOUNT, OPERATION_NUMBER, PAYMENT_SOURCE, CFDI_PAYMENT_PROC_FLAG, CFDI_PRE_PAYMENT_PROC_FLAG,
      PAYMENT_SEND_OUTER};
      
    private HashMap pk;
    private HashMap linkAclaracion;
    private HashMap linkAclaracionFolio;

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
        setPayId(Long.parseLong((String)pk.get(PAY_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PAY_ID, new Long(getPayId()));
    }

    public HashMap getPk() {
        return pk;
    }

    protected void setLinkAclaracion(HashMap linkAclaracion) {
        setAccId(Long.parseLong((String)linkAclaracion.get(ACC_ID)));
        setPayId(Long.parseLong((String)linkAclaracion.get(PAY_ID)));
        setLinkAclaracion();
    }

    public void setLinkAclaracion() {
        linkAclaracion = new HashMap();
        linkAclaracion.put(ACC_ID, new Long(getAccId()));
        linkAclaracion.put(PAY_ID, new Long(getPayId()));
    }

    public HashMap getLinkAclaracion() {
        return linkAclaracion;
    }

    protected void setLinkAclaracionFolio(HashMap linkAclaracionFolio) {
        setFolId(Long.parseLong((String)linkAclaracionFolio.get(FOL_ID)));
        setPayId(Long.parseLong((String)linkAclaracionFolio.get(PAY_ID)));
        setLinkAclaracionFolio();
    }

    public void setLinkAclaracionFolio() {
        linkAclaracionFolio = new HashMap();
        linkAclaracionFolio.put(FOL_ID, new Long(getFolId()));
        linkAclaracionFolio.put(PAY_ID, new Long(getPayId()));
    }

    public HashMap getLinkAclaracionFolio() {
        return linkAclaracionFolio;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PaymentsOuterDO());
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

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
        setLinkAclaracion();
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

    public void setUserId(String userId) {
        put(USER_ID, userId);
    }

    public String getUserId() {
        return (String)get(USER_ID);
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

    public void setPayDate(Date payDate) {
        put(PAY_DATE, payDate);
    }

    public Date getPayDate() {
        Date lTmp = (Date)get(PAY_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setPayAmount(double payAmount) {
        put(PAY_AMOUNT, new Double(payAmount));
    }

    public double getPayAmount() {
        Double lTmp = (Double)get(PAY_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPayAmountApplied(double payAmountApplied) {
        put(PAY_AMOUNT_APPLIED, new Double(payAmountApplied));
    }

    public double getPayAmountApplied() {
        Double lTmp = (Double)get(PAY_AMOUNT_APPLIED);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }


    public String getPayStatus() {
        return (String)get(PAY_STATUS);
    }

    public void setPayStatus(String valor) {
        put(PAY_STATUS, valor);
    }


    public void setStoreId(long storeId) {
        put(STORE_ID, new Double(storeId));
    }

    public long getStoreId() {
        Double lTmp = (Double)get(STORE_ID);
        if (lTmp != null)
            return lTmp.longValue();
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
    
    public void setCfdiPaymentProcFlag(long cfdiPaymentProcFlag) {
        put(CFDI_PAYMENT_PROC_FLAG, new Double(cfdiPaymentProcFlag));
    }

    public long getPaymentProcFlag() {
        Double lTmp = (Double)get(CFDI_PAYMENT_PROC_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    } 
    
    public void setCfdiPrePaymentProcFlag(long cfdiPaymentProcFlag) {
        put(CFDI_PRE_PAYMENT_PROC_FLAG, new Double(cfdiPaymentProcFlag));
    }

    public long getPrePaymentProcFlag() {
        Double lTmp = (Double)get(CFDI_PRE_PAYMENT_PROC_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
    }

    public String getCccPeriod() {
        return (String)get(CCC_PERIOD);
    }
    
    public void setOperationNumber(long operationNumber) {
        put(OPERATION_NUMBER, new Double( operationNumber));
    }

    public long getOperationNumber() {
        Double lTmp = (Double)get(OPERATION_NUMBER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setPayingAccount(String payingAccount) {
        put(PAYING_ACCOUNT, payingAccount);
    }
    
    public String getPayingAccount() {
        return (String)get(PAYING_ACCOUNT);
    }
    
    public String getPaymentSource() {
        return (String)get(PAYMENT_SOURCE);
    }

    public void setPaymentSource(String paymentSource) {
        put(PAYMENT_SOURCE, paymentSource);
    }
    
    public void setPaymentSendOuter(long paymentSendOuter) {
        put(PAYMENT_SEND_OUTER, new Double(paymentSendOuter));
    }

    public long getPaymentSendOuter() {
        Double lTmp = (Double)get(PAYMENT_SEND_OUTER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}

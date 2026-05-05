package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisDomiciliationCanceledDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.HisDomiciliationCanceledDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_DOMICILIATION_CANCELED";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ACC_ID = "ACC_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String APPLY_PERIOD_MONTH = "APPLY_PERIOD_MONTH";
    private static final String APPLY_PERIOD_YEAR = "APPLY_PERIOD_YEAR";
    private static final String WRITE_FILE_DATE = "WRITE_FILE_DATE";
    private static final String PAYMENT_DUE_DATE = "PAYMENT_DUE_DATE";
    private static final String BANK_RECEPTION_DATE = "BANK_RECEPTION_DATE";
    private static final String BANK_SENT_FLAG = "BANK_SENT_FLAG";
    private static final String PAID_BY_BANK_FLAG = "PAID_BY_BANK_FLAG";
    private static final String SENT_TO_BANK_DATE = "SENT_TO_BANK_DATE";
    private static final String BANK_RECEIVED_FLAG = "BANK_RECEIVED_FLAG";
    private static final String PAID_BY_BANK_DATE = "PAID_BY_BANK_DATE";
    private static final String CLOUSURE_DATE = "CLOUSURE_DATE";
    private static final String FILE_NAME = "FILE_NAME";
    private static final String VALIDATED = "VALIDATED";
    private static final String TOTAL_AMOUNT = "TOTAL_AMOUNT";
    private static final String LIQUIDATION_DATE = "LIQUIDATION_DATE";
    private static final String BLOCK_CLOUSURE = "BLOCK_CLOUSURE";
    private static final String RETURNED_FLAG = "RETURNED_FLAG";
    private static final String RETURNED_DATE = "RETURNED_DATE";
    private static final String RETURNED_MOTIVE = "RETURNED_MOTIVE";
    private static final String PAYMENT = "PAYMENT";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String CANCELED_DATETIME = "CANCELED_DATETIME";
    private static final String CANCELED_USER = "CANCELED_USER";
    private static final String BANK_ID = "BANK_ID";
    private static final String BANK_ID_SERVICE = "BANK_ID_SERVICE";

    private static final String[] fields = 
    { ACC_ID, SUB_ID, SEC_ID, APPLY_PERIOD_MONTH, APPLY_PERIOD_YEAR, 
      WRITE_FILE_DATE, PAYMENT_DUE_DATE, BANK_RECEPTION_DATE, BANK_SENT_FLAG, 
      PAID_BY_BANK_FLAG, SENT_TO_BANK_DATE, BANK_RECEIVED_FLAG, 
      PAID_BY_BANK_DATE, CLOUSURE_DATE, FILE_NAME, VALIDATED, TOTAL_AMOUNT, 
      LIQUIDATION_DATE, BLOCK_CLOUSURE, RETURNED_FLAG, RETURNED_DATE, 
      RETURNED_MOTIVE, PAYMENT, CREATED_DATETIME, CREATED_USER, 
      LAST_UPDATE_DATETIME, LAST_UPDATE_USER,CANCELED_DATETIME,CANCELED_USER, BANK_ID, BANK_ID_SERVICE};

    private HashMap pk;

    public HisDomiciliationCanceledDO() {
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
        setAccId(Long.parseLong((String)pk.get(ACC_ID)));
        setApplyPeriodMonth((String)pk.get(APPLY_PERIOD_MONTH));
        setApplyPeriodYear((String)pk.get(APPLY_PERIOD_YEAR));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ACC_ID, new Long(getAccId()));
        pk.put(APPLY_PERIOD_MONTH, getApplyPeriodMonth());
        pk.put(APPLY_PERIOD_YEAR, getApplyPeriodYear());
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisDomiciliationCanceledDO());
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long val) {
        put(ACC_ID, new Double(val));
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubId(long val) {
        put(SUB_ID, new Double(val));
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSecId(long val) {
        put(SEC_ID, new Double(val));
    }

    public String getApplyPeriodMonth() {
        return (String)get(APPLY_PERIOD_MONTH);
    }

    public void setApplyPeriodMonth(String val) {
        put(APPLY_PERIOD_MONTH, val);
    }

    public String getApplyPeriodYear() {
        return (String)get(APPLY_PERIOD_YEAR);
    }

    public void setApplyPeriodYear(String val) {
        put(APPLY_PERIOD_YEAR, val);
    }

    public Date getWriteFileDate() {
        Date lTmp = (Date)get(WRITE_FILE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setWriteFileDate(Date date) {
        put(WRITE_FILE_DATE, date);
    }

    public Date getPaymentDueDate() {
        Date lTmp = (Date)get(PAYMENT_DUE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setPaymentDueDate(Date date) {
        put(PAYMENT_DUE_DATE, date);
    }

    public Date getBankReceptionDate() {
        Date lTmp = (Date)get(BANK_RECEPTION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setBankReceptionDate(Date date) {
        put(BANK_RECEPTION_DATE, date);
    }

    public String getBankSentFlag() {
        return (String)get(BANK_SENT_FLAG);
    }

    public void setBankSentFlag(String val) {
        put(BANK_SENT_FLAG, val);
    }

    public String getPaidByBankFlag() {
        return (String)get(PAID_BY_BANK_FLAG);
    }

    public void setPaidByBankFlag(String val) {
        put(PAID_BY_BANK_FLAG, val);
    }

    public Date getSentToBankDate() {
        Date lTmp = (Date)get(SENT_TO_BANK_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setSentToBankDate(Date date) {
        put(SENT_TO_BANK_DATE, date);
    }

    public String getBankReceivedFlag() {
        return (String)get(BANK_RECEIVED_FLAG);
    }

    public void setBankReceivedFlag(String val) {
        put(BANK_RECEIVED_FLAG, val);
    }

    public Date getPaidByBankDate() {
        Date lTmp = (Date)get(PAID_BY_BANK_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setPaidByBankDate(Date date) {
        put(PAID_BY_BANK_DATE, date);
    }

    public Date getClousureDate() {
        Date lTmp = (Date)get(CLOUSURE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setClousureDate(Date date) {
        put(CLOUSURE_DATE, date);
    }

    public String getFileName() {
        return (String)get(FILE_NAME);
    }

    public void setFileName(String val) {
        put(FILE_NAME, val);
    }

    public String getValidated() {
        return (String)get(VALIDATED);
    }

    public void setValidated(String val) {
        put(VALIDATED, val);
    }

    public double getTotalAmount() {
        Double dTmp = (Double)get(TOTAL_AMOUNT);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalAmount(double val) {
        put(TOTAL_AMOUNT, new Double(val));
    }

    public Date getLiquidationDate() {
        Date lTmp = (Date)get(LIQUIDATION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLiquidationDate(Date date) {
        put(LIQUIDATION_DATE, date);
    }

    public String getBlockClousure() {
        return (String)get(BLOCK_CLOUSURE);
    }

    public void setBlockClousure(String val) {
        put(BLOCK_CLOUSURE, val);
    }

    public String getReturnedFlag() {
        return (String)get(RETURNED_FLAG);
    }

    public void setReturnedFlag(String val) {
        put(RETURNED_FLAG, val);
    }

    public Date getReturnedDate() {
        Date lTmp = (Date)get(RETURNED_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setReturnedDate(Date date) {
        put(RETURNED_DATE, date);
    }

    public String getReturnedMotive() {
        return (String)get(RETURNED_MOTIVE);
    }

    public void setReturnedMotive(String val) {
        put(RETURNED_MOTIVE, val);
    }


    public String getPayment() {
        return (String)get(PAYMENT);
    }

    public void setPayment(String val) {
        put(PAYMENT, val);
    }

    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDatetime(Date date) {
        put(CREATED_DATETIME, date);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String val) {
        put(CREATED_USER, val);
    }

    public Date getLastUpdateDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDatetime(Date date) {
        put(LAST_UPDATE_DATETIME, date);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setLastUpdateUser(String val) {
        put(LAST_UPDATE_USER, val);
    }
    /////
    
     public Date getCanceledDatetime() {
         Date lTmp = (Date)get(CANCELED_DATETIME);
         if (lTmp != null)
             return lTmp;
         return null;
     }

     public void setCanceledDatetime(Date date) {
         put(CANCELED_DATETIME, date);
     }

     public String getCanceledUser() {
         return (String)get(CANCELED_USER);
     }

     public void setCanceledUser(String val) {
         put(CANCELED_USER, val);
     }
     
     //
     
    public long getBankId() {
          Double lTmp = (Double)get(BANK_ID);
          if (lTmp != null)
              return lTmp.longValue();
          return 0L;
    }

    public void setBankId(long val) {
          put(BANK_ID, new Double(val));
    }
    public long getBankIdService() {
        Double lTmp = (Double)get(BANK_ID_SERVICE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBankIdService(long val) {
        put(BANK_ID_SERVICE, new Double(val));
    }

}

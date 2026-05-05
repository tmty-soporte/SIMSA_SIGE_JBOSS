package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class CFDIPaymentsStatusDO extends DataObject{
    public CFDIPaymentsStatusDO() {
    }
    
    private static final String CLASS_NAME = "com.tecmty.bean.CFDIPaymentsStatusDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CFDI_PAYMENTS_STATUS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PROCESS_PAYMENT_NUM = "PROCESS_PAYMENT_NUM";
    private static final String PAYMENT_STATUS = "PAYMENT_STATUS";
    private static final String STARTED_DATETIME = "STARTED_DATETIME";
    private static final String STARTED_USER = "STARTED_USER"; 
    private static final String TOTAL_PROCESS = "TOTAL_PROCESS";
    private static final String PAYMENTS_PROCESED = "PAYMENTS_PROCESED";
    private static final String PAYMENTS_FAILED = "PAYMENTS_FAILED"; 
    private static final String FINISH_DATE = "FINISH_DATE";
    
    private static final String[] fields = 
    { PROCESS_PAYMENT_NUM, PAYMENT_STATUS, STARTED_DATETIME, STARTED_USER,TOTAL_PROCESS, PAYMENTS_PROCESED,PAYMENTS_FAILED, FINISH_DATE};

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
        setProcessPaymentNum(Long.parseLong((String)pk.get(PROCESS_PAYMENT_NUM)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PROCESS_PAYMENT_NUM, new Long(getProcessPaymentNum()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CFDIPaymentsStatusDO());
    }

    public void setProcessPaymentNum(long bankId) {
        put(PROCESS_PAYMENT_NUM, new Double(bankId));
    }

    public long getProcessPaymentNum() {
        Double lTmp = (Double)get(PROCESS_PAYMENT_NUM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentStatus(String paymentStatus) {
        put(PAYMENT_STATUS, paymentStatus);
    }

    public String getPaymentStatus() {
        return (String)get(PAYMENT_STATUS);
    }
    
    public Date getStartedDateTime() {
        Date lTmp = (Date)get(STARTED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setStartedDateTime(Date startedDateTime) {
        put(STARTED_DATETIME, startedDateTime);
    }

    public void setStartedUser(String lastUpdateUser) {
        put(STARTED_USER, lastUpdateUser);
    }
    
    public String getStartedUser() {
        return (String)get(STARTED_USER);
    }
    
    public void setTotalProcess(long total) {
        put(TOTAL_PROCESS, new Double(total));
    }

    public long getTotalProcess() {
        Double lTmp = (Double)get(TOTAL_PROCESS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setPaymentsProcesed(long paymentProcess) {
        put(PAYMENTS_PROCESED, new Double(paymentProcess));
    }

    public long getPaymentProcesed() {
        Double lTmp = (Double)get(PAYMENTS_PROCESED);
        if (lTmp != null)
            return lTmp.longValue(); 
        return 0L;
    } 
    
    public Date getFinishDate() {
        Date lTmp = (Date)get(FINISH_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setFinishDate(Date finishDate) {
        put(FINISH_DATE, finishDate);
    } 
    
    public void setPaymentsFailed(long paymentFailed) {
        put(PAYMENTS_FAILED, new Double(paymentFailed));
    }

    public long getPaymentsFailed() {
        Double lTmp = (Double)get(PAYMENTS_FAILED);
        if (lTmp != null)
            return lTmp.longValue(); 
        return 0L;
    }
    
    
}

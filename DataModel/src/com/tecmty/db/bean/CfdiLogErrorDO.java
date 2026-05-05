package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CfdiLogErrorDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CfdiLogErrorDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CFDI_LOG_ERROR";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PROCESS_INVOICE_NUM = "PROCESS_INVOICE_NUM";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String ACC_ID = "ACC_ID";
    private static final String ERROR_MESSAGE = "ERROR_MESSAGE";
    private static final String ERROR_DATE = "ERROR_DATE";
    private static final String FOL_ID = "FOL_ID";
    private static final String PROCESS_PAYMENT_NUM = "PROCESS_PAYMENT_NUM";
    private static final String XML_ID = "XML_ID";

    private static final String[] fields = 
    { PROCESS_INVOICE_NUM, CCC_PERIOD, ACC_ID, ERROR_MESSAGE, ERROR_DATE, FOL_ID, PROCESS_PAYMENT_NUM, XML_ID };

    private HashMap pk;

    public CfdiLogErrorDO() {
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
        setProcessInvoiceNum(Long.parseLong((String)pk.get(PROCESS_INVOICE_NUM)));
        setAccId(Long.parseLong((String)pk.get(ACC_ID)));
        setFolId(Long.parseLong((String)pk.get(FOL_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PROCESS_INVOICE_NUM, new Long(getProcessInvoiceNum()));
        pk.put(ACC_ID, new Long(getAccId()));
        pk.put(FOL_ID, new Long(getFolId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CfdiLogErrorDO());
    }

    public long getProcessInvoiceNum() {
        Double dTmp = (Double)get(PROCESS_INVOICE_NUM);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setProcessInvoiceNum(long processInvoiceNum) {
        put(PROCESS_INVOICE_NUM, new Double(processInvoiceNum));
    }

    public long getAccId() {
        Double dTmp = (Double)get(ACC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public String getCccPeriod() {
        return (String)get(CCC_PERIOD);
    }

    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
    }

    public String getErrorMessage() {
        return (String)get(ERROR_MESSAGE);
    }

    public void setErrorMessage(String errorMessage) {
        put(ERROR_MESSAGE, errorMessage);
    }

    public Date getErrorDate() {
        Date lTmp = (Date)get(ERROR_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setErrorDate(Date errorDate) {
        put(ERROR_DATE, errorDate);
    }
    
    public long getFolId() {
        Double dTmp = (Double)get(FOL_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }
    
    public long getProcessPaymentNum() {
        Double dTmp = (Double)get(PROCESS_PAYMENT_NUM);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setProcessPaymentNum(long paymentNum) {
        put(PROCESS_PAYMENT_NUM, new Double(paymentNum));
    }
    
    public String getXmlId() {
        return (String)get(XML_ID);
    }

    public void setXmlId(String xmlId) {
        put(XML_ID, xmlId);
    }
}

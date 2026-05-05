package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class PendingInvoiceDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.PendingInvoiceDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "PENDING_INVOICE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String ACC_ID = "ACC_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String CANCELLATION_DATE = "CANCELLATION_DATE";
    private static final String CANCELLATION_USER = "CANCELLATION_USER";


    private static final String[] fields = 
    { CCC_PERIOD, ACC_ID, SUB_ID, SEC_ID, CANCELLATION_DATE, 
      CANCELLATION_USER, };


    private HashMap pk;

    public PendingInvoiceDO() {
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
        setCccPeriod((String)pk.get(ACC_ID));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ACC_ID, new Long(getAccId()));
        pk.put(CCC_PERIOD, getCccPeriod());
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PendingInvoiceDO());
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

    public long getSubId() {
        Double dTmp = (Double)get(SUB_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public long getSecId() {
        Double dTmp = (Double)get(SEC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public String getCccPeriod() {
        return (String)get(CCC_PERIOD);
    }

    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
    }

    public String getCancellationUser() {
        return (String)get(CANCELLATION_USER);
    }

    public void setCancellationUser(String cancellationUser) {
        put(CANCELLATION_USER, cancellationUser);
    }

    public Date getCancellationDate() {
        Date lTmp = (Date)get(CANCELLATION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCancellationDate(Date cancellationDate) {
        put(CANCELLATION_DATE, cancellationDate);
    }

}

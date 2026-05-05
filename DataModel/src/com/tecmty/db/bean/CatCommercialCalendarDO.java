package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatCommercialCalendarDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatCommercialCalendarDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_COMMERCIAL_CALENDAR";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String CCC_READ = "CCC_READ";
    private static final String CCC_VALIDATION = "CCC_VALIDATION";
    private static final String CCC_INVOICE = "CCC_INVOICE";
    private static final String CCC_PRINT_INVOICE = "CCC_PRINT_INVOICE";
    private static final String CCC_DELIVERY = "CCC_DELIVERY";
    private static final String CCC_DUE_DATE = "CCC_DUE_DATE";
    private static final String CCC_CUT_DATE = "CCC_CUT_DATE";
    private static final String CCC_STATUS = "CCC_STATUS";
    private static final String CCC_DOMICILIATION_DATE = 
        "CCC_DOMICILIATION_DATE";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";    


    private static final String[] fields = 
    { SUB_ID, SEC_ID, CCC_PERIOD, CCC_READ, CCC_VALIDATION, CCC_INVOICE, 
      CCC_PRINT_INVOICE, CCC_DELIVERY, CCC_DUE_DATE, CCC_CUT_DATE, CCC_STATUS, 
      CCC_DOMICILIATION_DATE,CREATED_USER,CREATED_DATETIME,LAST_UPDATE_USER,LAST_UPDATE_DATETIME };

    private HashMap pk;

    public CatCommercialCalendarDO() {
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
        setSubId(Long.parseLong((String)pk.get(SUB_ID)));
        setSecId(Long.parseLong((String)pk.get(SEC_ID)));
        setCccPeriod(((String)pk.get(CCC_PERIOD)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(SUB_ID, new Long(getSubId()));
        pk.put(SEC_ID, new Long(getSecId()));
        pk.put(CCC_PERIOD, new String(getCccPeriod()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatCommercialCalendarDO());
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

    public long getSubId() {
        Double dTmp = (Double)get(SUB_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
    }

    public String getCccPeriod() {
        return (String)get(CCC_PERIOD);

    }

    public void setCccRead(Date cccRead) {
        put(CCC_READ, cccRead);
    }

    public Date getCccRead() {
        Date dTmp = (Date)get(CCC_READ);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccValidation(Date cccValidation) {
        put(CCC_VALIDATION, cccValidation);
    }

    public Date getCccValidation() {
        Date dTmp = (Date)get(CCC_VALIDATION);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccInvoice(Date cccInvoice) {
        put(CCC_INVOICE, cccInvoice);
    }

    public Date getCccInvoice() {
        Date dTmp = (Date)get(CCC_INVOICE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccPrintInvoice(Date cccPrintInvoice) {
        put(CCC_PRINT_INVOICE, cccPrintInvoice);
    }

    public Date getCccPrintInvoice() {
        Date dTmp = (Date)get(CCC_PRINT_INVOICE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccDelivery(Date cccDelivery) {
        put(CCC_DELIVERY, cccDelivery);
    }

    public Date getCccDelivery() {
        Date dTmp = (Date)get(CCC_DELIVERY);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccDueDate(Date cccDueDate) {
        put(CCC_DUE_DATE, cccDueDate);
    }

    public Date getCccDueDate() {
        Date dTmp = (Date)get(CCC_DUE_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccCutDate(Date cccCutDate) {
        put(CCC_CUT_DATE, cccCutDate);
    }

    public Date getCccCutDate() {
        Date dTmp = (Date)get(CCC_CUT_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccStatus(String cccStatus) {
        put(CCC_STATUS, cccStatus);
    }

    public String getCccStatus() {
        return (String)get(CCC_STATUS);

    }

    public void setCccDomiciliationDate(Date cccDomiciliationDate) {
        put(CCC_DOMICILIATION_DATE, cccDomiciliationDate);
    }

    public Date getCccDomiciliationDate() {
        Date dTmp = (Date)get(CCC_DOMICILIATION_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }
    public void setCreatedDatetime(Date CreatedDatetime) {
        put(CREATED_DATETIME, CreatedDatetime);
    }

    public Date getCreatedDatetime() {
        Date dTmp = (Date)get(CREATED_DATETIME);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCreatedUser(String CreatedUser) {
        put(CREATED_USER, CreatedUser);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setLastUpdateDatetime(Date LastUpdateDatetime) {
        put(LAST_UPDATE_DATETIME, LastUpdateDatetime);
    }

    public Date getLastUpdateDatetime() {
        Date dTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }
}


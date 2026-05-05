package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class FoliosDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.FoliosDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "FOLIOS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String FOL_ID = "FOL_ID";
    private static final String CLN_ID = "CLN_ID";
    private static final String FOL_REQ_TYPE = "FOL_REQ_TYPE";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String CLN_INVOICE_ID = "CLN_INVOICE_ID";
    private static final String INVOICE_DATETIME = "INVOICE_DATETIME";
    private static final String INVOICE_STATUS = "INVOICE_STATUS";
    private static final String INSYS_ID = "INSYS_ID";
    
   private static final String[] fields = { FOL_ID, CLN_ID, FOL_REQ_TYPE, CREATED_DATETIME, CREATED_USER, CLN_INVOICE_ID, INVOICE_DATETIME,INVOICE_STATUS, INSYS_ID};

    private HashMap pk;
    
    public void setLastUpdateDateTime(Date lastUpdateDateTime) {
        put(INVOICE_DATETIME, lastUpdateDateTime);
    }
    
    public void setLastUpdateUser(String lastUpdateUser) {
        put(INVOICE_DATETIME, lastUpdateUser);
    }

    public FoliosDO() {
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
        setFolId(Long.parseLong((String)pk.get(FOL_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(FOL_ID, new Long(getFolId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new FoliosDO());
    }

    public long getFolId() {
        Double lTmp = (Double)get(FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }

    public long getClnId() {
        Double lTmp = (Double)get(CLN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }

    public long getFolReqType() {
        Double lTmp = (Double)get(FOL_REQ_TYPE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFolReqType(long folReqType) {
        put(FOL_REQ_TYPE, new Double(folReqType));
    }

    public void setReqType(String reqType) {
        put(FOL_REQ_TYPE, reqType);
    }

    public String getReqType() {
        return (String)get(FOL_REQ_TYPE);
    }
    
    public Date getCreatedDateTime() {
        Date dTmp = (Date)get(CREATED_DATETIME);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCreatedDateTime(Date createdDateTime) {
        put(CREATED_DATETIME, createdDateTime);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }
    
    public long getClnInvoiceId() {
        Double lTmp = (Double)get(CLN_INVOICE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setClnInvoiceId(long clnId) {
        put(CLN_INVOICE_ID, new Double(clnId));
    }
    
    public Date getInvoiceDateTime() {
        Date dTmp = (Date)get(INVOICE_DATETIME);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setInvoiceDateTime(Date invoiceDateTime) {
        put(INVOICE_DATETIME, invoiceDateTime);
    }
    

    public String getInvoiceStatus() {
        return (String)get(INVOICE_STATUS);
    }
    
    public void setInvoiceStatus(String invoiceStatus) {
        put(INVOICE_STATUS, invoiceStatus);
    }
    
    public void setInsysId(long insysId) {
        put(INSYS_ID, new Double(insysId));
    }
    public long getInsysId() {
        Double dTmp = (Double)get(INSYS_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }
}


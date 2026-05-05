package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisInvoiceFoliosCancelledDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.HisInvoiceFoliosCancelledDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_INVOICE_FOLIOS_CANCELLED";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String FOL_ID = "FOL_ID";
    private static final String CLN_INVOICE_ID = "CLN_INVOICE_ID";
    private static final String CANCELLED_DATETIME = "CANCELLED_DATETIME";
    private static final String CANCELLED_USER = "CANCELLED_USER";
    private static final String INVOICE_ID = "INVOICE_ID";
    private static final String XML_RESPONSE = "XML_RESPONSE";
    private static final String UUID = "UUID";


    private static final String[] fields = 
    { FOL_ID, CLN_INVOICE_ID, CANCELLED_DATETIME, CANCELLED_USER, INVOICE_ID, 
      XML_RESPONSE, UUID };

    private HashMap pk;

    public HisInvoiceFoliosCancelledDO() {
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
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisInvoiceFoliosCancelledDO());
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

    public long getClnInvoiceId() {
        Double dTmp = (Double)get(CLN_INVOICE_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setClnInvoiceId(long clnInvoiceId) {
        put(CLN_INVOICE_ID, new Double(clnInvoiceId));
    }

    public long getInvoiceId() {
        Double dTmp = (Double)get(INVOICE_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setInvoiceId(long invoiceId) {
        put(INVOICE_ID, new Double(invoiceId));
    }

    public String getCancelledUser() {
        return (String)get(CANCELLED_USER);
    }

    public void setCancelledUser(String cancelledUser) {
        put(CANCELLED_USER, cancelledUser);
    }

    public Date getCancelledDatetime() {
        Date lTmp = (Date)get(CANCELLED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCancelledDatetime(Date cancelledDatetime) {
        put(CANCELLED_DATETIME, cancelledDatetime);
    }

    public String getXmlResponse() {
        return (String)get(XML_RESPONSE);
    }

    public void setXmlResponse(String xmlResponse) {
        put(XML_RESPONSE, xmlResponse);
    }
    public String getUUID() {
        return (String)get(UUID);
    }

    public void setUUID(String uuid) {
        put(UUID, uuid);
    }
}

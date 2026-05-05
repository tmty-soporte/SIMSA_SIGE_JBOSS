package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisCreditNoteCancelledDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.HisCreditNoteCancelledDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_CREDIT_NOTE_CANCELLED";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CNOTE_ID = "CNOTE_ID";
    private static final String CANCELLATION_DATE = "CANCELLATION_DATE";
    private static final String CANCELLATION_USER = "CANCELLATION_USER";
    private static final String XML_RESPONSE = "XML_RESPONSE";
    private static final String UUID = "UUID";


    private static final String[] fields = 
    { CNOTE_ID, CANCELLATION_DATE, CANCELLATION_USER, XML_RESPONSE,UUID };

    private HashMap pk;

    public HisCreditNoteCancelledDO() {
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
        setCnoteId(Long.parseLong((String)pk.get(CNOTE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CNOTE_ID, new Long(getCnoteId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisCreditNoteCancelledDO());
    }

    public long getCnoteId() {
        Double dTmp = (Double)get(CNOTE_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCnoteId(long cnoteId) {
        put(CNOTE_ID, new Double(cnoteId));
    }

    public String getCancellationUser() {
        return (String)get(CANCELLATION_USER);
    }

    public void setCancellationUser(String cancellationUser) {
        put(CANCELLATION_USER, cancellationUser);
    }

    public String getXmlResponse() {
        return (String)get(XML_RESPONSE);
    }

    public void setXmlResponse(String xmlResponse) {
        put(XML_RESPONSE, xmlResponse);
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
    
    public String getUUID() {
        return (String)get(UUID);
    }

    public void setUUID(String uuid) {
        put(UUID, uuid);
    }
}
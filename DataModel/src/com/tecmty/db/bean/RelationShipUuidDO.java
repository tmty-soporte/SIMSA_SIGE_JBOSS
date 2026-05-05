package com.tecmty.db.bean;
import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class RelationShipUuidDO extends DataObject {

    private static final String CLASS_NAME = "com.tecmty.bean.RelationShipUuidDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "RELATIONSHIP_UUID";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
       
    private static final String MAIN_UUID = "MAIN_UUID";
    private static final String TYPE_MAIN_UUID = "TYPE_MAIN_UUID";
    private static final String TYPE_RELATED_UUID = "TYPE_RELATED_UUID";
    private static final String RELATED_UUID = "RELATED_UUID";
    private static final String TYPE_RELATION = "TYPE_RELATION";
    private static final String CANCELLED_FLAG = "CANCELLED_FLAG";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String CNOTE_ID = "CNOTE_ID";
    private static final String INVOICE_ID = "INVOICE_ID";
    private static final String PENDING_CNOTE_FLAG = "PENDING_CNOTE_FLAG";
    private static final String PAYMENT_ID = "PAYMENT_ID";
    private static final String PROC_INVOICE_FLAG = "PROC_INVOICE_FLAG";
    //me quede agregando los parametros de la nueva tabla RELATIONSHIP . SE VOLVIO A HACER ESA TABLA CON NUEVOS CAMPOS.
    private static final String[] fields = 
    {   MAIN_UUID, TYPE_MAIN_UUID, TYPE_RELATED_UUID, RELATED_UUID,TYPE_RELATION, CANCELLED_FLAG, CREATED_USER , CREATED_DATETIME, 
        LAST_UPDATE_USER, LAST_UPDATE_DATETIME, CNOTE_ID, INVOICE_ID, PENDING_CNOTE_FLAG, PAYMENT_ID, PROC_INVOICE_FLAG };

    private HashMap pk;

    public RelationShipUuidDO() {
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
        setMainUUID(String.valueOf(pk.get(MAIN_UUID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(MAIN_UUID, new Long(getRelationId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new RelationShipUuidDO());
    }

    public long getRelationId() {
        Double lTmp = (Double)get(MAIN_UUID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRelationId(long relationId) {
        put(MAIN_UUID, new Double(relationId));
    }

    public String getMainUUID() {
        return (String)get(MAIN_UUID);
    }
    public void setMainUUID(String MainUUID) {
        put(MAIN_UUID, MainUUID);
    }


    public String getTypeMainUUID() {
        return (String)get(TYPE_MAIN_UUID);
    }


    public void setTypeMainUUID(String typeMainUUID) {
        put(TYPE_MAIN_UUID, typeMainUUID);
    }
    
    public void setTypeRelatedUUID(String typeRelatedUUID) {
        put(TYPE_RELATED_UUID, typeRelatedUUID);
    } 
    
    public String getTypeRelatedUUID() {
        return (String)get(TYPE_RELATED_UUID);
    }


    public void setRelatedUUID(String relatedUUID) {
        put(RELATED_UUID, relatedUUID);
    }
    
    public String getRelatedUUID() {
        return (String)get(RELATED_UUID);
    }
    
    public void setTypeRelation(String typeRelation) {
        put(TYPE_RELATION, typeRelation);
    }
    
    public String getTypeRelation() {
        return (String)get(TYPE_RELATION);
    }
    
    public long getCancelledFlag() {
        Double lTmp = (Double)get(CANCELLED_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCancelledFlag(long cancelFlag) {
        put(CANCELLED_FLAG, new Double(cancelFlag));
    }


    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }
    
    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }
    

    public void setCreatedDatetime(Date createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
    }
    
    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public void setLastUpUser(String LastUpUser) {
        put(LAST_UPDATE_USER, LastUpUser);
    }
    
    public String getLastUpUser() {
        return (String)get(LAST_UPDATE_USER);
    }
    
    public void setLastUpDatetime(Date LastUpDatetime) {
        put(LAST_UPDATE_DATETIME, LastUpDatetime);
    }
    
    public Date getLastUpDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public String getcNoteId() {
        return (String)get(CNOTE_ID);
    }

    public void setcNoteId(String CnOTEId) {
        put(CNOTE_ID, CnOTEId);
    }
    
    public String getInvoiceId() {
        return (String)get(INVOICE_ID);
    }

    public void setInvoiceId(String invoiceId) {
        put(INVOICE_ID, invoiceId);
    }
    
    public long getPendingCnoteFlag() {
        Double lTmp = (Double)get(PENDING_CNOTE_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPendingCnoteFlag(long pending_cnote) {
        put(PENDING_CNOTE_FLAG, new Double(pending_cnote));
    } 
    
    public long getPaymentId() {
        Double lTmp = (Double)get(PAYMENT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentId(long paymentId) {
        put(PAYMENT_ID, new Double(paymentId));
    } 
    
    public long getProcInvoiceFlag() {
        Double lTmp = (Double)get(PROC_INVOICE_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setProcInvoiceFlag(long procInvoiceFlag) {
        put(PROC_INVOICE_FLAG, new Double(procInvoiceFlag));
    }
    
}

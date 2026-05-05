package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class RelatedPaymentsUuidDO extends DataObject{

    private static final String CLASS_NAME = "com.tecmty.bean.RelatedPaymentsUuidDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "RELATED_PAYMENTS_UUID";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
       
    private static final String MAIN_UUID = "MAIN_UUID";
    private static final String TYPE_MAIN_UUID = "TYPE_MAIN_UUID";
    private static final String TYPE_RELATED_UUID = "TYPE_RELATED_UUID";
    private static final String RELATED_UUID = "RELATED_UUID";
    private static final String CANCELLED_FLAG = "CANCELLED_FLAG";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String PAYMENT_ID = "PAYMENT_ID";
    private static final String PREV_BALANCE = "PREV_BALANCE"; 
    private static final String PAYMENT_AMOUNT = "PAYMENT_AMOUNT";
    private static final String NEW_BALANCE = "NEW_BALANCE";
    private static final String SERIE = "SERIE";
    private static final String FOLIO = "FOLIO";
    
    //me quede agregando los parametros de la nueva tabla RELATIONSHIP . SE VOLVIO A HACER ESA TABLA CON NUEVOS CAMPOS.
    private static final String[] fields = 
    {MAIN_UUID, TYPE_MAIN_UUID, TYPE_RELATED_UUID, RELATED_UUID, CANCELLED_FLAG, CREATED_USER , CREATED_DATETIME, LAST_UPDATE_USER, 
     LAST_UPDATE_DATETIME, PAYMENT_ID, PREV_BALANCE, PAYMENT_AMOUNT, NEW_BALANCE, SERIE, FOLIO };

    private HashMap pk;

    public RelatedPaymentsUuidDO() {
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
        return buildFromDO(hmOrg, new RelatedPaymentsUuidDO());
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
    
    public long getPaymentId() {
        Double lTmp = (Double)get(PAYMENT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentId(long paymentId)  {
        put(PAYMENT_ID, new Double(paymentId));
    }
    
    public void setPrevBalance(double prevBalance) {
        put(PREV_BALANCE, new Double(prevBalance));
    }

    public double getPrevBalance() {
        Double dTmp = (Double)get(PREV_BALANCE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }
    
    public void setPaymentAmount(double paymentAmount) {
        put(PAYMENT_AMOUNT, new Double(paymentAmount));
    }

    public double getPaymentAmount() {
        Double dTmp = (Double)get(PAYMENT_AMOUNT);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }
    
    public void setNewBalance(double newBalance) {
        put(NEW_BALANCE, new Double(newBalance));
    }

    public double getNewBalance() {
        Double dTmp = (Double)get(NEW_BALANCE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }
    
    public void setSerie(String Serie) {
        put(SERIE, Serie);
    }
    
    public String getSerie() {
        return (String)get(SERIE);
    }
    
    public void setFolio(String folio) {
        put(FOLIO, folio);
    }
    
    public String getFolio() {
        return (String)get(FOLIO);
    }
}

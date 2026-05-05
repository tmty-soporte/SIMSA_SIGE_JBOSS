package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatCreditCardDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatCreditCardDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_CREDIT_CARD"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String ACC_ID = "ACC_ID";
    private static final String CC_ID="CC_ID";
    private static final String BAT_ID = "BAT_ID";
    private static final String BANK_ID = "BANK_ID";
    private static final String CC_REFERENCE_NUM = "CC_REFERENCE_NUM";
    private static final String CC_BANK_ACCOUNT = "CC_BANK_ACCOUNT";
    private static final String CC_BANK_ACC_OWNER = "CC_BANK_ACC_OWNER";
    private static final String CC_ADDED_DATE = "CC_ADDED_DATE";
    private static final String CC_REMOVED_DATE = "CC_REMOVED_DATE";
    private static final String CC_STATUS = "CC_STATUS";
    private static final String CC_CONSUMPTION_LIMIT = "CC_CONSUMPTION_LIMIT";
    private static final String CC_NOTES = "CC_NOTES";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String CC_ORIGIN = "CC_ORIGIN";
    private static final String CC_CLAV_SEG = "CC_CLAV_SEG";
    private static final String CC_OBSERV = "CC_OBSERV";
    private static final String EXPIRE_MMYY = "EXPIRE_MMYY";
    private static final String BANK_ID_SERVICE = "BANK_ID_SERVICE";
    
    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { ACC_ID,CC_ID, BAT_ID, BANK_ID, CC_REFERENCE_NUM, CC_BANK_ACCOUNT, 
      CC_BANK_ACC_OWNER, CC_ADDED_DATE, CC_REMOVED_DATE, CC_STATUS, 
      CC_CONSUMPTION_LIMIT, CC_NOTES, CREATED_DATETIME, CREATED_USER, 
      LAST_UPDATE_DATETIME, LAST_UPDATE_USER, CC_ORIGIN,CC_CLAV_SEG,CC_OBSERV,EXPIRE_MMYY, BANK_ID_SERVICE };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatCreditCardDO() {
    }

    public String getClassName() {
        return CLASS_NAME;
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

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatCreditCardDO());
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ACC_ID, new Long(getAccId()));
    }

    protected void setPk(HashMap pk) {
        setAccId(Long.parseLong((String)pk.get(ACC_ID)));
        setPk();
    }

    
    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setCcId(long ccId) {
        put(CC_ID, new Double(ccId));
    }

    public long getCcId() {
        Double lTmp = (Double)get(CC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBatId(long batId) {
        put(BAT_ID, new Double(batId));
    }

    public long getBatId() {
        Double lTmp = (Double)get(BAT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBankId(long bankId) {
        put(BANK_ID, new Double(bankId));
    }

    public long getBankId() {
        Double lTmp = (Double)get(BANK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCcReferenceNum(String ccReferenceNum) {
        put(CC_REFERENCE_NUM, ccReferenceNum);
    }

    public String getCcReferenceNum() {
        return (String)get(CC_REFERENCE_NUM);
    }
    
    public void setCcBankAccount(String ccBankAccount){
        put(CC_BANK_ACCOUNT, ccBankAccount);
    }
    public String getCcBankAccount(){
        return (String)get(CC_BANK_ACCOUNT);
    }

    public void setCcBankAccOwner(String ccBankAccOwner) {
        put(CC_BANK_ACC_OWNER, ccBankAccOwner);
    }

    public String getCcBankAccOwner() {
        return (String)get(CC_BANK_ACC_OWNER);
    }

    public void setCcAddedDate(Date ccAddedDate) {
        put(CC_ADDED_DATE, ccAddedDate);
    }

    public Date getCcAddedDate() {
        Date dTmp = (Date)get(CC_ADDED_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCcRemovedDate(Date ccRemovedDate) {
        put(CC_REMOVED_DATE, ccRemovedDate);
    }

    public Date getCcRemovedDate() {
        Date dTmp = (Date)get(CC_REMOVED_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCcStatus(String ccStatus) {
        put(CC_STATUS, ccStatus);
    }

    public String getCcStatus() {
        return (String)get(CC_STATUS);
    }
    
    public void setCcConsumptionLimit(double ccConsumptionLimit) {
        put(CC_CONSUMPTION_LIMIT, new Double(ccConsumptionLimit));
    }

    public double getCcConsumptionLimit() {
        Double lTmp = (Double)get(CC_CONSUMPTION_LIMIT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }



    public void setCcNotes(String ccNotes) {
        put(CC_NOTES, ccNotes);
    }

    public String getCcNotes() {
        return (String)get(CC_NOTES);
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

    public void setCcOrigin(String ccNotes) {
        put(CC_ORIGIN, ccNotes);
    }

    public String getCcOrigin() {
        return (String)get(CC_ORIGIN);
    }
    public void setCcClavSeg(long ccClavSeg) {
        put(CC_CLAV_SEG, new Double(ccClavSeg));
    }

    public long getCcClavSeg() {
        Double lTmp = (Double)get(CC_CLAV_SEG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCcObserv(String ccObserv) {
        put(CC_OBSERV, ccObserv);
    }

    public String getCcObserv() {
        return (String)get(CC_OBSERV);
    }
    
    public void setExpireMmyy(String expireMmyy) {
        put(EXPIRE_MMYY, expireMmyy);
    }

    public String getExpireMmyy() {
        return (String)get(EXPIRE_MMYY);
    }
    
    public void setBankIdService(long bankIdService) {
        put(BANK_ID_SERVICE, new Double(bankIdService));
    }

    public long getBankIdService() {
        Double lTmp = (Double)get(BANK_ID_SERVICE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}

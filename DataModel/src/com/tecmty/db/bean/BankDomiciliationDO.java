package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class BankDomiciliationDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.BankDomiciliationDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "BANK_DOMICILIATION";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ACC_ID = "ACC_ID";
    private static final String BANK_ID = "BANK_ID";
    private static final String BAT_ID = "BAT_ID";
    private static final String BD_REFERENCE_NUM = "BD_REFERENCE_NUM";
    private static final String BD_BANK_ACCOUNT = "BD_BANK_ACCOUNT";
    private static final String BD_BANK_ACC_OWNER = "BD_BANK_ACC_OWNER";
    private static final String BD_ADDED_DATE = "BD_ADDED_DATE";
    private static final String BD_REMOVED_DATE = "BD_REMOVED_DATE";
    private static final String BD_STATUS = "BD_STATUS";
    private static final String BD_CONSUMPTION_LIMIT = "BD_CONSUMPTION_LIMIT";
    private static final String BD_NOTES = "BD_NOTES";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String BD_ORIGIN = "BD_ORIGIN";
    private static final String BANK_ID_SERVICE = "BANK_ID_SERVICE";
    private static final String BANK_DESCRIPTION = "BANK_DESCRIPTION";

    private static final String[] fields = 
    { ACC_ID, BANK_ID, BAT_ID, BD_REFERENCE_NUM, BD_BANK_ACCOUNT, 
      BD_BANK_ACC_OWNER, BD_ADDED_DATE, BD_REMOVED_DATE, BD_STATUS, 
      BD_CONSUMPTION_LIMIT, BD_NOTES, CREATED_DATETIME, CREATED_USER, 
      LAST_UPDATE_DATETIME, LAST_UPDATE_USER, BD_ORIGIN, BANK_ID_SERVICE, BANK_DESCRIPTION };

    private HashMap pk;

    public BankDomiciliationDO() {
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
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ACC_ID, new Long(getAccId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new BankDomiciliationDO());
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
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

    public void setBatId(long batId) {
        put(BAT_ID, new Double(batId));
    }

    public long getBatId() {
        Double lTmp = (Double)get(BAT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBdReferenceNum(String bdReferenceNum) {
        put(BD_REFERENCE_NUM, bdReferenceNum);
    }

    public String getBdReferenceNum() {
        return (String)get(BD_REFERENCE_NUM);
    }

    /*public void setBdBankAccount(long bdBankAccount) {
        put(BD_BANK_ACCOUNT, new Double(bdBankAccount));
    }

    public long getBdBankAccount() {
        Double lTmp = (Double)get(BD_BANK_ACCOUNT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }*/
    
    public String getBdBankAccount() {
        return (String)get(BD_BANK_ACCOUNT);
    }
    
    public void setBdBankAccount(String bdBankAccount) {
        put(BD_BANK_ACCOUNT, bdBankAccount);
    }
    
    public void setBdBankAccOwner(String bdBankAccOwner) {
        put(BD_BANK_ACC_OWNER, bdBankAccOwner);
    }

    public String getBdBankAccOwner() {
        return (String)get(BD_BANK_ACC_OWNER);
    }

    public void setBdAddedDate(Date bdAddedDate) {
        put(BD_ADDED_DATE, bdAddedDate);
    }

    public Date getBdAddedDate() {
        Date dTmp = (Date)get(BD_ADDED_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setBdRemovedDate(Date bdRemovedDate) {
        put(BD_REMOVED_DATE, bdRemovedDate);
    }

    public Date getBdRemovedDate() {
        Date dTmp = (Date)get(BD_REMOVED_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setBdStatus(String bdStatus) {
        put(BD_STATUS, bdStatus);
    }

    public String getBdStatus() {
        return (String)get(BD_STATUS);
    }

    public void setBdConsumptionLimit(long bdConsumptionLimit) {
        put(BD_CONSUMPTION_LIMIT, new Double(bdConsumptionLimit));
    }

    public long getBdConsumptionLimit() {
        Double lTmp = (Double)get(BD_CONSUMPTION_LIMIT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBdNotes(String bdNotes) {
        put(BD_NOTES, bdNotes);
    }

    public String getBdNotes() {
        return (String)get(BD_NOTES);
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

    public void setBdOrigin(String bdNotes) {
        put(BD_ORIGIN, bdNotes);
    }

    public String getBdOrigin() {
        return (String)get(BD_ORIGIN);
    }
    
    public long getBankIdService() {
        Double lTmp = (Double)get(BANK_ID_SERVICE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBankIdService(long bankIdService) {
        put(BANK_ID_SERVICE, new Double(bankIdService));
    }
    
    public void setBankDescription(String bankDescription) {
        put(BANK_DESCRIPTION, bankDescription);
    }

    public String getBankDescription() {
        return (String)get(BANK_DESCRIPTION);
    }

}

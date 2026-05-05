package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class RegisterLogDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.RegisterLogDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "REGISTER_LOG";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String ACC_ID = "ACC_ID";
    private static final String LOT_ID = "LOT_ID";
    private static final String CLN_ID = "CLN_ID";
    private static final String TABLE_NAME = "TABLE_NAME";
    private static final String COLUMN_NAME = "COLUMN_NAME";
    private static final String OLD_VALUE = "OLD_VALUE";
    private static final String NEW_VALUE = "NEW_VALUE";
    private static final String DML_OPERATION = "DML_OPERATION";
    private static final String LAST_MODIFICATION_USER = 
        "LAST_MODIFICATION_USER";
    private static final String LAST_MODIFICATION_DATETIME = 
        "LAST_MODIFICATION_DATETIME";


    private static final String[] fields = 
    { ACC_ID, LOT_ID, CLN_ID, TABLE_NAME, COLUMN_NAME, OLD_VALUE, NEW_VALUE, 
      DML_OPERATION, LAST_MODIFICATION_DATETIME, LAST_MODIFICATION_USER };

    private HashMap pk;

    public RegisterLogDO() {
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
        return buildFromDO(hmOrg, new RegisterLogDO());
    }

    public String getAccId() {
        String sTmp = ACC_ID;
        if (sTmp != null)
            return sTmp;
        return "";
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public String getLotId() {
        String sTmp = LOT_ID;
        if (sTmp != null)
            return sTmp;
        return "";
    }

    public void setLotId(long lotId) {
        put(LOT_ID, new Double(lotId));
    }

    public String getClnId() {
        String sTmp = CLN_ID;
        if (sTmp != null)
            return sTmp;
        return "";
    }

    public void setClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }

    public String getTableName() {
        String sTmp = TABLE_NAME;
        if (sTmp != null)
            return sTmp;
        return "";
    }

    public void seTableName(String tableName) {
        put(TABLE_NAME, new String(tableName));
    }

    public String getColumnName() {
        String sTmp = COLUMN_NAME;
        if (sTmp != null)
            return sTmp;
        return "";
    }

    public void setColumnName(String columnName) {
        put(COLUMN_NAME, new String(columnName));
    }

    public String getOldValue() {
        String sTmp = OLD_VALUE;
        if (sTmp != null)
            return sTmp;
        return "";
    }

    public void setOldValue(String oldVAlue) {
        put(OLD_VALUE, new String(oldVAlue));
    }

    public String getNewValue() {
        String sTmp = NEW_VALUE;
        if (sTmp != null)
            return sTmp;
        return "";
    }

    public void setNewValue(String newVAlue) {
        put(NEW_VALUE, new String(newVAlue));
    }

    public String getDmlOperation() {
        String sTmp = DML_OPERATION;
        if (sTmp != null)
            return sTmp;
        return "";
    }

    public void setDmlOperation(String dmlOperation) {
        put(DML_OPERATION, new String(dmlOperation));
    }

    public void setLastModificationUser(String lastModificationUser) {
        put(LAST_MODIFICATION_USER, new String(lastModificationUser));
    }

    public Date getLastModificationUser() {
        Date sTmp = (Date)get(LAST_MODIFICATION_USER);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    /*  public void setLastModificationDatetime(String lastModificationDateTime) {
            put(LAST_MODIFICATION_DATETIME, new String(lastModificationDateTime));
    }
    public String getLastModificationDatetime() {
            String sTmp = LAST_MODIFICATION_DATETIME;
            if (sTmp != null)
                    return sTmp;
            return "";
    }
    */

    public void setLastModificationDatetime(long lastModificationDateTime) {
        put(LAST_MODIFICATION_DATETIME, new Double(lastModificationDateTime));
    }

    public Date getLastModificationDatetime() {
        Date dTmp = (Date)get(LAST_MODIFICATION_DATETIME);
        if (dTmp != null)
            return dTmp;
        return null;
    }
}



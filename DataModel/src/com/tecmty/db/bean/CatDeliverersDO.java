package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatDeliverersDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatDeliverersDO";
    
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "DELIVERERS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String DLV_ID = "DLV_ID";
    private static final String USER_ID = "USER_ID";
    private static final String DLV_STATUS = "DLV_STATUS";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LAST_UPDATE_DATE = "LAST_UPDATE_DATE";
    
    private static final String[] fields = 
    {DLV_ID, USER_ID, DLV_STATUS,CREATED_USER,CREATED_DATETIME,LAST_UPDATE_USER,LAST_UPDATE_DATE};


    private HashMap pk;
    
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
        setCatDlvId(Long.parseLong((String)pk.get(DLV_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(DLV_ID, new Long(getCatDlvId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatDeliverersDO());
    }
    /***-----------------DLV_ID-----------------***/
    public long getCatDlvId() {
        Double lTmp = (Double)get(DLV_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCatDlvId(long catDlvId) {
        put(DLV_ID, new Double(catDlvId));
    }
    /***-----------------USER_ID-----------------***/
    public String getCatDlvUserId() {
        return (String)get(USER_ID);
    }

    public void setCatDlvUserId(String catDlvUserId) {
        put(USER_ID, catDlvUserId);
    }
    /***-----------------DLV_STATUS-----------------***/
    public String getCatDlvStatus() {
        return (String)get(DLV_STATUS);
    }

    public void setCatDlvStatus(String catDlvStatus) {
        put(DLV_STATUS, catDlvStatus);

    }
    /***-----------------CREATED_USER-----------------***/
    public String getCatDlvCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCatDlvCreatedUser(String catDlvUserId) {
        put(CREATED_USER, catDlvUserId);
    }
    /***-----------------CREATED_DATETIME-----------------***/
    public String getCatDlvCreatedDateString() {
            String dTmp = Constants.DATE_FORMAT.format(getCatDlvCreatedDate());
            if (dTmp != null)
                return dTmp;
            return null;
    }
        
    public Date getCatDlvCreatedDate() {
            Date lTmp = (Date)get(CREATED_DATETIME);
            if (lTmp != null)
                return lTmp;
            return null;
    }

    public void setCatDlvCreatedDate(Date catDlvCreatedDate) {
            put(CREATED_DATETIME, catDlvCreatedDate);
    }
    /***-----------------LAST_UPDATE_USER-----------------***/
    public String getCatDlvUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setCatDlvUpdateUser(String catDlvUpdateUser) {
        put(LAST_UPDATE_USER, catDlvUpdateUser);
    }
    /***-----------------LAST_UPDATE_DATETIME-----------------***/
    public String getCatDlvUpdateDateString() {
            String dTmp = Constants.DATE_FORMAT.format(getCatDlvUpdateDate());
            if (dTmp != null)
                return dTmp;
            return null;
    }
        
    public Date getCatDlvUpdateDate() {
            Date lTmp = (Date)get(LAST_UPDATE_DATE);
            if (lTmp != null)
                return lTmp;
            return null;
    }

    public void setCatDlvUpdateDate(Date catDlvUpdateDate) {
            put(LAST_UPDATE_DATE, catDlvUpdateDate);
    }
}

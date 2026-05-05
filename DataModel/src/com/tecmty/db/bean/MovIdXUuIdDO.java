package com.tecmty.db.bean;
import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class MovIdXUuIdDO extends DataObject {

    private static final String CLASS_NAME = "com.tecmty.bean.MovIdXUuIdDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CFDI_MOV_ID_X_UUID";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
       
    private static final String MOV_ID = "MOV_ID";
    private static final String UUID = "UUID";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String[] fields = 
    {MOV_ID, UUID, CREATED_USER , CREATED_DATETIME, LAST_UPDATE_USER, LAST_UPDATE_DATETIME };

    private HashMap pk;

    public MovIdXUuIdDO() {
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
        setMovId(Long.parseLong((String)pk.get(MOV_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(MOV_ID, new Long(getMovId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new MovIdXUuIdDO());
    }

    public long getMovId() {
        Double lTmp = (Double)get(MOV_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMovId(long movId) {
        put(MOV_ID, new Double(movId));
    }
    
    public void setUUID(String uuid) {
        put(UUID, uuid);
    }
    
    public String getUUID() {
        return (String)get(UUID);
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
    
}

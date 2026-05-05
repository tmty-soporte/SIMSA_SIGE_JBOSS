package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatReadersDO extends DataObject {

    private static final String CLASS_NAME = "com.tecmty.bean.CatReadersDO";
    private static final String RDR_ID = "RDR_ID";
    private static final String USER_ID = "USER_ID";
    private static final String PASSWORD = "PASSWORD";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "READERS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;


    private HashMap pk;

    private static final String[] fields = { RDR_ID, USER_ID, PASSWORD };


    public CatReadersDO() {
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
        setRdrId(Long.parseLong((String)pk.get(RDR_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(RDR_ID, new Long(getRdrId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatReadersDO());
    }

    public long getRdrId() {
        Double lTmp = (Double)get(RDR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setRdrId(long rdrId) {
        put(RDR_ID, new Double(rdrId));
    }

    public String getUserId() {
        return (String)get(USER_ID);
    }

    public void setUserId(String userId) {
        put(USER_ID, userId);
    }
    
    public void setPassword(String password) {
        put(PASSWORD, password);
    }
    
    public String getPassword () {
        return (String) get(PASSWORD);
    }
}

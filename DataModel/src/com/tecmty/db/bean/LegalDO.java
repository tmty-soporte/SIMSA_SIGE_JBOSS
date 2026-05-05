package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class LegalDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.LegalDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "LEGAL";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String ACC_ID = "ACC_ID";
    private static final String CACT_ID = "CACT_ID";
    private static final String LDEPT_ID = "LDEPT_ID";
    private static final String COMMENTS = "COMMENTS";
    private static final String TOTAL_DUE = "TOTAL_DUE";
    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String STATUS = "STATUS";
    private static final String DELETE_DATETIME = "DELETE_DATETIME";


    private static final String[] fields = 
    { ACC_ID, CACT_ID, LDEPT_ID, COMMENTS, CREATED_DATETIME, CREATED_USER, 
      LAST_UPDATE_DATETIME, LAST_UPDATE_USER, TOTAL_DUE, DUE_MONTHS, STATUS, 
      DELETE_DATETIME };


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
        return buildFromDO(hmOrg, new LegalDO());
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

    public void setCactId(long cactId) {
        put(CACT_ID, new Double(cactId));
    }

    public long getCactId() {
        Double lTmp = (Double)get(CACT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLdeptId(long ldeptId) {
        put(LDEPT_ID, new Double(ldeptId));
    }

    public long getLdeptId() {
        Double lTmp = (Double)get(LDEPT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setComments(String comments) {
        put(COMMENTS, comments);
    }

    public String getComments() {
        return (String)get(COMMENTS);
    }

    public Date getCreatedDateTime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDateTime(Date createdDateTime) {
        put(CREATED_DATETIME, createdDateTime);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public Date getLastUpdateDateTime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDateTime(Date lastUpdateDateTime) {
        put(LAST_UPDATE_DATETIME, lastUpdateDateTime);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);

    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public void setDueMonths(long dueMonths) {
        put(DUE_MONTHS, new Double(dueMonths));
    }

    public long getDueMonths() {
        Double lTmp = (Double)get(DUE_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public double getTotalDue() {
        Double lTmp = (Double)get(TOTAL_DUE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setTotalDue(double totalDue) {
        put(TOTAL_DUE, new Double(totalDue));
    }

    public String getStatus() {
        return (String)get(STATUS);
    }

    public void setStatus(String status) {
        put(STATUS, status);
    }

    public Date getDeleteDatatime() {
        Date lTmp = (Date)get(DELETE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setDeleteDatatime(Date deleteDatatime) {
        put(DELETE_DATETIME, deleteDatatime);
    }
}

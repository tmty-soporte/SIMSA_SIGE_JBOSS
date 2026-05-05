package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class NoDebtCertDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.db.bean.NoDebtCertDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "NO_DEBT_CERT";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String NDC_ID = "NDC_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String NDC_STATUS = "NDC_STATUS";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";


    private static final String[] fields = 
    { NDC_ID, ACC_ID, NDC_STATUS, CREATED_DATETIME, LAST_UPDATE_DATETIME, 
      CREATED_USER, LAST_UPDATE_USER };

    private HashMap pk;

    public NoDebtCertDO() {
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
        setNdcId(Long.parseLong((String)pk.get(NDC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(NDC_ID, new Long(getNdcId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new NoDebtCertDO());
    }

    public long getNdcId() {
        Double lTmp = (Double)get(NDC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setNdcId(long ndcId) {
        put(NDC_ID, new Double(ndcId));
    }

    public long getAccId() {
        Double dTmp = (Double)get(ACC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public String getNdcStatus() {
        return (String)get(NDC_STATUS);
    }

    public void setNdcStatus(String ndcStatus) {
        put(NDC_STATUS, ndcStatus);
    }

    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDatetime(Date createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
    }

    public Date getLastUpdateDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDateTime(Date lastUpdateDate) {
        put(LAST_UPDATE_DATETIME, lastUpdateDate);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);

    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }


}

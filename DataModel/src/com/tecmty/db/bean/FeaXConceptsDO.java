package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class FeaXConceptsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.FeaXConceptsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "FEA_X_CONCEPT";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String FEA_ID = "FEA_ID";
    private static final String CON_ID = "CON_ID";
    private static final String FXC_DESCRIPTION = "FXC_DESCRIPTION";
    private static final String FXC_PRICE = "FXC_PRICE";
    private static final String FXC_AMOUNT = "FXC_AMOUNT";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";

    private static final String[] fields = 
    { FEA_ID, CON_ID, FXC_DESCRIPTION, FXC_PRICE, FXC_AMOUNT, CREATED_DATETIME, 
      CREATED_USER, LAST_UPDATE_DATETIME, LAST_UPDATE_USER };

    private int indexTemp = 0;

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
        setFeaId(Long.parseLong((String)pk.get(FEA_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(FEA_ID, new Long(getFeaId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new FeaXConceptsDO());
    }

    public void setFeaId(long feaId) {
        put(FEA_ID, new Double(feaId));
    }

    public long getFeaId() {
        Double lTmp = (Double)get(FEA_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFxcDescription(String description) {
        put(FXC_DESCRIPTION, description);
    }

    public String getFxcDescription() {
        return (String)get(FXC_DESCRIPTION);
    }

    public void setFxcPrice(double price) {
        put(FXC_PRICE, new Double(price));
    }

    public double getFxcPrice() {
        Double lTmp = (Double)get(FXC_PRICE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setFxcAmount(double amount) {
        put(FXC_AMOUNT, new Double(amount));
    }

    public double getFxcAmount() {
        Double lTmp = (Double)get(FXC_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);

    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDateTime(Date createdDatetime) {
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

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public void setIndexTemp(int indexTemp) {
        this.indexTemp = indexTemp;
    }

    public int getIndexTemp() {
        return indexTemp;
    }


}

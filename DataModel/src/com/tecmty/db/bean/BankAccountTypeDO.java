package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class BankAccountTypeDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatBanksDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_BANKS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String BAT_ID = "BAT_ID";
    private static final String BANK_ID = "BANK_ID";
    private static final String BAT_DESCRIPTION = "BAT_DESCRIPTION";
    private static final String BAT_LONGITUDE = "BAT_LONGITUDE";

    private static final String[] fields = 
    { BAT_ID, BANK_ID, BAT_DESCRIPTION, BAT_LONGITUDE };

    private HashMap pk;

    public BankAccountTypeDO() {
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
        setBatId(Long.parseLong((String)pk.get(BAT_ID)));
        setBankId(Long.parseLong((String)pk.get(BANK_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(BAT_ID, new Long(getBatId()));
        pk.put(BANK_ID, new Long(getBankId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new BankAccountTypeDO());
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

    public void setBatDescription(String batDescription) {
        put(BAT_DESCRIPTION, batDescription);
    }

    public String getBatDescription() {
        return (String)get(BAT_DESCRIPTION);
    }

    public void setBatLongitude(long batLongitude) {
        put(BAT_LONGITUDE, new Double(batLongitude));
    }

    public long getBatLongitude() {
        Double lTmp = (Double)get(BAT_LONGITUDE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}
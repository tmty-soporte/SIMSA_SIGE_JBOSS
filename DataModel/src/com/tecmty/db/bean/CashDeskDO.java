package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CashDeskDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CashDeskDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CASH_DESK";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CDSK_ID = "CDSK_ID";
    private static final String USER_ID = "USER_ID";

    private static final String[] fields = { CDSK_ID, USER_ID };

    private HashMap pk;

    public CashDeskDO() {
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
        setCdskId(Long.parseLong((String)pk.get(CDSK_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CDSK_ID, new Long(getCdskId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CashDeskDO());
    }

    public long getCdskId() {
        Double lTmp = (Double)get(CDSK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getUserId() {
        return (String)get(USER_ID);
    }

    public void setCdskId(long cdskId) {
        put(CDSK_ID, new Double(cdskId));
    }

    public void setUserId(String userId) {
        put(USER_ID, userId);
    }

}

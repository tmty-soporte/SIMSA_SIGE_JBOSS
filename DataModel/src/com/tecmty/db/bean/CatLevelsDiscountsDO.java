package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatLevelsDiscountsDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatLevelsDiscountsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_LEVELS_DISCOUNTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String LDISC_ID = "LDISC_ID";
    private static final String LDISC_DESCRIPTION = "LDISC_DESCRIPTION";
    private static final String LDISC_PERMITTED_PERCENT = 
        "LDISC_PERMITTED_PERCENT";
    private static final String LDISC_PERMITTED_AMOUNT = 
        "LDISC_PERMITTED_AMOUNT";
    private static final String LDISC_MAXIMUM_PARTIAL = 
        "LDISC_MAXIMUM_PARTIAL";
    private static final String LDISC_PERCENT_PARTIAL = 
        "LDISC_PERCENT_PARTIAL";
    private static final String LDISC_MWD = "LDISC_MWD";
    //private static final String LDISC_FLAG_DISCOUNT_LAG = "LDISC_FLAG_DISCOUNT_LAG";
    private static final String LDISC_STATUS = "LDISC_STATUS";
    private static final String LDISC_FREE_ALL = "LDISC_FREE_ALL";
    private static final String LDISC_COND_MONTHS = "LDISC_COND_MONTHS";

    private static final String[] fields =
    /*LDISC_FLAG_DISCOUNT_LAG,*/ { LDISC_ID, LDISC_DESCRIPTION, 
                                   LDISC_PERMITTED_PERCENT, 
                                   LDISC_PERMITTED_AMOUNT, 
                                   LDISC_MAXIMUM_PARTIAL, 
                                   LDISC_PERCENT_PARTIAL, LDISC_MWD, 
                                   LDISC_STATUS, LDISC_FREE_ALL, 
                                   LDISC_COND_MONTHS };


    private HashMap pk;

    public CatLevelsDiscountsDO() {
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
        setLdiscId(Long.parseLong((String)pk.get(LDISC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(LDISC_ID, new Long(getLdiscId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatLevelsDiscountsDO());
    }

    public long getLdiscId() {
        Double lTmp = (Double)get(LDISC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLdiscId(long pdiscId) {
        put(LDISC_ID, new Double(pdiscId));
    }

    public void setLdiscStatus(String ldiscStatus) {
        put(LDISC_STATUS, ldiscStatus);
    }

    public String getLdiscStatus() {
        return (String)get(LDISC_STATUS);
    }

    public String getLdiscDescription() {
        return (String)get(LDISC_DESCRIPTION);
    }

    public void setLdiscDescription(String ldiscDescription) {
        put(LDISC_DESCRIPTION, ldiscDescription);
    }

    public long getLdiscPermittedPercent() {
        Double dTmp = (Double)get(LDISC_PERMITTED_PERCENT);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setLdiscPermittedPercent(long ldiscPermittedPercent) {
        put(LDISC_PERMITTED_PERCENT, new Double(ldiscPermittedPercent));
    }

    public long getLdiscPermittedAmount() {
        Double dTmp = (Double)get(LDISC_PERMITTED_AMOUNT);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setLdiscPermittedAmount(long ldiscPermittedAmount) {
        put(LDISC_PERMITTED_AMOUNT, new Double(ldiscPermittedAmount));
    }

    public long getLdiscMaximumPartial() {
        Double dTmp = (Double)get(LDISC_MAXIMUM_PARTIAL);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setLdiscMaximumPartial(long ldiscMaximumPartial) {
        put(LDISC_MAXIMUM_PARTIAL, new Double(ldiscMaximumPartial));
    }

    public long getLdiscPercentPartial() {
        Double dTmp = (Double)get(LDISC_PERCENT_PARTIAL);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setLdiscPercentPartial(long ldiscPercentPartial) {
        put(LDISC_PERCENT_PARTIAL, new Double(ldiscPercentPartial));
    }

    public long getLdiscMWD() {
        Double dTmp = (Double)get(LDISC_MWD);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setLdiscMWD(long ldiscMWD) {
        put(LDISC_MWD, new Double(ldiscMWD));
    }

    public long getLdiscFreeAll() {
        Double dTmp = (Double)get(LDISC_FREE_ALL);
        if (dTmp != null)
            return dTmp.longValue();
        return -1;
    }

    public void setLdiscFreeAll(long LdiscFreeAll) {
        put(LDISC_FREE_ALL, new Double(LdiscFreeAll));
    }

    public long getLdiscCondMonths() {
        Double dTmp = (Double)get(LDISC_COND_MONTHS);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setLdiscCondMonths(long val) {
        put(LDISC_COND_MONTHS, new Double(val));
    }
    
}

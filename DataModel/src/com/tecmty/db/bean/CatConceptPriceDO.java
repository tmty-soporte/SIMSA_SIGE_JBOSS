package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatConceptPriceDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatConceptPriceDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CONCEPT_PRICE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    public static final String CON_ID = "CON_ID";
    private static final String RTE_ID = "RTE_ID";
    private static final String RAN_ID = "RAN_ID";
    private static final String CCP_PRICE = "CCP_PRICE";
    private static final String CCP_PERCENT_TAX1 = "CCP_PERCENT_TAX1";
    private static final String CCP_PERCENT_TAX2 = "CCP_PERCENT_TAX2";
    private static final String CCP_PERCENT_TAX3 = "CCP_PERCENT_TAX3";
    private static final String CCP_TERM = "CCP_TERM";
    private static final String CCP_FLAG_TERM = "CCP_FLAG_TERM";
    private static final String CCP_FLAG_DISCOUNT = "CCP_FLAG_DISCOUNT";
    private static final String CCP_FLAG_PRICE = "CCP_FLAG_PRICE";
    private static final String CCP_FLAG_QUANTITY = "CCP_FLAG_QUANTITY";
    private static final String CCP_FLAG_MINIMUM = "CCP_FLAG_MINIMUM";
    private static final String CCC_PERIOD = "CCC_PERIOD";


    private static final String[] fields = 
    { CON_ID, RTE_ID, RAN_ID, CCP_PRICE, CCP_PERCENT_TAX1, CCP_PERCENT_TAX2, 
      CCP_PERCENT_TAX3, CCP_TERM, CCP_FLAG_TERM, CCP_FLAG_DISCOUNT, 
      CCP_FLAG_PRICE, CCP_FLAG_QUANTITY, CCP_FLAG_MINIMUM, CCC_PERIOD };

    private HashMap pk;

    public CatConceptPriceDO() {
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
        setConId(Long.parseLong((String)pk.get(CON_ID)));
        setRanId(Long.parseLong((String)pk.get(RAN_ID)));
        setRteId(Long.parseLong((String)pk.get(RTE_ID)));
        this.setCccPeriod(((String)pk.get(CCC_PERIOD)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CON_ID, new Long(getConId()));
        pk.put(RAN_ID, new Long(getRanId()));
        pk.put(RTE_ID, new Long(getRteId()));
        pk.put(CCC_PERIOD, new String(getCccPeriod()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatConceptPriceDO());
    }

    public long getConId() {
        Double dTmp = (Double)get(CON_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getRanId() {
        Double dTmp = (Double)get(RAN_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setRanId(long ranId) {
        put(RAN_ID, new Double(ranId));
    }

    public long getRteId() {
        Double dTmp = (Double)get(RTE_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }

    public void setCcpPrice(double ccpPrice) {
        put(CCP_PRICE, new Double(ccpPrice));
    }

    public double getCcpPrice() {
        Double lTmp = (Double)get(CCP_PRICE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCcpPercentTax1(double ccpPercentTax1) {
        put(CCP_PERCENT_TAX1, new Double(ccpPercentTax1));
    }

    public double getCcpPercentTax1() {
        Double lTmp = (Double)get(CCP_PERCENT_TAX1);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCcpPercentTax2(double ccpPercentTax2) {
        put(CCP_PERCENT_TAX2, new Double(ccpPercentTax2));
    }

    public double getCcpPercentTax2() {
        Double lTmp = (Double)get(CCP_PERCENT_TAX2);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCcpPercentTax3(double ccpPercentTax3) {
        put(CCP_PERCENT_TAX3, new Double(ccpPercentTax3));
    }

    public double getCcpPercentTax3() {
        Double lTmp = (Double)get(CCP_PERCENT_TAX3);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCcpTerm(double ccpTerm) {
        put(CCP_TERM, new Double(ccpTerm));
    }

    public double getCcpTerm() {
        Double dTmp = (Double)get(CCP_TERM);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setCcpFlagTerm(long ccpFlagTerm) {
        put(CCP_FLAG_TERM, new Double(ccpFlagTerm));
    }

    public long getCcpFlagTerm() {
        Double dTmp = (Double)get(CCP_FLAG_TERM);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCcpFlagDiscount(long ccpFlagDiscount) {
        put(CCP_FLAG_DISCOUNT, new Double(ccpFlagDiscount));
    }

    public long getCcpFlagDiscount() {
        Double dTmp = (Double)get(CCP_FLAG_DISCOUNT);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCcpFlagPrice(long ccpFlagPrice) {
        put(CCP_FLAG_PRICE, new Double(ccpFlagPrice));
    }

    public long getCcpFlagPrice() {
        Double dTmp = (Double)get(CCP_FLAG_PRICE);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCcpFlagQuantity(long ccpFlagQuantity) {
        put(CCP_FLAG_QUANTITY, new Double(ccpFlagQuantity));
    }

    public long getCcpFlagQuantity() {
        Double dTmp = (Double)get(CCP_FLAG_QUANTITY);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCcpFlagMinimum(long ccpFlagMinimum) {
        put(CCP_FLAG_MINIMUM, new Double(ccpFlagMinimum));
    }

    public long getCcpFlagMinimum() {
        Double dTmp = (Double)get(CCP_FLAG_MINIMUM);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, new String(cccPeriod));
    }

    public String getCccPeriod() {
        String dTmp = (String)get(CCC_PERIOD);
        if (dTmp != null)
            return dTmp;
        return "";
    }
}

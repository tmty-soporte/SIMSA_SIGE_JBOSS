/*package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class LimpiezaDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.LimpiezaDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "DETAIL_SYSTEM2";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ACC_ID = "ACC_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String RATE = "RATE";
    private static final String AMOUNT_LAG = "AMOUNT_LAG";
    private static final String AMOUNT_CURR_PERIOD = "AMOUNT_CURR_PERIOD";
    private static final String OTHER_AMOUNTS = "OTHER_AMOUNTS";
    private static final String BONUS = "BONUS";
    private static final String INSEN_BONUS = "INSEN_BONUS";
    private static final String RATE_BONUS = "RATE_BONUS";
    private static final String LAG_BONUS = "LAG_BONUS";
    private static final String FINES_BONUS = "FINES_BONUS";
    private static final String SURCHARGES_BONUS = "SURCHARGES_BONUS";
    private static final String AMOUNT_TOTAL = "AMOUNT_TOTAL";
    private static final String AMOUNT_UPDATED_DATE = "AMOUNT_UPDATED_DATE";

    protected static final String[] fields = 
    { ACC_ID, SUB_ID, SEC_ID, RATE, AMOUNT_LAG, AMOUNT_CURR_PERIOD, 
      OTHER_AMOUNTS, BONUS, INSEN_BONUS, RATE_BONUS, LAG_BONUS, FINES_BONUS, 
      SURCHARGES_BONUS, AMOUNT_TOTAL, AMOUNT_UPDATED_DATE };

    private HashMap pk;

    public LimpiezaDO() {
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
        return buildFromDO(hmOrg, new LimpiezaDO());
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

    public long getSubId() {
        Double dTmp = (Double)get(SUB_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public long getSecId() {
        Double dTmp = (Double)get(SEC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public void setRate(double rate) {
        put(RATE, new Double(rate));
    }

    public double getRate() {
        Double dTmp = (Double)get(RATE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setAmountLag(double amountLag) {
        put(AMOUNT_LAG, new Double(amountLag));
    }

    public double getAmountLag() {
        Double dTmp = (Double)get(AMOUNT_LAG);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setAmountCurrPeriod(double amountCurrPeriod) {
        put(AMOUNT_CURR_PERIOD, new Double(amountCurrPeriod));
    }

    public double getAmountCurrPeriod() {
        Double dTmp = (Double)get(AMOUNT_CURR_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setOtherAmounts(double otherAmounts) {
        put(OTHER_AMOUNTS, new Double(otherAmounts));
    }

    public double getOtherAmounts() {
        Double dTmp = (Double)get(OTHER_AMOUNTS);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setBonus(double bonus) {
        put(BONUS, new Double(bonus));
    }

    public double getBonus() {
        Double dTmp = (Double)get(BONUS);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setInsenBonus(double insenBonus) {
        put(INSEN_BONUS, new Double(insenBonus));
    }

    public double getInsenBonus() {
        Double dTmp = (Double)get(INSEN_BONUS);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setRateBonus(double rateBonus) {
        put(RATE_BONUS, new Double(rateBonus));
    }

    public double getRateBonus() {
        Double dTmp = (Double)get(RATE_BONUS);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setLagBonus(double lagBonus) {
        put(LAG_BONUS, new Double(lagBonus));
    }

    public double getLagBonus() {
        Double dTmp = (Double)get(LAG_BONUS);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setFinesBonus(double finesBonus) {
        put(FINES_BONUS, new Double(finesBonus));
    }

    public double getFinesBonus() {
        Double dTmp = (Double)get(FINES_BONUS);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setSurchargesBonus(double surchargesBonus) {
        put(SURCHARGES_BONUS, new Double(surchargesBonus));
    }

    public double getSurchargesBonus() {
        Double dTmp = (Double)get(SURCHARGES_BONUS);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setAmountTotal(double amountTotal) {
        put(AMOUNT_TOTAL, new Double(amountTotal));
    }

    public double getAmountTotal() {
        Double dTmp = (Double)get(AMOUNT_TOTAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public Date getAmountUpdatedDate() {
        Date lTmp = (Date)get(AMOUNT_UPDATED_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setAmountUpdatedDate(Date amountUpdatedDate) {
        put(AMOUNT_UPDATED_DATE, amountUpdatedDate);
    }

}
*/
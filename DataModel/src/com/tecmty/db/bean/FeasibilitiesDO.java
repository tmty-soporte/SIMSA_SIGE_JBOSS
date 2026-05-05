package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class FeasibilitiesDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.FeasibilitiesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "FEASIBILITIES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String FEA_ID = "FEA_ID";
    private static final String FOL_ID = "FOL_ID";
    private static final String FEA_DOWNPAYMENT = "FEA_DOWNPAYMENT";
    private static final String FEA_MONTHLY_PAYMENTS = "FEA_MONTHLY_PAYMENTS";
    private static final String FEA_MONTHLY_INTEREST = "FEA_MONTHLY_INTEREST";
    private static final String FEA_TOTAL_AMOUNT = "FEA_TOTAL_AMOUNT";
    private static final String FEA_INITIAL_DATE = "FEA_INITIAL_DATE";
    private static final String FEA_FINAL_DATE = "FEA_FINAL_DATE";

    private static final String[] fields = 
    { FEA_ID, FOL_ID, FEA_DOWNPAYMENT, FEA_MONTHLY_PAYMENTS, 
      FEA_MONTHLY_INTEREST, FEA_TOTAL_AMOUNT, FEA_INITIAL_DATE, 
      FEA_FINAL_DATE };

    private HashMap pk;

    public FeasibilitiesDO() {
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
        return buildFromDO(hmOrg, new FeasibilitiesDO());
    }

    public long getFeaId() {
        Double lTmp = (Double)get(FEA_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFeaId(long feaId) {
        put(FEA_ID, new Double(feaId));
    }

    public long getFolId() {
        Double lTmp = (Double)get(FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }

    public double getDownPayment() {
        Double dTmp = (Double)get(FEA_DOWNPAYMENT);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setDownPayment(double downPayment) {
        put(FEA_DOWNPAYMENT, new Double(downPayment));
    }

    public long getMonthlyPayments() {
        Double lTmp = (Double)get(FEA_MONTHLY_PAYMENTS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMonthlyPayments(long monthlyPayments) {
        put(FEA_MONTHLY_PAYMENTS, new Double(monthlyPayments));
    }

    public double getMonthlyInterest() {
        Double lTmp = (Double)get(FEA_MONTHLY_INTEREST);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMonthlyInterest(double monthlyInterest) {
        put(FEA_MONTHLY_INTEREST, new Double(monthlyInterest));
    }


    public double getFeaTotalAmount() {
        Double lTmp = (Double)get(FEA_TOTAL_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setFeaTotalAmount(double feaTotalAmount) {
        put(FEA_TOTAL_AMOUNT, new Double(feaTotalAmount));
    }

    public Date getInitalDate() {
        Date lTmp = (Date)get(FEA_INITIAL_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setInitialDate(Date initialDate) {
        put(FEA_INITIAL_DATE, initialDate);
    }

    public Date getFinalDate() {
        Date lTmp = (Date)get(FEA_FINAL_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setFinalDate(Date initialDate) {
        put(FEA_FINAL_DATE, initialDate);
    }

}

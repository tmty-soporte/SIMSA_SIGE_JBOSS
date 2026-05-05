package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class LecturesSummaryDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.LecturesSummaryDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "LECTURES_SUMMARY";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CCAL_ID = "CCAL_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String LS_PDA = "LS_PDA";
    private static final String LS_MANUAL = "LS_MANUAL";
    private static final String LS_ACCEPTED = "LS_ACCEPTED";
    private static final String LS_MODIFIED = "LS_MODIFIED";
    private static final String LS_IN_INSPECTION = "LS_IN_INSPECTION";
    private static final String LS_IN_MICROMED = "LS_IN_MICROMED";
    private static final String TOTAL_REG = "TOTAL_REG";
    private static final String TOTAL_VAL = "TOTAL_VAL";
    private static final String SEC_NAME = "SEC_NAME";
    private static final String LS_INVOICED = "LS_INVOICED";
    private static final String[] fields = 
    { CCAL_ID, SEC_ID, SEC_NAME, SUB_ID, LS_PDA, LS_MANUAL, LS_ACCEPTED, 
      LS_MODIFIED, LS_IN_INSPECTION, LS_IN_MICROMED, LS_INVOICED, TOTAL_REG, 
      TOTAL_VAL };

    private HashMap pk;

    public LecturesSummaryDO() {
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
        setComercialCal(String.valueOf(pk.get(CCAL_ID)));
        setSubId(Long.parseLong((String)pk.get(SUB_ID)));
        setSecId(Long.parseLong((String)pk.get(SEC_ID)));

        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CCAL_ID, new String(getComercialCal()));
        pk.put(SUB_ID, new Long(getSubId()));
        pk.put(SEC_ID, new Long(getSecId()));

    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new LecturesSummaryDO());
    }

    public void setComercialCal(String comercialCalId) {
        put(CCAL_ID, comercialCalId);
    }

    public String getComercialCal() {
        return (String)get(CCAL_ID);
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public long getLsPDA() {
        Double lTmp = (Double)get(LS_PDA);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLsPDA(long lsPDA) {
        put(LS_PDA, new Double(lsPDA));
    }

    public long getLsManual() {
        Double lTmp = (Double)get(LS_MANUAL);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLsManual(long lsManual) {
        put(LS_MANUAL, new Double(lsManual));
    }

    public long getLsAccepted() {
        Double lTmp = (Double)get(LS_ACCEPTED);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLsAccepted(long lsAccepted) {
        put(LS_ACCEPTED, new Double(lsAccepted));
    }

    public long getLsModified() {
        Double lTmp = (Double)get(LS_MODIFIED);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLsModified(long lsModified) {
        put(LS_MODIFIED, new Double(lsModified));
    }

    public long getLsInInspection() {
        Double lTmp = (Double)get(LS_IN_INSPECTION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLsInInspection(long lsInInspection) {
        put(LS_IN_INSPECTION, new Double(lsInInspection));
    }

    public long getLsInMicromed() {
        Double lTmp = (Double)get(LS_IN_MICROMED);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLsInMicromed(long lsInMicromed) {
        put(LS_IN_MICROMED, new Double(lsInMicromed));
    }

    public long getTotalReg() {
        Double lTmp = (Double)get(TOTAL_REG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTotalReg(long totalReg) {
        put(TOTAL_REG, new Double(totalReg));
    }

    public long getTotalVal() {
        Double lTmp = (Double)get(TOTAL_VAL);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTotalVal(long totalVal) {
        put(TOTAL_VAL, new Double(totalVal));
    }

    public void setSecName(String secName) {
        put(SEC_NAME, secName);
    }

    public String getSecName() {
        return (String)get(SEC_NAME);
    }

    public long getLsInvoiced() {
        Double lTmp = (Double)get(LS_INVOICED);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLsInvoiced(long lsInvoiced) {
        put(LS_INVOICED, new Double(lsInvoiced));
    }
}

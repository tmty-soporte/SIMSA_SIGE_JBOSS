package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class LecturesDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.LecturesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "LECTURES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ACC_ID = "ACC_ID";
    private static final String RDR_ID = "RDR_ID";
    private static final String CCAL_ID = "CCAL_ID";
    private static final String LECT_DATE = "LECT_DATE";
    private static final String LECT_LECTURE = "LECT_LECTURE";
    private static final String ANM_ID = "ANM_ID";
    private static final String MBR_ID = "MBR_ID";
    private static final String MET_ID = "MET_ID";
    private static final String LECT_CONSUMPTION = "LECT_CONSUMPTION";
    private static final String LECT_CAPT_TYPE = "LECT_CAPT_TYPE";
    private static final String LECT_ROUTE_REG = "LECT_ROUTE_REG";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String CAPTURER_NUMBER = "CAPTURER_NUMBER";
    private static final String SEC_ID = "SEC_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String ANM_INFO_1_ID = "ANM_INFO_1_ID";
    private static final String ANM_INFO_2_ID = "ANM_INFO_2_ID";
    private static final String LECT_STATUS = "LECT_STATUS";
    private static final String FLAG_INVOICE = "FLAG_INVOICE";
    private static final String RN_LOG = "RN_LOG";
    private static final String CORRECTION_FACTOR = "CORRECTION_FACTOR";
    private static final String CORRECT_VOLUME = "CORRECT_VOLUME";
    private static final String TOTAL_ENERGY = "TOTAL_ENERGY";


    private static final String[] fields = 
    { ACC_ID, MET_ID, MBR_ID, RDR_ID, CCAL_ID, LECT_DATE, LECT_LECTURE, ANM_ID, 
      LECT_CONSUMPTION, LECT_CAPT_TYPE, LECT_ROUTE_REG, CREATED_DATETIME, 
      CREATED_USER, LAST_UPDATE_DATETIME, LAST_UPDATE_USER, CAPTURER_NUMBER, 
      SUB_ID, SEC_ID, ANM_INFO_1_ID, ANM_INFO_2_ID, LECT_STATUS, FLAG_INVOICE, 
      RN_LOG,CORRECTION_FACTOR,CORRECT_VOLUME,TOTAL_ENERGY };

    private HashMap pk;

    public LecturesDO() {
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
        setComercialCal(String.valueOf(pk.get(CCAL_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ACC_ID, new Long(getAccId()));
        pk.put(CCAL_ID, new String(getComercialCal()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new LecturesDO());
    }

    public long getMbrId() {
        Double lTmp = (Double)get(MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMbrId(long mbrId) {
        put(MBR_ID, new Double(mbrId));
    }

    public Date getLectDate() {
        Date lTmp = (Date)get(LECT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }


    public void setLectDate(Date lectDate) {
        put(LECT_DATE, lectDate);
    }

    public double getLectLecture() {
        Double lTmp = (Double)get(LECT_LECTURE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectLecture(double lectLecture) {
        put(LECT_LECTURE, new Double(lectLecture));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }


    public String getMetId() {
        return (String)get(MET_ID);

    }

    public void setMetId(String metId) {
        put(MET_ID, metId);
    }

    public void setRdrId(long rdrId) {
        put(RDR_ID, new Double(rdrId));
    }

    public long getRdrId() {
        Double lTmp = (Double)get(RDR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getAnmId() {
        Double lTmp = (Double)get(ANM_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAnmId(long anmId) {
        put(ANM_ID, new Double(anmId));
    }

    public double getLectConsumption() {
        Double lTmp = (Double)get(LECT_CONSUMPTION);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption(double lectConsumption) {
        put(LECT_CONSUMPTION, new Double(lectConsumption));
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);

    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);

    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public Date getLastUpdateDateTime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDatetime(Date createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
    }

    public void setLastUpdateDateTime(Date lastUpdateDate) {
        put(LAST_UPDATE_DATETIME, lastUpdateDate);
    }

    public void setComercialCal(String comercialCalId) {
        put(CCAL_ID, comercialCalId);
    }

    public String getComercialCal() {
        return (String)get(CCAL_ID);
    }

    public void setLectCaptType(String lectCaptType) {
        put(LECT_CAPT_TYPE, lectCaptType);
    }

    public String getLectCaptType() {
        return (String)get(LECT_CAPT_TYPE);
    }

    public void setLectRouteReg(String lectRouteReg) {
        put(LECT_ROUTE_REG, lectRouteReg);
    }

    public String getLectRouteReg() {
        return (String)get(LECT_ROUTE_REG);
    }

    public void setLectStatus(String lectStatus) {
        put(LECT_STATUS, lectStatus);
    }

    public String getLectStatus() {
        return (String)get(LECT_STATUS);
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public long getAnmInfo2() {
        Double lTmp = (Double)get(ANM_INFO_2_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAnmInfo2(long anmInfoId) {
        put(ANM_INFO_2_ID, new Double(anmInfoId));
    }

    public long getAnmInfo1() {
        Double lTmp = (Double)get(ANM_INFO_1_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAnmInfo1(long anmInfoId) {
        put(ANM_INFO_1_ID, new Double(anmInfoId));
    }

    public long getFlagInvoice() {
        Double lTmp = (Double)get(FLAG_INVOICE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFlagInvoice(long flagInvoice) {
        put(FLAG_INVOICE, new Double(flagInvoice));
    }

    public void setRNLog(String rnLog) {
        put(RN_LOG, rnLog);
    }

    public String getRNLog() {
        return (String)get(RN_LOG);
    }
    
    public double getCorrectVolume() {
        Double lTmp = (Double)get(CORRECT_VOLUME);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCorrectVolume(double correctVolume) {
        put(CORRECT_VOLUME, new Double(correctVolume));
    }
    
    public double getTotalEnergy() {
        Double lTmp = (Double)get(TOTAL_ENERGY);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setTotalEnergy(double totalEnergy) {
        put(TOTAL_ENERGY, new Double(totalEnergy));
    }
    
    public double getCorrectionFactor() {
        Double lTmp = (Double)get(CORRECTION_FACTOR);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCorrectionFactor(double correctionFactor) {
        put(CORRECTION_FACTOR, new Double(correctionFactor));
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class MicromedicionDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.MicromedicionDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "MICRO_MED";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String MIC_ID = "MIC_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String JOB_ID = "JOB_ID";
    private static final String ANM_ID = "ANM_ID";
    private static final String OBS_ID = "OBS_ID";
    private static final String RES_ID = "RES_ID";
    private static final String MOD_ID = "MOD_ID";
    private static final String MIC_ORIGIN_DEP = "MIC_ORIGIN_DEP";
    private static final String MIC_STATUS = "MIC_STATUS";
    private static final String MIC_PLUMBER = "MIC_PLUMBER";
    private static final String MIC_METER_INS = "MIC_METER_INS";
    private static final String MIC_METER_OUT = "MIC_METER_OUT";
    private static final String MIC_LECTURE_METER_OUT = 
        "MIC_LECTURE_METER_OUT";
    private static final String MIC_LECTURE_METER_INS = 
        "MIC_LECTURE_METER_INS";
    private static final String MIC_SUGGESTED_AVERAGE = 
        "MIC_SUGGESTED_AVERAGE";
    // private static final String MIC_SUGGESTED_RATE = "MIC_SUGGESTED_RATE";
    //private static final String MIC_CONDITIONING = "MIC_CONDITIONING";
    // private static final String MIC_REASON_CONDITIONING = 
    //     "MIC_REASON_CONDITIONING";
    private static final String MIC_COMMENTS = "MIC_COMMENTS";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String MIC_INSERT_DATE = "MIC_INSERT_DATE";
    private static final String MIC_PRINTING_DATE = "MIC_PRINTING_DATE";
    private static final String MIC_EXECUTION_DATE = "MIC_EXECUTION_DATE";
    private static final String MIC_INSTALATION_DATE = "MIC_INSTALATION_DATE";
    private static final String MIC_CONDITIONING_DATE = 
        "MIC_CONDITIONING_DATE";
    private static final String MIC_CAPTURE_DATE = "MIC_CAPTURE_DATE";
    private static final String MIC_MBR_INS = "MIC_MBR_INS";
    private static final String MIC_MBR_OUT = "MIC_MBR_OUT";
    private static final String MIC_METER_DIAMETER_INS = 
        "MIC_METER_DIAMETER_INS";
    private static final String MIC_FIX_CONSUMPTION = "MIC_FIX_CONSUMPTION";
    private static final String MIC_METER_DIAMETER_OUT = 
        "MIC_METER_DIAMETER_OUT";
    private static final String MIC_LECTURE = "MIC_LECTURE";
    private static final String MIC_LAST_LECTURE = "MIC_LAST_LECTURE";


    private static final String HIS_LOT_ID = "HIS_LOT_ID";
    private static final String HIS_CLN_ID = "HIS_CLN_ID";
    private static final String HIS_RTE_ID = "HIS_RTE_ID";
    private static final String HIS_IND_ID = "HIS_IND_ID";
    private static final String HIS_MET_ID = "HIS_MET_ID";
    private static final String HIS_MBR_ID = "HIS_MBR_ID";
    private static final String HIS_AVERAGE_CONSUMPTION = 
        "HIS_AVERAGE_CONSUMPTION";
    private static final String HIS_ACC_DIAMETER = "HIS_ACC_DIAMETER";
    private static final String HIS_LECTURE = "HIS_LECTURE";
    private static final String HIS_LECTURE_PREV = "HIS_LECTURE_PREV";
    private static final String HIS_LECTURE_DATE = "HIS_LECTURE_DATE";
    private static final String CT_ID = "CT_ID";    
    private static final String CMPT_ID = "CMPT_ID";    
    private static final String CMPT2_ID = "CMPT2_ID";
    private static final String MIC_SELLO_INS = "MIC_SELLO_INS";
    private static final String MIC_SBR_INS = "MIC_SBR_INS";
    private static final String HIS_SELLO_ID = "HIS_SELLO_ID";
    private static final String HIS_SBR_ID = "HIS_SBR_ID";
    private static final String MIC_SELLO_COMMENTS = "MIC_SELLO_COMMENTS"; //CAMPO PARA LAS OBSERVACIONES DE LOS SELLOS A QUITAR


    private static final String[] fields =
    /*MIC_SUGGESTED_RATE*/ /* MIC_CONDITIONING, */
    /* MIC_REASON_CONDITIONING,*/ { MIC_ID, ACC_ID, JOB_ID, MOD_ID, ANM_ID, 
                                    OBS_ID, RES_ID, MIC_SUGGESTED_AVERAGE, 
                                    MIC_MBR_INS, MIC_ORIGIN_DEP, MIC_STATUS, 
                                    MIC_PLUMBER, MIC_METER_INS, MIC_METER_OUT, 
                                    MIC_LECTURE_METER_OUT, 
                                    MIC_LECTURE_METER_INS, 
                                    MIC_METER_DIAMETER_INS, MIC_COMMENTS, 
                                    CREATED_USER, LAST_UPDATE_USER, 
                                    CREATED_DATETIME, LAST_UPDATE_DATETIME, 
                                    MIC_INSERT_DATE, MIC_PRINTING_DATE, 
                                    MIC_EXECUTION_DATE, MIC_INSTALATION_DATE, 
                                    MIC_CONDITIONING_DATE, MIC_CAPTURE_DATE, 
                                    MIC_MBR_OUT, MIC_FIX_CONSUMPTION, 
                                    MIC_METER_DIAMETER_OUT, MIC_LAST_LECTURE, 
                                    MIC_LECTURE, HIS_LOT_ID, HIS_CLN_ID, 
                                    HIS_RTE_ID, HIS_IND_ID, HIS_MET_ID, 
                                    HIS_MBR_ID, HIS_AVERAGE_CONSUMPTION, 
                                    HIS_ACC_DIAMETER, HIS_LECTURE, 
                                    HIS_LECTURE_PREV, HIS_LECTURE_DATE , CT_ID, 
                                    CMPT_ID, 
                                    CMPT2_ID,MIC_SELLO_INS,MIC_SBR_INS,HIS_SELLO_ID,HIS_SBR_ID,MIC_SELLO_COMMENTS};

    private HashMap pk;

    public MicromedicionDO() {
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
        setMicId(Long.parseLong((String)pk.get(MIC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(MIC_ID, new Long(getMicId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new MicromedicionDO());
    }

    public long getMicId() {
        Double lTmp = (Double)get(MIC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getOriginDep() {
        Double lTmp = (Double)get(MIC_ORIGIN_DEP);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getAnomaly() {
        Double lTmp = (Double)get(ANM_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public String getMeterIns() {
        return (String)get(MIC_METER_INS);
    }

    public String getPlumber() {
        return (String)get(MIC_PLUMBER);
    }

    public long getObsId() {
        Double lTmp = (Double)get(OBS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getResult() {
        Double lTmp = (Double)get(RES_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public double getLectureMeterIns() {
        Double lTmp = (Double)get(MIC_LECTURE_METER_INS);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public long getAverageSuggested() {
        Double lTmp = (Double)get(MIC_SUGGESTED_AVERAGE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);

    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);

    }

    public Date getInsertDate() {
        Date lTmp = (Date)get(MIC_INSERT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public Date getPrintingDate() {
        Date lTmp = (Date)get(MIC_PRINTING_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public Date getExecutionDate() {
        Date lTmp = (Date)get(MIC_EXECUTION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public Date getCaptureDate() {
        Date lTmp = (Date)get(MIC_CAPTURE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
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

    public String getStatus() {
        return (String)get(MIC_STATUS);
    }

    public String getComments() {
        return (String)get(MIC_COMMENTS);
    }

    public long getFixConsumption() {
        Double lTmp = (Double)get(MIC_FIX_CONSUMPTION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMicId(long micId) {
        put(MIC_ID, new Double(micId));
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public void setOriginDep(long originDep) {
        put(MIC_ORIGIN_DEP, new Double(originDep));
    }


    public void setAnomaly(long anomaly) {
        put(ANM_ID, new Double(anomaly));
    }

    public void setMeterIns(String meterIns) {
        put(MIC_METER_INS, meterIns);
    }

    public void setPlumber(String plumber) {
        put(MIC_PLUMBER, plumber);
    }

    public void setObsId(long obsId) {
        put(OBS_ID, new Double(obsId));
    }

    public void setResult(long result) {
        put(RES_ID, new Double(result));
    }

    public void setLectureMeterIns(double lectureMeter) {
        put(MIC_LECTURE_METER_INS, new Double(lectureMeter));
    }

    public void setAverageSuggested(long averageSuggested) {
        put(MIC_SUGGESTED_AVERAGE, new Double(averageSuggested));
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public void setPrintingDate(Date printingDate) {
        put(MIC_PRINTING_DATE, printingDate);
    }

    public void setInsertDate(Date insertDate) {
        put(MIC_INSERT_DATE, insertDate);
    }

    public void setExecutionDate(Date executionDate) {
        put(MIC_EXECUTION_DATE, executionDate);
    }

    public void setCaptureDate(Date captureDate) {
        put(MIC_CAPTURE_DATE, captureDate);
    }

    public void setCreatedDatetime(Date createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
    }

    public void setLastUpdateDateTime(Date lastUpdateDate) {
        put(LAST_UPDATE_DATETIME, lastUpdateDate);
    }

    public void setStatus(String status) {
        put(MIC_STATUS, status);
    }

    public void setComments(String comments) {
        put(MIC_COMMENTS, comments);
    }

    public long getModId() {
        Double lTmp = (Double)get(MOD_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setModId(long modId) {
        put(MOD_ID, new Double(modId));
    }

    public long getJobId() {
        Double lTmp = (Double)get(JOB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setJobId(long jobId) {
        put(JOB_ID, new Double(jobId));
    }

    public long getMbrIns() {
        Double lTmp = (Double)get(MIC_MBR_INS);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setMbrIns(long mbrIns) {
        put(MIC_MBR_INS, new Double(mbrIns));
    }

    public void setFixConsumption(long fixConsumption) {
        put(MIC_FIX_CONSUMPTION, new Double(fixConsumption));
    }

    public long getMbrOut() {
        Double lTmp = (Double)get(MIC_MBR_OUT);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setMbrOut(long mbrOut) {
        put(MIC_MBR_OUT, new Double(mbrOut));
    }

    public String getMeterOut() {
        return (String)get(MIC_METER_OUT);
    }

    public void setMeterOut(String meterOut) {
        put(MIC_METER_OUT, meterOut);
    }

    public double getLectureMeterOut() {
        Double lTmp = (Double)get(MIC_LECTURE_METER_OUT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectureMeterOut(double lectureMeterOut) {
        put(MIC_LECTURE_METER_OUT, new Double(lectureMeterOut));
    }


    public long getMeterDiameterOut() {
        Double lTmp = (Double)get(MIC_METER_DIAMETER_OUT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMeterDiameterOut(long meterDiameterOut) {
        put(MIC_METER_DIAMETER_OUT, new Double(meterDiameterOut));
    }

    public long getMeterDiameterIns() {
        Double lTmp = (Double)get(MIC_METER_DIAMETER_INS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMeterDiameterIns(long meterDiameterIns) {
        put(MIC_METER_DIAMETER_INS, new Double(meterDiameterIns));
    }

    /*  public long getConditioning() {
        Double lTmp = (Double)get(MIC_CONDITIONING);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setConditioning(long conditioning) {
        put(MIC_CONDITIONING, new Double(conditioning));
    }*/

    /* public String getReasonConditioning() {
        return (String)get(MIC_REASON_CONDITIONING);
    }

    public void setReasonConditioning(String reasonConditioning) {
        put(MIC_REASON_CONDITIONING, reasonConditioning);
    }*/

    public Date getInstalationDate() {
        Date lTmp = (Date)get(MIC_INSTALATION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setInstalationDate(Date instalationDate) {
        put(MIC_INSTALATION_DATE, instalationDate);
    }

    public Date getConditioningDate() {
        Date lTmp = (Date)get(MIC_CONDITIONING_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setConditioningDate(Date conditioningDate) {
        put(MIC_CONDITIONING_DATE, conditioningDate);
    }

    public double getMicLecture() {
        Double lTmp = (Double)get(MIC_LECTURE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMicLecture(double lecture) {
        put(MIC_LECTURE, new Double(lecture));
    }

    public double getMicLastLecture() {
        Double lTmp = (Double)get(MIC_LAST_LECTURE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMicLastLecture(double lastLecture) {
        put(MIC_LAST_LECTURE, new Double(lastLecture));
    }

    public long getHisLotId() {
        Double lTmp = (Double)get(HIS_LOT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisLotId(long hisLotId) {
        put(HIS_LOT_ID, new Double(hisLotId));
    }

    public long getHisRteId() {
        Double lTmp = (Double)get(HIS_RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisRteId(long hisRteId) {
        put(HIS_RTE_ID, new Double(hisRteId));
    }

    public long getHisClnId() {
        Double lTmp = (Double)get(HIS_CLN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisClnId(long hisClnId) {
        put(HIS_CLN_ID, new Double(hisClnId));
    }

    public long getHisIndId() {
        Double lTmp = (Double)get(HIS_IND_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisIndId(long hisIndId) {
        put(HIS_IND_ID, new Double(hisIndId));
    }

    public String getHisMetId() {
        return (String)get(HIS_MET_ID);
    }

    public void setHisMetId(String hisMetId) {
        put(HIS_MET_ID, hisMetId);
    }

    public long getHisMbrId() {
        Double lTmp = (Double)get(HIS_MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisMbrId(long hisMbrId) {
        put(HIS_MBR_ID, new Double(hisMbrId));
    }

    public double getHisAverageConsumption() {
        Double lTmp = (Double)get(HIS_AVERAGE_CONSUMPTION);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setHisAverageConsumption(double hisAverageConsumption) {
        put(HIS_AVERAGE_CONSUMPTION, new Double(hisAverageConsumption));
    }

    public long getHisAccDiameter() {
        Double lTmp = (Double)get(HIS_ACC_DIAMETER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisAccDiameter(long hisAccDiameter) {
        put(HIS_ACC_DIAMETER, new Double(hisAccDiameter));
    }

    public double getHisLecture() {
        Double lTmp = (Double)get(HIS_LECTURE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setHisLecture(double hisLecture) {
        put(HIS_LECTURE, new Double(hisLecture));
    }

    public double getHisLecturePrev() {
        Double lTmp = (Double)get(HIS_LECTURE_PREV);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setHisLecturePrev(double hisLecturePrev) {
        put(HIS_LECTURE_PREV, new Double(hisLecturePrev));
    }

    public Date getHisLectureDate() {
        Date lTmp = (Date)get(HIS_LECTURE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setHisLectureDate(Date hisLectureDate) {
        put(HIS_LECTURE_DATE, hisLectureDate);
    }
    
    public void setCtId(long ctId) {
        put(CT_ID, new Double(ctId));
    }
    
    public long getCtId() {
        Double lTmp = (Double)get(CT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setCmptId(long cmptId) {
        put(CMPT_ID, new Double(cmptId));
    }
    
    public long getCmptId() {
        Double lTmp = (Double)get(CMPT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setCmpt2Id(long cmpt2Id) {
        put(CMPT2_ID, new Double(cmpt2Id));
    }
    
    public long getCmpt2Id() {
        Double lTmp = (Double)get(CMPT2_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    
    public void setSelloIns(String selloIns) {
        put(MIC_SELLO_INS, selloIns);
    }
    
    public String getSelloIns() {
        return (String)get(MIC_SELLO_INS);
    }
    
    public long getSbrIns() {
        Double lTmp = (Double)get(MIC_SBR_INS);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setSbrIns(long sbrIns) {
        put(MIC_SBR_INS, new Double(sbrIns));
    }
    
    public String getHisSelloId() {
        return (String)get(HIS_SELLO_ID);
    }

    public void setHisSelloId(String hisSelloId) {
        put(HIS_SELLO_ID, hisSelloId);
    }

    public long getHisSbrId() {
        Double lTmp = (Double)get(HIS_SBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisSbrId(long hisSbrId) {
        put(HIS_SBR_ID, new Double(hisSbrId));
    }
    
    public String getMicSelloComments() {
        return (String)get(MIC_SELLO_COMMENTS);
    }

    public void setMicSelloComments(String micSelloComments) {
        put(MIC_SELLO_COMMENTS, micSelloComments);
    }
}

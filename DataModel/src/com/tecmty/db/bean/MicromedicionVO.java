package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class MicromedicionVO extends MicromedicionDO {
    private static final String TITULAR = "TITULAR";
    private static final String ACC_MET_ID = "ACC_MET_ID";
    private static final String ACC_MBR_ID = "ACC_MBR_ID";
    private static final String ACC_DMT_ID = "ACC_DMT_ID";
    //
    private static final String ACC_MTYP_ID = "ACC_MTYP_ID";
    //

    private static final String ACC_DMT_DESCRIPTION = "ACC_DMT_DESCRIPTION";

    //
    private static final String ACC_MTYP_DESCRIPTION = "ACC_MTYP_DESCRIPTION";
    //

    private static final String ADRESS = "ADRESS";
    private static final String ACC_MBR_DESCRIPTION = "ACC_MBR_DESCRIPTION";
    private static final String ACC_MBR_STATUS = "ACC_MBR_STATUS";
    private static final String INS_MET_ID = "INS_MET_ID";
    private static final String INS_MBR_ID = "INS_MBR_ID";
    private static final String RZN_NAME = "RZN_NAME";
    private static final String RZN_ID = "RZN_ID";
    private static final String RTE_ID = "RTE_ID";
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String INS_MBR_DESCRIPTION = "INS_MBR_DESCRIPTION";
    private static final String INS_MBR_STATUS = "INS_MBR_STATUS";
    private static final String OUT_MET_ID = "OUT_MET_ID";
    private static final String OUT_MBR_ID = "OUT_MBR_ID";
    private static final String OUT_MBR_DESCRIPTION = "OUT_MBR_DESCRIPTION";
    private static final String OUT_MBR_STATUS = "OUT_MBR_STATUS";
    private static final String SUB_ID = "SUB_ID";
    private static final String SUB_NAME = "SUB_NAME";
    private static final String SEC_ID = "SEC_ID";
    private static final String SEC_NAME = "SEC_NAME";
    private static final String IND_ID = "IND_ID";
    private static final String IND_DESCRIPTION = "IND_DESCRIPTION";
    private static final String CCL_ID = "CCL_ID";
    private static final String CCL_DESCRIPTION = "CCL_DESCRIPTION";
    private static final String LOCALIZATION = "LOCALIZATION";
    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String DMT_DESCRIPTION = "DMT_DESCRIPTION";

    ///

    private static final String MTYP_DESCRIPTION = "MTYP_DESCRIPTION";

    ///

    private static final String AVERAGE_CONSUMPTION = "AVERAGE_CONSUMPTION";
    private static final String M1_LECT_LECTURE = "M1_LECT_LECTURE";
    private static final String M2_LECT_LECTURE = "M2_LECT_LECTURE";
    private static final String LECT_DATE = "LECT_DATE";
    private static final String ANM_DESCRIPTION = "ANM_DESCRIPTION";
    private static final String INSTALATION_DATE = "INSTALATION_DATE";
    private static final String DEPT_NAME = "DEPT_NAME";
    private static final String JOB_DESCRIPTION = "JOB_DESCRIPTION";
    private static final String FONTANERO = "FONTANERO";
    private static final String OBS_DESCRIPTION = "OBS_DESCRIPTION";
    private static final String DMT_DESCRIPTION_INS = "DMT_DESCRIPTION_INS";
    private static final String DMT_DESCRIPTION_OUT = "DMT_DESCRIPTION_OUT";

    ////
    private static final String MTYP_DESCRIPTION_INS = "MTYP_DESCRIPTION_INS";
    private static final String MTYP_DESCRIPTION_OUT = "MTYP_DESCRIPTION_OUT";

    ////
    private static final String MTS_ID_INS = "MTS_ID_INS";
    private static final String MTS_DESCRIPTION_INS = "MTS_DESCRIPTION_INS";
    private static final String RES_DESCRIPTION = "RES_DESCRIPTION";
    private static final String MTS_DESCRIPTION_OUT = "MTS_DESCRIPTION_OUT";
    private static final String MTS_ID = "MTS_ID";
    private static final String ACC_MTS_DESCRIPTION = "ACC_MTS_DESCRIPTION";
    private static final String ACC_MTS_ID = "ACC_MTS_ID";
    private static final String MET_ID = "MET_ID";
    private static final String CON_ID = "CON_ID";
    private static final String MOV_APPLY_PERIOD = "MOV_APPLY_PERIOD";

    private static final String ACC_DIAMETER = "ACC_DIAMETER";
    private static final String CLN_ID = "CLN_ID";
    private static final String LOT_ID = "LOT_ID";
    private static final String JOB_FLAG = "JOB_FLAG";
    
    private static final String INS_SELLO_ID = "INS_SELLO_ID";
    private static final String INS_SBR_ID = "INS_SBR_ID";
    private static final String INS_SBR_DESCRIPTION = "INS_SBR_DESCRIPTION";
    private static final String STS_ID_INS = "STS_ID_INS";
    private static final String STS_DESCRIPTION_INS = "STS_DESCRIPTION_INS";
    private static final String STYP_ID_INS = "STYP_ID_INS";
    private static final String STYP_DESCRIPTION_INS = "STYP_DESCRIPTION_INS";
    
    private static final String ACC_SELLO_ID = "ACC_SELLO_ID";
    private static final String ACC_SBR_ID = "ACC_SBR_ID";
    private static final String ACC_SBR_DESCRIPTION = "ACC_SBR_DESCRIPTION";
    private static final String ACC_SBR_STATUS = "ACC_SBR_STATUS";
    private static final String ACC_STS_ID = "ACC_STS_ID";
    private static final String ACC_STS_DESCRIPTION = "ACC_STS_DESCRIPTION";
    private static final String ACC_STYP_DESCRIPTION = "ACC_STYP_DESCRIPTION";
    private static final String SELLOS_FLAG = "SELLOS_FLAG";
    
    
    
   

    private static final String[] fields = /*INSTALATION_DATE, */
    { TITULAR, ACC_MET_ID, ACC_MBR_ID, ACC_DMT_ID, ACC_DMT_DESCRIPTION, ADRESS, 
      ACC_MBR_DESCRIPTION, ACC_MBR_STATUS, INS_MET_ID, INS_MBR_ID, RZN_NAME, 
      RZN_ID, RTE_ID, RTE_DESCRIPTION, INS_MBR_DESCRIPTION, INS_MBR_STATUS, 
      OUT_MET_ID, OUT_MBR_ID, OUT_MBR_DESCRIPTION, OUT_MBR_STATUS, SUB_ID, 
      SUB_NAME, SEC_ID, SEC_NAME, IND_ID, IND_DESCRIPTION, CCL_ID, 
      CCL_DESCRIPTION, LOCALIZATION, DUE_MONTHS, DMT_DESCRIPTION, 
      AVERAGE_CONSUMPTION, M1_LECT_LECTURE, M2_LECT_LECTURE, LECT_DATE, 
      ANM_DESCRIPTION, DEPT_NAME, JOB_DESCRIPTION, FONTANERO, OBS_DESCRIPTION, 
      DMT_DESCRIPTION_OUT, DMT_DESCRIPTION_INS, MTS_ID_INS, MTS_DESCRIPTION_INS, 
      MTS_DESCRIPTION_OUT, MTS_ID, ACC_MTS_DESCRIPTION, ACC_MTS_ID, 
      RES_DESCRIPTION, MET_ID, CON_ID, MOV_APPLY_PERIOD, ACC_MTYP_DESCRIPTION, 
      ACC_MTYP_ID, ACC_MTYP_DESCRIPTION, MTYP_DESCRIPTION, 
      MTYP_DESCRIPTION_INS, MTYP_DESCRIPTION_OUT, ACC_DIAMETER, CLN_ID, LOT_ID, 
      JOB_FLAG, INSTALATION_DATE, INS_SELLO_ID,INS_SBR_ID,INS_SBR_DESCRIPTION,STS_ID_INS,STS_DESCRIPTION_INS,STYP_ID_INS,
      STYP_DESCRIPTION_INS,ACC_SELLO_ID,ACC_SBR_ID,ACC_SBR_DESCRIPTION,ACC_SBR_STATUS,ACC_STS_ID,ACC_STS_DESCRIPTION,ACC_STYP_DESCRIPTION,SELLOS_FLAG};
    private long notmFinal; //MIC_ID
    private Date fechaInstFinal; //EXECUTION_DATE
    private Date fechaAltaFinal; //INSERT_DATE
    private Date fechaRealizacionFinal;
    private long mesesAdeudoFinal;
    private long subsistema;
    private long sector;
    private long mtsIdIns;
    private long mtsIdRet;
    private long bandTerm = 0;
    private long bandBorraIns = 0;
    private int micConditioning = -1;

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public String getMtsDescriptionIns() {
        return (String)get(MTS_DESCRIPTION_INS);
    }

    public void setMtsDescriptionIns(String mtsDescriptionIns) {
        put(MTS_DESCRIPTION_INS, mtsDescriptionIns);
    }

    public String getMtsDescriptionOut() {
        return (String)get(MTS_DESCRIPTION_OUT);
    }

    public void setMtsDescriptionOut(String mtsDescriptionOut) {
        put(MTS_DESCRIPTION_OUT, mtsDescriptionOut);
    }


    public String getAccMtsDescription() {
        return (String)get(ACC_MTS_DESCRIPTION);
    }

    public void setAccMtsDescription(String accMtsDescription) {
        put(ACC_MTS_DESCRIPTION, accMtsDescription);
    }

    public String getDmtDescriptionOut() {
        return (String)get(DMT_DESCRIPTION_OUT);
    }

    public void setDmtDescriptionOut(String dmtDescriptionOut) {
        put(DMT_DESCRIPTION_OUT, dmtDescriptionOut);
    }

    public String getDmtDescriptionInsDet() {
        return (String)get(DMT_DESCRIPTION_INS);
    }

    public void setDmtDescriptionInsDet(String dmtDescriptionIns) {
        put(DMT_DESCRIPTION_INS, dmtDescriptionIns);
    }

    public double getM1LectLecture() {
        Double lTmp = (Double)get(M1_LECT_LECTURE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setM1LectLecture(double m1LectLecture) {
        put(M1_LECT_LECTURE, new Double(m1LectLecture));
    }

    public double getM2LectLecture() {
        Double lTmp = (Double)get(M2_LECT_LECTURE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setM2LectLecture(double m2LectLecture) {
        put(M2_LECT_LECTURE, new Double(m2LectLecture));
    }

    public long getMtsId() {
        Double lTmp = (Double)get(MTS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMtsId(long mtsId) {
        put(MTS_ID, new Double(mtsId));
    }

    public long getAccMtsId() {
        Double lTmp = (Double)get(ACC_MTS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccMtsId(long accMtsId) {
        put(ACC_MTS_ID, new Double(accMtsId));
    }

    public long getRznId() {
        Double lTmp = (Double)get(RZN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRznId(long rznId) {
        put(RZN_ID, new Double(rznId));
    }


    public String getMotivo() {
        return (String)get(OBS_DESCRIPTION);
    }

    public void setMotivo(String motivo) {
        put(OBS_DESCRIPTION, motivo);
    }

    public String getFontanero() {
        return (String)get(FONTANERO);
    }

    public void setFontanero(String fontanero) {
        put(FONTANERO, fontanero);
    }

    public String getJobDescription() {
        return (String)get(JOB_DESCRIPTION);
    }

    public void setJobDescription(String jobDescription) {
        put(JOB_DESCRIPTION, jobDescription);
    }

    public String getAnmDescription() {
        return (String)get(ANM_DESCRIPTION);
    }

    public void setAnmDescrption(String anmDescription) {
        put(ANM_DESCRIPTION, anmDescription);
    }


    public String getDeptName() {
        return (String)get(DEPT_NAME);
    }

    public void setDeptName(String deptName) {
        put(DEPT_NAME, deptName);
    }

    public String getTitular() {
        return (String)get(TITULAR);
    }

    public void setTitular(String titular) {
        put(TITULAR, titular);
    }

    public void setAccMbrStatus(String accMbrDescription) {
        put(ACC_MBR_STATUS, accMbrDescription);
    }

    public String getAccMbrStatus() {
        return (String)get(ACC_MBR_STATUS);
    }

    public void setAccDmtDescription(String dmtDescription) {
        put(DMT_DESCRIPTION, dmtDescription);
    }

    public String getAccDmtDescription() {
        return (String)get(DMT_DESCRIPTION);
    }

    public String getOutMbrStatus() {
        return (String)get(OUT_MBR_STATUS);
    }

    public void setOutMbrStatus(String outMbrStatus) {
        put(OUT_MBR_STATUS, outMbrStatus);
    }

    public void setNotmFinal(long notmFinal) {
        this.notmFinal = notmFinal;
    }

    public long getNotmFinal() {
        return notmFinal;
    }

    public void setFechaInstFinal(Date fechaInstFinal) {
        this.fechaInstFinal = fechaInstFinal;
    }

    public Date getFechaInstFinal() {
        return fechaInstFinal;
    }

    public void setFechaAltaFinal(Date fechaAltaFinal) {
        this.fechaAltaFinal = fechaAltaFinal;
    }

    public Date getFechaAltaFinal() {
        return fechaAltaFinal;
    }

    public void setFechaRealizacionFinal(Date fechaRealizacionFinal) {
        this.fechaRealizacionFinal = fechaRealizacionFinal;
    }

    public Date getFechaRealizacionFinal() {
        return fechaRealizacionFinal;
    }

    public void setSubsistema(long subsistema) {
        this.subsistema = subsistema;
    }

    public long getSubsistema() {
        return subsistema;
    }

    public void setSector(long sector) {
        this.sector = sector;
    }

    public long getSector() {
        return sector;
    }

    public String getInsMbrStatus() {
        return (String)get(INS_MBR_STATUS);
    }

    public void setInsMbrStatus(String insMbrStatus) {
        put(INS_MBR_STATUS, insMbrStatus);
    }

    public String getAccMbrDescription() {
        return (String)get(ACC_MBR_DESCRIPTION);
    }

    public void setAccMbrDescription(String accMbrDescription) {
        put(ACC_MBR_DESCRIPTION, accMbrDescription);
    }

    public String getOutMbrDescription() {
        return (String)get(OUT_MBR_DESCRIPTION);
    }

    public void setOutMbrDescription(String outMbrDescription) {
        put(OUT_MBR_DESCRIPTION, outMbrDescription);
    }


    public String getCclDescription() {
        return (String)get(CCL_DESCRIPTION);
    }

    public void setCclDescription(String cclDescription) {
        put(CCL_DESCRIPTION, cclDescription);
    }

    public String getAccMetId() {
        return (String)get(ACC_MET_ID);
    }

    public void setAccMetId(String accMetId) {
        put(ACC_MET_ID, accMetId);
    }

    public long getAccMbrId() {
        Double lTmp = (Double)get(ACC_MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setAccMbrId(long accMbrId) {
        put(ACC_MBR_ID, new Double(accMbrId));
    }

    public long getAverageConsumption() {
        Double lTmp = (Double)get(AVERAGE_CONSUMPTION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAverageConsumption(long averageConsumption) {
        put(AVERAGE_CONSUMPTION, new Double(averageConsumption));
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

    public long getIndId() {
        Double lTmp = (Double)get(IND_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setIndId(long indId) {
        put(IND_ID, new Double(indId));
    }

    public String getInsMbrDescription() {
        return (String)get(INS_MBR_DESCRIPTION);
    }

    public void setInsMbrDescription(String insMbrDescription) {
        put(INS_MBR_DESCRIPTION, insMbrDescription);
    }


    public String getRznName() {
        return (String)get(RZN_NAME);
    }

    public void setRznName(String rznName) {
        put(RZN_NAME, rznName);
    }

    public String getAdress() {
        return (String)get(ADRESS);
    }

    public void setAdress(String adress) {
        put(ADRESS, adress);
    }

    public String getTrfDescription() {
        return (String)get(RTE_DESCRIPTION);
    }

    public void setTrfDescription(String trfDescription) {
        put(RTE_DESCRIPTION, trfDescription);
    }

    public String getGirDescription() {
        return (String)get(IND_DESCRIPTION);
    }

    public void setGirDescription(String girDescription) {
        put(IND_DESCRIPTION, girDescription);
    }

    public String getSubName() {
        return (String)get(SUB_NAME);
    }

    public void setSubName(String subName) {
        put(SUB_NAME, subName);
    }

    public String getSecName() {
        return (String)get(SEC_NAME);
    }

    public void setSecName(String secName) {
        put(SEC_NAME, secName);
    }


    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new MicromedicionVO());
    }


    public long getInsMbrId() {
        Double lTmp = (Double)get(INS_MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setInsMbrId(long insMbrId) {
        put(INS_MBR_ID, new Double(insMbrId));
    }

    public long getInsMetId() {
        Double lTmp = (Double)get(INS_MET_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setInsMetId(long insMetId) {
        put(INS_MET_ID, new Double(insMetId));
    }

    public long getAccDmtId() {
        Double lTmp = (Double)get(ACC_DMT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccDmtId(long accDmt) {
        put(ACC_DMT_ID, new Double(accDmt));
    }

    public String getAccDmt() {
        return (String)get(ACC_DMT_DESCRIPTION);

    }

    public void setAccDmt(String accDmt) {
        put(ACC_DMT_DESCRIPTION, accDmt);
    }

    public long getOutMetId() {
        Double lTmp = (Double)get(OUT_MET_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setOutMetId(long outMetId) {
        put(OUT_MET_ID, new Double(outMetId));
    }

    public long getOutMbrId() {
        Double lTmp = (Double)get(OUT_MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setOutMbrId(long outMbrId) {
        put(OUT_MBR_ID, new Double(outMbrId));
    }

    public long getRteId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRteId(long trfId) {
        put(RTE_ID, new Double(trfId));
    }

    public long getCclId() {
        Double lTmp = (Double)get(CCL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCclId(long cclId) {
        put(CCL_ID, new Double(cclId));
    }

    public long getDueMonths() {
        Double lTmp = (Double)get(DUE_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setDueMonths(long dueMonths) {
        put(DUE_MONTHS, new Double(dueMonths));
    }

    public String getLocalization() {
        return (String)get(LOCALIZATION);
    }

    public void setLocalization(String localization) {
        put(LOCALIZATION, localization);
    }

    public long getLecturaActual() {
        Double lTmp = (Double)get(M1_LECT_LECTURE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLecturaActual(long lecturaActual) {
        put(M1_LECT_LECTURE, new Double(lecturaActual));
    }

    public long getLecturaAnterior() {
        Double lTmp = (Double)get(M2_LECT_LECTURE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLecturaAnterior(long lecturaAnterior) {
        put(M2_LECT_LECTURE, new Double(lecturaAnterior));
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

    public String getLectDateString() {
        Date d = getLectDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public Date getInstalationDateView() {
        Date lTmp = (Date)get(INSTALATION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

     public void setInstalationDateView(Date instalationDate) {
        put(INSTALATION_DATE, instalationDate);
    }

    public String getInstalationDateString() {
        Date d = getInstalationDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
    
    public String getInstalationDateViewString() {
        Date d = getInstalationDateView();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
    
    public void setMesesAdeudoFinal(long mesesAdeudoFinal) {
        this.mesesAdeudoFinal = mesesAdeudoFinal;
    }

    public long getMesesAdeudoFinal() {
        return mesesAdeudoFinal;
    }

    public String getCaptureDateString() {
        Date d = getCaptureDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getExecutionDateString() {
        Date d = getExecutionDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getConditioningDateString() {
        Date d = getConditioningDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getCreatedDateTimeString() {
        Date d = getCreatedDatetime();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setMtsIdIns(long mtsIdIns) {
        this.mtsIdIns = mtsIdIns;
    }

    public long getMtsIdIns() {
        return mtsIdIns;
    }

    public void setMtsIdRet(long mtsIdRet) {
        this.mtsIdRet = mtsIdRet;
    }

    public long getMtsIdRet() {
        return mtsIdRet;
    }

    public String getResDescription() {
        return (String)get(RES_DESCRIPTION);
    }

    public void setResDescription(String resDescription) {
        put(RES_DESCRIPTION, resDescription);
    }

    public String getMetId() {
        return (String)get(MET_ID);
    }

    public void setMetId(String metId) {
        put(MET_ID, metId);
    }

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public String getMovApplyPeriod() {
        return (String)get(MOV_APPLY_PERIOD);
    }

    public void setMovApplyPeriod(String movApplyPeriod) {
        put(MOV_APPLY_PERIOD, movApplyPeriod);
    }

    public long getAccMtypId() {
        Double lTmp = (Double)get(ACC_MTYP_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccMtypId(long accMtypId) {
        put(ACC_MTYP_ID, new Double(accMtypId));
    }

    public void setAccMtypDescription(String accMtypDescription) {
        put(ACC_MTYP_DESCRIPTION, accMtypDescription);
    }

    public String getAccMtypDescription() {
        return (String)get(ACC_MTYP_DESCRIPTION);
    }

    public void setMtypDescription(String mtypDescription) {
        put(MTYP_DESCRIPTION, mtypDescription);
    }

    public String getMtypDescription() {
        return (String)get(MTYP_DESCRIPTION);
    }

    public String getInsMtypDescription() {
        return (String)get(MTYP_DESCRIPTION_INS);
    }

    public void setInsMtypDescription(String insMtypDescription) {
        put(MTYP_DESCRIPTION_INS, insMtypDescription);
    }

    public String getOutMtypDescription() {
        return (String)get(MTYP_DESCRIPTION_OUT);
    }

    public void setOutMtypDescription(String outMtypDescription) {
        put(MTYP_DESCRIPTION_OUT, outMtypDescription);
    }

    public int getMicConditioning() {
        return micConditioning;
    }

    public void setMicConditioning(int micConditioning) {
        this.micConditioning = micConditioning;
    }

    public long getAccDiameter() {
        Double lTmp = (Double)get(ACC_DIAMETER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccDiameter(long accDiameter) {
        put(ACC_DIAMETER, new Double(accDiameter));
    }

    public long getClnId() {
        Double lTmp = (Double)get(CLN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }

    public long getLotId() {
        Double lTmp = (Double)get(LOT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLotId(long lotId) {
        put(LOT_ID, new Double(lotId));
    }

    public long getJobFlag() {
        Double lTmp = (Double)get(JOB_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setJobFlag(long jobFlag) {
        put(JOB_FLAG, new Double(jobFlag));
    }

    public void setBandTerminada(long bandTerminada) {
        this.bandTerm = bandTerminada;
    }

    public long getBandTerminada() {
        return bandTerm;
    }

    public void setBandBorraIns(long bandBorraIns) {
        this.bandBorraIns = bandBorraIns;
    }

    public long getBandBorraIns() {
        return bandBorraIns;
    }
    
    public long getMtsIdInst() {
        Double lTmp = (Double)get(MTS_ID_INS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMtsIdInst(long mtsIdIns) {
        put(MTS_ID_INS, new Double(mtsIdIns));
    }
    
    public String getInsSelloId() {
        return (String)get(INS_SELLO_ID);
    }

    public void setInsSelloId(String insSelloId) {
        put(INS_SELLO_ID, insSelloId);
    }
    
    public long getInsSbrId() {
        Double lTmp = (Double)get(INS_SBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setInsSbrId(long insSbrId) {
        put(INS_SBR_ID, new Double(insSbrId));
    }
    
    public String getInsSbrDescription() {
        return (String)get(INS_SBR_DESCRIPTION);
    }

    public void setInsSbrDescription(String insSbrDescription) {
        put(INS_SBR_DESCRIPTION, insSbrDescription);
    }
    public long getStsIdIns() {
        Double lTmp = (Double)get(STS_ID_INS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setStsIdIns(long stsIdIns) {
        put(STS_ID_INS, new Double(stsIdIns));
    }
    public String getStsDescriptionIns() {
        return (String)get(STS_DESCRIPTION_INS);
    }

    public void setStsDescriptionIns(String stsDescriptionIns) {
        put(STS_DESCRIPTION_INS, stsDescriptionIns);
    }
    public long getStypIdIns() {
        Double lTmp = (Double)get(STYP_ID_INS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setStypIdIns(long stypIdIns) {
        put(STYP_ID_INS, new Double(stypIdIns));
    }
    public String getStypDescriptionIns() {
        return (String)get(STYP_DESCRIPTION_INS);
    }

    public void setStypDescriptionIns(String stypDescriptionIns) {
        put(STYP_DESCRIPTION_INS, stypDescriptionIns);
    }
    public String getAccSelloId() {
        return (String)get(ACC_SELLO_ID);
    }

    public void setAccSelloId(String accSelloId) {
        put(ACC_SELLO_ID, accSelloId);
    }

    public long getAccSbrId() {
        Double lTmp = (Double)get(ACC_SBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setAccSbrId(long accSbrId) {
        put(ACC_SBR_ID, new Double(accSbrId));
    }
    public String getAccSbrDescription() {
        return (String)get(ACC_SBR_DESCRIPTION);
    }

    public void setAccSbrDescription(String accSbrDescription) {
        put(ACC_SBR_DESCRIPTION, accSbrDescription);
    }
    public String getAccSbrStatus() {
        return (String)get(ACC_SBR_STATUS);
    }

    public void setAccSbrStatus(String accSbrStatus) {
        put(ACC_SBR_STATUS, accSbrStatus);
    }
    public String getAccStsDescription() {
        return (String)get(ACC_STS_DESCRIPTION);
    }

    public void setAccStsDescription(String accStsDescription) {
        put(ACC_STS_DESCRIPTION, accStsDescription);
    }
    public long getAccStsId() {
        Double lTmp = (Double)get(ACC_STS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setAccStsId(long accStsId) {
        put(ACC_STS_ID, new Double(accStsId));
    }
    public String getAccStypDescription() {
        return (String)get(ACC_STYP_DESCRIPTION);
    }

    public void setAccStypDescription(String accStypDescription) {
        put(ACC_STYP_DESCRIPTION, accStypDescription);
    }
    public long getSellosFlag() {
        Double lTmp = (Double)get(SELLOS_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSellosFlag(long sellosFlag) {
        put(SELLOS_FLAG, new Double(sellosFlag));
    }
}
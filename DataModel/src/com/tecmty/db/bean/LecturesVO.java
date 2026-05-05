package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.io.FileInputStream;
import java.io.InputStream;

import java.math.BigDecimal;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class LecturesVO extends LecturesDO {
    private static final String SUB_NAME = "SUB_NAME";
    private static final String SEC_NAME = "SEC_NAME";
    private static final String ANM_DESCRIPTION = "ANM_DESCRIPTION";
    private static final String ANM_DESCRIPTION_2 = "ANM_DESCRIPTION_2";
    private static final String ANM_DESCRIPTION_3 = "ANM_DESCRIPTION_3";
    private static final String ANM_DESCRIPTION_4 = "ANM_DESCRIPTION_4";
    private static final String ANM_DESCRIPTION_5 = "ANM_DESCRIPTION_5";
    private static final String ANM_DESCRIPTION_6 = "ANM_DESCRIPTION_6";
    private static final String ANM_INFO_1 = "ANM_INFO_1";
    private static final String ANM_INFO_2 = "ANM_INFO_2";
    private static final String CONSUMO = "CONSUMO";
    private static final String ACC_AVERAGE_CONSUMPTION = 
        "ACC_AVERAGE_CONSUMPTION";
    private static final String M2_LECT_LECTURE = "M2_LECT_LECTURE";
    private static final String M2_LECT_BILL_PERIOD = "M2_LECT_BILL_PERIOD";
    private static final String LECT_LECTURE_2 = "LECT_LECTURE_2";
    private static final String LECT_LECTURE_3 = "LECT_LECTURE_3";
    private static final String LECT_LECTURE_4 = "LECT_LECTURE_4";
    private static final String LECT_LECTURE_5 = "LECT_LECTURE_5";
    private static final String LECT_LECTURE_6 = "LECT_LECTURE_6";
    private static final String LECT_CONSUMPTION_2 = "LECT_CONSUMPTION_2";
    private static final String LECT_CONSUMPTION_3 = "LECT_CONSUMPTION_3";
    private static final String LECT_CONSUMPTION_4 = "LECT_CONSUMPTION_4";
    private static final String LECT_CONSUMPTION_5 = "LECT_CONSUMPTION_5";
    private static final String LECT_CONSUMPTION_6 = "LECT_CONSUMPTION_6";
    private static final String LECT_CONSUMPTION_7 = "LECT_CONSUMPTION_7";
    private static final String LECT_CONSUMPTION_8 = "LECT_CONSUMPTION_8";
    private static final String LECT_CONSUMPTION_9 = "LECT_CONSUMPTION_9";
    private static final String LECT_CONSUMPTION_10 = "LECT_CONSUMPTION_10";
    private static final String LECT_CONSUMPTION_11 = "LECT_CONSUMPTION_11";
    private static final String LECT_CONSUMPTION_12 = "LECT_CONSUMPTION_12";
    private static final String DMT_VALUE = "DMT_VALUE";
    private static final String RTE_ID = "RTE_ID";
    private static final String CCAL_ID_2 = "CCAL_ID_2";
    private static final String CCAL_ID_3 = "CCAL_ID_3";
    private static final String SXS_BILL_STATUS = "SXS_BILL_STATUS";
    private static final String RZN_TYPE_ID = "RZN_TYPE_ID";
    private static final String ACC_FIX_CONSUMPTION = "ACC_FIX_CONSUMPTION";
    private static final String ACC_SUGGESTED_CONSUMPTION = 
        "ACC_SUGGESTED_CONSUMPTION";
    private static final String EXECUTION_DATE = "EXECUTION_DATE";
    private static final String LECT_DATE_2 = "LECT_DATE_2";
    private static final String MIC_LECTURE_METER_OUT = 
        "MIC_LECTURE_METER_OUT";
    private static final String MIC_LECTURE_METER_INS = 
        "MIC_LECTURE_METER_INS";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String JOB_ID = "JOB_ID";
    private static final String COND_END_DATE = "COND_END_DATE";
    private static final String RDR_NAME = "RDR_NAME";
    private static final String NEW_ACC_DAYS_ACT = "NEW_ACC_DAYS_ACT";
    private static final String NEW_ACC_DAYS_ANT = "NEW_ACC_DAYS_ANT";
    private static final String NEW_ACC_DAYS_LIM = "NEW_ACC_DAYS_LIM";
    private static final String MONTH_DAYS = "MONTH_DAYS";
    private static final String LECT_LECTURE_PREV = "LECT_LECTURE_PREV";
    private static final String CON_ID = "CON_ID";
    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String LOT_ID = "LOT_ID";
    private static final String ORDER_ID = "ORDER_ID";
    private static final String CLN_ID = "CLN_ID";
    private static final String IND_ID = "IND_ID";
    private static final String ACC_DIAMETER = "ACC_DIAMETER";
    private static final String TAC_ID = "TAC_ID";
    private static final String CAC_ID = "CAC_ID";
    private static final String INSTALATION_DATE = "INSTALATION_DATE";
    private static final String CALORIFIC_POWER = "CALORIFIC_POWER";
    private static final String RTE_CORRECTION_FACTOR = "RTE_CORRECTION_FACTOR";
    private static final String EST_LECT_INST = "EST_LECT_INST";
    private static final String EST_LECT_ANT = "EST_LECT_ANT";
    private static final String EST_CON_LECT_ANT = "EST_CON_LECT_ANT";
    private String tipoConsumo;
    private String convenio = "false";
    private double promedioSimulado;
    private boolean completo;
    private boolean condicionada;
    private boolean integrar;
    private static final String RTE_PERCENT_CONSUMPTION = "RTE_PERCENT_CONSUMPTION";
    private static final String MONTHS_CONSUMPTION = "MONTHS_CONSUMPTION";
    private static final String CONSUMO_VALIDO = "CONSUMO_VALIDO";
    private static final String FACTOR_VALIDO = "FACTOR_VALIDO";
    private static final String FACTOR_INFO = "FACTOR_INFO";
    private static final String LECT_GEOLATITUDE = "LECT_GEOLATITUDE";
    private static final String LECT_GEOLONGITUDE = "LECT_GEOLONGITUDE";
    private static final String LECT_PHOTO = "LECT_PHOTO";
    private static final String IS_SAVED_CONSUMPTION = "IS_SAVED_CONSUMPTION";
    
    private boolean hasMessage = false;
    
    private static final String[] fields = 
    { SUB_NAME, SEC_NAME, ANM_DESCRIPTION, ANM_INFO_2, ANM_INFO_1, CONSUMO, 
      ACC_AVERAGE_CONSUMPTION, M2_LECT_LECTURE, M2_LECT_BILL_PERIOD, 
      LECT_LECTURE_2, LECT_LECTURE_3, LECT_LECTURE_4, LECT_LECTURE_5, 
      LECT_LECTURE_6, ANM_DESCRIPTION_2, ANM_DESCRIPTION_3, ANM_DESCRIPTION_4, 
      ANM_DESCRIPTION_5, ANM_DESCRIPTION_6, LECT_CONSUMPTION_2, 
      LECT_CONSUMPTION_3, LECT_CONSUMPTION_4, LECT_CONSUMPTION_5, 
      LECT_CONSUMPTION_6, DMT_VALUE, RTE_ID, CCAL_ID_2, CCAL_ID_3, 
      SXS_BILL_STATUS, RZN_TYPE_ID, ACC_FIX_CONSUMPTION, 
      ACC_SUGGESTED_CONSUMPTION, LECT_CONSUMPTION_7, LECT_CONSUMPTION_8, 
      LECT_CONSUMPTION_9, LECT_CONSUMPTION_10, LECT_CONSUMPTION_11, 
      LECT_CONSUMPTION_12, EXECUTION_DATE, LECT_DATE_2, MIC_LECTURE_METER_INS, 
      MIC_LECTURE_METER_OUT, CON_DESCRIPTION, JOB_ID, COND_END_DATE, RDR_NAME, 
      NEW_ACC_DAYS_ACT, NEW_ACC_DAYS_ANT, NEW_ACC_DAYS_LIM, MONTH_DAYS, 
      LECT_LECTURE_PREV, CON_ID, DUE_MONTHS, LOT_ID, ORDER_ID, CLN_ID, IND_ID, 
      ACC_DIAMETER, TAC_ID, INSTALATION_DATE,CALORIFIC_POWER, RTE_CORRECTION_FACTOR,RTE_PERCENT_CONSUMPTION,
      EST_LECT_INST, EST_LECT_ANT, EST_CON_LECT_ANT, MONTHS_CONSUMPTION, CONSUMO_VALIDO, CAC_ID,
      FACTOR_VALIDO, FACTOR_INFO, LECT_GEOLATITUDE, LECT_GEOLONGITUDE, LECT_PHOTO, IS_SAVED_CONSUMPTION};
      
      private double tipoCalculo = 3.0;


    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }


    public void setAnmDescription(String anmDescription) {
        put(ANM_DESCRIPTION, anmDescription);
    }

    public String getAnmDescription() {
        return (String)get(ANM_DESCRIPTION);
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
        return buildFromDO(hmOrg, new LecturesVO());
    }

    public void setAnmInfoDescription2(String anmDescription) {
        put(ANM_INFO_2, anmDescription);
    }

    public String getAnmInfoDescription2() {
        return (String)get(ANM_INFO_2);
    }

    public void setAnmInfoDescription1(String anmDescription) {
        put(ANM_INFO_1, anmDescription);
    }

    public String getAnmInfoDescription1() {
        return (String)get(ANM_INFO_1);
    }

    public double getPromedioActual() {
        Double lTmp = (Double)get(ACC_AVERAGE_CONSUMPTION);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPromedioActual(double promedio) {
        put(ACC_AVERAGE_CONSUMPTION, new Double(promedio));
    }

    public void setTipoConsumo(String tipoConsumo) {
        this.tipoConsumo = tipoConsumo;
    }

    public String getTipoConsumo() {
        return tipoConsumo;
    }


    public void setCompleto(boolean completo) {
        this.completo = completo;
    }

    public boolean isCompleto() {
        return completo;
    }

    public double getLastLecture() {
        Double lTmp = (Double)get(M2_LECT_LECTURE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLastLecture(double lastLecture) {
        put(M2_LECT_LECTURE, new Double(lastLecture));
    }

    public void setComercialCal2(String comercialCalId) {
        put(CCAL_ID_2, comercialCalId);
    }

    public String getComercialCal2() {
        return (String)get(CCAL_ID_2);
    }

    public void setComercialCal3(String comercialCalId) {
        put(CCAL_ID_3, comercialCalId);
    }

    public String getComercialCal3() {
        return (String)get(CCAL_ID_3);
    }

    public double getLectLecture2() {
        Double lTmp = (Double)get(LECT_LECTURE_2);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectLecture2(double lectLecture) {
        put(LECT_LECTURE_2, new Double(lectLecture));
    }

    public double getLectLecture3() {
        Double lTmp = (Double)get(LECT_LECTURE_3);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectLecture3(double lectLecture) {
        put(LECT_LECTURE_3, new Double(lectLecture));
    }

    public double getLectLecture4() {
        Double lTmp = (Double)get(LECT_LECTURE_4);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectLecture4(double lectLecture) {
        put(LECT_LECTURE_4, new Double(lectLecture));
    }

    public double getLectLecture5() {
        Double lTmp = (Double)get(LECT_LECTURE_5);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectLecture5(double lectLecture) {
        put(LECT_LECTURE_5, new Double(lectLecture));
    }

    public double getLectLecture6() {
        Double lTmp = (Double)get(LECT_LECTURE_6);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectLecture6(double lectLecture) {
        put(LECT_LECTURE_6, new Double(lectLecture));
    }

    public void setAnmDescription2(String anmDescription) {
        put(ANM_DESCRIPTION_2, anmDescription);
    }

    public String getAnmDescription2() {
        return (String)get(ANM_DESCRIPTION_2);
    }

    public void setAnmDescription3(String anmDescription) {
        put(ANM_DESCRIPTION_3, anmDescription);
    }

    public String getAnmDescription3() {
        return (String)get(ANM_DESCRIPTION_3);
    }

    public void setAnmDescription4(String anmDescription) {
        put(ANM_DESCRIPTION_4, anmDescription);
    }

    public String getAnmDescription4() {
        return (String)get(ANM_DESCRIPTION_4);
    }

    public void setAnmDescription5(String anmDescription) {
        put(ANM_DESCRIPTION_5, anmDescription);
    }

    public String getAnmDescription5() {
        return (String)get(ANM_DESCRIPTION_5);
    }

    public void setAnmDescription6(String anmDescription) {
        put(ANM_DESCRIPTION_6, anmDescription);
    }

    public String getAnmDescription6() {
        return (String)get(ANM_DESCRIPTION_6);
    }

    public double getLectConsumption2() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_2);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption2(double lectConsumption) {
        put(LECT_CONSUMPTION_2, new Double(lectConsumption));
    }

    public double getLectConsumption3() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_3);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption3(double lectConsumption) {
        put(LECT_CONSUMPTION_3, new Double(lectConsumption));
    }

    public double getLectConsumption4() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_4);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption4(double lectConsumption) {
        put(LECT_CONSUMPTION_4, new Double(lectConsumption));
    }

    public double getLectConsumption5() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_5);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption5(double lectConsumption) {
        put(LECT_CONSUMPTION_5, new Double(lectConsumption));
    }

    public double getLectConsumption6() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_6);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption6(double lectConsumption) {
        put(LECT_CONSUMPTION_6, new Double(lectConsumption));
    }

    public double getLectConsumption7() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_7);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption7(double lectConsumption) {
        put(LECT_CONSUMPTION_7, new Double(lectConsumption));
    }

    public double getLectConsumption8() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_8);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption8(double lectConsumption) {
        put(LECT_CONSUMPTION_8, new Double(lectConsumption));
    }

    public double getLectConsumption9() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_9);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption9(double lectConsumption) {
        put(LECT_CONSUMPTION_9, new Double(lectConsumption));
    }

    public double getLectConsumption10() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_10);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption10(double lectConsumption) {
        put(LECT_CONSUMPTION_10, new Double(lectConsumption));
    }

    public double getLectConsumption11() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_11);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption11(double lectConsumption) {
        put(LECT_CONSUMPTION_11, new Double(lectConsumption));
    }

    public double getLectConsumption12() {
        Double lTmp = (Double)get(LECT_CONSUMPTION_12);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption12(double lectConsumption) {
        put(LECT_CONSUMPTION_12, new Double(lectConsumption));
    }

    public void setPromedioSimulado(double promedioSimulado) {
        this.promedioSimulado = promedioSimulado;
    }

    public double getPromedioSimulado() {
        return promedioSimulado;
    }

    public double getDmtValue() {
        Double lTmp = (Double)get(DMT_VALUE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setDmtValue(double dmtValue) {
        put(DMT_VALUE, new Double(dmtValue));
    }

    public String getBillStatus() {
        return (String)get(SXS_BILL_STATUS);
    }

    public void setBillStatus(String billStatus) {
        put(SXS_BILL_STATUS, billStatus);
    }

    public long getPromedioFijo() {
        Double lTmp = (Double)get(ACC_FIX_CONSUMPTION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPromedioFijo(long promedioFijo) {
        put(ACC_FIX_CONSUMPTION, new Double(promedioFijo));
    }

    public long getConsumoSugerido() {
        Double lTmp = (Double)get(ACC_SUGGESTED_CONSUMPTION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setConsumoSugerido(long consumoSugerido) {
        put(ACC_SUGGESTED_CONSUMPTION, new Double(consumoSugerido));
    }

    public long getRznIdType() {
        Double lTmp = (Double)get(RZN_TYPE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRznIdType(long rznIdType) {
        put(RZN_TYPE_ID, new Double(rznIdType));
    }

    public Date getMicroExecutionDate() {
        Date lTmp = (Date)get(EXECUTION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }


    public void setMicroExecutionDate(Date lectDate) {
        put(EXECUTION_DATE, lectDate);
    }

    public Date getLastDate() {
        Date lTmp = (Date)get(LECT_DATE_2);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastDate(Date lectDate) {
        put(LECT_DATE_2, lectDate);
    }

    public String getLectDateString() {
        Date d = getLectDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public double getLectMeterOut() {
        Double lTmp = (Double)get(MIC_LECTURE_METER_OUT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectMeterOut(double lectMeterOut) {
        put(MIC_LECTURE_METER_OUT, new Double(lectMeterOut));
    }

    public double getLectMeterIns() {
        Double lTmp = (Double)get(MIC_LECTURE_METER_INS);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectMeterIns(double lectMeterIns) {
        put(MIC_LECTURE_METER_INS, new Double(lectMeterIns));
    }

    public String getConceptDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setConceptDescription(String conceptDescription) {
        put(CON_DESCRIPTION, conceptDescription);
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

    public Date getConditioningDate() {
        Date lTmp = (Date)get(COND_END_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setConditioningDate(Date conditioningDate) {
        put(COND_END_DATE, conditioningDate);
    }

    public void setCondicionada(boolean condicionada) {
        this.condicionada = condicionada;
    }

    public boolean isCondicionada() {
        return condicionada;
    }

    public void setRdrName(String rdrName) {
        put(RDR_NAME, rdrName);
    }

    public String getRdrName() {
        return (String)get(RDR_NAME);
    }

    public void setNewAccDaysAnt(long newAccDaysAnt) {
        put(NEW_ACC_DAYS_ANT, new Double(newAccDaysAnt));
    }

    public long getNewAccDaysAnt() {
        Double lTmp = (Double)get(NEW_ACC_DAYS_ANT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setNewAccDaysAct(long newAccDaysAct) {
        put(NEW_ACC_DAYS_ACT, new Double(newAccDaysAct));
    }

    public long getNewAccDaysAct() {
        Double lTmp = (Double)get(NEW_ACC_DAYS_ACT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;

    }

    public void setNewAccDaysLimit(String newAccDaysLim) {
        put(NEW_ACC_DAYS_LIM, newAccDaysLim);
    }

    public long getNewAccDaysLimit() {
        String sTmp = (String)get(NEW_ACC_DAYS_LIM);
        if (sTmp != null)
            return Long.parseLong(sTmp);
        return 0L;

    }

    public void setMonthDays(String monthDays) {
        put(MONTH_DAYS, monthDays);
    }

    public long getMonthDays() {

        String sTmp = (String)get(MONTH_DAYS);
        if (sTmp != null)
            return Long.parseLong(sTmp);
        return 0L;

    }

    public double getLectLecturePrev() {
        Double lTmp = (Double)get(LECT_LECTURE_PREV);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectLecturePrev(double lectLecturePrev) {
        put(LECT_LECTURE_PREV, new Double(lectLecturePrev));
    }

    public long getRteId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }
    /*public String getLectDateString() {
        String sRet = "";
        if (getLectDate() != null)
            sRet = Constants.DATE_FORMAT.format(getLectDate());
        return sRet;
    }

        public String getLectDateString(){
                Date d = getLectDate();
                        return d==null?Constants.CAD_VACIO:Constants.DATE_FORMAT.format(d);
        }
        */

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public void setIntegrar(boolean integrar) {
        this.integrar = integrar;
    }

    public boolean isIntegrar() {
        return integrar;
    }

    public void setConvenio(String convenio) {
        this.convenio = convenio;
    }

    public String getConvenio() {
        return convenio;
    }

    public long getDueMonths() {
        Double lTmp = (Double)get(DUE_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDueMonths(long dueMonths) {
        put(DUE_MONTHS, new Double(dueMonths));
    }

    public long getLotId() {
        Double lTmp = (Double)get(LOT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisLotId(long lotId) {
        put(LOT_ID, new Double(lotId));
    }

    public long getOrderId() {
        Double lTmp = (Double)get(ORDER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setOrderId(long orderId) {
        put(ORDER_ID, new Double(orderId));
    }
    
    public long getClnId() {
        Double lTmp = (Double)get(CLN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }

    public long getIndId() {
        Double lTmp = (Double)get(IND_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisIndId(long indId) {
        put(IND_ID, new Double(indId));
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

    public long getTacId() {
        Double lTmp = (Double)get(TAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTacId(long tacId) {
        put(TAC_ID, new Double(tacId));
    }
    
    public long getCacId() {
        Double lTmp = (Double)get(CAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCacId(long cacId) {
        put(CAC_ID, new Double(cacId));
    }

    public Date getInstalationDate() {
        Date lTmp = (Date)get(INSTALATION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }


    public void setInstalationDate(Date instalationDate) {
        put(INSTALATION_DATE, instalationDate);
    }
    
    public double getCalorificPower() {
        Double lTmp = (Double)get(CALORIFIC_POWER);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCalorificPower(double secId) {
        put(CALORIFIC_POWER, new Double(secId));
    }
    
    public long getRteCorrectionFactor() {
        Double lTmp = (Double)get(RTE_CORRECTION_FACTOR);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRteCorrectionFactor(long rteCorrectionFactor) {
        put(RTE_CORRECTION_FACTOR, new Double(rteCorrectionFactor));
    }
    
    public double getEstLectInst() {
        Double lTmp = (Double)get(EST_LECT_INST);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setEstLectInst(double estLectInst) {
        put(EST_LECT_INST, new Double(estLectInst));
    }
    
    public double getEstLectAnt() {
        Double lTmp = (Double)get(EST_LECT_ANT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setEstLectAnt(double estLectAnt) {
        put(EST_LECT_ANT, new Double(estLectAnt));
    }
	
	public String getEstConLectAnt() {
        return (String)get(EST_CON_LECT_ANT);
    }

    public void setEstConLectAnt(String estConLectAnt) {
        put(EST_CON_LECT_ANT, estConLectAnt);
    }

    public double getRtePercentConsumption() {
        Double lTmp = (Double)get(RTE_PERCENT_CONSUMPTION);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setRtePercentConsumption(double rtePercentConsumption) {
        put(RTE_PERCENT_CONSUMPTION, new Double(rtePercentConsumption));
    }

    public long getMonthsConsumption() {
        Double lTmp = (Double)get(MONTHS_CONSUMPTION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMonthsConsumption(long monthsConsumption) {
        put(MONTHS_CONSUMPTION, new Double(monthsConsumption));
    }
    
    public String getConsumoValido() {
        return (String)get(CONSUMO_VALIDO);
    }

    public void setConsumoValido(String consumoValido) {
        put(CONSUMO_VALIDO, consumoValido);
    }
    
    public void setFactorValido(String factorValido) {
        put(FACTOR_VALIDO, factorValido);
    }
    
    public String getFactorValido() {
        return (String)get(FACTOR_VALIDO);
    }
    
    public String getFactorInfo() {
        return (String)get(FACTOR_INFO);
    }

    public void setFactorInfo(String factorInfo) {
        put(FACTOR_INFO, factorInfo);
    }

    public BigDecimal getLectGeolatitude() {
        BigDecimal lTmp = (BigDecimal)get(LECT_GEOLATITUDE);
        if (lTmp != null)
            return lTmp;
        return new BigDecimal("0");
    }

    public void setLectGeolatitude(BigDecimal latitude) {
        put(LECT_GEOLATITUDE, latitude);
    }
    
    public BigDecimal getLectGeolongitude() {
        BigDecimal lTmp = (BigDecimal)get(LECT_GEOLONGITUDE);
        if (lTmp != null)
            return lTmp;
        return new BigDecimal("0");
    }
    
    public void setLectGeolongitude(BigDecimal longitude) {
        put(LECT_GEOLONGITUDE, longitude);
    }

    public InputStream getLectPhoto() {
        return (InputStream)get(LECT_PHOTO);
    }
    
    public void setLectPhoto(InputStream foto) {
        put(LECT_PHOTO, foto); ;
    }

    public void setTipoCalculo(double tipoCalculo) {
        this.tipoCalculo = tipoCalculo;
    }
    
    public String getTipoCalculoString(){
        switch(new Double(this.tipoCalculo).intValue()){
            case 1:
                return "ESTIMACION_CAMBIO";
            case 2:
                return "PROMEDIO ACTUAL";
            case 3:
                return "NORMAL";
            case 4:
                return "ESTIMACIÓN NUEVA";
        }
        
        return "NORMAL";
    }
    
    public void setIsSavedConsumption(boolean isSavedConsumption) {
        put(IS_SAVED_CONSUMPTION, Boolean.valueOf(isSavedConsumption));
    }

    public Boolean getIsSavedConsumption() {
        Boolean bTmp = (Boolean)get(IS_SAVED_CONSUMPTION);
        if (bTmp != null)
            return bTmp;
        return Boolean.valueOf(true);
    }
    
    public boolean getHasMessage(){
        return hasMessage;
    }
    
    public void setHasMessage(boolean bool){
        this.hasMessage = bool;
    }
    
}

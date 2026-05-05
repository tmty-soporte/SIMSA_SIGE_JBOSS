package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class InspectionsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.InspectionsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "INSPECTIONS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String INS_ID = "INS_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String INS_ORIGIN_DEP = "INS_ORIGIN_DEP";
    private static final String INS_STATUS = "INS_STATUS";
    private static final String INS_INSPECTOR = "INS_INSPECTOR";
    private static final String FOL_ID = "FOL_ID";
    private static final String ANM_ID = "ANM_ID";
    private static final String ANM_METER = "ANM_METER";
    private static final String INS_INSERT_DATE = "INS_INSERT_DATE";
    private static final String RES_ID = "RES_ID";
    private static final String INS_METER = "INS_METER";
    private static final String INS_ADULTS = "INS_ADULTS";
    private static final String INS_CHILDREN = "INS_CHILDREN";
    private static final String INS_WC = "INS_WC";
    private static final String INS_AIR_CONDITIONER = "INS_AIR_CONDITIONER";
    private static final String INS_TANK = "INS_TANK";
    private static final String INS_CISTERN = "INS_CISTERN";
    private static final String INS_HIDRO = "INS_HIDRO";
    private static final String INS_PUMP = "INS_PUMP";
    private static final String INS_GARDEN = "INS_GARDEN";
    private static final String INS_IRRIGATION_TYPE = "INS_IRRIGATION_TYPE";
    private static final String INS_WASHING_MACHINE = "INS_WASHING_MACHINE";
    private static final String INS_INTERNAL_LEAK = "INS_INTERNAL_LEAK";
    private static final String INS_POOL = "INS_POOL";
    private static final String INS_LECTURE_METER = "INS_LECTURE_METER";
    private static final String INS_SUGGESTED_AVERAGE = 
        "INS_SUGGESTED_AVERAGE";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String INS_PRINTING_DATE = "INS_PRINTING_DATE";
    private static final String INS_EXECUTION_DATE = "INS_EXECUTION_DATE";
    private static final String INS_CAPTURE_DATE = "INS_CAPTURE_DATE";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String INS_PIPE_DIAMETER = "INS_PIPE_DIAMETER";
    private static final String INS_COMMENTS = "INS_COMMENTS";
    private static final String INS_APPLICANT = "INS_APPLICANT";
    private static final String INS_ATTENDANT = "INS_ATTENDANT";
    private static final String INS_REAL_ATTENDANT = "INS_REAL_ATTENDANT";
    private static final String OBS_ID = "OBS_ID";
    private static final String IND_ID = "IND_ID";
    private static final String RTE_ID = "RTE_ID";
    private static final String MOD_ID = "MOD_ID";
    private static final String INS_METER_MBR = "INS_METER_MBR";
    private static final String INS_METER_VALIDATE = "INS_METER_VALIDATE";
    private static final String CCAL_ID = "CCAL_ID";

    //AQUI EMPIEZAN PARA GUARDAR LAS INSPECCIONES ATRAVEZ DEL TIEMPO !!!
    private static final String HIS_LOT_ID = "HIS_LOT_ID";
    private static final String HIS_CLN_ID = "HIS_CLN_ID";
    private static final String HIS_RTE_ID = "HIS_RTE_ID";
    private static final String HIS_IND_ID = "HIS_IND_ID";
    private static final String HIS_MET_ID = "HIS_MET_ID";
    private static final String HIS_MBR_ID = "HIS_MBR_ID";

    private static final String HIS_TAC_ID = "HIS_TAC_ID";
    private static final String HIS_ACC_DIAMETER = "HIS_ACC_DIAMETER";
    private static final String HIS_DUE_MONTHS = "HIS_DUE_MONTHS";
    private static final String HIS_INVOICE_MONTH = "HIS_INVOICE_PERIOD";
    private static final String HIS_MET_INSTALATION_DATE = 
        "HIS_MET_INSTALATION_DATE";
    private static final String HIS_AVERAGE_CONSUMPTION = 
        "HIS_AVERAGE_CONSUMPTION";


    private static final String[] fields = 
    { INS_ID, ACC_ID, INS_ORIGIN_DEP, INS_STATUS, INS_INSPECTOR, FOL_ID, 
      ANM_ID, INS_INSERT_DATE, RES_ID, INS_METER, OBS_ID, INS_ADULTS, 
      INS_CHILDREN, INS_WC, INS_AIR_CONDITIONER, INS_TANK, INS_CISTERN, 
      INS_HIDRO, INS_PUMP, INS_GARDEN, INS_IRRIGATION_TYPE, 
      INS_WASHING_MACHINE, INS_INTERNAL_LEAK, INS_POOL, INS_LECTURE_METER, 
      INS_SUGGESTED_AVERAGE, CREATED_USER, LAST_UPDATE_USER, INS_PRINTING_DATE, 
      INS_EXECUTION_DATE, INS_CAPTURE_DATE, CREATED_DATETIME, 
      LAST_UPDATE_DATETIME, INS_PIPE_DIAMETER, INS_COMMENTS, INS_APPLICANT, 
      INS_ATTENDANT, INS_REAL_ATTENDANT, IND_ID, MOD_ID, INS_METER_MBR, 
      INS_METER_VALIDATE, CCAL_ID, ANM_METER, RTE_ID, HIS_LOT_ID, HIS_CLN_ID, 
      HIS_RTE_ID, HIS_IND_ID, HIS_MET_ID, HIS_MBR_ID, HIS_TAC_ID, 
      HIS_ACC_DIAMETER, HIS_DUE_MONTHS, HIS_INVOICE_MONTH, 
      HIS_MET_INSTALATION_DATE, HIS_AVERAGE_CONSUMPTION };

    private HashMap pk;
    private HashMap linkDetalle;

    public InspectionsDO() {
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
        setInsId(Long.parseLong((String)pk.get(INS_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(INS_ID, new Long(getInsId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public void setLinkDetalle() {
        linkDetalle = new HashMap();
        linkDetalle.put(ACC_ID, new Long(getAccId()));
    }

    public HashMap getLinkDetalle() {
        return linkDetalle;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new InspectionsDO());
    }


    public long getInsMetMbr() {
        Double lTmp = (Double)get(INS_METER_MBR);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public long getInsId() {
        Double lTmp = (Double)get(INS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getIndId() {
        Double lTmp = (Double)get(IND_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public long getTrfId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTrfId(long trfId) {
        put(RTE_ID, new Double(trfId));
    }

    public long getModId() {
        Double lTmp = (Double)get(MOD_ID);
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
        Double lTmp = (Double)get(INS_ORIGIN_DEP);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getFolId() {
        Double lTmp = (Double)get(FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getAnomaly() {
        Double lTmp = (Double)get(ANM_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getMeter() {
        return (String)get(INS_METER);

    }

    public String getMeterValidate() {
        return (String)get(INS_METER_VALIDATE);

    }

    public String getInspector() {
        return (String)get(INS_INSPECTOR);

    }


    public long getResult() {
        Double lTmp = (Double)get(RES_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getAdults() {
        Double lTmp = (Double)get(INS_ADULTS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getChildren() {
        Double lTmp = (Double)get(INS_CHILDREN);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getWc() {
        Double lTmp = (Double)get(INS_WC);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getAirConditioner() {
        Double lTmp = (Double)get(INS_AIR_CONDITIONER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getTank() {
        Double lTmp = (Double)get(INS_TANK);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getCistern() {
        Double lTmp = (Double)get(INS_CISTERN);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getHidro() {
        Double lTmp = (Double)get(INS_HIDRO);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getPump() {
        Double lTmp = (Double)get(INS_PUMP);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public double getGarden() {
        Double lTmp = (Double)get(INS_GARDEN);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public long getIrrigationType() {
        Double lTmp = (Double)get(INS_IRRIGATION_TYPE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getWashingMachine() {
        Double lTmp = (Double)get(INS_WASHING_MACHINE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getInternalLeak() {
        Double lTmp = (Double)get(INS_INTERNAL_LEAK);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getPool() {
        Double lTmp = (Double)get(INS_POOL);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public double getLectureMeter() {
        Double lTmp = (Double)get(INS_LECTURE_METER);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public long getAverageSuggested() {
        Double lTmp = (Double)get(INS_SUGGESTED_AVERAGE);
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
        Date lTmp = (Date)get(INS_INSERT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public Date getPrintingDate() {
        Date lTmp = (Date)get(INS_PRINTING_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public Date getExecutionDate() {
        Date lTmp = (Date)get(INS_EXECUTION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public Date getCaptureDate() {
        Date lTmp = (Date)get(INS_CAPTURE_DATE);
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

    public Date getLastUpdateDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getStatus() {
        return (String)get(INS_STATUS);
    }

    public long getPipeDiameter() {
        Double lTmp = (Double)get(INS_PIPE_DIAMETER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;

    }

    public String getComments() {
        return (String)get(INS_COMMENTS);
    }

    public String getApplicant() {
        return (String)get(INS_APPLICANT);
    }

    public String getAttendant() {
        return (String)get(INS_ATTENDANT);
    }

    public String getRealAttendant() {
        return (String)get(INS_REAL_ATTENDANT);
    }


    public void setInsMetMbr(long insMetMbr) {
        put(INS_METER_MBR, new Double(insMetMbr));
    }

    public void setInsId(long insId) {
        put(INS_ID, new Double(insId));
    }

    public void setIndId(long indId) {
        put(IND_ID, new Double(indId));
    }

    public void setModId(long modId) {
        put(MOD_ID, new Double(modId));
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public void setOriginDep(long originDep) {
        put(INS_ORIGIN_DEP, new Double(originDep));
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }

    public void setAnomaly(long anomaly) {
        put(ANM_ID, new Double(anomaly));
    }

    public void setMeter(String meter) {
        put(INS_METER, meter);
    }

    public void setMeterValidate(String meterValidate) {
        put(INS_METER_VALIDATE, meterValidate);
    }

    public void setInspector(String inspector) {
        put(INS_INSPECTOR, inspector);
    }


    public void setResult(long result) {
        put(RES_ID, new Double(result));
    }

    public void setAdults(long adults) {
        put(INS_ADULTS, new Double(adults));
    }

    public void setChildren(long children) {
        put(INS_CHILDREN, new Double(children));
    }

    public void setWc(long wc) {
        put(INS_WC, new Double(wc));
    }

    public void setAirConditioner(long airConditioner) {
        put(INS_AIR_CONDITIONER, new Double(airConditioner));
    }

    public void setTank(long tank) {
        put(INS_TANK, new Double(tank));
    }

    public void setCistern(long cistern) {
        put(INS_CISTERN, new Double(cistern));
    }

    public void setHidro(long hidro) {
        put(INS_HIDRO, new Double(hidro));
    }

    public void setPump(long pump) {
        put(INS_PUMP, new Double(pump));
    }

    public void setGarden(double garden) {
        put(INS_GARDEN, new Double(garden));
    }

    public void setIrrigationType(long irrigationType) {
        put(INS_IRRIGATION_TYPE, new Double(irrigationType));
    }

    public void setWashingMachine(long washingMachine) {
        put(INS_WASHING_MACHINE, new Double(washingMachine));
    }

    public void setInternalLeak(long internalLeak) {
        put(INS_INTERNAL_LEAK, new Double(internalLeak));
    }

    public void setPool(long pool) {
        put(INS_POOL, new Double(pool));
    }

    public void setLectureMeter(double lectureMeter) {
        put(INS_LECTURE_METER, new Double(lectureMeter));
    }

    public void setAverageSuggested(long averageSuggested) {
        put(INS_SUGGESTED_AVERAGE, new Double(averageSuggested));
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public void setPrintingDate(Date printingDate) {
        put(INS_PRINTING_DATE, printingDate);
    }

    public void setInsertDate(Date insertDate) {
        put(INS_INSERT_DATE, insertDate);
    }

    public void setExecutionDate(Date executionDate) {
        put(INS_EXECUTION_DATE, executionDate);
    }

    public void setCaptureDate(Date captureDate) {
        put(INS_CAPTURE_DATE, captureDate);
    }

    public void setCreatedDatetime(Date createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
    }

    public void setLastUpdateDateTime(Date lastUpdateDate) {
        put(LAST_UPDATE_DATETIME, lastUpdateDate);
    }

    public void setStatus(String status) {
        put(INS_STATUS, status);
    }

    public void setPipeDiameter(long pipeDiameter) {
        put(INS_PIPE_DIAMETER, new Double(pipeDiameter));
    }

    public void setComments(String comments) {
        put(INS_COMMENTS, comments);
    }

    public void setAttendant(String attendant) {
        put(INS_ATTENDANT, attendant);
    }

    public void setApplicant(String applicant) {
        put(INS_APPLICANT, applicant);
    }

    public void setrealAttendant(String realAttendant) {
        put(INS_REAL_ATTENDANT, realAttendant);
    }

    public long getObsId() {
        Double lTmp = (Double)get(OBS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setObsId(long obsPred) {
        put(OBS_ID, new Double(obsPred));
    }

    public void setComercialCal(String comercialCalId) {
        put(CCAL_ID, comercialCalId);
    }

    public String getComercialCal() {
        return (String)get(CCAL_ID);
    }

    public long getAnomalyMeter() {
        Double lTmp = (Double)get(ANM_METER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAnomalyMeter(long anomaly) {
        put(ANM_METER, new Double(anomaly));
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
        return -1;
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
        return -1;
    }

    public void setHisMbrId(long hisMbrId) {
        put(HIS_MBR_ID, new Double(hisMbrId));
    }

    public long getHisAccDiameter() {
        Double lTmp = (Double)get(HIS_ACC_DIAMETER);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setHisAccDiameter(long hisAccDiameter) {
        put(HIS_ACC_DIAMETER, new Double(hisAccDiameter));
    }

    public long getHisDueMonths() {
        Double lTmp = (Double)get(HIS_DUE_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setHisDueMonths(long hisDueMonths) {
        put(HIS_DUE_MONTHS, new Double(hisDueMonths));
    }

    public String getHisInvoiceMonth() {
        return (String)get(HIS_INVOICE_MONTH);
    }

    public void setHisInvoiceMonth(String hisInvoiceMonth) {
        put(HIS_INVOICE_MONTH, hisInvoiceMonth);
    }

    public Date getHisMetInstalationDate() {
        Date lTmp = (Date)get(HIS_MET_INSTALATION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setHisMetInstalationDate(Date metInstalationDate) {
        put(HIS_MET_INSTALATION_DATE, metInstalationDate);
    }

    public long getHisTacId() {
        Double lTmp = (Double)get(HIS_TAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setHisTacId(long hisTacId) {
        put(HIS_TAC_ID, new Double(hisTacId));
    }

    public double getHisAverageConsumtion() {
        Double lTmp = (Double)get(HIS_AVERAGE_CONSUMPTION);
        if (lTmp != null)
            return lTmp.doubleValue();
        return -1;
    }

    public void setHisAverageConsumtion(double hisAverageConsumtion) {
        put(HIS_AVERAGE_CONSUMPTION, new Double(hisAverageConsumtion));
    }

}

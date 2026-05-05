package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class InspectionsVO extends InspectionsDO {
    private static final String SUB_NAME = "SUB_NAME";
    private static final String SEC_NAME = "SEC_NAME";
    private static final String ANM_DESCRIPTION = "ANM_DESCRIPTION";
    private static final String OBS_DESCRIPTION = "OBS_DESCRIPTION";
    private static final String RES_DESCRIPTION = "RES_DESCRIPTION";
    private static final String CLN_NAME = "CLN_NAME";
    private static final String CLN_LNAME_1 = "CLN_LNAME_1";
    private static final String CLN_LNAME_2 = "CLN_LNAME_2";
    private static final String CLN_TEL = "CLN_TEL";
    private static final String LOT_STREET = "LOT_STREET";
    private static final String LOT_STREET_NUM = "LOT_STREET_NUM";
    private static final String LOT_ZIP_CODE = "LOT_ZIP_CODE";
    private static final String LOT_INT_NUM = "LOT_INT_NUM";
    private static final String STT_EQUIV = "STT_EQUIV";
    private static final String RZN_NAME = "RZN_NAME";
    //private static final String RTE_ID = "RTE_ID";
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String LOCALIZATION = "LOCALIZATION";
    private static final String ACC_DIAMETER = "ACC_DIAMETER";
    private static final String CLN_TEL_CEL = "CLN_TEL_CEL";
    private static final String CLN_TEL_2 = "CLN_TEL_2";
    private static final String TCL_ID = "TCL_ID";
    private static final String CLN_ID = "CLN_ID";
    private static final String TCL_DESCRIPTION = "TCL_DESCRIPTION";
    private static final String CLN_FISCAL_ADDR = "CLN_FISCAL_ADDR";
    private static final String MET_ID = "MET_ID";
    private static final String IND_DESCRIPTION = "IND_DESCRIPTION";
    private static final String INSPECTOR_NAME = "INSPECTOR_NAME";
    private static final String MBR_DESCRIPTION = "MBR_DESCRIPTION";
    private static final String MBR_DESCRIPTION_INS = "MBR_DESCRIPTION_INS";
    private static final String DEPT_NAME = "DEPT_NAME";
    private static final String DMT_DESCRIPTION = "DMT_DESCRIPTION";
    private static final String DMT_ID = "DMT_ID";
    private static final String PIPE_DMT_DESCRIPTION = "PIPE_DMT_DESCRIPTION";
    private static final String TAC_DESCRIPTION = "TAC_DESCRIPTION";
    private static final String RTE_PRIORITY = "RTE_PRIORITY";

    //nuevos para la historia de inspecciones atravez del tiempo
    private static final String CCC_PERIOD = "CCC_PERIOD";

    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String FECHA_INSTALACION = "FECHA_INSTALACION";
    private static final String LOT_ID = "LOT_ID";
    private static final String TAC_ID = "TAC_ID";
    private static final String MBR_ID = "MBR_ID";
    private static final String ACC_AVERAGE_CONSUMPTION = 
        "ACC_AVERAGE_CONSUMPTION";


    private static final String[] fields =
    /*, IND_ID*/ /*RTE_ID,*/ { SUB_NAME, SEC_NAME, ANM_DESCRIPTION, 
                               OBS_DESCRIPTION, RES_DESCRIPTION, CLN_NAME, 
                               CLN_LNAME_1, CLN_LNAME_2, CLN_TEL, LOT_STREET, 
                               LOT_STREET_NUM, LOT_ZIP_CODE, LOT_INT_NUM, 
                               STT_EQUIV, RZN_NAME, RTE_DESCRIPTION, 
                               LOCALIZATION, ACC_DIAMETER, 
                               CLN_TEL_CEL, CLN_TEL_2, TCL_ID, CLN_ID, 
                               TCL_DESCRIPTION, CLN_FISCAL_ADDR, MET_ID, 
                               IND_DESCRIPTION, INSPECTOR_NAME, 
                               MBR_DESCRIPTION, MBR_DESCRIPTION_INS, DEPT_NAME, 
                               DMT_DESCRIPTION, DMT_ID, PIPE_DMT_DESCRIPTION, TAC_DESCRIPTION,
                               RTE_PRIORITY, CCC_PERIOD, DUE_MONTHS, 
                               FECHA_INSTALACION, LOT_ID, TAC_ID, MBR_ID, 
                               ACC_AVERAGE_CONSUMPTION };
    private long notiFinal;
    private Date fechaFinal;
    private long subsistema;
    private long sector;
    private long corregirDiametro;
    private int folioContrato;

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public String getPipeDmtDescription() {
        return (String)get(PIPE_DMT_DESCRIPTION);
    }

    public void setPipeDmtDescription(String pipeDmtDescription) {
        put(PIPE_DMT_DESCRIPTION, pipeDmtDescription);
    }

    public String getDmtDescription() {
        return (String)get(DMT_DESCRIPTION);
    }

    public void setDmtDescription(String dmtDescription) {
        put(DMT_DESCRIPTION, dmtDescription);
    }

    public String getDeptName() {
        return (String)get(DEPT_NAME);
    }

    public void setDeptName(String deptName) {
        put(DEPT_NAME, deptName);
    }

    public String getResDescription() {
        return (String)get(RES_DESCRIPTION);
    }

    public void setResDescription(String resDescription) {
        put(RES_DESCRIPTION, resDescription);
    }

    public void setAnmDescription(String anmDescription) {
        put(ANM_DESCRIPTION, anmDescription);
    }

    public String getAnmDescription() {
        return (String)get(ANM_DESCRIPTION);
    }

    public String getObsDescription() {
        return (String)get(OBS_DESCRIPTION);
    }

    public void setObsDescription(String obsDescription) {
        put(OBS_DESCRIPTION, obsDescription);
    }

    public void setNotiFinal(long notiFinal) {
        this.notiFinal = notiFinal;
    }

    public long getNotiFinal() {
        return notiFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public Date getFechaFinal() {
        return fechaFinal;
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

    public String getClnName() {
        return (String)get(CLN_NAME);
    }

    public void setClnName(String clnName) {
        put(CLN_NAME, clnName);
    }

    public String getMbrDescriptionIns() {
        return (String)get(MBR_DESCRIPTION_INS);
    }

    public void setMbrDescriptionIns(String mbrDescriptionIns) {
        put(MBR_DESCRIPTION_INS, mbrDescriptionIns);
    }

    public String getMbrDescription() {
        return (String)get(MBR_DESCRIPTION);
    }

    public void setMbrDescription(String mbrDescription) {
        put(MBR_DESCRIPTION, mbrDescription);
    }

    public String getInspectorName() {
        return (String)get(INSPECTOR_NAME);
    }

    public void setInspectorName(String inspectorName) {
        put(INSPECTOR_NAME, inspectorName);
    }

    public String getClnLname() {
        return (String)get(CLN_LNAME_1);
    }

    public void setClnLname(String clnLname) {
        put(CLN_LNAME_1, clnLname);
    }

    public String getClnLname2() {
        return (String)get(CLN_LNAME_2);
    }

    public void setClnLname2(String clnLname2) {
        put(CLN_LNAME_2, clnLname2);
    }

    public String getLotStreet() {
        return (String)get(LOT_STREET);
    }

    public long getDiameterId() {
        Double lTmp = (Double)get(DMT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDiameterId(long diameterId) {
        put(DMT_ID, new Double(diameterId));
    }

    public void setLotStreet(String lotStreet) {
        put(LOT_STREET, lotStreet);
    }

    public long getLotStreetNum() {
        Double lTmp = (Double)get(LOT_STREET_NUM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLotStreetNum(long lotStreetNum) {
        put(LOT_STREET_NUM, new Double(lotStreetNum));
    }

    public String getLotZipCode() {
        return (String)get(LOT_ZIP_CODE);
    }

    public void setLotZipCode(String lotZipCode) {
        put(LOT_ZIP_CODE, lotZipCode);
    }

    public String getLotIntNum() {
        return (String)get(LOT_INT_NUM);
    }

    public void setLotLotIntNum(String lotIntNum) {
        put(LOT_INT_NUM, lotIntNum);
    }

    public String getSttEquiv() {
        return (String)get(STT_EQUIV);
    }

    public void setSttEquiv(String sttEquiv) {
        put(STT_EQUIV, sttEquiv);
    }

    public String getRznName() {
        return (String)get(RZN_NAME);
    }

    public void setRznName(String rznName) {
        put(RZN_NAME, rznName);
    }

    public String getClnTel() {
        return (String)get(CLN_TEL);
    }

    public void setClnTel(String clnTel) {
        put(CLN_TEL, clnTel);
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
        return buildFromDO(hmOrg, new InspectionsVO());
    }

    public String getClnTel2() {
        return (String)get(CLN_TEL_2);
    }

    public void setClnTel2(String clnTel2) {
        put(CLN_TEL_2, clnTel2);
    }

    public String getClnTelCel() {
        return (String)get(CLN_TEL_CEL);
    }

    public void setClnTelCel(String clnTelCel) {
        put(CLN_TEL_CEL, clnTelCel);
    }

    public long getTclId() {
        Double lTmp = (Double)get(TCL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTclId(long tclId) {
        put(TCL_ID, new Double(tclId));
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

    // aqui empieza lo que hice

    /* public long getTrfId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTrfId(long trfId) {
        put(RTE_ID, new Double(trfId));
    }*/

    /*public long getIndId() {
		Double lTmp = (Double)get(IND_ID);
		if (lTmp != null)
			return lTmp.longValue();
		return 0L;
	}*/

    /*public void setIndId(long indId) {
		put(IND_ID, new Double(indId));
	}*/

    public String getAccMeter() {
        return (String)get(MET_ID);
    }

    public void setAccMeter(String accMeter) {
        put(MET_ID, accMeter);
    }

    public String getLocalization() {
        return (String)get(LOCALIZATION);
    }

    public void setLocalization(String localization) {
        put(LOCALIZATION, localization);
    }

    public String getTclDescription() {
        return (String)get(TCL_DESCRIPTION);
    }

    public void setTclDescription(String tclDescription) {
        put(TCL_DESCRIPTION, tclDescription);
    }

    public String getClnFiscalAddr() {
        return (String)get(CLN_FISCAL_ADDR);
    }

    public void setClnFiscalAddr(String clnFiscalAddr) {
        put(CLN_FISCAL_ADDR, clnFiscalAddr);
    }

    public String getTacDescription() {
        return (String)get(TAC_DESCRIPTION);
    }

    public void setTacDescription(String tacDescription) {
        put(TAC_DESCRIPTION, tacDescription);
    }

    public long getPersons() {
        return getAdults() + getChildren();
    }

    public String getFuga() {
        return getInternalLeak() == 0 ? Constants.NO : Constants.SI;
    }

    public String getRiego() {
        String sRet = "";
        if (getIrrigationType() == 0)
            sRet = Constants.MANUAL;
        if (getIrrigationType() == 1)
            sRet = Constants.AUTOM;
        return sRet;
    }

    public long getTypeIrrigation() {
        return getIrrigationType();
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

    public void setCorregirDiametro(long corregirDiametro) {
        this.corregirDiametro = corregirDiametro;
    }

    public long getCorregirDiametro() {
        return corregirDiametro;
    }

    public void setRtePriority(long rtePriority) {
        put(RTE_PRIORITY, new Double(rtePriority));
    }

    public long getRtePriority() {
        Double lTmp = (Double)get(RTE_PRIORITY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }

    public String getCreatedDateTimeString() {
        String sTmp = "";
        if (getCreatedDatetime() != null)
            sTmp = Constants.DATE_FORMAT.format(getCreatedDatetime());
        return sTmp;
    }

    public String getCreatedLastUpDateDateTimeString() {
        String sTmp = "";
        if (getLastUpdateDatetime() != null)
            sTmp = Constants.DATE_FORMAT.format(getLastUpdateDatetime());
        return sTmp;
    }

    public void setFolioContrato(int folioContrato) {
        this.folioContrato = folioContrato;
    }

    public int getFolioContrato() {
        return folioContrato;
    }

    public String getCccPeriod() {
        return (String)get(CCC_PERIOD);
    }

    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
    }

    public void setDueMonths(long dueMonths) {
        put(DUE_MONTHS, new Double(dueMonths));
    }

    public long getDueMonths() {
        Double lTmp = (Double)get(DUE_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }

    public Date getFechaInstalacion() {
        Date lTmp = (Date)get(FECHA_INSTALACION);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setFechaInstalacion(Date fechaInstalacion) {
        put(FECHA_INSTALACION, fechaInstalacion);
    }

    public void setLotId(long lotId) {
        put(LOT_ID, new Double(lotId));
    }

    public long getLotId() {
        Double lTmp = (Double)get(LOT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }

    public void setTacId(long tacId) {
        put(TAC_ID, new Double(tacId));
    }

    public long getTacId() {
        Double lTmp = (Double)get(TAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setMbrId(long mbrId) {
        put(MBR_ID, new Double(mbrId));
    }

    public long getMbrId() {
        Double lTmp = (Double)get(MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setAccDiameter(long accDiameter) {
        put(ACC_DIAMETER, new Double(accDiameter));
    }

    public long getAccDiameter() {
        Double lTmp = (Double)get(ACC_DIAMETER);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public double getAccAverageConsumtion() {
        Double lTmp = (Double)get(ACC_AVERAGE_CONSUMPTION);
        if (lTmp != null)
            return lTmp.doubleValue();
        return -1;
    }

    public void setAccAverageConsumtion(double accAverageConsumtion) {
        put(ACC_AVERAGE_CONSUMPTION, new Double(accAverageConsumtion));
    }
}

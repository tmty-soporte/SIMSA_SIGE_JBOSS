package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class MetersVO extends MetersDO {
    private static final String MBR_DESCRIPTION = "MBR_DESCRIPTION";
    private static final String DMT_DESCRIPTION = "DMT_DESCRIPTION";
    private static final String MTYP_DESCRIPTION = "MTYP_DESCRIPTION";
    private static final String MTS_DESCRIPTION = "MTS_DESCRIPTION";
    private static final String MET_ID_INS = "MET_ID_INS";
    private static final String MBR_DESCRIPTION_INS = "MBR_DESCRIPTION_INS";
    private static final String DMT_DESCRIPTION_INS = "DMT_DESCRIPTION_INS";
    private static final String MTS_DESCRIPTION_INS = "MTS_DESCRIPTION_INS";
    private static final String DMT_ID_INS = "DMT_ID_INS";
    private static final String MTYP_DESCRIPTION_INS = "MTYP_DESCRIPTION_INS";
    private static final String MTYP_DESCRIPTION_OUT = "MTYP_DESCRIPTION";
    private static final String MTYP_ID_INS = "MTYP_ID_INS";
    private static final String JOB_FLAG = "JOB_FLAG";


    private static final String[] fields = 
    { MBR_DESCRIPTION, DMT_DESCRIPTION, MTS_DESCRIPTION, MET_ID_INS, 
      MBR_DESCRIPTION_INS, DMT_DESCRIPTION_INS, MTS_DESCRIPTION_INS, 
      DMT_ID_INS, MTYP_DESCRIPTION, MTYP_DESCRIPTION_INS, MTYP_DESCRIPTION_OUT, 
      MTYP_ID_INS, JOB_FLAG };

    private String inicialId;
    private String finalId;

    public MetersVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new MetersVO());
    }


    public void setMetIdIns(String metId) {
        put(MET_ID_INS, metId);
    }

    public String getMetIdIns() {
        return (String)get(MET_ID_INS);
    }

    public long getDmtIdIns() {
        Double lTmp = (Double)get(DMT_ID_INS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDmtIdIns(long dmtId) {
        put(DMT_ID_INS, new Double(dmtId));
    }


    public void setMbrDescription(String mbrDescription) {
        put(MBR_DESCRIPTION, mbrDescription);
    }

    public String getMbrDescription() {
        return (String)get(MBR_DESCRIPTION);
    }

    public void setMbrDescriptionIns(String mbrDescriptionIns) {
        put(MBR_DESCRIPTION_INS, mbrDescriptionIns);
    }

    public String getMbrDescriptionIns() {
        return (String)get(MBR_DESCRIPTION_INS);
    }

    public void setDmtDescription(String dmtDescription) {
        put(DMT_DESCRIPTION, dmtDescription);
    }

    public String getDmtDescription() {
        return (String)get(DMT_DESCRIPTION);
    }

    public void setMtypDescription(String mtypDescription) {
        put(MTYP_DESCRIPTION, mtypDescription);
    }

    public String getMtypDescription() {
        return (String)get(MTYP_DESCRIPTION);
    }

    public void setDmtDescriptionIns(String dmtDescriptionIns) {
        put(DMT_DESCRIPTION_INS, dmtDescriptionIns);
    }

    public String getDmtDescriptionIns() {
        return (String)get(DMT_DESCRIPTION_INS);
    }

    public void setMtsDescription(String mtsDescription) {
        put(MTS_DESCRIPTION, mtsDescription);
    }

    public String getMtsDescription() {
        return (String)get(MTS_DESCRIPTION);
    }

    public void setMtsDescriptionIns(String mtsDescriptionIns) {
        put(MTS_DESCRIPTION_INS, mtsDescriptionIns);
    }

    public String getMtsDescriptionIns() {
        return (String)get(MTS_DESCRIPTION_INS);
    }

    public void setInicialId(String inicialId) {
        this.inicialId = inicialId;
    }

    public String getInicialId() {
        return inicialId;
    }

    public void setFinalId(String finalId) {
        this.finalId = finalId;
    }

    public String getFinalId() {
        return finalId;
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

    public long getMtypIdIns() {
        Double lTmp = (Double)get(MTYP_ID_INS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMtypIdIns(long mtypId) {
        put(MTYP_ID_INS, new Double(mtypId));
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
}

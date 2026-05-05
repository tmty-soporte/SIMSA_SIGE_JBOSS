package com.tecmty.db.bean;

import com.tecmty.Constants;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;


public class AclaracionFactVO {
    /*
    private static final String CLASS_NAME = "com.tecmty.db.bean.AccountsDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "ACCOUNTS";
    private static final String DO_SCTAB = DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    */
    private static final String ACC_ID = "ACC_ID";
    private static final String MET_ID = "MET_ID";
    private static final String SELLO_ID = "SELLO_ID";
    private static final String DMT_DESCRIPTION = "DMT_DESCRIPTION";
    private static final String MTYP_DESCRIPTION = "MTYP_DESCRIPTION";
    private static final String TOTAL_ENERGY = "TOTAL_ENERGY";
    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String MBR_DESCRIPTION = "MBR_DESCRIPTION";
    private static final String SBR_DESCRIPTION = "SBR_DESCRIPTION";
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String IND_DESCRIPTION = "IND_DESCRIPTION";
    private static final String ACC_SUGGESTED_CONSUMPTION = 
        "ACC_SUGGESTED_CONSUMPTION";
    private static final String ACC_AVERAGE_CONSUMPTION = 
        "ACC_AVERAGE_CONSUMPTION";
    private static final String ACC_FIX_CONSUMPTION = "ACC_FIX_CONSUMPTION";
    private static final String LIM_INF_ANT = "LIM_INF_ANT";
    private static final String LIM_SUP_ANT = "LIM_SUP_ANT";
    private static final String CCC_DUE_DATE = "CCC_DUE_DATE";
    private static final String CCC_CUT_DATE = "CCC_CUT_DATE";
    private static final String INSTALATION_DATE = "INSTALATION_DATE";
    private static final String NEXT_LECTURE = "NEXT_LECTURE";
    private static final String SERVICIOS = "SERVICIOS";

    protected static final String[] fields = 
    { ACC_ID, DMT_DESCRIPTION, TOTAL_ENERGY, DUE_MONTHS, MET_ID,SELLO_ID,
      MBR_DESCRIPTION,SBR_DESCRIPTION, RTE_DESCRIPTION, IND_DESCRIPTION, 
      ACC_SUGGESTED_CONSUMPTION, ACC_AVERAGE_CONSUMPTION, ACC_FIX_CONSUMPTION, 
      LIM_INF_ANT, LIM_SUP_ANT, CCC_DUE_DATE, CCC_CUT_DATE, INSTALATION_DATE, 
      SERVICIOS, NEXT_LECTURE, MTYP_DESCRIPTION };

    protected HashMap pk;

    protected HashMap tabla;

    public AclaracionFactVO() {
        tabla = new HashMap();
    }

    public Object put(Object key, Object value) {
        return tabla.put(key, value);
    }

    public Object get(Object key) {
        return tabla.get(key);
    }

    public Set keys() {
        return tabla.keySet();
    }

    public Set elements() {
        return tabla.entrySet();
    }

    public int size() {
        return tabla.size();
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

    protected static AclaracionFactVO buildFromDO(HashMap htOrg, 
                                                  AclaracionFactVO doTgt) {
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        doTgt.setPk();
        return doTgt;
    }

    public static AclaracionFactVO buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new AclaracionFactVO());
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

    public String getMetIdString() {
        return (String)get(MET_ID);
    }

    public void setMetIdString(String metIdString) {
        put(MET_ID, metIdString);
    }
    public String getSelloId() {
        return (String)get(SELLO_ID);
    }

    public void setSelloIdString(String selloId) {
        put(SELLO_ID, selloId);
    }

    public long getMetId() {
        Double dTmp = (Double)get(MET_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setMetId(long metId) {
        put(MET_ID, new Double(metId));
    }

    public String getDmtDescription() {
        return (String)get(DMT_DESCRIPTION);
    }

    public void setDmtDescription(String dmtDescription) {
        put(DMT_DESCRIPTION, dmtDescription);
    }

    public String getMtypDescription() {
        return (String)get(MTYP_DESCRIPTION);
    }

    public void setMtypDescription(String mtypDescription) {
        put(MTYP_DESCRIPTION, mtypDescription);
    }

    public double getTotalEnergy() {
        Double dTmp = (Double)get(TOTAL_ENERGY);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalEnergy(double lectConsumption) {
        put(TOTAL_ENERGY, new Double(lectConsumption));
    }

    public long getDueMonths() {
        Double dTmp = (Double)get(DUE_MONTHS);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setDueMonths(long dueMonths) {
        put(DUE_MONTHS, new Double(dueMonths));
    }

    public String getMbrDescription() {
        return (String)get(MBR_DESCRIPTION);
    }

    public void setMbrDescription(String mbrDescription) {
        put(MBR_DESCRIPTION, mbrDescription);
    }
    public String getSbrDescription() {
        return (String)get(SBR_DESCRIPTION);
    }

    public void setSbrDescription(String sbrDescription) {
        put(SBR_DESCRIPTION, sbrDescription);
    }

    public String getRteDescription() {
        return (String)get(RTE_DESCRIPTION);
    }

    public void setRteDescription(String rteDescription) {
        put(RTE_DESCRIPTION, rteDescription);
    }

    public String getIndDescription() {
        return (String)get(IND_DESCRIPTION);
    }

    public void setIndDescription(String indDescription) {
        put(IND_DESCRIPTION, indDescription);
    }

    public long getAccSuggestedConsumption() {
        Double dTmp = (Double)get(ACC_SUGGESTED_CONSUMPTION);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccSuggestedConsumption(long accSuggestedConsumption) {
        put(ACC_SUGGESTED_CONSUMPTION, new Double(accSuggestedConsumption));
    }

    public long getAccAverageConsumption() {
        Double dTmp = (Double)get(ACC_AVERAGE_CONSUMPTION);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccAverageConsumption(long accAverageConsumption) {
        put(ACC_AVERAGE_CONSUMPTION, new Double(accAverageConsumption));
    }

    public long getAccFixConsumption() {
        Double dTmp = (Double)get(ACC_FIX_CONSUMPTION);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccFixConsumption(long accFixConsumption) {
        put(ACC_FIX_CONSUMPTION, new Double(accFixConsumption));
    }

    public Date getLimInfAnt() {
        Date lTmp = (Date)get(LIM_INF_ANT);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getLimInfAntString() {
        Date d = getLimInfAnt();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setLimInfAnt(Date limInfAnt) {
        put(LIM_INF_ANT, limInfAnt);
    }

    public Date getLimSupAnt() {
        Date lTmp = (Date)get(LIM_SUP_ANT);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getLimSupAntString() {
        Date d = getLimSupAnt();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setLimSupAnt(Date limSupAnt) {
        put(LIM_SUP_ANT, limSupAnt);
    }

    public Date getDueDate() {
        Date lTmp = (Date)get(CCC_DUE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getDueDateString() {
        Date d = getDueDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setDueDate(Date dueDate) {
        put(CCC_DUE_DATE, dueDate);
    }

    public Date getCutDate() {
        Date lTmp = (Date)get(CCC_CUT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getCutDateString() {
        Date d = getCutDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setCutDate(Date cutDate) {
        put(CCC_CUT_DATE, cutDate);
    }

    public Date getInstalationDate() {
        Date lTmp = (Date)get(INSTALATION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getInstalationDateString() {
        Date d = getInstalationDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setInstalationDate(Date instalationDate) {
        put(INSTALATION_DATE, instalationDate);
    }

    public Date getNextLecture() {
        Date lTmp = (Date)get(NEXT_LECTURE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getNextLectureString() {
        Date d = getNextLecture();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setNextLecture(Date nextLecture) {
        put(NEXT_LECTURE, nextLecture);
    }

    public String getServicios() {
        return (String)get(SERVICIOS);
    }

    public void setServicios(String servicios) {
        put(SERVICIOS, servicios);
    }
}

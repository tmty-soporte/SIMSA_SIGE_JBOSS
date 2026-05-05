package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisDefermentVO extends HisDefermentDO {
    private static final String VENCIDO = "VENCIDO";
    private static final String NUM_CORTES = "NUM_CORTES";
    private static final String HDEF_ULT_ANO = "HDEF_ULT_ANO";
    private static final String NUM_MOVS_APLAZA = "NUM_MOVS_APLAZA";
    private static final String HDEF_NUM_PERMITIDO = "HDEF_NUM_PERMITIDO";
    private static final String HDEF_MONTO_MIN = "HDEF_MONTO_MIN";
    private static final String HDEF_MONTO_MAX = "HDEF_MONTO_MAX";
    private static final String HDEF_DIAS_MAX = "HDEF_DIAS_MAX";
    private static final String DIA_MAX_APLAZA = "DIA_MAX_APLAZA";
    
    private static final String[] fields = 
    {   VENCIDO, NUM_CORTES, HDEF_ULT_ANO, NUM_MOVS_APLAZA, HDEF_NUM_PERMITIDO, HDEF_MONTO_MIN,
        HDEF_MONTO_MAX, HDEF_DIAS_MAX, DIA_MAX_APLAZA };

    public HisDefermentVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisDefermentVO());
    }

    public String getHdefDueDateString() {
        Date d = getHdefDueDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
    
    public void setVencido(String vencido) {
        put(VENCIDO, vencido);
    }

    public String getVencido() {
        return (String)get(VENCIDO);
    }

    public void setNumCortes(long numCortes) {
        put(NUM_CORTES, new Double(numCortes));
    }

    public long getNumCortes() {
        Double lTmp = (Double)get(NUM_CORTES);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setHdefUltAno(long hdefUltAno) {
        put(HDEF_ULT_ANO, new Double(hdefUltAno));
    }

    public long getHdefUltAno() {
        Double lTmp = (Double)get(HDEF_ULT_ANO);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setNumMovsAplaza(long numMovsAplaza) {
        put(NUM_MOVS_APLAZA, new Double(numMovsAplaza));
    }

    public long getNumMovsAplaza() {
        Double lTmp = (Double)get(NUM_MOVS_APLAZA);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setHdefNumPermitido(long hdefNumPermitido) {
        put(HDEF_NUM_PERMITIDO, new Double(hdefNumPermitido));
    }

    public long getHdefNumPermitido() {
        Double lTmp = (Double)get(HDEF_NUM_PERMITIDO);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setHdefMontoMin(double hdefMontoMin) {
        put(HDEF_MONTO_MIN, new Double(hdefMontoMin));
    }

    public double getHdefMontoMin() {
        Double lTmp = (Double)get(HDEF_MONTO_MIN);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    
    public void setHdefMontoMax(double hdefMontoMax) {
        put(HDEF_MONTO_MAX, new Double(hdefMontoMax));
    }

    public double getHdefMontoMax() {
        Double lTmp = (Double)get(HDEF_MONTO_MAX);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    
    public void setHdefDiasMax(long hdefDiasMax) {
        put(HDEF_DIAS_MAX, new Double(hdefDiasMax));
    }

    public long getHdefDiasMax() {
        Double lTmp = (Double)get(HDEF_DIAS_MAX);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setDiaMaxAplaza(Date diaMaxAplaza) {
        put(DIA_MAX_APLAZA, diaMaxAplaza);
    }

    public Date getDiaMaxAplaza() {
        Date lTmp = (Date)get(DIA_MAX_APLAZA);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public String getDiaMaxAplazaString(){
        Date d = getDiaMaxAplaza();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
}
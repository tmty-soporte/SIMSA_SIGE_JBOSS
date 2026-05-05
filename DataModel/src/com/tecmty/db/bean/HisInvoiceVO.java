package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisInvoiceVO extends HisInvoiceDO {
    private static final String LECTURA_ACTUAL = "LECTURA_ACTUAL";
    private static final String LECTURA_ANTERIOR = "LECTURA_ANTERIOR";
    private static final String TOTAL = "TOTAL";
    private static final String ANM_ID = "ANM_ID";
    private static final String MIC_EXECUTION_DATE = "MIC_EXECUTION_DATE";
    private static final String ACC_AVERAGE_CONSUMPTION = "ACC_AVERAGE_CONSUMPTION";
    private static final String LECT_DATE = "LECT_DATE";
    private static final String LECT_DATE_2 = "LECT_DATE_2";
    private static final String ANO="ANO";
    private static final String MES="MES";
    private static final String MESDESC="MESDESC";
    private static final String FOLIO = "FOLIO";
    private static final String UUID = "UUID";
    private static final String FORMATO_FECHA = "FORMATO_FECHA";
    private static final String CLN_RFC = "CLN_RFC";
    private static final String CFDI_REGIMEN = "CFDI_REGIMEN";
    private static final String[] fields = 
    { LECTURA_ACTUAL, LECTURA_ANTERIOR, TOTAL, ANM_ID, MIC_EXECUTION_DATE, ACC_AVERAGE_CONSUMPTION,
      LECT_DATE, LECT_DATE_2,ANO, MES, FOLIO, UUID, FORMATO_FECHA, CLN_RFC,CFDI_REGIMEN
    };

    public HisInvoiceVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisInvoiceVO());
    }
    
    private static HisInvoiceVO buildFromDO(HashMap htOrg, 
                                              HisInvoiceVO doTgt) {
         List fields = doTgt.getFields();
         for (int i = 0; i < fields.size(); i++) {
             Object oKey = fields.get(i);
             doTgt.put(oKey, htOrg.get(oKey));
         }
         return doTgt;
    }

 
    
    public double getLecturaActual() {
        Double lTmp = (Double)get(LECTURA_ACTUAL);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLecturaActual(double val) {
        put(LECTURA_ACTUAL, new Double(val));
    }
    
    public double getLecturaAnterior() {
        Double lTmp = (Double)get(LECTURA_ANTERIOR);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLecturaAnterior(double val) {
        put(LECTURA_ANTERIOR, new Double(val));
    }
    
    public double getTotal() {
        Double lTmp = (Double)get(TOTAL);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setTotal(double val) {
        put(TOTAL, new Double(val));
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
    
    public Date getMicExecutionDate() {
        Date lTmp = (Date)get(MIC_EXECUTION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setMicExecutionDate(Date micExecutionDate) {
        put(MIC_EXECUTION_DATE, micExecutionDate);
    }
    
    public String getMicExecutionDateString() {
        Date d = getMicExecutionDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
    
    public Date getLastDate() {
        Date lTmp = (Date)get(LECT_DATE_2);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastDate(Date lastDate) {
        put(LECT_DATE_2, lastDate);
    }
    
    public String getLastDateString() {
        Date d = getLastDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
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
    
    public double getPromedioActual() {
        Double lTmp = (Double)get(ACC_AVERAGE_CONSUMPTION);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPromedioActual(double promedio) {
        put(ACC_AVERAGE_CONSUMPTION, new Double(promedio));
    }
    
    public String getAno() {
        return (String)get(ANO);

    }

    public void setAno(String ano) {
        put(ANO, ano);
    }
    
    public String getMes() {
        return (String)get(MES);

    }

    public void setMes(String mes) {
        put(MES, mes);
    }
    
    public String getMesDesc() {
        return (String)get(MESDESC);

    }

    public void setMesDesc(String mesDesc) {
        put(MESDESC, mesDesc);
    }
    
    public String getFolio() {
        return (String)get(FOLIO);

    }

    public void setFolio(String folio) {
        put(FOLIO, folio);
    }
    
    public String getUUID() {
        return (String)get(UUID);
    }

    public void setUUID(String uuid) {
        put(UUID, uuid);
    } 
    
    public String getFormatoFecha() {
        return (String)get(FORMATO_FECHA);
    }

    public void setFormatoFecha(String formatoFecha) {
        put(FORMATO_FECHA, formatoFecha);
    }
    
    public void setClnRfc(String clnRfc) {
         put(CLN_RFC, clnRfc);
     }

     public String getClnRfc() {
         return (String)get(CLN_RFC);
     }
     
    public void setCfdiRegimen(String cfdiRegimen) {
        put(CFDI_REGIMEN, cfdiRegimen);
    }

    public String getCfdiRegimen() {
        return (String)get(CFDI_REGIMEN);
    }
}
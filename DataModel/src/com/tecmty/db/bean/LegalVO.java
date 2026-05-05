package com.tecmty.db.bean;

import com.tecmty.Constants;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class LegalVO extends LegalDO {
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String DUE_MONTHS_ACTUAL = "DUE_MONTHS_ACTUAL";
    private static final String TOTAL_DUE_AMOUNT_ACTUAL = 
        "TOTAL_DUE_AMOUNT_ACTUAL";
    private static final String LDEPT_DESCRIPTION = "LDEPT_DESCRIPTION";
    private static final String CACT_DESCRIPTION = "CACT_DESCRIPTION";
    private static final String NOMBRE = "NOMBRE";
    private static final String DIRECCION = "DIRECCION";
    private static final String CLN_TEL = "CLN_TEL";
    private static final String SALDO = "SALDO";
    private static final String OPERATION = "OPERATION";
    private static final String RTE_ID = "RTE_ID";
    private static final String ULTIMA_ORDEN = "ULTIMA_ORDEN";

    private double saldoFinal;
    private long dueMonthsFinal;
    private Date createdDateTimeFinal;


    private static final String[] fields = 
    { SUB_ID, SEC_ID, DUE_MONTHS_ACTUAL, TOTAL_DUE_AMOUNT_ACTUAL, 
      LDEPT_DESCRIPTION, CACT_DESCRIPTION, NOMBRE, DIRECCION, CLN_TEL, SALDO, 
      OPERATION, RTE_ID, ULTIMA_ORDEN };

    public LegalVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }

    public long getRteId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDueMonthsActual(long dueMonthsActual) {
        put(DUE_MONTHS_ACTUAL, new Double(dueMonthsActual));
    }

    public long getDueMonthsActual() {
        Double lTmp = (Double)get(DUE_MONTHS_ACTUAL);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTotalDueAmountActual(double totalDueAmountActual) {
        put(TOTAL_DUE_AMOUNT_ACTUAL, new Double(totalDueAmountActual));
    }

    public double getTotalDueAmountActual() {
        Double dTmp = (Double)get(TOTAL_DUE_AMOUNT_ACTUAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public String getLdeptDescription() {
        return (String)get(LDEPT_DESCRIPTION);
    }

    public void setLdeptDescription(String ldeptDescription) {
        put(LDEPT_DESCRIPTION, ldeptDescription);
    }

    public String getCactDescription() {
        return (String)get(CACT_DESCRIPTION);
    }

    public void setCactDescription(String cactDescription) {
        put(CACT_DESCRIPTION, cactDescription);
    }

    public String getTelefono() {
        return (String)get(CLN_TEL);
    }

    public void setTelefono(String telefono) {
        put(CLN_TEL, telefono);
    }

    public String getNombre() {
        return (String)get(NOMBRE);
    }

    public void setNombre(String nombre) {
        put(NOMBRE, nombre);
    }

    public String getDireccion() {
        return (String)get(DIRECCION);
    }

    public void setDireccion(String direccion) {
        put(DIRECCION, direccion);
    }

    public void setSaldo(double saldo) {
        put(SALDO, new Double(saldo));
    }

    public double getSaldo() {
        Double lTmp = (Double)get(SALDO);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSaldoFinal(double saldoFinal) {
        this.saldoFinal = saldoFinal;
    }

    public double getSaldoFinal() {
        return saldoFinal;
    }

    public void setDueMonthsFinal(long dueMonthsFinal) {
        this.dueMonthsFinal = dueMonthsFinal;
    }

    public long getDueMonthsFinal() {
        return dueMonthsFinal;
    }

    public void setCreatedDateTimeFinal(Date createdDateTimeFinal) {
        this.createdDateTimeFinal = createdDateTimeFinal;
    }

    public Date getCreatedDateTimeFinal() {
        return createdDateTimeFinal;
    }

    public String getCreatedDateTimeString() {
        Date d = getCreatedDateTime();
        String sRet = 
            d == null ? Constants.CAD_VACIO : Constants.DATE_FORMAT.format(d);
        return sRet.toUpperCase();
    }

    public static LegalVO buildFromDO(HashMap htOrg, LegalVO doTgt) {
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        return doTgt;
    }

    public String getOperation() {
        return (String)get(OPERATION);
    }

    public void setOperation(String operation) {
        put(OPERATION, operation);
    }

    public String getLastUpdatDatetimeString() {
        Date d = getLastUpdateDateTime();
        String sRet = 
            d == null ? Constants.CAD_VACIO : Constants.DATE_FORMAT.format(d);
        return sRet.toUpperCase();
    }

    public String getCreatedDatetimeString() {
        Date d = getCreatedDateTime();
        String sRet = 
            d == null ? Constants.CAD_VACIO : Constants.DATE_FORMAT.format(d);
        return sRet.toUpperCase();
    }
    
    public String getUltimaOrden() {
        return (String)get(ULTIMA_ORDEN);
    }

    public void setUltimaOrden(String ultimaOrden) {
        put(ULTIMA_ORDEN, ultimaOrden);
    }
}

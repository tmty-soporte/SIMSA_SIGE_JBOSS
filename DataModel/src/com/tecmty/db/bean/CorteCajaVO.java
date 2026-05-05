package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CorteCajaVO extends PaysDO {
    private static final String GRUPO_CONCEPTO = "GRUPO_CONCEPTO";
    private static final String CANTIDAD = "CANTIDAD";
    private static final String IMPORTE = "IMPORTE";
    private static final String USUARIO = "USUARIO";
    //private static final String TOTAL_CAJERA_LIMPIEZA = "TOTAL_CAJERA_LIMPIEZA";
    private static final String SALDO_FAVOR = "SALDO_FAVOR";
    private static final String TOTAL_PARCIALES = "TOTAL_PARCIALES";

    private static final String[] fields = 
    { GRUPO_CONCEPTO, CANTIDAD, IMPORTE, USUARIO, /*TOTAL_CAJERA_LIMPIEZA, */
      SALDO_FAVOR, TOTAL_PARCIALES };

    public CorteCajaVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CorteCajaVO());
    }

    public String getGrupoConcepto() {
        return (String)get(GRUPO_CONCEPTO);
    }

    public void setGrupoConcepto(String val) {
        put(GRUPO_CONCEPTO, val);
    }

    public long getCantidad() {
        Double dTmp = (Double)get(CANTIDAD);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCantidad(long val) {
        put(CANTIDAD, new Double(val));
    }

    public double getImporte() {
        Double dTmp = (Double)get(IMPORTE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setImporte(double val) {
        put(IMPORTE, new Double(val));
    }

    public String getUsuario() {
        return (String)get(USUARIO);
    }

    public void setUsuario(String val) {
        put(USUARIO, val);
    }
    /*
    public double getTotalCajeraLimpieza() {
        Double dTmp = (Double)get(TOTAL_CAJERA_LIMPIEZA);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalCajeraLimpieza(double val) {
        put(TOTAL_CAJERA_LIMPIEZA, new Double(val));
    }
    */
    public double getSaldoFavor() {
        Double dTmp = (Double)get(SALDO_FAVOR);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setSaldoFavor(double val) {
        put(SALDO_FAVOR, new Double(val));
    }

    public double getTotalParciales() {
        Double dTmp = (Double)get(TOTAL_PARCIALES);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalParciales(double val) {
        put(TOTAL_PARCIALES, new Double(val));
    }
}

package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class PaymentsOuterVO extends PaymentsOuterDO {

    private static final String CUENTA = "CUENTA";
    private static final String FOLIO = "FOLIO";
    private static final String SALDO_EMPRESA = "SALDO_EMPRESA";
    //private static final String SALDO_LIMPIEZA = "SALDO_LIMPIEZA";
    private static final String PAGO_EMPRESA = "PAGO_EMPRESA";
    //private static final String PAGO_LIMPIEZA = "PAGO_LIMPIEZA";
    private static final String STORE_STATUS = "STORE_STATUS";
    private static final String EMPRESA_ID = "EMPRESA_ID";
    //private static final String LIMPIEZA_ID = "LIMPIEZA_ID";
    private static final String STORE_DESCRIPTION = "STORE_DESCRIPTION";
    private static final String MONTO_TOTAL = "MONTO_TOTAL";
    private static final String STATUS_PAGO_CE = "STATUS_PAGO_CE";
    private static final String FOL_REQ_TYPE = "FOL_REQ_TYPE";
    private static final String FOL_REQ_TYPE_DESC = "FOL_REQ_TYPE_DESC";


    private static final String[] fields = 
    { CUENTA, SALDO_EMPRESA, /*SALDO_LIMPIEZA,*/ PAGO_EMPRESA, /*PAGO_LIMPIEZA,*/ 
      STORE_STATUS, EMPRESA_ID, /*LIMPIEZA_ID,*/ STORE_DESCRIPTION, MONTO_TOTAL, STATUS_PAGO_CE, FOLIO, FOL_REQ_TYPE_DESC, FOL_REQ_TYPE };


    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new Payments2VO());
    }

    public long getCuenta() {
        Double lTmp = (Double)get(CUENTA);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCuenta(long value) {
        put(CUENTA, new Double(value));
    }

    public long getFolio() {
        Double lTmp = (Double)get(FOLIO);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFolio(long value) {
        put(FOLIO, new Double(value));
    }

    public double getSaldoEmpresa() {
        Double dTmp = (Double)get(SALDO_EMPRESA);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setSaldoEmpresa(double valor) {
        put(SALDO_EMPRESA, new Double(valor));

    }
    /*
    public double getSaldoLimpieza() {
        Double lTmp = (Double)get(SALDO_LIMPIEZA);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setSaldoLimpieza(double valor) {
        put(SALDO_LIMPIEZA, new Double(valor));

    }

    public double getPagoLimpieza() {
        Double lTmp = (Double)get(PAGO_LIMPIEZA);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPagoLimpieza(double valor) {
        put(PAGO_LIMPIEZA, new Double(valor));
    }*/

    public double getPagoEmpresa() {
        Double lTmp = (Double)get(PAGO_EMPRESA);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPagoEmpresa(double valor) {
        put(PAGO_EMPRESA, new Double(valor));

    }

    public String getStoreStatus() {
        return (String)get(STORE_STATUS);
    }

    public void setStoreStatus(String valor) {
        put(STORE_STATUS, valor);
    }

    public long getEmpresaId() {
        Double lTmp = (Double)get(EMPRESA_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setEmpresaId(long value) {
        put(EMPRESA_ID, new Double(value));
    }
    /*
    public long getLimpiezaId() {
        Double lTmp = (Double)get(LIMPIEZA_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLimpiezaId(long value) {
        put(LIMPIEZA_ID, new Double(value));
    }*/

    public String getStoreDescription() {
        return (String)get(STORE_DESCRIPTION);
    }

    public void setStoreDescription(String valor) {
        put(STORE_DESCRIPTION, valor);
    }

    public double getMontoTotal() {
        Double dTmp = (Double)get(MONTO_TOTAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setMontoTotal(double valor) {
        put(MONTO_TOTAL, new Double(valor));

    }
    
    public String getStatusPagoCe() {
        return (String)get(STATUS_PAGO_CE);
    }

    public void setStatusPagoCe(String statusPagoCe) {
        put(STATUS_PAGO_CE, statusPagoCe);
    }

    public String getFolReqTypeDesc() {
        return (String)get(FOL_REQ_TYPE_DESC);
    }

    public void setFolReqTypeDesc(String valor) {
        put(FOL_REQ_TYPE_DESC, valor);
    }

    public String getFolReqType() {
        return (String)get(FOL_REQ_TYPE);
    }

    public void setFolReqType(String folReqType) {
        put(FOL_REQ_TYPE, folReqType);
    }
}

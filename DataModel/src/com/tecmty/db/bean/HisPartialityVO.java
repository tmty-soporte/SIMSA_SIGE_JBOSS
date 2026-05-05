package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisPartialityVO extends HisPartialityDO {
    private static final String IMPORTE = "IMPORTE";
    private static final String ABONO = "ABONO";
    private static final String NUMERO = "NUMERO";
    private static final String MOV_TOTAL = "MOV_TOTAL";
    private static final String MOV_DESCRIPTION = "MOV_DESCRIPTION";
    private static final String MOVS_ID = "MOVS_ID";
    private static final String MOV_DATE = "MOV_DATE";
    private static final String MOV_APPLY_PERIOD = "MOV_APPLY_PERIOD";
    private static final String PARCIALIDAD_PENDIENTE = 
        "PARCIALIDAD_PENDIENTE";
    private static final String HPAR_ID_PARENT = "HPAR_ID_PARENT";
    private static final String MOV_AMOUNT_TAX1 = "MOV_AMOUNT_TAX1";
    private static final String MOV_SUBTOTAL = "MOV_SUBTOTAL";
    private static final String MOV_PERCENT_TAX1 = "MOV_PERCENT_TAX1";

    private static final String[] fields = 
    { IMPORTE, ABONO, NUMERO, MOV_TOTAL, MOV_DESCRIPTION, MOVS_ID, MOV_DATE, 
      MOV_APPLY_PERIOD, PARCIALIDAD_PENDIENTE, HPAR_ID_PARENT, MOV_AMOUNT_TAX1, 
      MOV_SUBTOTAL, MOV_PERCENT_TAX1 };

    public HisPartialityVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisPartialityVO());
    }

    public void setImporte(double importe) {
        put(IMPORTE, new Double(importe));
    }

    public double getImporte() {
        Double lTmp = (Double)get(IMPORTE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setAbono(double abono) {
        put(ABONO, new Double(abono));
    }

    public double getAbono() {
        Double lTmp = (Double)get(ABONO);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setNumero(long numero) {
        put(NUMERO, new Double(numero));
    }

    public long getNumero() {
        Double lTmp = (Double)get(NUMERO);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMovTotal(double movTotal) {
        put(MOV_TOTAL, new Double(movTotal));
    }

    public double getMovTotal() {
        Double lTmp = (Double)get(MOV_TOTAL);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMovDescription(String movDescription) {
        put(MOV_DESCRIPTION, movDescription);
    }

    public String getMovDescription() {
        return (String)get(MOV_DESCRIPTION);
    }

    public String getCreatedDateTimeString() {
        Date d = getCreatedDatetime();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setMovsId(long movsId) {
        put(MOVS_ID, new Double(movsId));
    }

    public long getMovsId() {
        Double lTmp = (Double)get(MOVS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public Date getMovDate() {
        Date lTmp = (Date)get(MOV_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setMovDate(Date movDate) {
        put(MOV_DATE, movDate);
    }

    public void setMovApplyPeriod(String movApplyPeriod) {
        put(MOV_APPLY_PERIOD, movApplyPeriod);
    }

    public String getMovApplyPeriod() {
        return (String)get(MOV_APPLY_PERIOD);
    }

    public void setParcialidadPendiente(long parcialidadPendiente) {
        put(PARCIALIDAD_PENDIENTE, new Double(parcialidadPendiente));
    }

    public long getParcialidadPendiente() {
        Double lTmp = (Double)get(PARCIALIDAD_PENDIENTE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHparIdParent(long hparIdParent) {
        put(HPAR_ID_PARENT, new Double(hparIdParent));
    }

    public long getHparIdParent() {
        Double lTmp = (Double)get(HPAR_ID_PARENT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMovAmountTax1(double movAmountTax1) {
        put(MOV_AMOUNT_TAX1, new Double(movAmountTax1));
    }

    public double getMovAmountTax1() {
        Double lTmp = (Double)get(MOV_AMOUNT_TAX1);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMovSubtotal(double movSubtotal) {
        put(MOV_SUBTOTAL, new Double(movSubtotal));
    }

    public double getMovSubtotal() {
        Double lTmp = (Double)get(MOV_SUBTOTAL);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMovPercentTax1(long movPercentTax1) {
        put(MOV_PERCENT_TAX1, new Double(movPercentTax1));
    }

    public long getMovPercentTax1() {
        Double lTmp = (Double)get(MOV_PERCENT_TAX1);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}

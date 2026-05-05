package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisDiscountsVO extends HisDiscountsDO {
    private static final String USER_NAME = "USER_NAME";
    private static final String PAYMENT_LOC_DESCRIPTION = 
        "PAYMENT_LOC_DESCRIPTION";
    private static final String USUARIO_NAME = "USUARIO_NAME";
    private static final String MOV_APPLY_PERIOD = "MOV_APPLY_PERIOD";
    private static final String CON_ID = "CON_ID";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String MOV_AMOUNT_DISCOUNT = "MOV_AMOUNT_DISCOUNT";
    private static final String NUM_MOVS = "NUM_MOVS";
    private static final String MOVS_POR_PAGAR = "MOVS_POR_PAGAR";
    private static final String DESCUENTO_VALIDO = "DESCUENTO_VALIDO";
    private static final String NEXT_DISCOUNT_DATE = "NEXT_DISCOUNT_DATE";
    private static final String PAYMETN_DISCOUNT_STATUS = 
        "PAYMETN_DISCOUNT_STATUS";

    private static final String[] fields = 
    { USER_NAME, PAYMENT_LOC_DESCRIPTION, USUARIO_NAME, MOV_APPLY_PERIOD, 
      CON_ID, CON_DESCRIPTION, MOV_AMOUNT_DISCOUNT, NUM_MOVS, MOVS_POR_PAGAR, 
      DESCUENTO_VALIDO, NEXT_DISCOUNT_DATE, PAYMETN_DISCOUNT_STATUS };

    public HisDiscountsVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisDiscountsVO());
    }

    public String getUserName() {
        return (String)get(USER_NAME);
    }

    public void setUserName(String userName) {
        put(USER_NAME, userName);
    }

    public String getPaymentLocDescription() {
        return (String)get(PAYMENT_LOC_DESCRIPTION);
    }

    public void setPaymentLocDescription(String paymentLocDescription) {
        put(PAYMENT_LOC_DESCRIPTION, paymentLocDescription);
    }

    public String getCreatedDateTimeString() {
        Date d = getCreatedDateTime();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public double getHdiscPercentRedondeado() {
        double l = getHdiscPercent();
        return ((double)Math.round(l * 100)) / 100;
    }

    public String getUsuarioName() {
        return (String)get(USUARIO_NAME);
    }

    public void setUsuarioName(String usuarioName) {
        put(USUARIO_NAME, usuarioName);
    }

    public String getMovApplyPeriod() {
        return (String)get(MOV_APPLY_PERIOD);
    }

    public void setMovApplyPeriod(String movApplyPeriod) {
        put(MOV_APPLY_PERIOD, movApplyPeriod);
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }

    public void setMovAmountDiscount(double movAmountDiscount) {
        put(MOV_AMOUNT_DISCOUNT, new Double(movAmountDiscount));
    }

    public double getMovAmountDiscount() {
        Double lTmp = (Double)get(MOV_AMOUNT_DISCOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setNumMovs(long numMovs) {
        put(NUM_MOVS, new Double(numMovs));
    }

    public long getNumMovs() {
        Double lTmp = (Double)get(NUM_MOVS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMovsPorPagar(long movsPorPagar) {
        put(MOVS_POR_PAGAR, new Double(movsPorPagar));
    }

    public long getMovsPorPagar() {
        Double lTmp = (Double)get(MOVS_POR_PAGAR);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDescuentoValido(long descuentoValido) {
        put(DESCUENTO_VALIDO, new Double(descuentoValido));
    }

    public long getDescuentoValido() {
        Double lTmp = (Double)get(DESCUENTO_VALIDO);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setNextDiscountDate(Date nextDiscountDate) {
        put(NEXT_DISCOUNT_DATE, nextDiscountDate);
    }

    public Date getNextDiscountDate() {
        Date lTmp = (Date)get(NEXT_DISCOUNT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getNextDiscountDateString() {
        Date d = getNextDiscountDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getPaymentDiscountsStatus() {
        return (String)get(PAYMETN_DISCOUNT_STATUS);
    }

    public void setPaymentDiscountsStatus(String paymentDiscountsStatus) {
        put(PAYMETN_DISCOUNT_STATUS, paymentDiscountsStatus);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class PayDetailsVO extends PayDetailsDO {
    private static final String MONTO_TOTAL = "MONTO_TOTAL";
    private static final String CONG_PRESENTATION_ORDER = 
        "CONG_PRESENTATION_ORDER";
    private static final String CONG_PRESENTATION_IDENTIFIER = 
        "CONG_PRESENTATION_IDENTIFIER";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String SUBTOTAL = "SUBTOTAL";
    private static final String TAXES = "TAXES";
    private static final String TOTAL = "TOTAL";
    private static final String MOV_APPLY_PERIOD = "MOV_APPLY_PERIOD";
    private static final String PAY_DATE = "PAYMENT_DATE";
    private static final String PAYMENT_MASTER_ID = "PAYMENT_MASTER_ID";
    private static final String CDSK_ID = "CDSK_ID";
    private static final String MOV_PERCENT_TAX1 = "MOV_PERCENT_TAX1"; 
    private static final String AMOUNT_PAID_BASE = "AMOUNT_PAID_BASE";
    private static final String AMOUNT_PAID_TAX = "AMOUNT_PAID_TAX";
    private static final String AMOUNT_PAID_TOTAL = "AMOUNT_PAID_TOTAL";
    

    private static final String[] fields = 
    { MONTO_TOTAL, CONG_PRESENTATION_ORDER, CONG_PRESENTATION_IDENTIFIER, CON_DESCRIPTION, SUBTOTAL, TAXES, TOTAL, MOV_APPLY_PERIOD, PAY_DATE, 
        PAYMENT_MASTER_ID, CDSK_ID, MOV_PERCENT_TAX1, AMOUNT_PAID_BASE, AMOUNT_PAID_TAX, AMOUNT_PAID_TOTAL
      };

    public PayDetailsVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PayDetailsVO());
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

    public long getCongPresentationOrder() {
        Double lTmp = (Double)get(CONG_PRESENTATION_ORDER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCongPresentationOrder(long congPresentationOrder) {
        put(CONG_PRESENTATION_ORDER, new Double(congPresentationOrder));
    }

    public long getCongPresentationIdentifier() {
        Double lTmp = (Double)get(CONG_PRESENTATION_IDENTIFIER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCongPresentationIdentifier(long congPresentationIdentifier) {
        put(CONG_PRESENTATION_IDENTIFIER, 
            new Double(congPresentationIdentifier));
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }

    public void setSubtotal(double subtotal) {
        put(SUBTOTAL, new Double(subtotal));
    }

    public double getSubtotal() {
        Double dTmp = (Double)get(SUBTOTAL);
        if (dTmp != null)
            return (((double)Math.round(dTmp.doubleValue() * 100)) / 100);
        return 0L;
    }

    public void setTaxes(double taxes) {
        put(TAXES, new Double(taxes));
    }

    public double getTaxes() {
        Double dTmp = (Double)get(TAXES);
        if (dTmp != null)
            return (((double)Math.round(dTmp.doubleValue() * 100)) / 100);
        return 0L;
    }

    public void setTotal(double total) {
        put(TOTAL, new Double(total));
    }

    public double getTotal() {
        return getSubtotal() + getTaxes();
    }

    public void setMovApplyPeriod(String movApplyPeriod) {
        put(MOV_APPLY_PERIOD, movApplyPeriod);
    }

    public String getMovApplyPeriod() {
        return (String)get(MOV_APPLY_PERIOD);
    }

    public void setPayDate(Date payDate) {
        put(PAY_DATE, payDate);
    }

    public Date getPayDate() {
        Date lTmp = (Date)get(PAY_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getPayDateString() {
        Date d = getPayDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
    
    public void setPaymentMasterId(long paymentMasterId) {
        put(PAYMENT_MASTER_ID, new Double(paymentMasterId));
    }

    public long getPaymentMasterId() {
        Double lTmp = (Double)get(PAYMENT_MASTER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setCdskId(long cdskId) {
        put(CDSK_ID, new Double(cdskId));
    }

    public long getCdskId() {
        Double lTmp = (Double)get(CDSK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public double getMovPercentTax1() {
        Double dTmp = (Double)get(MOV_PERCENT_TAX1);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setMovPercentTax1(double movPercentTax1) {
        put(MOV_PERCENT_TAX1, new Double(movPercentTax1));
    }
    
    public double getAmountPaidBase() {
        Double dTmp = (Double)get(AMOUNT_PAID_BASE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setAmountPaidBase(double amountPaidBase) {
        put(AMOUNT_PAID_BASE, new Double(amountPaidBase));
    }
    
    public double getAmountPaidTax() {
        Double dTmp = (Double)get(AMOUNT_PAID_TAX);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setAmountPaidTax(double amountPaidTax) {
        put(AMOUNT_PAID_TAX, new Double(amountPaidTax));
    }
    
    public double getAmountPaidTotal() {
        Double dTmp = (Double)get(AMOUNT_PAID_TOTAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setAmountPaidTotal(double amountPaidTotal) {
        put(AMOUNT_PAID_TOTAL, new Double(amountPaidTotal));
    }
}

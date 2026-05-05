/*package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class LimpiezaVO extends LimpiezaDO {
    private static final String AMOUNT_DISCOUNT = "AMOUNT_DISCOUNT";
    private static final String AMOUNT_PAID = "AMOUNT_PAID";
    private static final String INVOICE_ID = "INVOICE_ID";
    private static final String CCC_PERIOD = "CCC_PERIOD";

    private static final String[] fields = 
    { AMOUNT_DISCOUNT, AMOUNT_PAID, INVOICE_ID, CCC_PERIOD };

    public LimpiezaVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new LimpiezaVO());
    }

    public void setAmountDiscount(double amountDiscount) {
        put(AMOUNT_DISCOUNT, new Double(amountDiscount));
    }

    public double getAmountDiscount() {
        Double dTmp = (Double)get(AMOUNT_DISCOUNT);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setAmountPaid(double amountPaid) {
        put(AMOUNT_PAID, new Double(amountPaid));
    }

    public double getAmountPaid() {
        Double dTmp = (Double)get(AMOUNT_PAID);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public long getInvoiceId() {
        Double dTmp = (Double)get(INVOICE_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setInvoiceId(long invoiceId) {
        put(INVOICE_ID, new Double(invoiceId));
    }

    public void setCurrentPeriod(String currentPeriodo) {
        put(CCC_PERIOD, currentPeriodo);
    }

    public String getCurrentPeriod() {
        return (String)get(CCC_PERIOD);
    }
}
*/
package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class ServiciosVO extends AccountsVO {

    private static final String RTE_ID = "RTE_ID";
    private static final String RTE_STATUS = "RTE_STATUS";
    private static final String CURRENT_DUE_PERIOD = "CURRENT_DUE_PERIOD";
    private static final String TOTAL_AMOUNT1_CURR_PERIOD = 
        "TOTAL_AMOUNT1_CURR_PERIOD";
    private static final String TOTAL_AMOUNT1_TAX_CURR_PERIOD = 
        "TOTAL_AMOUNT1_TAX_CURR_PERIOD";
    private static final String TOTAL_AMOUNT2_CURR_PERIOD = 
        "TOTAL_AMOUNT2_CURR_PERIOD";
    private static final String TOTAL_AMOUNT2_TAX_CURR_PERIOD = 
        "TOTAL_AMOUNT2_TAX_CURR_PERIOD";
    private static final String ANM_DESCRIPTION = "ANM_DESCRIPTION";

    private static final String CON_ID = "CON_ID";
    private static final String CCP_FLAG_TERM = "CCP_FLAG_TERM";
    private static final String CCP_FLAG_DISCOUNT = "CCP_FLAG_DISCOUNT";
    private static final String CCP_FLAG_PRICE = "CCP_FLAG_PRICE";
    private static final String CCP_FLAG_QUANTITY = "CCP_FLAG_QUANTITY";
    private static final String CCP_PERCENT_TAX1 = "CCP_PERCENT_TAX1";
    private static final String CCP_PERCENT_TAX2 = "CCP_PERCENT_TAX2";
    private static final String CCP_PERCENT_TAX3 = "CCP_PERCENT_TAX3";
    private static final String CCP_AMOUNT_TAX1 = "CCP_AMOUNT_TAX1";
    private static final String CCP_AMOUNT_TAX2 = "CCP_AMOUNT_TAX2";
    private static final String CCP_AMOUNT_TAX3 = "CCP_AMOUNT_TAX3";
    private static final String NDC_STATUS = "NDC_STATUS";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String CCP_PRICE = "CCP_PRICE";
    private static final String CANTIDAD = "CANTIDAD";
    private static final String CCP_TERM = "CCP_TERM";
    private static final String DESCUENTO = "DESCUENTO";
    private static final String SUBTOTAL = "SUBTOTAL";
    private static final String TOTAL = "TOTAL";
    private static final String IVA = "IVA";
    private static final String RAN_ID = "RAN_ID";
    private static final String REQ_ID = "REQ_ID";
    private static final String REQ_STATUS = "REQ_STATUS";
    private static final String INS_ID = "INS_ID";
    private static final String FOL_ID = "FOL_ID";
    private static final String TOTAL_AMOUNT = "TOTAL_AMOUNT";
    private static final String TOTAL_AMOUNT_TAX = "TOTAL_AMOUNT_TAX";
    private static final String INSYS_ID = "INSYS_ID";
    private static final String INSYS_DESCRIPTION = "INSYS_DESCRIPTION";
    //private static final String REQ_TYPE = "REQ_TYPE";


    private static final String[] fields = 
    /*,REQ_TYPE*/ { RTE_ID, RTE_STATUS, CURRENT_DUE_PERIOD, 
                    TOTAL_AMOUNT1_CURR_PERIOD, TOTAL_AMOUNT1_TAX_CURR_PERIOD, 
                    ANM_DESCRIPTION, TOTAL_AMOUNT2_CURR_PERIOD, 
                    TOTAL_AMOUNT2_TAX_CURR_PERIOD, NDC_STATUS, CON_ID, 
                    CCP_TERM, CCP_FLAG_TERM, CCP_PRICE, CCP_PERCENT_TAX1, 
                    CON_DESCRIPTION, CANTIDAD, DESCUENTO, SUBTOTAL, 
                    CCP_FLAG_DISCOUNT, CCP_FLAG_PRICE, CCP_FLAG_QUANTITY, 
                    CCP_AMOUNT_TAX1, TOTAL, CCP_AMOUNT_TAX2, CCP_AMOUNT_TAX3, 
                    CCP_PERCENT_TAX2, CCP_PERCENT_TAX3, IVA, RAN_ID, REQ_ID, 
                    REQ_STATUS, INS_ID, FOL_ID, TOTAL_AMOUNT, 
                    TOTAL_AMOUNT_TAX, INSYS_ID,INSYS_DESCRIPTION };

    private int indexTemp = 0;

    public ServiciosVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ServiciosVO());
    }

    public void setRteStatus(String rteStatus) {
        put(RTE_STATUS, rteStatus);
    }

    public String getRteStatus() {
        return (String)get(RTE_STATUS);
    }

    public void setTotalAmount1CurrPeriod(double totalAmount1CurrPeriod) {
        put(TOTAL_AMOUNT1_CURR_PERIOD, new Double(totalAmount1CurrPeriod));
    }

    public double getTotalAmount1CurrPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT1_CURR_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setTotalAmount1TaxCurrPeriod(double totalAmount1TaxCurrPeriod) {
        put(TOTAL_AMOUNT1_TAX_CURR_PERIOD, 
            new Double(totalAmount1TaxCurrPeriod));
    }

    public double getTotalAmount1TaxCurrPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT1_TAX_CURR_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setTotalAmount2CurrPeriod(double totalAmount2CurrPeriod) {
        put(TOTAL_AMOUNT2_CURR_PERIOD, new Double(totalAmount2CurrPeriod));
    }

    public double getTotalAmount2CurrPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT2_CURR_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setTotalAmount2TaxCurrPeriod(double totalAmount2TaxCurrPeriod) {
        put(TOTAL_AMOUNT2_TAX_CURR_PERIOD, 
            new Double(totalAmount2TaxCurrPeriod));
    }

    public double getTotalAmount2TaxCurrPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT2_TAX_CURR_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public double getAdeudo() {
        /*return getTotalAmount1CurrPeriod() + getTotalAmount1TaxCurrPeriod() +
				  getTotalAmount2CurrPeriod() + getTotalAmount2TaxCurrPeriod();*/
        return getTotalAmount() + getTotalAmountTax();
    }

    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }

    public long getRteId() {
        Double dTmp = (Double)get(RTE_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCurrentDuoPeriod(String currentDuoPeriod) {
        put(CURRENT_DUE_PERIOD, currentDuoPeriod);
    }

    public String getCurrentDuoPeriod() {
        return (String)get(CURRENT_DUE_PERIOD);
    }

    public void setAnmDescription(String anmDescription) {
        put(ANM_DESCRIPTION, anmDescription);
    }

    public String getAnmDescription() {
        return (String)get(ANM_DESCRIPTION);
    }

    public String getAnmDescriptionString() {
        String sTmp = getAnmDescription();
        
        if (sTmp == null)
            sTmp = "NORMAL";

        return sTmp;
    }

    public String getNdcStatus() {
        return (String)get(NDC_STATUS);
    }

    public void setNdcStatus(String ndcStatus) {
        put(NDC_STATUS, ndcStatus);
    }

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getTerm() {
        Double lTmp = (Double)get(CCP_TERM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTerm(long term) {
        put(CCP_TERM, new Double(term));
    }

    public long getFlagTerm() {
        Double lTmp = (Double)get(CCP_FLAG_TERM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFlagTerm(long flagTerm) {
        put(CCP_FLAG_TERM, new Double(flagTerm));
    }

    public long getFlagDiscount() {
        Double lTmp = (Double)get(CCP_FLAG_DISCOUNT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFlagDiscount(long flagDiscount) {
        put(CCP_FLAG_DISCOUNT, new Double(flagDiscount));
    }

    public long getFlagPrice() {
        Double lTmp = (Double)get(CCP_FLAG_PRICE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFlagPrice(long flagPrice) {
        put(CCP_FLAG_PRICE, new Double(flagPrice));
    }

    public long getFlagQuantity() {
        Double lTmp = (Double)get(CCP_FLAG_QUANTITY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFlagQuantity(long flagQuantity) {
        put(CCP_FLAG_QUANTITY, new Double(flagQuantity));
    }

    public double getPrice() {
        Double lTmp = (Double)get(CCP_PRICE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setPrice(double price) {
        put(CCP_PRICE, new Double(price));
    }

    public long getPercentTax1() {
        Double lTmp = (Double)get(CCP_PERCENT_TAX1);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPercentTax1(long percentTax1) {
        put(CCP_PERCENT_TAX1, new Double(percentTax1));
    }

    public long getPercentTax2() {
        Double lTmp = (Double)get(CCP_PERCENT_TAX2);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPercentTax2(long percentTax2) {
        put(CCP_PERCENT_TAX2, new Double(percentTax2));
    }

    public long getPercentTax3() {
        Double lTmp = (Double)get(CCP_PERCENT_TAX3);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPercentTax3(long percentTax3) {
        put(CCP_PERCENT_TAX3, new Double(percentTax3));
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setCantidad(double cantidad) {
        put(CANTIDAD, new Double(cantidad));
    }

    public double getCantidad() {
        Double dTmp = (Double)get(CANTIDAD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setDescuento(double descuento) {
        put(DESCUENTO, new Double(descuento));
    }

    public double getDescuento() {
        Double dTmp = (Double)get(DESCUENTO);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setSubtotal(double subtotal) {
        put(SUBTOTAL, new Double(subtotal));
    }

    public double getSubtotal() {
        Double dTmp = (Double)get(SUBTOTAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setTotal(double total) {
        put(TOTAL, new Double(total));
    }

    public double getTotal() {
        Double dTmp = (Double)get(TOTAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setAmountTax1(double amountTax1) {
        put(CCP_AMOUNT_TAX1, new Double(amountTax1));
    }

    public double getAmountTax1() {
        Double dTmp = (Double)get(CCP_AMOUNT_TAX1);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setAmountTax2(double amountTax2) {
        put(CCP_AMOUNT_TAX2, new Double(amountTax2));
    }

    public double getAmountTax2() {
        Double dTmp = (Double)get(CCP_AMOUNT_TAX2);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setAmountTax3(double amountTax3) {
        put(CCP_AMOUNT_TAX3, new Double(amountTax3));
    }

    public double getAmountTax3() {
        Double dTmp = (Double)get(CCP_AMOUNT_TAX3);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public double getIva() {
        Double dTmp = (Double)get(IVA);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setIva(double iva) {
        put(IVA, new Double(iva));
    }

    public void setIndexTemp(int indexTemp) {
        this.indexTemp = indexTemp;
    }

    public long getRanId() {
        Double lTmp = (Double)get(RAN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRanId(long ranId) {
        put(RAN_ID, new Double(ranId));
    }

    public void setReqId(long reqId) {
        put(REQ_ID, new Double(reqId));
    }

    public long getReqId() {
        Double dTmp = (Double)get(REQ_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setReqStatus(String reqStatus) {
        put(REQ_STATUS, reqStatus);
    }

    public String getReqStatus() {
        return (String)get(REQ_STATUS);
    }

    public void setInsId(long insId) {
        put(INS_ID, new Double(insId));
    }

    public long getInsId() {
        Double dTmp = (Double)get(INS_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }


    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }

    public long getFolId() {
        Double dTmp = (Double)get(FOL_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public int getIndexTemp() {
        return indexTemp;
    }

    public String getCreatedDateTimeString() {
        String sTmp = "";
        if (getCreatedDateTime() != null)
            sTmp = Constants.DATE_FORMAT.format(getCreatedDateTime());
        return sTmp;
    }

    public String getLastUpdateDateTimeString() {
        String sTmp = "";
        if (getLastUpdateDateTime() != null)
            sTmp = Constants.DATE_FORMAT.format(getLastUpdateDateTime());
        return sTmp;
    }

    public double getTotalAmount() {
        Double dTmp = (Double)get(TOTAL_AMOUNT);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setTotalAmount(double totalAmount) {
        put(TOTAL_AMOUNT1_TAX_CURR_PERIOD, new Double(totalAmount));
    }

    public double getTotalAmountTax() {
        Double dTmp = (Double)get(TOTAL_AMOUNT_TAX);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0.0;
    }

    public void setTotalAmountTax(double totalAmountTax) {
        put(TOTAL_AMOUNT_TAX, new Double(totalAmountTax));
    }
    
    public void setInsysId(long insysId) {
        put(INSYS_ID, new Double(insysId));
    }

    public long getInsysId() {
        Double dTmp = (Double)get(INSYS_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }
    
    public void setInsysDescription(String insysDescription) {
        put(INSYS_DESCRIPTION, insysDescription);
    }
    public String getInsysDescription() {
        return (String)get(INSYS_DESCRIPTION);
    }
    /*public String getReqType() {
		return (String)get(REQ_TYPE);
	}

	public void setReqType(String reqType) {
		put(REQ_TYPE, reqType);
	}*/
}

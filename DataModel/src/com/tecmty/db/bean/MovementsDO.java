package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class MovementsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.MovementsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "MOVEMENTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String MOV_ID = "MOV_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String FOL_ID = "FOL_ID";
    private static final String CON_ID = "CON_ID";
    private static final String MOV_DATE = "MOV_DATE";
    private static final String MOV_APPLY_PERIOD = "MOV_APPLY_PERIOD";
    private static final String MOV_QUANTITY = "MOV_QUANTITY";
    private static final String MOV_PRICE = "MOV_PRICE";
    private static final String MOV_SUBTOTAL = "MOV_SUBTOTAL";
    private static final String MOV_AMOUNT_PAID = "MOV_AMOUNT_PAID";
    private static final String MOVS_ID = "MOVS_ID";
    private static final String HDISC_ID = "HDISC_ID";
    private static final String MOV_AMOUNT_DISCOUNT = "MOV_AMOUNT_DISCOUNT";
    private static final String MOV_AMOUNT_TAX1 = "MOV_AMOUNT_TAX1";
    private static final String MOV_AMOUNT_TAX2 = "MOV_AMOUNT_TAX2";
    private static final String MOV_AMOUNT_TAX3 = "MOV_AMOUNT_TAX3";
    private static final String MOV_PERCENT_TAX1 = "MOV_PERCENT_TAX1";
    private static final String MOV_PERCENT_TAX2 = "MOV_PERCENT_TAX2";
    private static final String MOV_PERCENT_TAX3 = "MOV_PERCENT_TAX3";
    private static final String MOV_TOTAL = "MOV_TOTAL";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String MOV_DESCRIPTION = "MOV_DESCRIPTION";
    private static final String MOV_ID_ASOC = "MOV_ID_ASOC";
    private static final String SUBSIDY_ID = "SUBSIDY_ID";
    private static final String MOV_SUBSIDY_AMOUNT = "MOV_SUBSIDY_AMOUNT";
    private static final String INVOICE_ID = "INVOICE_ID";
    private static final String HPAR_ID = "HPAR_ID";
    private static final String HIS_RTE_ID = "HIS_RTE_ID";
    private static final String HPAR_ID_PARENT = "HPAR_ID_PARENT";
    private static final String SEQ_PARENT = "SEQ_PARENT";
    private static final String CNOTE_ID = "CNOTE_ID";
    private static final String RAN_ID = "RAN_ID";
    private static final String MOV_ID_PAR = "MOV_ID_PAR";


    private static final String[] fields = 
    { MOV_ID, ACC_ID, CON_ID, MOV_DATE, MOV_APPLY_PERIOD, MOV_QUANTITY, 
      MOV_PRICE, MOV_SUBTOTAL, MOV_AMOUNT_PAID, MOVS_ID, HDISC_ID, 
      MOV_AMOUNT_DISCOUNT, MOV_AMOUNT_TAX1, MOV_AMOUNT_TAX2, MOV_AMOUNT_TAX3, 
      MOV_PERCENT_TAX1, MOV_PERCENT_TAX2, MOV_PERCENT_TAX3, MOV_TOTAL, FOL_ID, 
      CREATED_DATETIME, CREATED_USER, LAST_UPDATE_DATETIME, LAST_UPDATE_USER, 
      MOV_DESCRIPTION, MOV_ID_ASOC, SUBSIDY_ID, MOV_SUBSIDY_AMOUNT, INVOICE_ID, 
      HPAR_ID, HIS_RTE_ID, HPAR_ID_PARENT, SEQ_PARENT, CNOTE_ID, RAN_ID, MOV_ID_PAR };

    private HashMap pk;

    public MovementsDO() {
    }

    public String getDOSchema() {
        return DO_SCHEMA;
    }

    public String getDOTable() {
        return DO_TABLE;
    }

    public String getDOScTab() {
        return DO_SCTAB;
    }

    public String getClassName() {
        return CLASS_NAME;
    }

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    protected void setPk(HashMap pk) {
        setMovId(Long.parseLong((String)pk.get(MOV_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(MOV_ID, new Long(getMovId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new MovementsDO());
    }

    public void setMovId(long movId) {
        put(MOV_ID, new Double(movId));
    }

    public long getMovId() {
        Double lTmp = (Double)get(MOV_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }

    public long getFolId() {
        Double lTmp = (Double)get(FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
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

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMovDate(Date movDate) {
        put(MOV_DATE, movDate);
    }

    public Date getMovDate() {
        Date lTmp = (Date)get(MOV_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getCaptureMovDateString() {
        Date d = getMovDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setMovApplyPeriod(String movApplyPeriod) {
        put(MOV_APPLY_PERIOD, movApplyPeriod);
    }

    public String getMovApplyPeriod() {
        return (String)get(MOV_APPLY_PERIOD);
    }

    public void setMovQuantity(double movQuantity) {
        put(MOV_QUANTITY, new Double(movQuantity));
    }

    public double getMovQuantity() {
        Double lTmp = (Double)get(MOV_QUANTITY);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMovPrice(double movPrice) {
        put(MOV_PRICE, new Double(movPrice));
    }

    public double getMovPrice() {
        Double lTmp = (Double)get(MOV_PRICE);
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

    public void setMovAmountPaid(double movAmountPaid) {
        put(MOV_AMOUNT_PAID, new Double(movAmountPaid));
    }

    public double getMovAmountPaid() {
        Double lTmp = (Double)get(MOV_AMOUNT_PAID);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setHdiscId(long hdiscId) {
        put(HDISC_ID, new Double(hdiscId));
    }

    public long getHdiscId() {
        Double lTmp = (Double)get(HDISC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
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

    public void setMovAmountTax1(double movAmountTax1) {
        put(MOV_AMOUNT_TAX1, new Double(movAmountTax1));
    }

    public double getMovAmountTax1() {
        Double lTmp = (Double)get(MOV_AMOUNT_TAX1);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMovAmountTax2(double movAmountTax2) {
        put(MOV_AMOUNT_TAX2, new Double(movAmountTax2));
    }

    public double getMovAmountTax2() {
        Double lTmp = (Double)get(MOV_AMOUNT_TAX2);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMovAmountTax3(double movAmountTax3) {
        put(MOV_AMOUNT_TAX3, new Double(movAmountTax3));
    }

    public double getMovAmountTax3() {
        Double lTmp = (Double)get(MOV_AMOUNT_TAX3);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMovPercentTax1(double movPercentTax1) {
        put(MOV_PERCENT_TAX1, new Double(movPercentTax1));
    }

    public double getMovPercentTax1() {
        Double lTmp = (Double)get(MOV_PERCENT_TAX1);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMovPercentTax2(double movPercentTax2) {
        put(MOV_PERCENT_TAX2, new Double(movPercentTax2));
    }

    public double getMovPercentTax2() {
        Double lTmp = (Double)get(MOV_PERCENT_TAX2);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMovPercentTax3(double movPercentTax3) {
        put(MOV_PERCENT_TAX3, new Double(movPercentTax3));
    }

    public double getMovPercentTax3() {
        Double lTmp = (Double)get(MOV_PERCENT_TAX3);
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

    public Date getCreatedDateTime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDateTime(Date createdDateTime) {
        put(CREATED_DATETIME, createdDateTime);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public Date getLastUpdateDateTime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDateTime(Date lastUpdateDateTime) {
        put(LAST_UPDATE_DATETIME, lastUpdateDateTime);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);

    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public void setMovDescription(String movDescription) {
        put(MOV_DESCRIPTION, movDescription);
    }

    public String getMovDescription() {
        return (String)get(MOV_DESCRIPTION);
    }

    public void setMovIdAsoc(long movIdAsoc) {
        put(MOV_ID_ASOC, new Double(movIdAsoc));
    }

    public long getMovIdAsoc() {
        Double lTmp = (Double)get(MOV_ID_ASOC);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getSubsidyId() {
        Double dTmp = (Double)get(SUBSIDY_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSubsidyId(long subsidyId) {
        put(SUBSIDY_ID, new Double(subsidyId));
    }

    public double getMovSubsidyAmount() {
        Double dTmp = (Double)get(MOV_SUBSIDY_AMOUNT);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setMovSubsidyAmount(double subsidyPercentage) {
        put(MOV_SUBSIDY_AMOUNT, new Double(subsidyPercentage));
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

    public long getHparId() {
        Double dTmp = (Double)get(HPAR_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setHparId(long val) {
        put(HPAR_ID, new Double(val));
    }

    public void setHisRteId(long rteId) {
        put(HIS_RTE_ID, new Double(rteId));
    }

    public long getHisRteId() {
        Double lTmp = (Double)get(HIS_RTE_ID);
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

    public void setSeqParent(long seqParent) {
        put(SEQ_PARENT, new Double(seqParent));
    }

    public long getSeqParent() {
        Double lTmp = (Double)get(SEQ_PARENT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCNoteId(long cNoteId) {
        put(CNOTE_ID, new Double(cNoteId));
    }

    public long getCNoteId() {
        Double lTmp = (Double)get(CNOTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public long getRanId() {
        Double dTmp = (Double)get(RAN_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setRanId(long ranId) {
        put(RAN_ID, new Double(ranId));
    }
    
    public void setMovIdPar(long movIdPar) {
        put(MOV_ID_PAR, new Double(movIdPar));
    }

    public long getMovIdPar() {
        Double lTmp = (Double)get(MOV_ID_ASOC);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}

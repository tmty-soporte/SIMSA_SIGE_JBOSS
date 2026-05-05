package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisInvoiceCanceledDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.HisInvoiceCanceledDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_INVOICE_CANCELED";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ACC_ID = "ACC_ID";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String CCC_DUE_DATE = "CCC_DUE_DATE";
    private static final String CCC_CUT_DATE = "CCC_CUT_DATE";
    private static final String LOCALIZATION = "LOCALIZATION";
    private static final String PRO_BALANCE_AMOUNT = "PRO_BALANCE_AMOUNT";
    private static final String PRO_BALANCE_APPLIED = "PRO_BALANCE_APPLIED";
    private static final String CLN_ID = "CLN_ID";
    private static final String RTE_ID = "RTE_ID";
    private static final String TAC_ID = "TAC_ID";
    private static final String CAC_ID = "CAC_ID";
    private static final String LOT_ID = "LOT_ID";
    private static final String ACC_DIAMETER = "ACC_DIAMETER";
    private static final String MET_ID = "MET_ID";
    private static final String DOMICILIATION = "DOMICILIATION";
    private static final String LEGAL = "LEGAL";
    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String INVOICE_ID = "INVOICE_ID";
    private static final String CANCELLATION_DATE = "CANCELLATION_DATE";
    private static final String CANCELLATION_USER = "CANCELLATION_USER";
    private static final String XML_RESPONSE = "XML_RESPONSE";
    private static final String UUID = "UUID"; 
    private static final String CFDI_MOTIVO_CANCELACION = "CFDI_MOTIVO_CANCELACION"; 

    private static final String[] fields = 
    { ACC_ID, CCC_PERIOD, SUB_ID, SEC_ID, CCC_DUE_DATE, CCC_CUT_DATE, 
      LOCALIZATION, PRO_BALANCE_AMOUNT, PRO_BALANCE_APPLIED, CLN_ID, RTE_ID, 
      TAC_ID, CAC_ID, LOT_ID, ACC_DIAMETER, MET_ID, DOMICILIATION, LEGAL, 
      DUE_MONTHS, INVOICE_ID, CANCELLATION_DATE, CANCELLATION_USER, 
      XML_RESPONSE, UUID, CFDI_MOTIVO_CANCELACION };

    private HashMap pk;

    public HisInvoiceCanceledDO() {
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
        setAccId(Long.parseLong((String)pk.get(ACC_ID)));
        setPeriod(String.valueOf(pk.get(CCC_PERIOD)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ACC_ID, new Long(getAccId()));
        pk.put(CCC_PERIOD, new String(getPeriod()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisInvoiceCanceledDO());
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }


    public String getPeriod() {
        return (String)get(CCC_PERIOD);

    }

    public void setPeriod(String period) {
        put(CCC_PERIOD, period);
    }

    public Date getDueDate() {
        Date lTmp = (Date)get(CCC_DUE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setDueDate(Date dueDate) {
        put(CCC_DUE_DATE, dueDate);
    }

    public Date getCutDate() {
        Date lTmp = (Date)get(CCC_CUT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCutDate(Date dueDate) {
        put(CCC_CUT_DATE, dueDate);
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public void setLocalization(String localization) {
        put(LOCALIZATION, localization);
    }

    public String getLocalization() {
        return (String)get(LOCALIZATION);
    }

    public double getProBalanceAmount() {
        Double lTmp = (Double)get(PRO_BALANCE_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setProBalanceAmount(double proBalanceAmount) {
        put(PRO_BALANCE_AMOUNT, new Double(proBalanceAmount));
    }

    public double getProBalanceApplied() {
        Double lTmp = (Double)get(PRO_BALANCE_APPLIED);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setProBalanceApplied(double proBalanceApplied) {
        put(PRO_BALANCE_APPLIED, new Double(proBalanceApplied));
    }

    public long getClnId() {
        Double lTmp = (Double)get(CLN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }

    public long getRteId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }

    public long getTacId() {
        Double lTmp = (Double)get(TAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTacId(long tacId) {
        put(TAC_ID, new Double(tacId));
    }

    public long getCacId() {
        Double lTmp = (Double)get(CAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCacId(long cacId) {
        put(CAC_ID, new Double(cacId));
    }

    public long getLotId() {
        Double lTmp = (Double)get(LOT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLotId(long lotId) {
        put(LOT_ID, new Double(lotId));
    }

    public long getAccDiameter() {
        Double lTmp = (Double)get(ACC_DIAMETER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccDiameter(long accDiameter) {
        put(ACC_DIAMETER, new Double(accDiameter));
    }

    public void setMetId(String metId) {
        put(MET_ID, metId);
    }

    public String getMetId() {
        return (String)get(MET_ID);
    }

    public void setLegal(String legal) {
        put(LEGAL, legal);
    }

    public String getLegal() {
        return (String)get(LEGAL);
    }

    public void setDomiciliation(String domiciliation) {
        put(DOMICILIATION, domiciliation);
    }

    public String getDomiciliation() {
        return (String)get(DOMICILIATION);
    }

    public long getDueMonths() {
        Double lTmp = (Double)get(DUE_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDueMonths(long dueMonths) {
        put(DUE_MONTHS, new Double(dueMonths));
    }

    public long getInvoiceId() {
        Double lTmp = (Double)get(INVOICE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setInvoiceId(long invoiceId) {
        put(INVOICE_ID, new Double(invoiceId));
    }

    public Date getCancellationDate() {
        Date lTmp = (Date)get(CANCELLATION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCancellationDate(Date cancellationDate) {
        put(CANCELLATION_DATE, cancellationDate);
    }

    public void setCancellationUser(String cancellationUser) {
        put(CANCELLATION_USER, cancellationUser);
    }

    public String getCancellationUser() {
        return (String)get(CANCELLATION_USER);
    }

    public String getXmlResponse() {
        return (String)get(XML_RESPONSE);
    }

    public void setXmlResponse(String xmlResponse) {
        put(XML_RESPONSE, xmlResponse);
    }
    
    public String getUUID() {
        return (String)get(UUID);
    }

    public void setUUID(String uuid) {
        put(UUID, uuid);
    }
    
    public String getCfdiMotivoCancelacion() {
        return (String)get(CFDI_MOTIVO_CANCELACION);
    }

    public void setCfdiMotivoCancelacion(String cfdiMotivoCancelacion) {
        put(CFDI_MOTIVO_CANCELACION, cfdiMotivoCancelacion);
    }
}

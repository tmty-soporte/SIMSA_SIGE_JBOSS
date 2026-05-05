package com.tecmty.db.bean;

import com.tecmty.Constants;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;


public class AclaracionEdoCtaVO {
    private static final String ACC_ID = "ACC_ID";
    private static final String CONG_ID = "CONG_ID";
    private static final String CON_ID = "CON_ID";
    private static final String MOV_ID = "MOV_ID";
    private static final String CONG_PRESENTATION_ORDER = 
        "CONG_PRESENTATION_ORDER";
    private static final String CONG_DESCRIPTION = "CONG_DESCRIPTION";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String SUBTOTAL = "SUBTOTAL";
    private static final String TAXES = "TAXES";
    private static final String TOTAL = "TOTAL";
    private static final String SUBTOTAL_TD = "SUBTOTAL_TD";
    private static final String CUR_DUE_PERIOD = "CUR_DUE_PERIOD";
    private static final String IS_SUBTOTAL = "IS_SUBTOTAL";
    private static final String SUBSIDY_ID = "SUBSIDY_ID";
    private static final String MOV_SUBSIDY_AMOUNT = "MOV_SUBSIDY_AMOUNT";
    private static final String MOV_APPLY_PERIOD = "MOV_APPLY_PERIOD";
    private static final String CONG_STRING = "CONG_STRING";
    private static final String FLAG_DETAIL = "FLAG_DETAIL";
    private static final String PERCENT_TAXES = "PERCENT_TAXES";
    private static final String NUM_CONCEPTS = "NUM_CONCEPTS";
    private static final String RAN_DESCRIPTION = "RAN_DESCRIPTION";
    private static final String CCP_PRICE = "CCP_PRICE";
    private static final String CONSUMO = "CONSUMO";
    private static final String SUMATOTAL = "SUMATOTAL";
    private static final String CONSUMOTOTAL = "CONSUMOTOTAL";
    private static final String MESES = "MESES";
    private static final String DISCOUNT_LAG = "DISCOUNT_LAG";
    private static final String MOVS_ID = "MOVS_ID";
    private static final String CCC_READ = "CCC_READ";
    private static final String CCC_VALIDATION = "CCC_VALIDATION";
    private static final String CCC_INVOICE = "CCC_INVOICE";
    private static final String CCC_DELIVERY = "CCC_DELIVERY";
    private static final String CCC_CUT_DATE = "CCC_CUT_DATE";
    private static final String CCC_DUE_DATE = "CCC_DUE_DATE";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String COLUMN_NAME = "COLUMN_NAME";
    private static final String OLD_VALUE = "OLD_VALUE";
    private static final String NEW_VALUE = "NEW_VALUE";
    private static final String DML_OPERATION = "DML_OPERATION";
    private static final String LAST_MODIFICATION_DATETIME = 
        "LAST_MODIFICATION_DATETIME";
    private static final String LAST_MODIFICATION_USER = 
        "LAST_MODIFICATION_USER";
    private static final String CLN_ID = "CLN_ID";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LOT_CIRCUIT_NUM = "LOT_CIRCUIT_NUM";
    private static final String LOT_BLOCK = "LOT_BLOCK";
    private static final String RZN_NAME = "RZN_NAME";
    private static final String RZN_TYPE_ID = "RZN_TYPE_ID";
    private static final String CLN_TEL = "CLN_TEL";
    private static final String CLN_EMAIL = "CLN_EMAIL";
    private static final String CLN_RFC = "CLN_RFC";
    private static final String CLN_CURP = "CLN_CURP";
    private static final String BD_REFERENCE_NUM = "BD_REFERENCE_NUM";
    private static final String ACC_STATUS = "ACC_STATUS";
    private static final String SUBSEC = "SUBSEC";
    private static final String PRO_BALANCE_APPLIED = "PRO_BALANCE_APPLIED";
    private static final String TOTAL_FINAL = "TOTAL_FINAL";
    private static final String SALDO_A_FAVOR = "SALDO_A_FAVOR";
    
    // CAMPOS PARA GENERACION DE LAYOUT BANORTE 
    private static final String CLN_NAME = "CLN_NAME";
    private static final String CLN_LNAME_1 = "CLN_LNAME_1";
    private static final String CLN_LNAME_2 = "CLN_LNAME_2";
    private static final String LOT_STREET = "LOT_STREET";
    private static final String LOT_STREET_NUM = "LOT_STREET_NUM";
    private static final String LOT_ZIP_CODE = "LOT_ZIP_CODE";
    private static final String LOT_LOT = "LOT_LOT";
    private static final String IMPORTE = "IMPORTE";
    private static final String MONTH_APPLY = "MONTH_APPLY";
    private static final String CCC_DATE ="CCC_DATE";


    protected static final String[] fields = 
    { ACC_ID, CONG_PRESENTATION_ORDER, CONG_DESCRIPTION, CON_DESCRIPTION, 
      SUBTOTAL, TAXES, CUR_DUE_PERIOD, CONG_ID, CON_ID, MOV_ID, TOTAL, 
      IS_SUBTOTAL, SUBSIDY_ID, MOV_SUBSIDY_AMOUNT, CONG_STRING, FLAG_DETAIL, 
      MOV_APPLY_PERIOD, PERCENT_TAXES, NUM_CONCEPTS, RAN_DESCRIPTION, 
      CCP_PRICE, CONSUMO, SUMATOTAL, MESES, CONSUMOTOTAL, DISCOUNT_LAG, 
      MOVS_ID, CCC_READ, CCC_VALIDATION, CCC_INVOICE, CCC_DELIVERY, 
      CCC_CUT_DATE, CCC_PERIOD, CCC_DUE_DATE, COLUMN_NAME, OLD_VALUE, 
      NEW_VALUE, DML_OPERATION, LAST_MODIFICATION_DATETIME, 
      LAST_MODIFICATION_USER, CLN_ID, CREATED_DATETIME, LAST_UPDATE_DATETIME, 
      LOT_CIRCUIT_NUM, LOT_BLOCK, RZN_NAME, RZN_TYPE_ID, CLN_TEL, CLN_EMAIL, 
      CLN_RFC, CLN_CURP, BD_REFERENCE_NUM, ACC_STATUS, SUBSEC, 
      PRO_BALANCE_APPLIED, TOTAL_FINAL, SALDO_A_FAVOR, SUBTOTAL_TD, CLN_NAME,
      CLN_LNAME_1, CLN_LNAME_2, LOT_STREET, LOT_STREET_NUM,LOT_ZIP_CODE,LOT_LOT,
      CCC_DATE,MONTH_APPLY,IMPORTE};


    protected HashMap pk;
    protected HashMap linkDetalle;
    protected HashMap linkDetalleFacturacion;


    protected HashMap tabla;

    public AclaracionEdoCtaVO() {
        tabla = new HashMap();
    }

    public Object put(Object key, Object value) {
        return tabla.put(key, value);
    }

    public Object get(Object key) {
        return tabla.get(key);
    }

    public Set keys() {
        return tabla.keySet();
    }

    public Set elements() {
        return tabla.entrySet();
    }

    public int size() {
        return tabla.size();
    }

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    protected void setPk(HashMap pk) {
        setAccId(Long.parseLong((String)pk.get(ACC_ID)));
        setPk();
    }

    public void setPk() {
        pk = new HashMap();
        pk.put(ACC_ID, new Long(getAccId()));
    }

    public HashMap getPk() {
        return pk;
    }

    protected void setLinkDetalle(HashMap linkdetalle) {
        setAccId(Long.parseLong((String)linkdetalle.get(ACC_ID)));
        setCongId(Long.parseLong((String)linkdetalle.get(CONG_ID)));
        setLinkDetalle();
    }

    protected void setLinkDetalle() {
        linkDetalle = new HashMap();
        linkDetalle.put(ACC_ID, new Long(getAccId()));
        linkDetalle.put(CONG_ID, new Long(getCongId()));
    }

    public HashMap getLinkDetalle() {
        return linkDetalle;
    }

    protected void setLinkDetalleFacturacion(HashMap linkdetallefacturacion) {
        setAccId(Long.parseLong((String)linkdetallefacturacion.get(ACC_ID)));
        setCongId(Long.parseLong((String)linkdetallefacturacion.get(CONG_ID)));
        setCongId(Long.parseLong((String)linkdetallefacturacion.get(CCC_PERIOD)));
        setLinkDetalleFacturacion();
    }

    public void setLinkDetalleFacturacion() {
        linkDetalleFacturacion = new HashMap();
        linkDetalleFacturacion.put(ACC_ID, new Long(getAccId()));
        linkDetalleFacturacion.put(CONG_ID, new Long(getCongId()));
        linkDetalleFacturacion.put(CCC_PERIOD, new Long(getCccPeriod()));
    }

    public HashMap getLinkDetalleFacturacion() {
        return linkDetalleFacturacion;
    }

    protected static AclaracionEdoCtaVO buildFromDO(HashMap htOrg, 
                                                    AclaracionEdoCtaVO doTgt) {
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        doTgt.setPk();
        doTgt.setLinkDetalle();
        return doTgt;
    }

    public static AclaracionEdoCtaVO buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new AclaracionEdoCtaVO());
    }

    public long getAccId() {
        Double dTmp = (Double)get(ACC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getCongId() {
        Double dTmp = (Double)get(CONG_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSubSec(String subSec) {
        put(SUBSEC, new String(subSec));
    }

    public String getSubSec() {
        return (String)get(SUBSEC);
    }

    public void setCongId(long congId) {
        put(CONG_ID, new Double(congId));
    }

    public long getConId() {
        Double dTmp = (Double)get(CON_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getMovId() {
        Double dTmp = (Double)get(MOV_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setMovId(long movId) {
        put(MOV_ID, new Double(movId));
    }

    public String getCongPresentationOrder() {
        return (String)get(CONG_PRESENTATION_ORDER);
    }

    public void setCongPresentationOrder(String congPresentationOrder) {
        put(CONG_PRESENTATION_ORDER, congPresentationOrder);
    }

    public String getCongDescription() {
        return (String)get(CONG_DESCRIPTION);
    }

    public void setCongDescription(String congDescription) {
        put(CONG_DESCRIPTION, congDescription);
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }

    public String getCurDuePeriod() {
        return (String)get(CUR_DUE_PERIOD);
    }

    public void setCurDuePeriod(String curDuePeriod) {
        put(CUR_DUE_PERIOD, curDuePeriod);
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

    public void setSubtotalTD(double subtotalTD) {
        put(SUBTOTAL_TD, new Double(subtotalTD));
    }

    public double getSubtotalTD() {
        Double dTmp = (Double)get(SUBTOTAL_TD);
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
        Double dTmp = (Double)get(TOTAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public String getIsSubtotal() {
        return (String)get(IS_SUBTOTAL);
    }

    public void setIsSubtotal(String isSubtotal) {
        put(IS_SUBTOTAL, isSubtotal);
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

    public String getCongString() {
        if (!String.valueOf(get(CONG_STRING)).startsWith("R"))
            return String.valueOf(((Double)get(CONG_STRING)).longValue());
        else
            return (String)get(CONG_STRING);
    }

    public void setCongString(String congString) {
        put(CONG_STRING, congString);
    }

    public String getFlagDetail() {
        return (String)get(FLAG_DETAIL);
    }

    public void setFlagDetail(String flagDetail) {
        put(FLAG_DETAIL, flagDetail);
    }

    public String getMovApplyPeriod() {
        return (String)get(MOV_APPLY_PERIOD);
    }

    public void setMovApplyPeriod(String movApplyPeriod) {
        put(MOV_APPLY_PERIOD, movApplyPeriod);
    }

    public long getPercentTaxes() {
        Double dTmp = (Double)get(PERCENT_TAXES);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setPercentTaxes(long percentTaxes) {
        put(PERCENT_TAXES, new Double(percentTaxes));
    }

    public long getNumConcepts() {
        Double dTmp = (Double)get(NUM_CONCEPTS);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setNumConcepts(long numConcepts) {
        put(NUM_CONCEPTS, new Double(numConcepts));
    }

    public String getRanDescription() {
        return (String)get(RAN_DESCRIPTION);
    }

    public void setRanDescription(String ranDescription) {
        put(RAN_DESCRIPTION, ranDescription);
    }

    public void setCcpPrice(double ccpPrice) {
        put(CCP_PRICE, new Double(ccpPrice));
    }

    public double getCcpPrice() {
        Double dTmp = (Double)get(CCP_PRICE);
        if (dTmp != null)
            return (((double)Math.round(dTmp.doubleValue() * 100)) / 100);
        return 0L;
    }

    public void setSumaTotal(double sumaTotal) {
        put(SUMATOTAL, new Double(sumaTotal));
    }

    public double getSumaTotal() {
        Double dTmp = (Double)get(SUMATOTAL);
        if (dTmp != null)
            return (((double)Math.round(dTmp.doubleValue() * 100)) / 100);
        return 0L;
    }

    public void setConsumo(double consumo) {
        put(CONSUMO, new Double(consumo));
    }

    public double getConsumo() {
        Double dTmp = (Double)get(CONSUMO);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setConsumoTotal(double consumoTotal) {
        put(CONSUMOTOTAL, new Double(consumoTotal));
    }

    public double getConsumoTotal() {
        Double dTmp = (Double)get(CONSUMOTOTAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setMeses(long meses) {
        put(MESES, new Double(meses));
    }

    public long getMeses() {
        Double dTmp = (Double)get(MESES);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public String getDiscountLag() {
        return (String)get(DISCOUNT_LAG);
    }

    public void setDiscountLag(String discountLag) {
        put(DISCOUNT_LAG, discountLag);
    }

    public long getMovsId() {
        Double dTmp = (Double)get(MOVS_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setMovsId(long movsId) {
        put(MOVS_ID, new Double(movsId));
    }


    public void setCccRead(String cccRead) {
        put(CCC_READ, cccRead);
    }

    public String getCccRead() {
        String dTmp = Constants.DATE_FORMAT.format(get(CCC_READ));
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccValidation(String cccValidation) {
        put(CCC_VALIDATION, cccValidation);
    }

    public String getCccValidation() {
        String dTmp = Constants.DATE_FORMAT.format(get(CCC_VALIDATION));
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccDelivery(String cccDelivery) {
        put(CCC_DELIVERY, cccDelivery);
    }

    public String getCccDelivery() {
        String dTmp = Constants.DATE_FORMAT.format(get(CCC_DELIVERY));
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccCutDate(String cccCutDate) {
        put(CCC_CUT_DATE, cccCutDate);
    }

    public String getCccCutDate() {
        String dTmp = Constants.DATE_FORMAT.format(get(CCC_CUT_DATE));
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccInvoice(String cccInvoice) {
        put(CCC_INVOICE, cccInvoice);
    }

    public String getCccInvoice() {
        String dTmp = Constants.DATE_FORMAT.format(get(CCC_INVOICE));
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
    }

    public String getCccPeriod() {
        String dTmp = (String)get(CCC_PERIOD);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setCccDueDate(String columnName) {
        put(CCC_DUE_DATE, columnName);
    }

    public String getCccDueDate() {
        String dTmp = Constants.DATE_FORMAT.format(get(CCC_DUE_DATE));
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setColumnName(String columnName) {
        put(COLUMN_NAME, columnName);
    }

    public String getColumnName() {
        String sTmp = (String)get(COLUMN_NAME);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public void setOldValue(String oldValue) {
        put(OLD_VALUE, oldValue);
    }

    public String getOldValue() {
        String sTmp = (String)get(OLD_VALUE);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public void setNewValue(String newValue) {
        put(NEW_VALUE, newValue);
    }

    public String getNewValue() {
        String sTmp = (String)get(NEW_VALUE);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public void setDmlOperation(String dmlOperation) {
        put(DML_OPERATION, dmlOperation);
    }

    public String getDmlOperation() {
        String sTmp = (String)get(DML_OPERATION);
        if (sTmp != null)
            return sTmp;
        return null;
    }


    public void setLastModificationDatetime(String lastModificationDatetime) {
        put(LAST_MODIFICATION_DATETIME, lastModificationDatetime);
    }

    public Date getLastModificationDatetime() {
        Date dTmp = (Date)get(LAST_MODIFICATION_DATETIME);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public String getLastModificationDatetimeString() {
        Date d = getLastModificationDatetime();
        String sRet = 
            d == null ? Constants.CAD_VACIO : Constants.DATE_FORMAT.format(d);
        return sRet.toUpperCase();
    }

    public void setLastModificationUser(String lastModificationUser) {
        put(LAST_MODIFICATION_USER, lastModificationUser);
    }

    public String getLastModificationUser() {
        String sTmp = (String)get(LAST_MODIFICATION_USER);
        if (sTmp != null)
            return sTmp;
        return null;
    }


    public void setClnRfc(String clnRfc) {
        put(CLN_RFC, clnRfc);
    }

    public String getClnRfc() {
        String sTmp = (String)get(CLN_RFC);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public void setClnEmail(String clnEmail) {
        put(CLN_EMAIL, clnEmail);
    }

    public String getClnEmail() {
        String sTmp = (String)get(CLN_EMAIL);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public void setClnTel(String clnTel) {
        put(CLN_TEL, clnTel);
    }

    public String getClnTel() {
        String sTmp = (String)get(CLN_TEL);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public void setRznTypeId(String rznTypeId) {
        put(RZN_TYPE_ID, rznTypeId);
    }

    public long getRznTypeId() {
        Double sTmp = (Double)get(RZN_TYPE_ID);
        if (sTmp != null)
            return sTmp.longValue();
        return 0;
    }

    public void setRznName(String rznName) {
        put(RZN_NAME, rznName);
    }

    public String getRznName() {
        String sTmp = (String)get(RZN_NAME);
        if (sTmp != null)
            return sTmp;
        return null;
    }


    public void setLotBlock(String lotBlock) {
        put(LOT_BLOCK, lotBlock);
    }

    public String getLotBlock() {
        String sTmp = (String)get(LOT_BLOCK);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public void setLotCircuitNum(String lotCircuitNum) {
        put(LOT_CIRCUIT_NUM, lotCircuitNum);
    }

    public long getLotCircuitNum() {
        Double sTmp = (Double)get(LOT_CIRCUIT_NUM);
        if (sTmp != null)
            return sTmp.longValue();
        return 0;
    }

    public void setLastUpdateDatetime(String lastUpdateDatetime) {
        put(LAST_UPDATE_DATETIME, lastUpdateDatetime);
    }

    public Date getLastUpdateDatetime() {
        Date sTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public String getLastUpdateDatetimeString() {
        Date d = getLastUpdateDatetime();
        String sRet = 
            d == null ? Constants.CAD_VACIO : Constants.DATE_FORMAT.format(d);
        return sRet.toUpperCase();
    }


    public void setClnCurp(String clnCurp) {
        put(CLN_CURP, clnCurp);
    }

    public String getClnCurp() {
        String sTmp = (String)get(CLN_CURP);
        if (sTmp != null)
            return sTmp;
        return null;
    }


    public void setCreatedDatetime(String createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
    }

    public Date getCreatedDatetime() {
        Date sTmp = (Date)get(CREATED_DATETIME);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public String getCreatedDatetimeString() {
        Date d = getCreatedDatetime();
        String sRet = 
            d == null ? Constants.CAD_VACIO : Constants.DATE_FORMAT.format(d);
        return sRet.toUpperCase();
    }

    public void setBdReferenceNum(String bdReferenceNum) {
        put(BD_REFERENCE_NUM, bdReferenceNum);
    }

    public String getBdReferenceNum() {
        String sTmp = (String)get(BD_REFERENCE_NUM);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public void setAccStatus(String accStatus) {
        put(ACC_STATUS, accStatus);
    }

    public String getAccStatus() {
        String sTmp = (String)get(ACC_STATUS);
        if (sTmp != null)
            return sTmp;
        return null;
    }

    public void setProBalanceApplied(double proBalanceApplied) {
        put(PRO_BALANCE_APPLIED, new Double(proBalanceApplied));
    }

    public double getProBalanceApplied() {
        Double dTmp = (Double)get(PRO_BALANCE_APPLIED);
        if (dTmp != null)
            return (((double)Math.round(dTmp.doubleValue() * 100)) / 100);
        return 0L;
    }

    public void setTotalFinal(double totalFinal) {
        put(TOTAL_FINAL, new Double(totalFinal));
    }

    public double getTotalFinal() {
        Double dTmp = (Double)get(TOTAL_FINAL);
        if (dTmp != null)
            return (((double)Math.round(dTmp.doubleValue() * 100)) / 100);
        return 0L;
    }

    public void setSaldoAfavor(double saldoAfavor) {
        put(SALDO_A_FAVOR, new Double(saldoAfavor));
    }

    public double getSaldoAfavor() {
        Double dTmp = (Double)get(SALDO_A_FAVOR);
        if (dTmp != null)
            return (((double)Math.round(dTmp.doubleValue() * 100)) / 100);
        return 0L;
    }
    
    public void setClnName(String clnName) {
        put(CLN_NAME, clnName);
    }

    public String getClnName() {
        return (String)get(CLN_NAME);
    }
    
    public void setClnLname1(String clnLname1) {
        put(CLN_LNAME_1, clnLname1);
    }

    public String getClnLname1() {
        return (String)get(CLN_LNAME_1);
    }
    public void setClnLname2(String clnLname2) {
        put(CLN_LNAME_2, clnLname2);
    }

    public String getClnLname2() {
        return (String)get(CLN_LNAME_2);
    }
    public void setLotStreet(String lotStreet) {
        put(LOT_STREET, lotStreet);
    }
    public String getLotStreet() {
        return (String)get(LOT_STREET);
    }
    public long getLotStreetNum() {
        Double dTmp = (Double)get(LOT_STREET_NUM);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }
    public void setLotStreetNum(long lotStreetNum) {
        put(LOT_STREET_NUM, new Double(lotStreetNum));
    }
    public void setLotZipCode(String lotZipCode) {
        put(LOT_ZIP_CODE, lotZipCode);
    }
    public String getLotZipCode() {
        return (String)get(LOT_ZIP_CODE);
    }

    public void setLotLot(String lotLot) {
        put(LOT_LOT, lotLot);
    }
    public String getLotLot() {
        return (String)get(LOT_LOT);
    }
    public double getImporte() {
        Double dTmp = (Double)get(IMPORTE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0;
    }
    public void setImporte(double importe) {
        put(IMPORTE, new Double(importe));
    }
    
    public void setMonthApply(String monthApply) {
        put(MONTH_APPLY, monthApply);
    }
    public String getMonthApply() {
        return (String)get(MONTH_APPLY);
    }
    public void setCccDate1(String columnName) {
        put(CCC_DATE, columnName);
    }

    public String getCccDate() {
        String dTmp = Constants.DATE_FORMAT_LAYOUT.format(get(CCC_DATE));
        if (dTmp != null)
            return dTmp;
        return null;
    }
}

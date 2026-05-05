package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class PaysVO extends PaysDO {
    private static final String CDSK_ID = "CDSK_ID";
    private static final String FOL_ID = "FOL_ID";
    private static final String CLN_ID = "CLN_ID";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String USUARIO_NAME = "USUARIO_NAME";
    private static final String PAYMENT_MASTER_ID = "PAYMENT_MASTER_ID";
    private static final String PAYLOC_DESCRIPTION = "PAYLOC_DESCRIPTION";
    private static final String PAYMENT_LOC_DESCRIPTION = 
        "PAYMENT_LOC_DESCRIPTION";
    private static final String CLIENTE_DIRECCION = "CLIENTE_DIRECCION";
    private static final String CLIENTE_NAME = "CLIENTE_NAME";
    private static final String RTE_ID = "RTE_ID";
    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String MONTHS_PAID = "MONTHS_PAID";
    private static final String CLN_FISCAL_ADDR = "CLN_FISCAL_ADDR";
    private static final String BANK_DESCRIPTION = "BANK_DESCRIPTION";
    private static final String CONSUMPTION = "CONSUMPTION";
    private static final String ANTICIPATED_AMOUNT = "ANTICIPATED_AMOUNT";
    private static final String CAC_ID = "CAC_ID";

    private static final String IN_LEGAL = "IN_LEGAL";
    private static final String CACT_ID = "CACT_ID";
    private static final String LDEPT_ID = "LDEPT_ID";
    private static final String COMMENTS = "COMMENTS";
    private static final String DUE_MONTHS_LEGAL = "DUE_MONTHS_LEGAL";
    private static final String TOTAL_DUE_LEGAL = "TOTAL_DUE_LEGAL";

    private static final String DIAS_GRACIA = "DIAS_GRACIA";

    private static final String TOTAL_EMPRESA = "TOTAL_EMPRESA";
    private static final String TOTAL_OUTER = "TOTAL_OUTER";
    private static final String SUBTOTAL = "SUBTOTAL";
    private static final String TOTAL = "TOTAL";
    private static final String IVA = "IVA";
    private static final String TOTAL_EMPRESA2 = "TOTAL_EMPRESA";
    private static final String TOTAL_OUTER2 = "TOTAL_OUTER2";
    private static final String SUBTOTAL2 = "SUBTOTAL";
    private static final String TOTAL2 = "TOTAL";
    private static final String IVA2 = "IVA";

    private static final String PAID_TODAY = "PAID_TODAY";
    private static final String MSJ_PERIODO_COBRO = "MSJ_PERIODO_COBRO";
    private static final String MSJ_FECHA_COBRO = "MSJ_FECHA_COBRO";
    private static final String PERIOD_BEGIN = "PERIOD_BEGIN";
    private static final String PERIOD_END = "PERIOD_END";
    private static final String LAST_DUE_PERIOD = "LAST_DUE_PERIOD";
    private static final String CURRENT_DUE_PERIOD = "CURRENT_DUE_PERIOD";
    private static final String TOTAL_AMOUNT1_LAST_PERIOD = 
        "TOTAL_AMOUNT1_LAST_PERIOD";
    private static final String TOTAL_AMOUNT1_TAX_LAST_PERIOD = 
        "TOTAL_AMOUNT1_TAX_LAST_PERIOD";
    private static final String TOTAL_AMOUNT2_LAST_PERIOD = 
        "TOTAL_AMOUNT2_LAST_PERIOD";
    private static final String TOTAL_AMOUNT2_TAX_LAST_PERIOD = 
        "TOTAL_AMOUNT2_TAX_LAST_PERIOD";
    private static final String TOTAL_AMOUNT1_CURR_PERIOD = 
        "TOTAL_AMOUNT1_CURR_PERIOD";
    private static final String TOTAL_AMOUNT1_TAX_CURR_PERIOD = 
        "TOTAL_AMOUNT1_TAX_CURR_PERIOD";
    private static final String TOTAL_AMOUNT2_CURR_PERIOD = 
        "TOTAL_AMOUNT2_CURR_PERIOD";
    private static final String TOTAL_AMOUNT2_TAX_CURR_PERIOD = 
        "TOTAL_AMOUNT2_TAX_CURR_PERIOD";
    private static final String SUBTOTAL_FOLIO = "SUBTOTAL";
    private static final String TAXES_FOLIO = "TAXES";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String MOV_APPLY_PERIOD = "MOV_APPLY_PERIOD";
    private static final String APLAZAMIENTO_VENCIDO = "APLAZAMIENTO_VENCIDO";
    private static final String PIPE_STATUS = "PIPE_STATUS";
    private static final String NUM_REFERENCIA = "NUM_REFERENCIA";
    private static final String PAYMENT_TYPE_A = "PAYMENT_TYPE_A";
    private static final String INSYS_ID = "INSYS_ID";
    private static final String TIPO = "TIPO";
    private static final String CFDI_PAYMENT_PROC_FLAG = "CFDI_PAYMENT_PROC_FLAG";
    private static final String CFDI_PRE_PAYMENT_PROC_FLAG = "CFDI_PRE_PAYMENT_PROC_FLAG";
    private static final String PAYMENT_BALANCE_TYPE = "PAYMENT_BALANCE_TYPE"; 
    private static final String MONTO = "MONTO";
    private static final String XML_NAME = "XML_NAME";
    private static final String FORMATO_FECHA = "FORMATO_FECHA";
    private static final String COMPANY_ID = "COMPANY_ID";
    private static final String PAYMENT_DET_AMOUNT_APPLIED = "PAYMENT_DET_AMOUNT_APPLIED";
    private static final String CON_ID = "CON_ID"; 
    private static final String PAYMENT_DATE_FORMAT_OUTER = "PAYMENT_DATE_FORMAT_OUTER";
    private static final String PAYMENT_TYPE_C = "PAYMENT_TYPE_C";
    private static final String PAYMENT_DET_AMOUNT_APPLIED_F = "PAYMENT_DET_AMOUNT_APPLIED_F";
    
    private static final String[] fields = 
    { CDSK_ID, CLN_ID, USUARIO_NAME, PAYMENT_MASTER_ID, PAYLOC_DESCRIPTION, FOL_ID, 
      CLIENTE_DIRECCION, CLIENTE_NAME, RTE_ID, DUE_MONTHS, CLN_FISCAL_ADDR, 
      TOTAL_EMPRESA, /*TOTAL_LIMPIEZA,*/ SUBTOTAL, TOTAL, IVA, MSJ_PERIODO_COBRO, 
      MSJ_FECHA_COBRO, PERIOD_BEGIN, PERIOD_END, LAST_DUE_PERIOD, 
      CURRENT_DUE_PERIOD, TOTAL_AMOUNT1_LAST_PERIOD, 
      TOTAL_AMOUNT1_TAX_LAST_PERIOD, TOTAL_AMOUNT2_LAST_PERIOD, 
      TOTAL_AMOUNT2_TAX_LAST_PERIOD, TOTAL_AMOUNT1_CURR_PERIOD, 
      TOTAL_AMOUNT1_TAX_CURR_PERIOD, TOTAL_AMOUNT2_CURR_PERIOD, 
      TOTAL_AMOUNT2_TAX_CURR_PERIOD, TOTAL_EMPRESA2, /*TOTAL_LIMPIEZA2,*/ SUBTOTAL2, 
      TOTAL2, IVA2, TAXES_FOLIO, SUBTOTAL, MONTHS_PAID, CONSUMPTION, 
      PAID_TODAY, IN_LEGAL, CACT_ID, LDEPT_ID, COMMENTS, ANTICIPATED_AMOUNT, 
      PAYMENT_LOC_DESCRIPTION, CAC_ID, DUE_MONTHS_LEGAL, TOTAL_DUE_LEGAL, 
      DIAS_GRACIA, CON_DESCRIPTION, MOV_APPLY_PERIOD, APLAZAMIENTO_VENCIDO, PIPE_STATUS,NUM_REFERENCIA, CCC_PERIOD, PAYMENT_TYPE_A,
      INSYS_ID, TIPO, CFDI_PAYMENT_PROC_FLAG, CFDI_PRE_PAYMENT_PROC_FLAG, PAYMENT_BALANCE_TYPE, MONTO, XML_NAME,FORMATO_FECHA,TOTAL_OUTER, TOTAL_OUTER2,
      COMPANY_ID, PAYMENT_DET_AMOUNT_APPLIED, CON_ID, PAYMENT_DATE_FORMAT_OUTER, PAYMENT_TYPE_C, PAYMENT_DET_AMOUNT_APPLIED_F};

    public PaysVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PaysVO());
    }


    public long getCdskId() {
        Double lTmp = (Double)get(CDSK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCdskId(long cdskId) {
        put(CDSK_ID, new Double(cdskId));
    }

    public long getFolId() {
        Double lTmp = (Double)get(FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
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

    public String getUsuarioName() {
        return (String)get(USUARIO_NAME);
    }
    
    public String getPeriod() {
        return (String)get(CCC_PERIOD);
    }
    
    public void setPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
    }

    public void setUsuarioName(String usuarioName) {
        put(USUARIO_NAME, usuarioName);
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }
    
    public long getPaymentMasterId() {
        Double lTmp = (Double)get(PAYMENT_MASTER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentMasterId(long paymentMasterId) {
        put(PAYMENT_MASTER_ID, new Double(paymentMasterId));
    }

    public void setPaylocDescription(String paylocDescription) {
        put(PAYLOC_DESCRIPTION, paylocDescription);
    }

    public String getPaylocDescription() {
        return (String)get(PAYLOC_DESCRIPTION);
    }

    public void setPaymentLocDescription(String paymentLocDescription) {
        put(PAYMENT_LOC_DESCRIPTION, paymentLocDescription);
    }

    public String getPaymentLocDescription() {
        return (String)get(PAYMENT_LOC_DESCRIPTION);
    }

    public String getClnFiscalAddr() {
        return (String)get(CLN_FISCAL_ADDR);
    }

    public void setClnFiscalAddr(String clnFiscalAddr) {
        put(CLN_FISCAL_ADDR, clnFiscalAddr);
    }

    public void setBankDescription(String bankDescription) {
        put(BANK_DESCRIPTION, bankDescription);
    }

    public String getBankDescription() {
        return (String)get(BANK_DESCRIPTION);
    }

    public String getClienteDireccion() {
        return (String)get(CLIENTE_DIRECCION);
    }

    public void setClienteDireccion(String clienteDireccion) {
        put(CLIENTE_DIRECCION, clienteDireccion);
    }

    public String getClienteName() {
        return (String)get(CLIENTE_NAME);
    }

    public void setClienteName(String clienteName) {
        put(CLIENTE_NAME, clienteName);
    }

    public String getPayDateString() {
        Date d = getPayDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getPayDateMonthString() {
        Date d = getPayDate();
        String sRet = 
            d == null ? Constants.CAD_VACIO : Constants.MONTH_DATE_FORMAT.format(d);
        return sRet.toUpperCase();
    }

    public long getDueMonths() {
        Double lTmp = (Double)get(DUE_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMonthsPaid(long monthsPaid) {
        put(MONTHS_PAID, new Double(monthsPaid));
    }

    public long getMonthsPaid() {
        Double dTmp = (Double)get(MONTHS_PAID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setDueMonths(long dueMonths) {
        put(DUE_MONTHS, new Double(dueMonths));
    }

    public void setTotalEmpresa(double totalEmpresa) {
        put(TOTAL_EMPRESA, new Double(totalEmpresa));
    }

    public double getTotalEmpresa() {
        Double dTmp = (Double)get(TOTAL_EMPRESA);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }
    
    public void setTotalOuter(double totalLimpieza) {
        put(TOTAL_OUTER, new Double(totalLimpieza));
    }

    public double getTotalOuter() {
        Double dTmp = (Double)get(TOTAL_OUTER);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setIva(double iva) {
        put(IVA, new Double(iva));
    }

    public double getIva() {
        Double dTmp = (Double)get(IVA);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setSubtotal(double subtotal) {
        put(SUBTOTAL, new Double(subtotal));
    }

    public double getSubtotal() {
        Double dTmp = (Double)get(SUBTOTAL);
        if (dTmp != null)
            return dTmp.doubleValue();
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

    public void setTotalEmpresa2(double totalEmpresa2) {
        put(TOTAL_EMPRESA2, new Double(totalEmpresa2));
    }

    public double getTotalEmpresa2() {
        Double dTmp = (Double)get(TOTAL_EMPRESA2);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }
    
    public void setTotalOuter2(double totalOuter2) {
        put(TOTAL_OUTER2, new Double(totalOuter2));
    }

    public double getTotalOuter2() {
        Double dTmp = (Double)get(TOTAL_OUTER2);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setIva2(double iva2) {
        put(IVA2, new Double(iva2));
    }

    public double getIva2() {
        Double dTmp = (Double)get(IVA2);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setSubtotal2(double subtotal2) {
        put(SUBTOTAL2, new Double(subtotal2));
    }

    public double getSubtotal2() {
        Double dTmp = (Double)get(SUBTOTAL2);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotal2(double total2) {
        put(TOTAL2, new Double(total2));
    }

    public double getTotal2() {
        Double dTmp = (Double)get(TOTAL2);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public String getMsjFechaCobro() {
        return (String)get(MSJ_FECHA_COBRO);
    }

    public void setMsjFechaCobro(String msjFechaCobro) {
        put(MSJ_FECHA_COBRO, msjFechaCobro);
    }

    public String getMsjPeriodoCobro() {
        return (String)get(MSJ_PERIODO_COBRO);
    }

    public void setMsjPeriodoCobro(String msjPeriodoCobro) {
        put(MSJ_PERIODO_COBRO, msjPeriodoCobro);
    }

    public String getLastDuePeriod() {
        return (String)get(LAST_DUE_PERIOD);
    }

    public void setLastDuePeriod(String lastDuePeriod) {
        put(LAST_DUE_PERIOD, lastDuePeriod);
    }

    public String getCurrentDuePeriod() {
        return (String)get(CURRENT_DUE_PERIOD);
    }

    public void setCurrentDuePeriod(String currentDuePeriod) {
        put(CURRENT_DUE_PERIOD, currentDuePeriod);
    }

    public void setTotalAmount1LastPeriod(double totalAmount1LastPeriod) {
        put(TOTAL_AMOUNT1_LAST_PERIOD, new Double(totalAmount1LastPeriod));
    }

    public double getTotalAmount1LastPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT1_LAST_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalAmount1TaxLastPeriod(double totalAmount1TaxLastPeriod) {
        put(TOTAL_AMOUNT1_TAX_LAST_PERIOD, 
            new Double(totalAmount1TaxLastPeriod));
    }

    public double getTotalAmount1TaxLastPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT1_TAX_LAST_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalAmount2LastPeriod(double totalAmount2LastPeriod) {
        put(TOTAL_AMOUNT2_LAST_PERIOD, new Double(totalAmount2LastPeriod));
    }

    public double getTotalAmount2LastPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT2_LAST_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalAmount2TaxLastPeriod(double totalAmount2TaxLastPeriod) {
        put(TOTAL_AMOUNT2_TAX_LAST_PERIOD, 
            new Double(totalAmount2TaxLastPeriod));
    }

    public double getTotalAmount2TaxLastPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT2_TAX_LAST_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }


    public void setTotalAmount1CurrPeriod(double totalAmount1CurrPeriod) {
        put(TOTAL_AMOUNT1_CURR_PERIOD, new Double(totalAmount1CurrPeriod));
    }

    public double getTotalAmount1CurrPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT1_CURR_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalAmount1TaxCurrPeriod(double totalAmount1TaxCurrPeriod) {
        put(TOTAL_AMOUNT1_TAX_CURR_PERIOD, 
            new Double(totalAmount1TaxCurrPeriod));
    }

    public double getTotalAmount1TaxCurrPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT1_TAX_CURR_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalAmount2CurrPeriod(double totalAmount2CurrPeriod) {
        put(TOTAL_AMOUNT2_CURR_PERIOD, new Double(totalAmount2CurrPeriod));
    }

    public double getTotalAmount2CurrPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT2_CURR_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalAmount2TaxCurrPeriod(double totalAmount2TaxCurrPeriod) {
        put(TOTAL_AMOUNT2_TAX_CURR_PERIOD, 
            new Double(totalAmount2TaxCurrPeriod));
    }

    public double getTotalAmount2TaxCurrPeriod() {
        Double dTmp = (Double)get(TOTAL_AMOUNT2_TAX_CURR_PERIOD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setSubtotalFolio(double subtotalFolio) {
        put(SUBTOTAL_FOLIO, new Double(subtotalFolio));
    }

    public double getSubtotalFolio() {
        Double dTmp = (Double)get(SUBTOTAL_FOLIO);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTaxesFolio(double taxesFolio) {
        put(TAXES_FOLIO, new Double(taxesFolio));
    }

    public double getTaxesFolio() {
        Double dTmp = (Double)get(TAXES_FOLIO);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public double getConsumption() {
        Double dTmp = (Double)get(CONSUMPTION);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setConsumption(double consumption) {
        put(CONSUMPTION, new Double(consumption));
    }

    public void setAnticipatedAmount(double anticipatedAmount) {
        put(ANTICIPATED_AMOUNT, new Double(anticipatedAmount));
    }

    public double getAnticipatedAmount() {
        Double dTmp = (Double)get(ANTICIPATED_AMOUNT);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setPaidToday(String paidToday) {
        put(PAID_TODAY, paidToday);
    }

    public String getPaidToday() {
        return (String)get(PAID_TODAY);
    }

    public void setPeriodBegin(Date periodBegin) {
        put(PERIOD_BEGIN, periodBegin);
    }

    public Date getPeriodBegin() {
        Date lTmp = (Date)get(PERIOD_BEGIN);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setPeriodEnd(Date periodEnd) {
        put(PERIOD_END, periodEnd);
    }

    public Date getPeriodEnd() {
        Date lTmp = (Date)get(PERIOD_END);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getPeriodBeginString() {
        Date d = getPeriodBegin();
        return d == null ? Constants.CAD_VACIO : 
               Constants.PERIOD_DATE_FORMAT.format(d);
    }

    public String getPeriodEndString() {
        Date d = getPeriodEnd();
        return d == null ? Constants.CAD_VACIO : 
               Constants.PERIOD_DATE_FORMAT.format(d);
    }

    public String getInLegal() {
        return (String)get(IN_LEGAL);
    }

    public void setInLegal(String inLegal) {
        put(IN_LEGAL, inLegal);
    }

    public long getCactId() {
        Double lTmp = (Double)get(CACT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCactId(long cactId) {
        put(CACT_ID, new Double(cactId));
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

    public long getLdeptId() {
        Double lTmp = (Double)get(LDEPT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLdeptId(long ldeptId) {
        put(LDEPT_ID, new Double(ldeptId));
    }

    public String getComments() {
        return (String)get(COMMENTS);
    }

    public void setComments(String comments) {
        put(COMMENTS, comments);
    }

    public void setDueMonthsLegal(long dueMonthsLegal) {
        put(DUE_MONTHS_LEGAL, new Double(dueMonthsLegal));
    }

    public long getDueMonthsLegal() {
        Double dTmp = (Double)get(DUE_MONTHS_LEGAL);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setTotalDueLegal(double totalDueLegal) {
        put(TOTAL_DUE_LEGAL, new Double(totalDueLegal));
    }

    public double getTotalDueLegal() {
        Double dTmp = (Double)get(TOTAL_DUE_LEGAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setDiasGracia(long diasGracia) {
        put(DIAS_GRACIA, new Double(diasGracia));
    }

    public long getDiasGracia() {
        Double dTmp = (Double)get(DIAS_GRACIA);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public String getMovApplyPeriod() {
        return (String)get(MOV_APPLY_PERIOD);
    }

    public void setMovApplyPeriod(String movApplyPeriod) {
        put(MOV_APPLY_PERIOD, movApplyPeriod);
    }
    
    public String getAplazamientoVencido() {
        return (String)get(APLAZAMIENTO_VENCIDO);
    }

    public void setAplazamientoVencido(String aplazamientoVencido) {
        put(APLAZAMIENTO_VENCIDO, aplazamientoVencido);
    }
    
    public long getPipeStatus() {
        Double lTmp = (Double)get(PIPE_STATUS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPipeStatus(long pipeStatus) {
        put(PIPE_STATUS, new Double(pipeStatus));
    }
    public double getAdeudo() {
        /*return getTotalAmount1CurrPeriod() + getTotalAmount1TaxCurrPeriod() +
                                  getTotalAmount2CurrPeriod() + getTotalAmount2TaxCurrPeriod();*/
        return getTotalAmount1LastPeriod() + getTotalAmount1TaxLastPeriod();
    }
    
    public void setNumReferencia(String numReferencia) {
        put(NUM_REFERENCIA, numReferencia);
    }

    public String getNumReferencia() {
        return (String)get(NUM_REFERENCIA);
    }
   
    
    public String getPaymentTypeA() {
        return (String)get(PAYMENT_TYPE_A);
    }

    public void setPaymentTypeA(String paymentType) {
        put(PAYMENT_TYPE_A, paymentType);
    }
    
    public long getInsysId() {
        Double lTmp = (Double)get(INSYS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setInsysId(long insysId) {
        put(INSYS_ID, new Double(insysId));
    }
    
    public String getTipo() {
        return (String)get(TIPO);
    }

    public void setTipo(String tipo) {
        put(TIPO, tipo);
    }
    
    public long getCfdiPaymentProcFlag() {
        Double lTmp = (Double)get(CFDI_PAYMENT_PROC_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCfdiPaymentProcFlag(long cfdiPaymentProcFlag) {
        put(CFDI_PAYMENT_PROC_FLAG, new Double(cfdiPaymentProcFlag));
    }
    
    public long getCfdiPrePaymentProcFlag() {
        Double lTmp = (Double)get(CFDI_PRE_PAYMENT_PROC_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCfdiPrePaymentProcFlag(long cfdiPrePaymentProcFlag) {
        put(CFDI_PRE_PAYMENT_PROC_FLAG, new Double(cfdiPrePaymentProcFlag));
    }
    
    public String getPaymentBalanceType() {
        return (String)get(PAYMENT_BALANCE_TYPE);
    }

    public void setPaymentBalanceType(String paymentBalanceType) {
        put(PAYMENT_BALANCE_TYPE, paymentBalanceType);
    }
    
    public double getMonto() {
        Double dTmp = (Double)get(MONTO);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setMonto(double monto) {
        put(MONTO, new Double(monto));
    } 
    
    public String getXmlName() {
        return (String)get(XML_NAME);
    }

    public void setXmlName(String xmlName) {
        put(XML_NAME, xmlName);
    } 
    
    public String getCompanyId() {
        return (String)get(COMPANY_ID);
    }

    public void setCompanyId(String companyId) {
        put(COMPANY_ID, companyId);
    }
    
    public void setPaymentDetAmountApplied(double paymentAmountApplied) {
        put(PAYMENT_DET_AMOUNT_APPLIED, new Double(paymentAmountApplied));
    }

    public double getPaymentDetAmountApplied() {
        Double dTmp = (Double)get(PAYMENT_DET_AMOUNT_APPLIED);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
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
    
    public String getPaymentDateFormatOuter() {
        return (String)get(PAYMENT_DATE_FORMAT_OUTER);
    }

    public void setPaymentDateFormatOuter(String companyId) {
        put(PAYMENT_DATE_FORMAT_OUTER, companyId);
    } 
    
    public String getPaymentDetAmountAppliedF() {
        return (String)get(PAYMENT_DET_AMOUNT_APPLIED_F);
    }

    public void setPaymentDetAmountAppliedF(String paymentDetAmountAppliedF) {
        put(PAYMENT_DET_AMOUNT_APPLIED_F, paymentDetAmountAppliedF);
    }
    
    public String getPaymentTypeC() {
        return (String)get(PAYMENT_TYPE_C);
    }

    public void setPaymentTypeC(String paymentType) {
        put(PAYMENT_TYPE_C, paymentType);
    }
    
    public String getFormatoFecha() {
        return (String)get(FORMATO_FECHA);
    }

    public void setFormatoFecha(String formatoFecha) {
        put(FORMATO_FECHA, formatoFecha);
    }
}

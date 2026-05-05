package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class MovementsVO extends MovementsDO {

    private static final String NUEVO_MOVS_ID = "NUEVO_MOVS_ID";
    private static final String NUEVO_MOV_AMOUNT_PAID = 
        "NUEVO_MOV_AMOUNT_PAID";
    private static final String CCC_PERIOD_NXT = "CCC_PERIOD_NXT";
    private static final String CARGO_REDONDEO = "CARGO_REDONDEO";
    private static final String MINIMUM_PRICE = "MINIMUM_PRICE";

    private static final String CONG_DESCRIPTION = "CONG_DESCRIPTION";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String MOVS_DESCRIPTION = "MOVS_DESCRIPTION";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String PARCIALIDAD_PENDIENTE = 
        "PARCIALIDAD_PENDIENTE";
    private static final String FEA_DOWNPAYMENT = "FHD_DOWNPAYMENT";
    private static final String FEA_TOTAL_AMOUNT = "FHD_TOTAL_AMOUNT";
    private static final String FEA_SUBTOTAL = "FEA_SUBTOTAL";

    private static final String FEA_ID = "FEA_ID";
    private static final String FXC_DESCRIPTION = "FXC_DESCRIPTION";
    private static final String FXC_PRICE = "FXC_PRICE";
    private static final String FXC_AMOUNT = "FXC_AMOUNT";
    private static final String FXC_CANTIDAD = "FXC_CANTIDAD";
    private static final String USUARIO_NAME = "USUARIO_NAME";
    private static final String ACC_ID = "ACC_ID";
    private static final String TOTAL = "TOTAL";
    private static final String INVOICE_PERIOD = "INVOICE_PERIOD";
    private static final String TAXES = "TAXES";
    private static final String PAYMENT_DET_DATE = "PAYMENT_DET_DATE";
    private static final String NUM_REFERENCIA = "NUM_REFERENCIA";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    //private static final String CON_ID = "CON_ID";

    private static final String TIPO_SALDO = "TIPO_SALDO";
    private static final String MOV_FACTURADO = "MOV_FACTURADO";
    private static final String INVOICE_ID_ACTUAL = "INVOICE_ID_ACTUAL";
    private static final String CONG_SYSTEM = "CONG_SYSTEM";
    private static final String CLNRFC = "CLNRFC";
    private static final String CFDIREGIMEN = "CFDIREGIMEN";


    private static final String[] fields = 
    /*CON_ID*/ { NUEVO_MOVS_ID, NUEVO_MOV_AMOUNT_PAID, CCC_PERIOD_NXT, 
                 CARGO_REDONDEO, MOVS_DESCRIPTION, CONG_DESCRIPTION, 
                 CON_DESCRIPTION, MINIMUM_PRICE, CCC_PERIOD, 
                 PARCIALIDAD_PENDIENTE, FEA_DOWNPAYMENT, FEA_TOTAL_AMOUNT, 
                 FEA_SUBTOTAL, FEA_ID, FXC_DESCRIPTION, FXC_PRICE, FXC_AMOUNT, 
                 FXC_CANTIDAD, USUARIO_NAME, ACC_ID, TOTAL, INVOICE_PERIOD,TAXES,
                 PAYMENT_DET_DATE,NUM_REFERENCIA, SUB_ID, SEC_ID, TIPO_SALDO, MOV_FACTURADO, INVOICE_ID_ACTUAL, 
                 CONG_SYSTEM, CLNRFC, CFDIREGIMEN };

    private long rteId;
    private double totalImpuestos;
    protected HashMap linkDetalleFacturacion;
    private long isInterest;

    public MovementsVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new MovementsVO());
    }

    public void setNuevoMovsId(long movsId) {
        put(NUEVO_MOVS_ID, new Double(movsId));
    }

    public long getNuevoMovsId() {
        Double lTmp = (Double)get(NUEVO_MOVS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    /* public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }*/

    public void setNuevoMovAmountPaid(double movAmountPaid) {
        put(NUEVO_MOV_AMOUNT_PAID, new Double(movAmountPaid));
    }

    public double getNuevoMovAmountPaid() {
        Double lTmp = (Double)get(NUEVO_MOV_AMOUNT_PAID);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setNextPeriod(String nextPeriod) {
        put(CCC_PERIOD_NXT, nextPeriod);
    }

    public String getNextPeriod() {
        return (String)get(CCC_PERIOD_NXT);
    }

    public void setInvoicePeriod(String invoicePeriod) {
        put(INVOICE_PERIOD, invoicePeriod);
    }

    public String getInvoicePeriod() {
        return (String)get(INVOICE_PERIOD);
    }

    public double getCargoRedondeo() {
        Double lTmp = (Double)get(CARGO_REDONDEO);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCargoRedondeo(double movAmountPaid) {
        put(CARGO_REDONDEO, new Double(movAmountPaid));
    }

    public void setRteId(long rteId) {
        this.rteId = rteId;
    }

    public long getRteId() {
        return rteId;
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

    public String getMovsDescription() {
        return (String)get(MOVS_DESCRIPTION);
    }

    public void setMovsDescription(String movsDescription) {
        put(MOVS_DESCRIPTION, movsDescription);
    }

    public String getCccPeriod() {
        return (String)get(CCC_PERIOD);
    }

    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
        setLinkDetalleFacturacion();
    }

    public String getCreatedDataTimeString() {
        String sRet = "";
        if (getCreatedDateTime() != null)
            sRet = Constants.DATE_FORMAT.format(getCreatedDateTime());
        return sRet;
    }
    
    public String getCreatedDateTimeString() {
        Date d = getCreatedDateTime();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public double getMinimumPrice() {
        Double dTmp = (Double)get(MINIMUM_PRICE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setMinimumPrice(double minimumPrice) {
        put(MINIMUM_PRICE, new Double(minimumPrice));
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

    public double getDownPayment() {
        Double dTmp = (Double)get(FEA_DOWNPAYMENT);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setDownPayment(double downPayment) {
        put(FEA_DOWNPAYMENT, new Double(downPayment));
    }

    public double getFeaTotalAmount() {
        Double lTmp = (Double)get(FEA_TOTAL_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setFeaTotalAmount(double feaTotalAmount) {
        put(FEA_TOTAL_AMOUNT, new Double(feaTotalAmount));
    }

    public double getFeaSubtotal() {
        Double lTmp = (Double)get(FEA_SUBTOTAL);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setFeaSubtotal(double feaSubtotal) {
        put(FEA_SUBTOTAL, new Double(feaSubtotal));
    }

    public void setFeaId(long feaId) {
        put(FEA_ID, new Double(feaId));
    }

    public long getFeaId() {
        Double lTmp = (Double)get(FEA_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public void setFxcDescription(String fxcDescription) {
        put(FXC_DESCRIPTION, fxcDescription);
    }

    public String getFxcDescription() {
        return (String)get(FXC_DESCRIPTION);
    }

    public double getFxcPrice() {
        Double lTmp = (Double)get(FXC_PRICE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setFxcPrice(double fxcPrice) {
        put(FXC_PRICE, new Double(fxcPrice));
    }

    public double getFxcAmount() {
        Double lTmp = (Double)get(FXC_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setFxcAmount(double fxcAmount) {
        put(FXC_AMOUNT, new Double(fxcAmount));
    }

    public long getFxcCantidad() {
        Double lTmp = (Double)get(FXC_CANTIDAD);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFxcCantidad(double fxcCantidad) {
        put(FXC_CANTIDAD, new Double(fxcCantidad));
    }


    public void setUsuarioName(String usuarioName) {
        put(USUARIO_NAME, usuarioName);
    }

    public String getUsuarioName() {
        return (String)get(USUARIO_NAME);
    }

    public String getMovDateString() {
        Date d = getMovDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setTotalImpuestos(double totalImpuestos) {
        this.totalImpuestos = totalImpuestos;
    }

    public double getTotalImpuestos() {
        return totalImpuestos;
    }

    protected void setLinkDetalleFacturacion(HashMap linkdetalleFacturacion) {
        setAccId(Long.parseLong((String)linkdetalleFacturacion.get(ACC_ID)));
        setCccPeriod((String)(linkdetalleFacturacion.get(CCC_PERIOD)));
        setLinkDetalleFacturacion();
    }

    protected void setLinkDetalleFacturacion() {
        linkDetalleFacturacion = new HashMap();
        linkDetalleFacturacion.put(ACC_ID, new Long(getAccId()));
        linkDetalleFacturacion.put(CCC_PERIOD, new String(getCccPeriod()));
    }

    public HashMap getLinkDetalleFacturacion() {
        return linkDetalleFacturacion;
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
    
    public double getTaxes() {
        Double lTmp = (Double)get(TAXES);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    
    public void setTaxes(double taxes) {
        put(TAXES, new Double(taxes));
    }
    
    public void setPaymentDetDate(Date paymentDetDate) {
        put(PAYMENT_DET_DATE, paymentDetDate);
    }

    public Date getPaymentDetDate() {
        Date lTmp = (Date)get(PAYMENT_DET_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public String getPaymentDetDateString() {
        Date d = getPaymentDetDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
    
    public void setIsInterest(long isInterest) {
        this.isInterest = isInterest;
    }

    public long getIsInterest() {
        return isInterest;
    }
    public void setNumReferencia(String numReferencia) {
        put(NUM_REFERENCIA, numReferencia);
    }

    public String getNumReferencia() {
        return (String)get(NUM_REFERENCIA);
    }
    
    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }
    
    public long getInvoiceIdActual() {
        Double lTmp = (Double)get(INVOICE_ID_ACTUAL);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
}

    public void setInvoiceIdActual(long invoiceIdActual) {
        put(INVOICE_ID_ACTUAL, new Double(invoiceIdActual));
    }
    
    public void setTipoSaldo(String tipoSaldo) {
        put(TIPO_SALDO, tipoSaldo);
    }

    public String getTipoSaldo() {
        return (String)get(TIPO_SALDO);
    }
    
    public void setMovFacturado(String movFacturado) {
        put(MOV_FACTURADO, movFacturado);
    }

    public String getMovFacturado() {
        return (String)get(MOV_FACTURADO);
    } 
    
    public long getCongSystem() {
        Double lTmp = (Double)get(CONG_SYSTEM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCongSystem(long congSyste) {
        put(CONG_SYSTEM, new Double(congSyste));
    }
    
    public void setClnRfc(long clnRfc) {
     put(CLNRFC, new Double(clnRfc));
 	}

	public long getClnRfc() {
	     Double lTmp = (Double)get(CLNRFC);
	     if (lTmp != null)
	         return lTmp.longValue();
	     return 0L;
	}
 
 
    public void setCfdiRegimen(long cfdiRegimen) {
        put(CFDIREGIMEN, new Double(cfdiRegimen));
    }

    public long getCfdiRegimen() {
        Double lTmp = (Double)get(CFDIREGIMEN);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}
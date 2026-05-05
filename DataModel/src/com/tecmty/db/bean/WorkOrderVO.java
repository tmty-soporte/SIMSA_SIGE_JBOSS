package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class WorkOrderVO extends WorkOrderDO {
        
    private static final String LOCALIZACION = "LOCALIZACION";
    private static final String TITULAR = "TITULAR";
    private static final String DIRECCION = "DIRECCION";
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String RZN_ID = "RZN_ID";
    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String TOTAL_ENERGY = "TOTAL_ENERGY";
    private static final String PAYLOC_ID = "PAYLOC_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String LOT_BLOCK = "LOT_BLOCK";
    private static final String LOT_LOT = "LOT_LOT";
    private static final String LOT_FRACTION = "LOT_FRACTION";
    private static final String MET_ID = "MET_ID";
    private static final String MBR_ID = "MBR_ID";
    private static final String ACC_DIAMETER_ID = "ACC_DIAMETER_ID";
    private static final String MTYP_ID = "MTYP_ID";
    private static final String RTE_ID = "RTE_ID";
    private static final String IND_ID = "IND_ID";
    private static final String ACC_ID_DELIVERY_ADDRESS = "ACC_ID_DELIVERY_ADDRESS";
    private static final String TOTAL_DUE = "TOTAL_DUE";
    private static final String PAYMENT_FREQ_ID = "PAYMENT_FREQ_ID";
    private static final String CAC_ID = "CAC_ID";
    private static final String ANM_ID = "ANM_ID";
    private static final String DEV_DESCRIPTION = "DEV_DESCRIPTION";
    private static final String DMT_DESCRIPTION = "DMT_DESCRIPTION";
    private static final String MBR_DESCRIPTION = "MBR_DESCRIPTION";
    private static final String TIPO_ORDEN="TIPO_ORDEN";
    private static final String CACT_ID="CACT_ID";
    private static final String RAZON="RAZON";
    
    
    private static final String[] fields = 
    { LOCALIZACION, TITULAR, DIRECCION, RTE_DESCRIPTION, RZN_ID, DUE_MONTHS, TOTAL_ENERGY, PAYLOC_ID, SUB_ID, SEC_ID, LOT_BLOCK, LOT_LOT,
      LOT_FRACTION, MET_ID, MBR_ID, ACC_DIAMETER_ID, MTYP_ID, RTE_ID, IND_ID, ACC_ID_DELIVERY_ADDRESS, TOTAL_DUE, PAYMENT_FREQ_ID, 
      CAC_ID, ANM_ID, DEV_DESCRIPTION, DMT_DESCRIPTION, MBR_DESCRIPTION,TIPO_ORDEN, CACT_ID, RAZON
    };

    private long coloniaFinal;
    private long mesesAdeudoFinal;
    private double consumoFinal;
    private double importeFinal;
    private long cuentaFinal;
    private long norFinal; //WO_ID
    private Date fechaImpFinal; //PRINTING_DATE
    private Date fechaRealizacionFinal; //REALIZATION DATE
    private Date fechaCreacionFinal;//CREATED_DATE
    

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new WorkOrderVO());
    }

    public void setLocalizacion(String localizacion) {
        put(LOCALIZACION, localizacion);
    }

    public String getLocalizacion() {
        return (String)get(LOCALIZACION);
    }
    
    public void setDireccion(String direccion) {
        put(DIRECCION, direccion);
    }

    public String getDireccion() {
        return (String)get(DIRECCION);
    }

    public void setTitular(String titular) {
        put(TITULAR, titular);
    }

    public String getTitular() {
        return (String)get(TITULAR);
    }

    public void setRteDescription(String rteDescription) {
        put(RTE_DESCRIPTION, rteDescription);
    }

    public String getRteDescription() {
        return (String)get(RTE_DESCRIPTION);
    }
    
    public long getRznId() {
        Double lTmp = (Double)get(RZN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRznId(long rznId) {
        put(RZN_ID, new Double(rznId));
    }
    
    public long getDueMonths() {
        Double lTmp = (Double)get(DUE_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setDueMonths(long val) {
        put(DUE_MONTHS, new Double(val));
    }

    public double getTotalEnergy() {
        Double dTmp = (Double)get(TOTAL_ENERGY);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalEnergy(double totalEnergy) {
        put(TOTAL_ENERGY, new Double(totalEnergy));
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

    public void setSecId(long subRouteId) {
        put(SEC_ID, new Double(subRouteId));
    }

    public void setLotBlock(String lotBlock) {
        put(LOT_BLOCK, lotBlock);
    }

    public String getLotBlock() {
        return (String)get(LOT_BLOCK);
    }

    public void setLotLot(String lotLot) {
        put(LOT_LOT, lotLot);
    }

    public String getLotLot() {
        return (String)get(LOT_LOT);
    }

    public void setLotFraction(String lotFraction) {
        put(LOT_FRACTION, lotFraction);
    }

    public String getLotFraction() {
        return (String)get(LOT_FRACTION);
    }

    public String getMetId() {
        return (String)get(MET_ID);
    }

    public void setMetId(String metId) {
        put(MET_ID, metId);
    }

    public long getMbrId() {
        Double dTmp = (Double)get(MBR_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return -1;
    }

    public void setMbrId(long accId) {
        put(MBR_ID, new Double(accId));
    }

    public long getAccDiameter() {
        Double lTmp = (Double)get(ACC_DIAMETER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setAccDiameter(long dmtId) {
        put(ACC_DIAMETER_ID, new Double(dmtId));
    }

    public long getMtypId() {
        Double lTmp = (Double)get(MTYP_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMtypId(long mtypId) {
        put(MTYP_ID, new Double(mtypId));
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

    public long getIndId() {
        Double lTmp = (Double)get(IND_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setIndId(long indId) {
        put(IND_ID, new Double(indId));
    }

    public long getAccIdDeliveryAddress() {
        Double dTmp = (Double)get(ACC_ID_DELIVERY_ADDRESS);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccIdDeliveryAddress(long accIdDeliveryAddress) {
        put(ACC_ID_DELIVERY_ADDRESS, new Double(accIdDeliveryAddress));
    }

    public void setImporte(double importe) {
        put(TOTAL_DUE, new Double(importe));
    }

    public double getImporte() {
        Double lTmp = (Double)get(TOTAL_DUE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setImporteFinal(double importeFinal) {
        this.importeFinal = importeFinal;
    }

    public double getImporteFinal() {
        return importeFinal;
    }

    public void setPaymentFreqId(long paymentFreqId) {
        put(PAYMENT_FREQ_ID, new Double(paymentFreqId));
    }

    public long getPaymentFreqId() {
        Double lTmp = (Double)get(PAYMENT_FREQ_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getCacId() {
        Double lTmp = (Double)get(CAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setCacId(long cacId) {
        put(CAC_ID, new Double(cacId));
    }

    public void setAnmId(long anmId) {
        put(ANM_ID, new Double(anmId));
    }

    public long getAnmId() {
        Double dTmp = (Double)get(ANM_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return -1;
    }

    public void setColoniaFinal(long coloniaFinal) {
        this.coloniaFinal = coloniaFinal;
    }

    public long getColoniaFinal() {
        return coloniaFinal;
    }

    public void setMesesAdeudoFinal(long mesesAdeudoFinal) {
        this.mesesAdeudoFinal = mesesAdeudoFinal;
    }

    public long getMesesAdeudoFinal() {
        return mesesAdeudoFinal;
    }

    public void setConsumoFinal(double consumoFinal) {
        this.consumoFinal = consumoFinal;
    }

    public double getConsumoFinal() {
        return consumoFinal;
    }

    public void setCuentaFinal(long cuentaFinal) {
        this.cuentaFinal = cuentaFinal;
    }

    public long getCuentaFinal() {
        return cuentaFinal;
    }

    public String getWoDateString() {
        String sTmp = "";
        if (getWoDate() != null)
            sTmp = Constants.DATE_FORMAT.format(getWoDate());
        return sTmp;
    }    

    public String getCaptureDateString() {
        String sTmp = "";
        if (getCaptureDate() != null)
            sTmp = Constants.DATE_FORMAT.format(getCaptureDate());
        return sTmp;
    }  

    public String getPrintingDateString() {
        String sTmp = "";
        if (getPrintingDate() != null)
            sTmp = Constants.DATE_FORMAT.format(getPrintingDate());
        return sTmp;
    }

    public String getDevDescription() {
        return (String)get(DEV_DESCRIPTION);
    }

    public void setDevDescription(String devDescription) {
        put(DEV_DESCRIPTION, devDescription);
    }

    public String getDmtDescription() {
        return (String)get(DMT_DESCRIPTION);
    }

    public void setDmtDescription(String dmtDescription) {
        put(DMT_DESCRIPTION, dmtDescription);
    }
    
    public String getMbrDescription() {
        return (String)get(MBR_DESCRIPTION);
    }

    public void setMbrDescription(String mbrDescription) {
        put(MBR_DESCRIPTION, mbrDescription);
    }

    public String getRealizationDateString() {
        String sTmp = "";
        if (getRealizationDate() != null)
            sTmp = Constants.DATE_FORMAT.format(getRealizationDate());
        return sTmp;
    }
    
    public void setNorFinal(long norFinal) {
        this.norFinal = norFinal;
    }

    public long getNorFinal() {
        return norFinal;
    }
    
    public void setFechaImpFinal(Date fechaImpFinal) {
        this.fechaImpFinal = fechaImpFinal;
    }

    public Date getFechaImpFinal() {
        return fechaImpFinal;
    }
    
    public void setFechaRealizacionFinal(Date fechaRealizacionFinal) {
        this.fechaRealizacionFinal = fechaRealizacionFinal;
    }

    public Date getFechaRealizacionFinal() {
        return fechaRealizacionFinal;
    }
    
    public long getPaylocId() {
        Double lTmp = (Double)get(PAYLOC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setPaylocId(long paylocId) {
        put(PAYLOC_ID, new Double(paylocId));
    }
    
    
    public String getTipoOrden() {
        return (String)get(TIPO_ORDEN);
    }

    public void setTipoOrden(String tipOrden) {
        put(TIPO_ORDEN, tipOrden);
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
    
    public void setFechaCreacionFinal(Date fechaCreacionFinal) {
        this.fechaCreacionFinal = fechaCreacionFinal;
    }

    public Date getFechaCreacionFinal() {
        return fechaCreacionFinal;
    }
    public String getRazon() {
        return (String)get(RAZON);
    }

    public void setRazon(String razon) {
        put(RAZON, razon);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatCommercialCalendarVO extends CatCommercialCalendarDO {
    private static final String LIMITE_INFERIOR = "LIMITE_INFERIOR";
    private static final String LIMITE_SUPERIOR = "LIMITE_SUPERIOR";
    private static final String SUB_NAME = "SUB_NAME";
    private static final String SEC_NAME = "SEC_NAME";
    private static final String RETARDO = "RETARDO";
    private static final String DIAS = "DIAS";
    private static final String[] fields = 
    { LIMITE_INFERIOR, LIMITE_SUPERIOR, SUB_NAME, SEC_NAME,RETARDO,DIAS };

    public CatCommercialCalendarVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatCommercialCalendarVO());
    }
    
    protected static DataObject buildFromDO(HashMap htOrg, DataObject doTgt) {
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        return doTgt;
    }

    public Date getLimiteInferior() {
        Date lTmp = (Date)get(LIMITE_INFERIOR);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLimiteInferior(Date limiteInferior) {
        put(LIMITE_INFERIOR, limiteInferior);
    }

    public Date getLimiteSuperior() {
        Date lTmp = (Date)get(LIMITE_SUPERIOR);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLimiteSuperior(Date limiteSuperior) {
        put(LIMITE_SUPERIOR, limiteSuperior);
    }

    public String getLimInfString() {
        Date d = getLimiteInferior();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getLimSupString() {
        Date d = getLimiteSuperior();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getCccValidationString() {
        Date d = getCccValidation();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getCccInvoiceString() {
        Date d = getCccInvoice();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getcccDeliveryString() {
        Date d = getCccDelivery();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getCccDueString() {
        Date d = getCccDueDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getCccCutDateString() {
        Date d = getCccCutDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getCccReadString() {
        Date d = getCccRead();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getCccDomiciliationDateString() {
        Date d = getCccDomiciliationDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getCccPrintInvoiceString() {
        Date d = getCccPrintInvoice();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getCccDueDateString() {
        Date d = getCccDueDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setSubName(String subName) {
        put(SUB_NAME, subName);
    }

    public String getSubName() {
        return (String)get(SUB_NAME);

    }

    public void setSecName(String secName) {
        put(SEC_NAME, secName);
    }

    public String getSecName() {
        return (String)get(SEC_NAME);

    }
    
    public long getDias() {
        Double dTmp = (Double)get(DIAS);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setDias(long dias) {
        put(DIAS, new Double(dias));
    }
    
    public long getRetardo() {
        Double dTmp = (Double)get(RETARDO);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setRetardo(long retardo) {
        put(RETARDO, new Double(retardo));
    }
    
}

package com.tecmty.db.bean;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;


public class FacturacionVO {
    private static final String ACC_ID = "ACC_ID";
    private static final String LECT_CONSUMPTION = "LECT_CONSUMPTION";
    private static final String CORRECT_VOLUME = "CORRECT_VOLUME";
    private static final String TOTAL_ENERGY = "TOTAL_ENERGY";
    private static final String EMP_TYPE = "EMP_TYPE";
    private static final String MAX_CONSUMPTION = "MAX_CONSUMPTION";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String TAC_ID = "TAC_ID";
    private static final String CON_ID = "CON_ID";
    private static final String RAN_ID = "RAN_ID";
    private static final String CCP_PRICE = "CCP_PRICE";
    private static final String CCP_PERCENT_TAX1 = "CCP_PERCENT_TAX1";
    private static final String CCP_PERCENT_TAX2 = "CCP_PERCENT_TAX2";
    private static final String CCP_PERCENT_TAX3 = "CCP_PERCENT_TAX3";
    private static final String CCP_FLAG_MINIMUM = "CCP_FLAG_MINIMUM";
    private static final String SUBSIDY_ID = "SUBSIDY_ID";
    private static final String SUBSIDY_PERCENTAGE = "SUBSIDY_PERCENTAGE";
    private static final String CONG_DESCRIPTION = "CONG_DESCRIPTION";
    private static final String MINIMUM_PRICE = "MINIMUM_PRICE";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String CCC_PERIOD_NXT = "CCC_PERIOD_NXT";
    private static final String CARGO_REDONDEO = "CARGO_REDONDEO";
    private static final String CONTRATO_NUEVO = "CONTRATO_NUEVO";
    private static final String CCC_DUE_DATE = "CCC_DUE_DATE";
    private static final String CCC_CUT_DATE = "CCC_CUT_DATE";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String METER_PRICE = "METER_PRICE";
    private static final String RTE_JURIDIC_MONTHS = "RTE_JURIDIC_MONTHS";
    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String DOMICILIADA = "DOMICILIADA";
    private static final String LOCALIZATION = "LOCALIZATION";
    private static final String CONDICIONADA = "CONDICIONADA";
    private static final String JURIDICO = "JURIDICO";
    private static final String CLN_ID = "CLN_ID";
    private static final String RTE_ID = "RTE_ID";
    private static final String CAC_ID = "CAC_ID";
    private static final String LOT_ID = "LOT_ID";
    private static final String ACC_DIAMETER = "ACC_DIAMETER";
    private static final String MET_ID = "MET_ID";
    
    private static final String SERIE_NAME = "SERIE_NAME";
    private static final String FOLIO_NEXT = "FOLIO_NEXT";
    private static final String SERIE_NUM_ANIO_APROBACION = "SERIE_NUM_ANIO_APROBACION";
    private static final String NUMBER_CERTIFICATE = "NUMBER_CERTIFICATE";
    private static final String SUBTOTAL = "SUBTOTAL";
    private static final String AMOUNT_DISCOUNT = "AMOUNT_DISCOUNT";
    private static final String TOTAL = "TOTAL";
    private static final String RFC_COMPANY = "RFC_COMPANY";
    private static final String NOMBRE_EMPRESA = "NOMBRE_EMPRESA";
    private static final String COMPANY_STREET = "COMPANY_STREET";
    private static final String COMPANY_EXT_NUMBER = "COMPANY_EXT_NUMBER";
    private static final String COMPANY_REZID_ZONE = "COMPANY_REZID_ZONE";
    private static final String EXECUTE_CITY = "EXECUTE_CITY";
    private static final String COMPANY_CITY = "COMPANY_CITY";
    private static final String COMPANY_STATE = "COMPANY_STATE";
    private static final String COMPANY_COUNTRY = "COMPANY_COUNTRY";
    private static final String COMPANY_CP2 = "COMPANY_CP2";
    private static final String CLN_RFC = "CLN_RFC";
    private static final String CLN_NAME = "CLN_NAME";
    private static final String CLN_FISC_STREET = "CLN_FISC_STREET";
    private static final String CLN_FISC_STREET_NUM = "CLN_FISC_STREET_NUM";
    private static final String CLN_FISC_INT_NUM = "CLN_FISC_INT_NUM";
    private static final String CLN_FISC_RESID_ZONE = "CLN_FISC_RESID_ZONE";
    private static final String CLN_FISC_CITY = "CLN_FISC_CITY";
    private static final String CLN_FISC_STATE = "CLN_FISC_STATE";
    private static final String CLN_FISC_ZIP_CODE = "CLN_FISC_ZIP_CODE";
    private static final String TAXES = "TAXES";
    
    private static final String MOV_ID = "MOV_ID";
    private static final String MOV_QUANTITY = "MOV_QUANTITY";
    private static final String MOV_PRICE = "MOV_PRICE";
    private static final String MOV_SUBTOTAL = "MOV_SUBTOTAL";
    private static final String LABEL_CONSUMPTION = "LABEL_CONSUMPTION";
    
    private static final String PERCENT_TAX1 = "PERCENT_TAX1";
    private static final String PERCENT_TAX2 = "PERCENT_TAX2";
    private static final String PERCENT_TAX3 = "PERCENT_TAX3";
    
    private static final String PERC_TAXES = "PERC_TAXES";
    
    private static final String FOL_ID = "FOL_ID";
    
    private static final String UNIT_DESCRIPTION = "UNIT_DESCRIPTION";
    
    private static final String PAYTYPE_ID = "PAYTYPE_ID";
    
    private static final String BP_ACCOUNT = "BP_ACCOUNT";
    private static final String BP_CURRENCY = "BP_CURRENCY";
    private static final String BP_EXCHANGE_RATE = "BP_EXCHANGE_RATE";
    private static final String PAYTYPE_DESCRIPTION = "PAYTYPE_DESCRIPTION";
    private static final String BLOCK_DESCRIPTION = "BLOCK_DESCRIPTION";
    private static final String CFDI_USE = "CFDI_USE";
    private static final String CFDI_REGIMEN = "CFDI_REGIMEN";
    private static final String PROD_SERV_CVE = "PROD_SERV_CVE";
    private static final String UNIT_CVE = "UNIT_CVE";
    private static final String UUID = "UUID";

    private static final String SUBTOTAL_DISC = "SUBTOTAL_DISC";
    private static final String TOTAL_DISC = "TOTAL_DISC";
    private static final String RELATED_UUID =  "RELATED_UUID";

    private static final String PARCIALIDAD = "PARCIALIDAD"; 
    private static final String MONTO_ANTERIOR = "MONTO_ANTERIOR"; 
    private static final String MONTO_PAGADO = "MONTO_PAGADO"; 
    private static final String MONTO_APLICADO_TOTAL = "MONTO_APLICADO_TOTAL";
    private static final String SERIE = "SERIE";
    private static final String FOLIO = "FOLIO";
    private static final String PAYMENT_TYPE = "PAYMENT_TYPE"; 
    private static final String PAYMENT_DATE = "PAYMENT_DATE";
    private static final String PAYMENT_DET_DATE = "PAYMENT_DET_DATE";
    private static final String FECHA_PAGO = "FECHA_PAGO";
    private static final String TOTAL_AMOUNT = "TOTAL_AMOUNT";
    private static final String INSOLUTO = "INSOLUTO";
    private static final String ANTERIOR = "ANTERIOR";
    private static final String INVOICE_ID = "INVOICE_ID"; 
    private static final String CFDI_PAIS_RESFISC = "CFDI_PAIS_RESFISC";
    private static final String CFDI_NUM_REG_ID_TRIB = "CFDI_NUM_REG_ID_TRIB";
    private static final String PAYMENT_ID = "PAYMENT_ID"; 
    private static final String CON_TRANSFORMATION_UNITY_FLAG = "CON_TRANSFORMATION_UNITY_FLAG";
    

    private static final String[] fields = 
    { 
      ACC_ID, LECT_CONSUMPTION, CORRECT_VOLUME, EMP_TYPE, MAX_CONSUMPTION, CON_ID, 
      CON_DESCRIPTION, RAN_ID, CCP_PRICE, SUBSIDY_ID, SUBSIDY_PERCENTAGE, 
      CCP_PERCENT_TAX1, CCP_PERCENT_TAX2, CCP_PERCENT_TAX3, CCP_FLAG_MINIMUM, 
      TAC_ID, CONG_DESCRIPTION, MINIMUM_PRICE, CCC_PERIOD, CCC_PERIOD_NXT, 
      CARGO_REDONDEO, CONTRATO_NUEVO, CCC_DUE_DATE, CCC_CUT_DATE, SUB_ID, 
      SEC_ID, METER_PRICE, RTE_JURIDIC_MONTHS, DUE_MONTHS, DOMICILIADA, 
      LOCALIZATION, CONDICIONADA, JURIDICO, CLN_ID, RTE_ID, CAC_ID, LOT_ID, 
      ACC_DIAMETER, MET_ID,TOTAL_ENERGY,SERIE_NAME,FOLIO_NEXT,SERIE_NUM_ANIO_APROBACION,NUMBER_CERTIFICATE,SUBTOTAL,AMOUNT_DISCOUNT,TOTAL,RFC_COMPANY,
      NOMBRE_EMPRESA, COMPANY_STREET, COMPANY_EXT_NUMBER, COMPANY_REZID_ZONE, EXECUTE_CITY, COMPANY_STATE, COMPANY_COUNTRY, COMPANY_CP2, CLN_RFC,
      CLN_NAME, CLN_FISC_STREET, CLN_FISC_STREET_NUM, CLN_FISC_INT_NUM, CLN_FISC_RESID_ZONE, CLN_FISC_CITY, CLN_FISC_STATE, CLN_FISC_ZIP_CODE, TAXES,
      MOV_QUANTITY, MOV_PRICE, MOV_SUBTOTAL, LABEL_CONSUMPTION, PERCENT_TAX1, PERCENT_TAX2, PERCENT_TAX3, PERC_TAXES, FOL_ID, UNIT_DESCRIPTION,
      PAYTYPE_ID, BP_ACCOUNT, BP_CURRENCY, BP_EXCHANGE_RATE, PAYTYPE_DESCRIPTION, BLOCK_DESCRIPTION, COMPANY_CITY, CFDI_USE, PROD_SERV_CVE, UNIT_CVE,UUID,MOV_ID, PARCIALIDAD,
      MONTO_ANTERIOR, MONTO_PAGADO, MONTO_APLICADO_TOTAL, SERIE, FOLIO, PAYMENT_TYPE, PAYMENT_DATE, PAYMENT_DET_DATE, FECHA_PAGO, TOTAL_AMOUNT, INSOLUTO, ANTERIOR, INVOICE_ID, 
      CFDI_PAIS_RESFISC, CFDI_NUM_REG_ID_TRIB, PAYMENT_ID, CON_TRANSFORMATION_UNITY_FLAG, CFDI_REGIMEN
    };


    private HashMap tabla;

    public FacturacionVO() {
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

    private static FacturacionVO buildFromDO(HashMap htOrg, 
                                             FacturacionVO doTgt) {
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        return doTgt;
    }

    public static FacturacionVO buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new FacturacionVO());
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

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getConId() {
        Double dTmp = (Double)get(CON_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public double getLectConsumption() {
        Double dTmp = (Double)get(LECT_CONSUMPTION);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setLectConsumption(double lectConsumption) {
        put(LECT_CONSUMPTION, new Double(lectConsumption));
    }
    
    public double getCorrectVolume() {
        Double dTmp = (Double)get(CORRECT_VOLUME);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setCorrectVolume(double correctVolume) {
        put(CORRECT_VOLUME, new Double(correctVolume));
    }

    public String getEmpType() {
        return (String)get(EMP_TYPE);
    }

    public void setEmpType(String empType) {
        put(EMP_TYPE, empType);
    }


    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }

    public long getMaxConsumption() {
        Double dTmp = (Double)get(MAX_CONSUMPTION);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setMaxConsumption(long maxConsumption) {
        put(MAX_CONSUMPTION, new Double(maxConsumption));
    }

    public void setCcpPrice(double ccpPrice) {
        put(CCP_PRICE, new Double(ccpPrice));
    }

    public double getCcpPrice() {
        Double lTmp = (Double)get(CCP_PRICE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMovPercentTax1(double movPercentTax1) {
        put(CCP_PERCENT_TAX1, new Double(movPercentTax1));
    }

    public double getCcpPercentTax1() {
        Double lTmp = (Double)get(CCP_PERCENT_TAX1);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCcpPercentTax2(double movPercentTax2) {
        put(CCP_PERCENT_TAX2, new Double(movPercentTax2));
    }

    public double getCcpPercentTax2() {
        Double lTmp = (Double)get(CCP_PERCENT_TAX2);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCcpPercentTax3(double movPercentTax3) {
        put(CCP_PERCENT_TAX3, new Double(movPercentTax3));
    }

    public double getCcpPercentTax3() {
        Double lTmp = (Double)get(CCP_PERCENT_TAX3);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCcpFlagMinimum(double ccpFlagMinimum) {
        put(CCP_FLAG_MINIMUM, new Double(ccpFlagMinimum));
    }

    public double getCcpFlagMinimum() {
        Double dTmp = (Double)get(CCP_FLAG_MINIMUM);
        if (dTmp != null)
            return dTmp.doubleValue();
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

    public long getTacId() {
        Double dTmp = (Double)get(TAC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setTacId(long tacId) {
        put(TAC_ID, new Double(tacId));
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

    public double getSubsidyPercentage() {
        Double dTmp = (Double)get(SUBSIDY_PERCENTAGE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setSubsidyPercentage(double subsidyPercentage) {
        put(SUBSIDY_PERCENTAGE, new Double(subsidyPercentage));
    }

    public String getCongDescription() {
        return (String)get(CONG_DESCRIPTION);
    }

    public void setCongDescription(String congDescription) {
        put(CONG_DESCRIPTION, congDescription);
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

    public void setCurrentPeriod(String currentPeriod) {
        put(CCC_PERIOD, currentPeriod);
    }

    public String getCurrentPeriod() {
        return (String)get(CCC_PERIOD);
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

    public void setCutDate(Date cutDate) {
        put(CCC_CUT_DATE, cutDate);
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

    public void setMeterPrice(double meterPrice) {
        put(METER_PRICE, new Double(meterPrice));
    }

    public double getMeterPrice() {
        Double lTmp = (Double)get(METER_PRICE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public long getRteJuridicMonths() {
        Double dTmp = (Double)get(RTE_JURIDIC_MONTHS);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setRteJuridicMonths(long rteJuridicMonths) {
        put(RTE_JURIDIC_MONTHS, new Double(rteJuridicMonths));
    }

    public long getDueMonths() {
        Double dTmp = (Double)get(DUE_MONTHS);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setDueMonths(long dueMonths) {
        put(DUE_MONTHS, new Double(dueMonths));
    }

    public void setDomiciliada(String domiciliada) {
        put(DOMICILIADA, domiciliada);
    }

    public String getDomiciliada() {
        return (String)get(DOMICILIADA);
    }

    public void setLocalization(String localization) {
        put(LOCALIZATION, localization);
    }

    public String getLocalization() {
        return (String)get(LOCALIZATION);
    }

    public void setCondicionada(String condicionada) {
        put(CONDICIONADA, condicionada);
    }

    public String getCondicionada() {
        return (String)get(CONDICIONADA);
    }

    public void setJuridico(String juridico) {
        put(JURIDICO, juridico);
    }

    public String getJuridico() {
        return (String)get(JURIDICO);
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
    
    public double getTotalEnergy() {
        Double lTmp = (Double)get(TOTAL_ENERGY);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setTotalEnergy(double totalEnergy) {
        put(TOTAL_ENERGY, new Double(totalEnergy));
    }
    
 public String getClnFiscState() {
         return (String)get(CLN_FISC_STATE);
     }

     public void setClnFiscState(String clnFiscState) {
         put(CLN_FISC_STATE, clnFiscState);
     }

     public String getCompanyCountry() {
         return (String)get(COMPANY_COUNTRY);
     }

     public void setCompanyCountry(String companyCountry) {
         put(COMPANY_COUNTRY, companyCountry);
     }

     public String getCompanyState() {
         return (String)get(COMPANY_STATE);
     }

     public void setCompanyState(String companyState) {
         put(COMPANY_STATE, companyState);
     }

     public String getAmountDiscount() {
         return (String)get(AMOUNT_DISCOUNT);
     }

     public void setAmountDiscount(String amountDiscount) {
         put(AMOUNT_DISCOUNT, amountDiscount);
     }

     public String getClnFiscStreetNum() {
         return (String)get(CLN_FISC_STREET_NUM);
     }

     public void setClnFiscStreetNum(String clnFiscStreetNum) {
         put(CLN_FISC_STREET_NUM, clnFiscStreetNum);
     }

     public String getRfcCompany() {
         return (String)get(RFC_COMPANY);
     }

     public void setRfcCompany(String rfcCompany) {
         put(RFC_COMPANY, rfcCompany);
     }

     public String getNombreEmpresa() {
         return (String)get(NOMBRE_EMPRESA);
     }

     public void setNombreEmpresa(String nombreEmpresa) {
         put(NOMBRE_EMPRESA, nombreEmpresa);
     }

     public String getNumberCertificate() {
         return (String)get(NUMBER_CERTIFICATE);
     }

     public void setNumberCertificate(String numberCertificate) {
         put(NUMBER_CERTIFICATE, numberCertificate);
     }

     public String getCompanyRezidZone() {
         return (String)get(COMPANY_REZID_ZONE);
     }

     public void setCompanyRezidZone(String companyRezidZone) {
         put(COMPANY_REZID_ZONE, companyRezidZone);
     }

     public String getCompanyStreet() {
         return (String)get(COMPANY_STREET);
     }

     public void setCompanyStreet(String companyStreet) {
         put(COMPANY_STREET, companyStreet);
     }

     public String getExecuteCity() {
         return (String)get(EXECUTE_CITY);
     }

     public void setExecuteCity(String executeCity) {
         put(EXECUTE_CITY, executeCity);
     }
     
    public String getCompanyCity() {
        return (String)get(COMPANY_CITY);
    }

    public void setCompanyCity(String companyCity) {
        put(COMPANY_CITY, companyCity);
    }
    
     public String getSubtotal() {
         return (String)get(SUBTOTAL);
     }

     public void setSubtotal(String subtotal) {
         put(SUBTOTAL, subtotal);
     }

     public String getClnRfc() {
         return (String)get(CLN_RFC);
     }

     public void setClnRfc(String clnRfc) {
         put(CLN_RFC, clnRfc);
     }

     public String getClnFiscIntNum() {
         return (String)get(CLN_FISC_INT_NUM);
     }

     public void setClnFiscIntNum(String clnFiscIntNum) {
         put(CLN_FISC_INT_NUM, clnFiscIntNum);
     }

     public String getClnFiscResidZone() {
         return (String)get(CLN_FISC_RESID_ZONE);
     }

     public void setClnFiscResidZone(String clnFiscResidZone) {
         put(CLN_FISC_RESID_ZONE, clnFiscResidZone);
     }
     
    public String getCfdiRegimen() {
        return (String)get(CFDI_REGIMEN);
    }

    public void setCfdiRegimen(String cfdiRegimen) {
        put(CFDI_REGIMEN, cfdiRegimen);
    }

     public String getCompanyExtNumber() {
         return (String)get(COMPANY_EXT_NUMBER);
     }

     public void setCompanyExtNumber(String companyExtNumber) {
         put(COMPANY_EXT_NUMBER, companyExtNumber);
     }

     public String getClnFiscStreet() {
         return (String)get(CLN_FISC_STREET);
     }

     public void setClnFiscStreet(String clnFiscStreet) {
         put(CLN_FISC_STREET, clnFiscStreet);
     }

     public String getClnFiscCity() {
         return (String)get(CLN_FISC_CITY);
     }

     public void setClnFiscCity(String clnFiscCity) {
         put(CLN_FISC_CITY, clnFiscCity);
     }

     public String getClnName() {
         return (String)get(CLN_NAME);
     }

     public void setClnName(String clnName) {
         put(CLN_NAME, clnName);
     }

     public String getFolioNext() {
         return (String)get(FOLIO_NEXT);
     }

     public void setFolioNext(String folioNext) {
         put(FOLIO_NEXT, folioNext);
     }

     public String getSerieNumAnioAprobacion() {
         return (String)get(SERIE_NUM_ANIO_APROBACION);
     }

     public void setSerieNumAnioAprobacion(String serieNumAnioAprobacion) {
         put(SERIE_NUM_ANIO_APROBACION, serieNumAnioAprobacion);
     }

     public String getTaxes() {
         return (String)get(TAXES);
     }

     public void setTaxes(String taxes) {
         put(TAXES, taxes);
     }

    public String getPercTaxes() {
        return (String)get(PERC_TAXES);
    }

    public void setPercTaxes(String percTaxes) {
        put(PERC_TAXES, percTaxes);
    }

     public String getTotal() {
         return (String)get(TOTAL);
     }

     public void setTotal(String total) {
         put(TOTAL, total);
     }

     public String getClnFiscZipCode() {
         return (String)get(CLN_FISC_ZIP_CODE);
     }

     public void setClnFiscZipCode(String clnFiscZipCode) {
         put(CLN_FISC_ZIP_CODE, clnFiscZipCode);
     }

     public String getCompanyCp2() {
         return (String)get(COMPANY_CP2);
     }

     public void setCompanyCp2(String companyCp2) {
         put(COMPANY_CP2, companyCp2);
     }

     public String getSerieName() {
         return (String)get(SERIE_NAME);
     }

     public void setSerieName(String serieName) {
         put(SERIE_NAME, serieName);
     }

     public String getMovQuantity() {
         return (String)get(MOV_QUANTITY);
     }

     public void setMovQuantity(String movQuantity) {
         put(MOV_QUANTITY, movQuantity);
     }

    public String getMovPrice() {
        return (String)get(MOV_PRICE);
    }

    public void setMovPrice(String movPrice) {
        put(MOV_PRICE, movPrice);
    }

    public String getMovSubTotal() {
        return (String)get(MOV_SUBTOTAL);
    }

    public void setMovSubTotal(String movSubTotal) {
        put(MOV_SUBTOTAL, movSubTotal);
    }

    public String getLabelConsumption() {
        return (String)get(LABEL_CONSUMPTION);
    }

    public void setLabelConsumption(String labelConsumption) {
        put(LABEL_CONSUMPTION, labelConsumption);
    }

    public void setPercentTax1(double percentTax1) {
        put(PERCENT_TAX1, new Double(percentTax1));
    }

    public double getPercentTax1() {
        Double lTmp = (Double)get(PERCENT_TAX1);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    
    public void setPercentTax2(double percentTax2) {
        put(PERCENT_TAX2, new Double(percentTax2));
    }

    public double getPercentTax2() {
        Double lTmp = (Double)get(PERCENT_TAX2);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    
    public void setPercentTax3(double percentTax3) {
        put(PERCENT_TAX3, new Double(percentTax3));
    }

    public double getPercentTax3() {
        Double lTmp = (Double)get(PERCENT_TAX3);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    
    public long getFolId() {
        Double dTmp = (Double)get(FOL_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }
    
    public String getUnitDescription() {
        return (String)get(UNIT_DESCRIPTION);
    }

    public void setUnitDescription(String unitDescription) {
        put(UNIT_DESCRIPTION, unitDescription);
    }
    
    public long getPayTypeId() {
        Double dTmp = (Double)get(PAYTYPE_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setPayTypeId(long payTypeId) {
        put(PAYTYPE_ID, new Double(payTypeId));
    }
    
    public String getBpAccount() {
        return (String)get(BP_ACCOUNT);
    }

    public void setBpAccount(String bpAccount) {
        put(BP_ACCOUNT, bpAccount);
    }
    
    public String getBpCurrency() {
        return (String)get(BP_CURRENCY);
    }

    public void setBpCurrency(String bpCurrency) {
        put(BP_CURRENCY, bpCurrency);
    }
    
    public String getBpExchangeRate() {
        return (String)get(BP_EXCHANGE_RATE);
    }

    public void setBpExchangeRate(String bpExchangeRate) {
        put(BP_EXCHANGE_RATE, bpExchangeRate);
    }
    
    public String getPayTypeDescription() {
        return (String)get(PAYTYPE_DESCRIPTION);
    }

    public void setPayTypeDescription(String payTypeDescription) {
        put(PAYTYPE_DESCRIPTION, payTypeDescription);
    }
    
    public String getBlockDescription() {
        return (String)get(BLOCK_DESCRIPTION);
    }

    public void setBlockDescription(String blockDescription) {
        put(BLOCK_DESCRIPTION, blockDescription);
    }
    public String getCfdiUse() {
        return (String)get(CFDI_USE);
    }

    public void setCfdiUse(String CfdiUse) {
        put(CFDI_USE, CfdiUse);
    }
    public String getProdServCve() {
        return (String)get(PROD_SERV_CVE);
    }

    public void setProdServCve(String ProdServCve) {
        put(PROD_SERV_CVE, ProdServCve);
    }
    public String getUnitCve() {
        return (String)get(UNIT_CVE);
    }

    public void setUnitCve(String UnitCve) {
        put(UNIT_CVE, UnitCve);
    }
    public String getUUID() {
        return (String)get(UUID);
    }

    public void setUUID(String UUID) {
        put(UUID, UUID);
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
    
    public long getParcialidad() {
        Double dTmp = (Double)get(PARCIALIDAD);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setParcialidad(long parcialidad) {
        put(PARCIALIDAD, new Double(parcialidad));
    }
    
    public double getMontoAnterior() {
        Double dTmp = (Double)get(MONTO_ANTERIOR);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setMontoAnterior(double montoAnterior) {
        put(MONTO_ANTERIOR, new Double(montoAnterior));
    }
    
    public double getMontoPagado() {
        Double dTmp = (Double)get(MONTO_PAGADO);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setMontoPagado(double montoPagado) {
        put(MONTO_PAGADO, new Double(montoPagado));
    }

    public double getMontoAplicadoTotal() {
        Double dTmp = (Double)get(MONTO_APLICADO_TOTAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setMontoAplicadoTotal(double montoAplicadoT) {
        put(MONTO_APLICADO_TOTAL, new Double(montoAplicadoT));
    }

    public String getSerie() {
        return (String)get(SERIE);
    }

    public void setSerie(String serie) {
        put(SERIE, serie); 
    }
    
    public String getFolio() {
        return (String)get(FOLIO);
    }

    public void setFolio(String folio) {
        put(FOLIO, folio);  
    }
    
    public String getPaymentType() {
        return (String)get(PAYMENT_TYPE);
    }

    public void setPaymentType(String paymentType) {
        put(PAYMENT_TYPE, paymentType);  
    }
    
    public void setPaymentDate(Date paymentDate) {
        put(PAYMENT_DATE, paymentDate);
    }

    public Date getPaymentDate() {
        Date lTmp = (Date)get(PAYMENT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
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
    
    public String getFechaPago() {
        return (String)get(FECHA_PAGO);
    }

    public void setFechaPago(String fechaPago) {
        put(FECHA_PAGO, fechaPago);  
    } 
    
    public String getTotalAmount() {
        return (String)get(TOTAL_AMOUNT);
    }

    public void setTotalAmount(String totalAmount) {
        put(TOTAL_AMOUNT, totalAmount);  
    }
    
    public double getInsoluto() {
        Double dTmp = (Double)get(INSOLUTO);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setInsoluto(double insoluto) {
        put(INSOLUTO, new Double(insoluto));
    }
    
    public double getAnterior() {
        Double dTmp = (Double)get(ANTERIOR);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setAnterior(double anterior) {
        put(ANTERIOR, new Double(anterior));
    }
    public String getRelatedUUID() {
        return (String)get(RELATED_UUID);
    }

    public void setRelatedUUID(String relatedUUID) {
        put(RELATED_UUID, relatedUUID);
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
    
    public String getCfdiPaisResFisc() {
        return (String)get(CFDI_PAIS_RESFISC);
    }

    public void setCfdiPaisResFisc(String cfdiPaisResfisc) {
        put(CFDI_PAIS_RESFISC, cfdiPaisResfisc);
    }
    
    public long getCfdiNumRegIdTrib() {
        Double dTmp = (Double)get(CFDI_NUM_REG_ID_TRIB);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCfdiNumRegIdTrib(long cfdiNumRegIdTrib) {
        put(CFDI_NUM_REG_ID_TRIB, new Double(cfdiNumRegIdTrib));
    } 
    
    public long getPaymentId() {
        Double dTmp = (Double)get(PAYMENT_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setPaymentId(long paymentId) {
        put(PAYMENT_ID, new Double(paymentId));
    }
    
    public long getConTransformationUnityFlag() {
        Double dTmp = (Double)get(CON_TRANSFORMATION_UNITY_FLAG);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setConTransformationUnityFlag(long conTransformationUnityFlag) {
        put(CON_TRANSFORMATION_UNITY_FLAG, new Double(conTransformationUnityFlag));
    }
}

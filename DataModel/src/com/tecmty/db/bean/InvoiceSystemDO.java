package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class InvoiceSystemDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.SubSecDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "INVOICE_SYSTEM";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String INSYS_ID = "INSYS_ID";
    private static final String INSYS_DESCRIPTION = "INSYS_DESCRIPTION";
    private static final String CONTACT_EMAIL = "CONTACT_EMAIL";
    private static final String INSYS_STATUS = "INSYS_STATUS";
    private static final String NOMBRE_EMPRESA = "NOMBRE_EMPRESA";
    private static final String COMPANY_STREET = "COMPANY_STREET";
    private static final String COMPANY_ADDRESS = "COMPANY_ADDRESS";
    private static final String COMPANY_CP = "COMPANY_CP";
    private static final String COMPANY_CP2 = "COMPANY_CP2";
    private static final String COMPANY_REZID_ZONE = "COMPANY_REZID_ZONE";
    private static final String RFC_COMPANY = "RFC_COMPANY";
    private static final String EXECUTE_CITY = "EXECUTE_CITY";
    private static final String COMPANY_CITY = "COMPANY_CITY";
    private static final String FACT_UBICACION = "FACT_UBICACION";
    private static final String COMPANY_COUNTRY = "COMPANY_COUNTRY";
    private static final String COMPANY_EXT_NUM_COL = "COMPANY_EXT_NUM_COL";
    private static final String COMPANY_EXT_NUMBER = "COMPANY_EXT_NUMBER";
    private static final String BANK_REFERENCE = "BANK_REFERENCE";
    private static final String INVOICE_MESSAGE1 = "INVOICE_MESSAGE1";
    private static final String REGIMEN_SAT = "REGIMEN_SAT";
    private static final String COMPANY_SLOGAN = "COMPANY_SLOGAN";
    private static final String NOM_UBICACION_SIST = "NOM_UBICACION_SIST";
    private static final String COMPANY_STATE = "COMPANY_STATE";
    private static final String COMPANY_EMERGENCY = "COMPANY_EMERGENCY";
    private static final String COMPANY_TEL = "COMPANY_TEL";
    private static final String CEDULA_IMAGE_PATH = "CEDULA_IMAGE_PATH";
    private static final String LOGO_IMAGE_PATH = "LOGO_IMAGE_PATH";
    private static final String SUB_LOCATION="SUB_LOCATION";
    private static final String OPCION_PAGO_PATH="OPCION_PAGO_PATH";
    private static final String ACCOUNT_SERVICE_HSBC="ACCOUNT_SERVICE_HSBC";
    
    private static final String[] fields = 
    {   INSYS_ID, INSYS_DESCRIPTION, INSYS_STATUS, NOMBRE_EMPRESA, COMPANY_STREET, COMPANY_ADDRESS, COMPANY_CP,
        COMPANY_CP2, COMPANY_REZID_ZONE, RFC_COMPANY, EXECUTE_CITY, FACT_UBICACION, 
        COMPANY_COUNTRY, COMPANY_EXT_NUM_COL, COMPANY_EXT_NUMBER, BANK_REFERENCE, 
        INVOICE_MESSAGE1, REGIMEN_SAT, COMPANY_SLOGAN, NOM_UBICACION_SIST, COMPANY_STATE, 
        COMPANY_EMERGENCY, COMPANY_TEL, CEDULA_IMAGE_PATH, LOGO_IMAGE_PATH, SUB_LOCATION,OPCION_PAGO_PATH,CONTACT_EMAIL, COMPANY_CITY, ACCOUNT_SERVICE_HSBC
        };

    private HashMap pk;

    public InvoiceSystemDO() {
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
        setInsysId(Long.parseLong((String)pk.get(INSYS_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(INSYS_ID, new Long(getInsysId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new InvoiceSystemDO());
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
    
    public String getInsysDescription() {
        return (String)get(INSYS_DESCRIPTION);
    }

    public void setInsysDescription(String insysDescription) {
        put(INSYS_DESCRIPTION, insysDescription);
    }
    
    public String getInsysStatus() {
        return (String)get(INSYS_STATUS);
    }

    public void setInsysStatus(String insysStatus) {
        put(INSYS_STATUS, insysStatus);
    }
    
    public String getNombreEmpresa() {
        return (String)get(NOMBRE_EMPRESA);
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        put(NOMBRE_EMPRESA, nombreEmpresa);
    }
    
    public String getCorreoAtn() {
        return (String)get(CONTACT_EMAIL);
    }

    public void setCorreoAtn(String correoAtn) {
        put(CONTACT_EMAIL, correoAtn);
    }
    
    public String getCompanyStreet() {
        return (String)get(COMPANY_STREET);
    }

    public void setCompanyStreet(String companyStreet) {
        put(COMPANY_STREET, companyStreet);
    }
    
    public String getCompanyAddress() {
        return (String)get(COMPANY_ADDRESS);
    }

    public void setCompanyAddress(String companyAddress) {
        put(COMPANY_ADDRESS, companyAddress);
    }
    
    public String getCompanyCp() {
        return (String)get(COMPANY_CP);
    }

    public void setCompanyCp(String companyCp) {
        put(COMPANY_CP, companyCp);
    }
    
    public String getCompanyCp2() {
        return (String)get(COMPANY_CP2);
    }

    public void setCompanyCp2(String companyCp2) {
        put(COMPANY_CP2, companyCp2);
    }
    
    public String getCompanyRezidZone() {
        return (String)get(COMPANY_REZID_ZONE);
    }

    public void setCompanyRezidZone(String companyRezidZone) {
        put(COMPANY_REZID_ZONE, companyRezidZone);
    }
    
    public String getRfcCompany() {
        return (String)get(RFC_COMPANY);
    }

    public void setRfcCompany(String rfcCompany) {
        put(RFC_COMPANY, rfcCompany);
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
    
    public String getCompanyCountry() {
        return (String)get(COMPANY_COUNTRY);
    }

    public void setCompanyCountry(String companyCountry) {
        put(COMPANY_COUNTRY, companyCountry);
    }
    
    public String getCompanyExtNumCol() {
        return (String)get(COMPANY_EXT_NUM_COL);
    }

    public void setCompanyExtNumCol(String companyExtNumCol) {
        put(COMPANY_EXT_NUM_COL, companyExtNumCol);
    }
    
    public String getCompanyExtNumber() {
        return (String)get(COMPANY_EXT_NUMBER);
    }

    public void setCompanyExtNumber(String companyExtNumber) {
        put(COMPANY_EXT_NUMBER, companyExtNumber);
    }
    
    public String getBankReference() {
        return (String)get(BANK_REFERENCE);
    }

    public void setBankReference(String bankReference) {
        put(BANK_REFERENCE, bankReference);
    }
    
    public String getInvoiceMessage1() {
        return (String)get(INVOICE_MESSAGE1);
    }

    public void setInvoiceMessage1(String invoiceMessage1) {
        put(INVOICE_MESSAGE1, invoiceMessage1);
    }
    
    public String getRegimenSat() {
        return (String)get(REGIMEN_SAT);
    }

    public void setRegimenSat(String regimenSat) {
        put(REGIMEN_SAT, regimenSat);
    }
    
    public String getCompanySlogan() {
        return (String)get(COMPANY_SLOGAN);
    }

    public void setCompanySlogan(String companySlogan) {
        put(COMPANY_SLOGAN, companySlogan);
    }
    
    public String getNomUbicacionSist() {
        return (String)get(NOM_UBICACION_SIST);
    }

    public void setNomUbicacionSist(String nomUbicacionSist) {
        put(NOM_UBICACION_SIST, nomUbicacionSist);
    }
    
    public String getCompanyState() {
        return (String)get(COMPANY_STATE);
    }

    public void setCompanyState(String companyState) {
        put(COMPANY_STATE, companyState);
    }
    
    public String getCompanyEmergency() {
        return (String)get(COMPANY_EMERGENCY);
    }

    public void setCompanyEmergency(String companyEmergency) {
        put(COMPANY_EMERGENCY, companyEmergency);
    }
    
    public String getCompanyTel() {
        return (String)get(COMPANY_TEL);
    }

    public void setCompanyTel(String companyTel) {
        put(COMPANY_TEL, companyTel);
    }
    
    public String getCedulaImagePath() {
        return (String)get(CEDULA_IMAGE_PATH);
    }

    public void setCedulaImagePath(String cedulaImagePath) {
        put(CEDULA_IMAGE_PATH, cedulaImagePath);
    }
    
    public String getLogoImagePath() {
        return (String)get(LOGO_IMAGE_PATH);
    }

    public void setLogoImagePath(String logoImagePath) {
        put(LOGO_IMAGE_PATH, logoImagePath);
    } 
    
    public String getSubLocation() {
        return (String)get(SUB_LOCATION);
    }

    public void setSubLocation(String subLocation) {
        put(SUB_LOCATION, subLocation);
    }
    
    public String getOpcionPagoPath() {
        return (String)get(OPCION_PAGO_PATH);
    }

    public void setOpcionPagoPath(String opcionPagoPath) {
        put(OPCION_PAGO_PATH, opcionPagoPath);
    }
    
    public long getAccountServiceHsbc() {
        Double lTmp = (Double)get(ACCOUNT_SERVICE_HSBC);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setAccountServiceHsbc(long account_service_hsbc) {
        put(ACCOUNT_SERVICE_HSBC, new Double(account_service_hsbc));
    }
}
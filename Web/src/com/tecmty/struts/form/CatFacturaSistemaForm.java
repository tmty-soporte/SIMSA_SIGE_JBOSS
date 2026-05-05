package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatFacturaSistemaForm extends FormBase{
    private static Log log = LogFactory.getLog(UserForm.class);

    private String insysId;
    private String insysDescription;
    private String insysStatus;
    private String nombreEmpresa;
    private String correoAtn;
    private String companyStreet;
    private String companyAddress;
    private String companyCP;
    private String companyResidZone;
    private String RFCCompany;
    private String executeCity;
    private String companyCountry;
    private String companyExtNumCol;
    private String companyExtNum;
    private String bankReference;
    private String invoiceMessage;
    private String regimenSat; 
    private String companySlogan;
    private String NomUbicacionSist;
    private String companyState;
    private String companyEmergency;
    private String companyTel;
    private String cedulaImagePath;
    private String logoImagePath;
    private String subLocation;
    private String informacion;
    
    private String insysId4e;
    private String correoAtn4e;
    private String insysDescription4e;
    private String insysStatus4e;
    private String nombreEmpresa4e;
    private String companyStreet4e;
    private String companyAddress4e;
    private String companyCP4e;
    private String companyResidZone4e;
    private String RFCCompany4e;
    private String executeCity4e;
    private String companyCountry4e;
    private String companyExtNumCol4e;
    private String companyExtNum4e;
    private String bankReference4e;
    private String invoiceMessage4e;
    private String regimenSat4e; 
    private String companySlogan4e;
    private String NomUbicacionSist4e;
    private String companyState4e;
    private String companyEmergency4e;
    private String companyTel4e;
    private String cedulaImagePath4e;
    private String logoImagePath4e;
    private String subLocation4e;
    private String tipoClnFis4e;
    private String opcionPagoPath4e;
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        request.setAttribute("axnValue",getAxn());
        super.reset(mapping, request);
        
        insysId4e=null;
        insysDescription4e=null;
        insysStatus4e=null;
        nombreEmpresa4e=null;
        companyStreet4e=null;
        correoAtn4e = null;
        companyAddress4e=null;
        companyCP4e=null;
        companyResidZone4e=null;
        RFCCompany4e=null;
        executeCity4e=null;
        companyCountry4e=null;
        companyExtNumCol4e=null;
        companyExtNum4e=null;
        bankReference4e=null;
        invoiceMessage4e=null;
        regimenSat4e=null;
        companySlogan4e=null;
        NomUbicacionSist4e=null;
        companyState4e=null;
        companyEmergency4e=null;
        companyTel4e=null;
        cedulaImagePath4e=null;
        logoImagePath4e=null;
        subLocation4e=null;
        tipoClnFis4e=null;
        opcionPagoPath4e=null;
        setAxn(null);
    }


    public void setInsysId(String insysId) {
        this.insysId = insysId;
    }

    public String getInsysId() {
        return insysId;
    }

    public void setInsysDescription(String insysDescription) {
        this.insysDescription = insysDescription;
    }

    public String getInsysDescription() {
        return insysDescription;
    }

    public void setInsysStatus(String insysStatus) {
        this.insysStatus = insysStatus;
    }

    public String getInsysStatus() {
        return insysStatus;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }
    
    public void setCorreoAtn(String correoAtn) {
        this.correoAtn = correoAtn;
    }

    public String getCorreoAtn() {
        return correoAtn;
    }

    public void setCompanyStreet(String companyStreet) {
        this.companyStreet = companyStreet;
    }

    public String getCompanyStreet() {
        return companyStreet;
    }

    public void setCompanyAddress(String companyAddress) {
        this.companyAddress = companyAddress;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    public void setCompanyCP(String companyCP) {
        this.companyCP = companyCP;
    }

    public String getCompanyCP() {
        return companyCP;
    }

    public void setCompanyResidZone(String companyResidZone) {
        this.companyResidZone = companyResidZone;
    }

    public String getCompanyResidZone() {
        return companyResidZone;
    }

    public void setRFCCompany(String rFCCompany) {
        this.RFCCompany = rFCCompany;
    }

    public String getRFCCompany() {
        return RFCCompany;
    }

    public void setExecuteCity(String executeCity) {
        this.executeCity = executeCity;
    }

    public String getExecuteCity() {
        return executeCity;
    }

    public void setCompanyCountry(String companyCountry) {
        this.companyCountry = companyCountry;
    }

    public String getCompanyCountry() {
        return companyCountry;
    }

    public void setCompanyExtNumCol(String companyExtNumCol) {
        this.companyExtNumCol = companyExtNumCol;
    }

    public String getCompanyExtNumCol() {
        return companyExtNumCol;
    }

    public void setCompanyExtNum(String companyExtNum) {
        this.companyExtNum = companyExtNum;
    }

    public String getCompanyExtNum() {
        return companyExtNum;
    }

    public void setBankReference(String bankReference) {
        this.bankReference = bankReference;
    }

    public String getBankReference() {
        return bankReference;
    }

    public void setInvoiceMessage(String invoiceMessage) {
        this.invoiceMessage = invoiceMessage;
    }

    public String getInvoiceMessage() {
        return invoiceMessage;
    }

    public void setRegimenSat(String regimenSat) {
        this.regimenSat = regimenSat;
    }

    public String getRegimenSat() {
        return regimenSat;
    }
    
    public void setCompanySlogan(String companySlogan) {
        this.companySlogan = companySlogan;
    }

    public String getCompanySlogan() {
        return companySlogan;
    }

    public void setNomUbicacionSist(String nomUbicacionSist) {
        this.NomUbicacionSist = nomUbicacionSist;
    }

    public String getNomUbicacionSist() {
        return NomUbicacionSist;
    }

    public void setCompanyState(String companyState) {
        this.companyState = companyState;
    }

    public String getCompanyState() {
        return companyState;
    }

    public void setCompanyEmergency(String companyEmergency) {
        this.companyEmergency = companyEmergency;
    }

    public String getCompanyEmergency() {
        return companyEmergency;
    }

    public void setCompanyTel(String companyTel) {
        this.companyTel = companyTel;
    }

    public String getCompanyTel() {
        return companyTel;
    }

    public void setCedulaImagePath(String cedulaImagePath) {
        this.cedulaImagePath = cedulaImagePath;
    }

    public String getCedulaImagePath() {
        return cedulaImagePath;
    }

    public void setLogoImagePath(String logoImagePath) {
        this.logoImagePath = logoImagePath;
    }

    public String getLogoImagePath() {
        return logoImagePath;
    }

    public void setInsysId4e(String insysId4e) {
        this.insysId4e = insysId4e;
    }

    public String getInsysId4e() {
        return insysId4e;
    }

    public void setInsysDescription4e(String insysDescription4e) {
        this.insysDescription4e = insysDescription4e;
    }

    public String getInsysDescription4e() {
        return insysDescription4e;
    }

    public void setInsysStatus4e(String insysStatus4e) {
        this.insysStatus4e = insysStatus4e;
    }

    public String getInsysStatus4e() {
        return insysStatus4e;
    }

    public void setNombreEmpresa4e(String nombreEmpresa4e) {
        this.nombreEmpresa4e = nombreEmpresa4e;
    }

    public String getNombreEmpresa4e() {
        return nombreEmpresa4e;
    }

    public void setCompanyStreet4e(String companyStreet4e) {
        this.companyStreet4e = companyStreet4e;
    }

    public String getCompanyStreet4e() {
        return companyStreet4e;
    }

    public void setCompanyAddress4e(String companyAddress4e) {
        this.companyAddress4e = companyAddress4e;
    }

    public String getCompanyAddress4e() {
        return companyAddress4e;
    }

    public void setCompanyCP4e(String companyCP4e) {
        this.companyCP4e = companyCP4e;
    }

    public String getCompanyCP4e() {
        return companyCP4e;
    }

    public void setCompanyResidZone4e(String companyResidZone4e) {
        this.companyResidZone4e = companyResidZone4e;
    }

    public String getCompanyResidZone4e() {
        return companyResidZone4e;
    }

    public void setRFCCompany4e(String rFCCompany4e) {
        this.RFCCompany4e = rFCCompany4e;
    }

    public String getRFCCompany4e() {
        return RFCCompany4e;
    }

    public void setExecuteCity4e(String executeCity4e) {
        this.executeCity4e = executeCity4e;
    }

    public String getExecuteCity4e() {
        return executeCity4e;
    }

    public void setCompanyCountry4e(String companyCountry4e) {
        this.companyCountry4e = companyCountry4e;
    }

    public String getCompanyCountry4e() {
        return companyCountry4e;
    }

    public void setCompanyExtNumCol4e(String companyExtNumCol4e) {
        this.companyExtNumCol4e = companyExtNumCol4e;
    }

    public String getCompanyExtNumCol4e() {
        return companyExtNumCol4e;
    }

    public void setCompanyExtNum4e(String companyExtNum4e) {
        this.companyExtNum4e = companyExtNum4e;
    }

    public String getCompanyExtNum4e() {
        return companyExtNum4e;
    }
    
    public void setCorreoAtn4e(String correoAtn) {
        this.correoAtn4e = correoAtn;
    }

    public String getCorreoAtn4e() {
        return correoAtn4e;
    }

    public void setBankReference4e(String bankReference4e) {
        this.bankReference4e = bankReference4e;
    }

    public String getBankReference4e() {
        return bankReference4e;
    }

    public void setInvoiceMessage4e(String invoiceMessage4e) {
        this.invoiceMessage4e = invoiceMessage4e;
    }

    public String getInvoiceMessage4e() {
        return invoiceMessage4e;
    }

    public void setRegimenSat4e(String regimenSat4e) {
        this.regimenSat4e = regimenSat4e;
    }

    public String getRegimenSat4e() {
        return regimenSat4e;
    }
    
    public void setCompanySlogan4e(String companySlogan4e) {
        this.companySlogan4e = companySlogan4e;
    }

    public String getCompanySlogan4e() {
        return companySlogan4e;
    }

    public void setNomUbicacionSist4e(String nomUbicacionSist4e) {
        this.NomUbicacionSist4e = nomUbicacionSist4e;
    }

    public String getNomUbicacionSist4e() {
        return NomUbicacionSist4e;
    }

    public void setCompanyState4e(String companyState4e) {
        this.companyState4e = companyState4e;
    }

    public String getCompanyState4e() {
        return companyState4e;
    }

    public void setCompanyEmergency4e(String companyEmergency4e) {
        this.companyEmergency4e = companyEmergency4e;
    }

    public String getCompanyEmergency4e() {
        return companyEmergency4e;
    }

    public void setCompanyTel4e(String companyTel4e) {
        this.companyTel4e = companyTel4e;
    }

    public String getCompanyTel4e() {
        return companyTel4e;
    }

    public void setCedulaImagePath4e(String cedulaImagePath4e) {
        this.cedulaImagePath4e = cedulaImagePath4e;
    }

    public String getCedulaImagePath4e() {
        return cedulaImagePath4e;
    }

    public void setLogoImagePath4e(String logoImagePath4e) {
        this.logoImagePath4e = logoImagePath4e;
    }

    public String getLogoImagePath4e() {
        return logoImagePath4e;
    }

    public void setSubLocation(String subLocation) {
        this.subLocation = subLocation;
    }

    public String getSubLocation() {
        return subLocation;
    }

    public void setSubLocation4e(String subLocation4e) {
        this.subLocation4e = subLocation4e;
    }

    public String getSubLocation4e() {
        return subLocation4e;
    }

    public void setInformacion(String informacion) {
        this.informacion = informacion;
    }

    public String getInformacion() {
        return informacion;
    }

    public void setTipoClnFis4e(String tipoClnFis4e) {
        this.tipoClnFis4e = tipoClnFis4e;
    }

    public String getTipoClnFis4e() {
        return tipoClnFis4e;
    }

    public void setOpcionPagoPath4e(String opcionPagoPath4e) {
        this.opcionPagoPath4e = opcionPagoPath4e;
    }

    public String getOpcionPagoPath4e() {
        return opcionPagoPath4e;
    }
}

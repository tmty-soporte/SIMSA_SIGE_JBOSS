package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class AreaComercialReportForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String colonia;
    private String claseCuenta;
    private String tipoCuenta;
    private String tipoEmpleado;
    private String subsistema;
    private String sector;
    private String manzanaInicial;
    private String manzanaFinal;
    private String mesesAdeudoInicial;
    private String mesesAdeudoFinal;
    private String anomalia;
    private String tarifa;
    private String giro;
    private String medidor;
    private String cicuitoHidraulico;
    private String diametro;
    private String consumoInicial;
    private String consumoFinal;
    private String pdf;
    private String importeInicial;
    private String importeFinal;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getColonia() {
        return colonia;
    }

    public void setClaseCuenta(String claseCuenta) {
        this.claseCuenta = claseCuenta;
    }

    public String getClaseCuenta() {
        return claseCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoEmpleado(String tipoEmpleado) {
        this.tipoEmpleado = tipoEmpleado;
    }

    public String getTipoEmpleado() {
        return tipoEmpleado;
    }

    public void setSubsistema(String subsistema) {
        this.subsistema = subsistema;
    }

    public String getSubsistema() {
        return subsistema;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getSector() {
        return sector;
    }

    public void setManzanaInicial(String manzanaInicial) {
        this.manzanaInicial = manzanaInicial;
    }

    public String getManzanaInicial() {
        return manzanaInicial;
    }

    public void setManzanaFinal(String manzanaFinal) {
        this.manzanaFinal = manzanaFinal;
    }

    public String getManzanaFinal() {
        return manzanaFinal;
    }

    public void setMesesAdeudoInicial(String mesesAdeudoInicial) {
        this.mesesAdeudoInicial = mesesAdeudoInicial;
    }

    public String getMesesAdeudoInicial() {
        return mesesAdeudoInicial;
    }

    public void setMesesAdeudoFinal(String mesesAdeudoFinal) {
        this.mesesAdeudoFinal = mesesAdeudoFinal;
    }

    public String getMesesAdeudoFinal() {
        return mesesAdeudoFinal;
    }

    public void setAnomalia(String anomalia) {
        this.anomalia = anomalia;
    }

    public String getAnomalia() {
        return anomalia;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setGiro(String giro) {
        this.giro = giro;
    }

    public String getGiro() {
        return giro;
    }

    public void setMedidor(String medidor) {
        this.medidor = medidor;
    }

    public String getMedidor() {
        return medidor;
    }

    public void setCicuitoHidraulico(String cicuitoHidraulico) {
        this.cicuitoHidraulico = cicuitoHidraulico;
    }

    public String getCicuitoHidraulico() {
        return cicuitoHidraulico;
    }

    public void setDiametro(String diametro) {
        this.diametro = diametro;
    }

    public String getDiametro() {
        return diametro;
    }

    public void setConsumoInicial(String consumoInicial) {
        this.consumoInicial = consumoInicial;
    }

    public String getConsumoInicial() {
        return consumoInicial;
    }

    public void setConsumoFinal(String consumoFinal) {
        this.consumoFinal = consumoFinal;
    }

    public String getConsumoFinal() {
        return consumoFinal;
    }

    public void setImporteInicial(String importeInicial) {
        this.importeInicial = importeInicial;
    }

    public String getImporteInicial() {
        return importeInicial;
    }

    public void setImporteFinal(String importeFinal) {
        this.importeFinal = importeFinal;
    }

    public String getImporteFinal() {
        return importeFinal;
    }

    public void setPdf(String pdf) {
        this.pdf = pdf;
    }

    public String getPdf() {
        return pdf;
    }
}


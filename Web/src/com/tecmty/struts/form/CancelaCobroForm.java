package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class CancelaCobroForm extends FormBase {
    private String cuentaCancelar;
    private String cuentaPagar;
    private String numeroCaja;
    private String idMaster;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        cuentaCancelar = null;
        cuentaPagar = null;
        numeroCaja = null;
        idMaster = null;
    }

    public void setCuentaCancelar(String cuentaCancelar) {
        this.cuentaCancelar = cuentaCancelar;
    }

    public String getCuentaCancelar() {
        return cuentaCancelar;
    }

    public void setCuentaPagar(String cuentaPagar) {
        this.cuentaPagar = cuentaPagar;
    }

    public String getCuentaPagar() {
        return cuentaPagar;
    }

    public void setNumeroCaja(String numeroCaja) {
        this.numeroCaja = numeroCaja;
    }

    public String getNumeroCaja() {
        return numeroCaja;
    }

    public void setIdMaster(String idMaster) {
        this.idMaster = idMaster;
    }

    public String getIdMaster() {
        return idMaster;
    }
}

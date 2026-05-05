package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class CondicionaCuentaForm extends FormBase {
    private String cuenta;
    private String periodo;
    private String motivo;
    private String ccmDescription;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        cuenta = null;
        motivo = null;
        periodo = null;
        ccmDescription = null;
    }


    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setCcmDescription(String ccmDescription) {
        this.ccmDescription = ccmDescription;
    }

    public String getCcmDescription() {
        return ccmDescription;
    }
}

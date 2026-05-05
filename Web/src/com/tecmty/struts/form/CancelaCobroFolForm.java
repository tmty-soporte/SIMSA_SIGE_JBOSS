package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class CancelaCobroFolForm extends FormBase {
    private String folioCancelar;
    private String numeroCaja;
    private String idMaster;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        folioCancelar = null;
        numeroCaja = null;
        idMaster = null;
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

    public void setFolioCancelar(String folioCancelar) {
        this.folioCancelar = folioCancelar;
    }

    public String getFolioCancelar() {
        return folioCancelar;
    }
}

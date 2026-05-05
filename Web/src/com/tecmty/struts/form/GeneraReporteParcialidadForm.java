package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class GeneraReporteParcialidadForm extends FormBase {
    private String cuenta;
    private String estatus;
    private String parcialidad;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        cuenta = null;
        estatus = null;
        parcialidad = null;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setParcialidad(String parcialidad) {
        this.parcialidad = parcialidad;
    }

    public String getParcialidad() {
        return parcialidad;
    }
}

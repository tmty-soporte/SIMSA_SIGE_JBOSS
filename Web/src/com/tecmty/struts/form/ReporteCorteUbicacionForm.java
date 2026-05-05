package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class ReporteCorteUbicacionForm extends FormBase {
    private String paylocId;
    private String fechaCorte;
    private String pk;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        paylocId = null;
        fechaCorte = null;
        pk = null;
    }

    public ActionErrors validate(ActionMapping mapping, 
                                 HttpServletRequest request) {
        return super.validate(mapping, request);
    }

    public void setPaylocId(String paylocId) {
        this.paylocId = paylocId;
    }

    public String getPaylocId() {
        return paylocId;
    }

    public void setFechaCorte(String fechaCorte) {
        this.fechaCorte = fechaCorte;
    }

    public String getFechaCorte() {
        return fechaCorte;
    }

    public void setPk(String pk) {
        this.pk = pk;
    }

    public String getPk() {
        return pk;
    }
}

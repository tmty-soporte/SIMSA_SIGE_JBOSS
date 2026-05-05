package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class ReporteCorteCajeraForm extends FormBase {
    private String cdskId;
    private String fechaCorte;
    private String hcdskId;
    private String pk;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        cdskId = null;
        fechaCorte = null;
        hcdskId = null;
        pk = null;
    }

    public ActionErrors validate(ActionMapping mapping, 
                                 HttpServletRequest request) {
        return super.validate(mapping, request);
    }

    public void setCdskId(String cdskId) {
        this.cdskId = cdskId;
    }

    public String getCdskId() {
        return cdskId;
    }

    public void setFechaCorte(String fechaCorte) {
        this.fechaCorte = fechaCorte;
    }

    public String getFechaCorte() {
        return fechaCorte;
    }

    public void setHcdskId(String hcdskId) {
        this.hcdskId = hcdskId;
    }

    public String getHcdskId() {
        return hcdskId;
    }

    public void setPk(String pk) {
        this.pk = pk;
    }

    public String getPk() {
        return pk;
    }
}

package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class CorteCajaForm extends FormBase {

    private String grupoConcepto;
    private String hcdskId;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        hcdskId = null;
    }

    public void setGrupoConcepto(String grupoConcepto) {
        this.grupoConcepto = grupoConcepto;
    }

    public String getGrupoConcepto() {
        return grupoConcepto;
    }

    public void setHcdskId(String hcdskId) {
        this.hcdskId = hcdskId;
    }

    public String getHcdskId() {
        return hcdskId;
    }
}

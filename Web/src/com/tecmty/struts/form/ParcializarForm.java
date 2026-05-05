package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class ParcializarForm extends FormBase {
    private String accId;
    private String plazo;
    private String porcentaje;
    private String comentarios;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        accId = null;
        plazo = null;
        porcentaje = null;
        comentarios = null;
        setAxn(null);
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setPlazo(String plazo) {
        this.plazo = plazo;
    }

    public String getPlazo() {
        return plazo;
    }

    public void setPorcentaje(String porcentaje) {
        this.porcentaje = porcentaje;
    }

    public String getPorcentaje() {
        return porcentaje;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public String getComentarios() {
        return comentarios;
    }
}

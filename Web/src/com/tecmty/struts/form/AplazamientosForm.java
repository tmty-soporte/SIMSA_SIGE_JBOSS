package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class AplazamientosForm extends FormBase {
    
    private String accId;
    private String diasAplazo;
    private String fechaAplazamiento;
    private String maxDias;
    private String reqAutoriz;
    private String fechaVenc;
    private String fechaMax;
    private String accIdAux;
    private String hdefId;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        accId = null;
        fechaAplazamiento = null;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setDiasAplazo(String diasAplazo) {
        this.diasAplazo = diasAplazo;
    }

    public String getDiasAplazo() {
        return diasAplazo;
    }

    public void setFechaAplazamiento(String fechaAplazamiento) {
        this.fechaAplazamiento = fechaAplazamiento;
    }

    public String getFechaAplazamiento() {
        return fechaAplazamiento;
    }

    public void setMaxDias(String maxDias) {
        this.maxDias = maxDias;
    }

    public String getMaxDias() {
        return maxDias;
    }

    public void setReqAutoriz(String reqAutoriz) {
        this.reqAutoriz = reqAutoriz;
    }

    public String getReqAutoriz() {
        return reqAutoriz;
    }

    public void setFechaVenc(String fechaVenc) {
        this.fechaVenc = fechaVenc;
    }

    public String getFechaVenc() {
        return fechaVenc;
    }

    public void setFechaMax(String fechaMax) {
        this.fechaMax = fechaMax;
    }

    public String getFechaMax() {
        return fechaMax;
    }

    public void setAccIdAux(String accIdAux) {
        this.accIdAux = accIdAux;
    }

    public String getAccIdAux() {
        return accIdAux;
    }

    public void setHdefId(String hdefId) {
        this.hdefId = hdefId;
    }

    public String getHdefId() {
        return hdefId;
    }
}

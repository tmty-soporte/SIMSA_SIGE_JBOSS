package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class GeneraPDFForm extends FormBase {
    private String accId;
    private String periodo;
    private String subsistema;
    private String sector;
    private String movId;
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        accId = null;
        periodo = null;
        movId = null;
        setAxn(null);
    }
    
    public String getSubsistema() {
        return subsistema;
    }
    
    public String getSector() {
        return sector;
    }

    public GeneraPDFForm() {
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }


    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setMovId(String movId) {
        this.movId = movId;
    }

    public String getMovId() {
        return movId;
    }

    public void setSubsistema(String subsistema) {
        this.subsistema = subsistema;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }
}

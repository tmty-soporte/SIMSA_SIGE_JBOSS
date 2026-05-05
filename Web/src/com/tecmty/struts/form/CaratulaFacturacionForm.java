package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CaratulaFacturacionForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String subsistema;
    private String sector;
    private String periodo;
    private String bandera;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        subsistema = null;
        sector = null;
        periodo = null;
        setAxn(null);
    }


    public void setSubsistema(String subsistema) {
        this.subsistema = subsistema;
    }

    public String getSubsistema() {
        return subsistema;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getSector() {
        return sector;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setBandera(String bandera) {
        this.bandera = bandera;
    }

    public String getBandera() {
        return bandera;
    }
}


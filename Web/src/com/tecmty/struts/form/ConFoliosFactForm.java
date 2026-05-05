package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class ConFoliosFactForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String folio;
    private String fraccionamiento;
    private String constructor;
    private String estatus;
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
    }
    
    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getFolio() {
        return folio;
    }

    public void setFraccionamiento(String fraccionamiento) {
        this.fraccionamiento = fraccionamiento;
    }

    public String getFraccionamiento() {
        return fraccionamiento;
    }

    public void setConstructor(String constructor) {
        this.constructor = constructor;
    }

    public String getConstructor() {
        return constructor;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public String getEstatus() {
        return estatus;
    }
}


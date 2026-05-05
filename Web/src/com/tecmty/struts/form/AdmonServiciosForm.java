package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class AdmonServiciosForm extends FormBase {
    private static Log log = LogFactory.getLog(AdmonServiciosForm.class);

    private String accId;
    private String cuenta;
    private String[] incluidos;
    private String[] noIncluidos;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        accId = null;
        cuenta = null;
        incluidos = null;
        noIncluidos = null;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setIncluidos(String[] incluidos) {
        this.incluidos = incluidos;
    }

    public String[] getIncluidos() {
        return incluidos;
    }

    public void setNoIncluidos(String[] noIncluidos) {
        this.noIncluidos = noIncluidos;
    }

    public String[] getNoIncluidos() {
        return noIncluidos;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }
}

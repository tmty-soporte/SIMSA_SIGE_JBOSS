package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class DomiciliacionForm extends FormBase {
    private String subId;
    private String secId;
    private String bankId;
    private String cuenta;
    private String archivo;
    private String newArchivo;
    
    private String bankIdr;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        subId = null;
        secId = null;
        bankId = null;
        cuenta = null;
        archivo = null;
        newArchivo = null;
        
        bankIdr = null;
    }

    public ActionErrors validate(ActionMapping mapping, 
                                 HttpServletRequest request) {
        return super.validate(mapping, request);
    }


    public void setSubId(String subId) {
        this.subId = subId;
    }

    public String getSubId() {
        return subId;
    }

    public void setSecId(String secId) {
        this.secId = secId;
    }

    public String getSecId() {
        return secId;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }

    public String getBankId() {
        return bankId;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setNewArchivo(String newArchivo) {
        this.newArchivo = newArchivo;
    }

    public String getNewArchivo() {
        return newArchivo;
    }
    
    public void setBankIdr(String bankIdr) {
        this.bankIdr = bankIdr;
    }

    public String getBankIdr() {
        return bankIdr;
    }
}

package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class PrecioCancelacionContratoForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String dmtId;
    private String dmtId4e;
    private String dmtIdAux;
    private String conId;
    private String conId4e;
    private String conIdAux;
    private String concepto;
    private String diametro;
    

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        dmtId4e = null;
        conId4e = null;
        dmtIdAux = null;
        conIdAux = null;

        setAxn(null);
       
    }


    public void setDmtId(String dmtId) {
        this.dmtId = dmtId;
    }

    public String getDmtId() {
        return dmtId;
    }

    public void setDmtId4e(String dmtId4e) {
        this.dmtId4e = dmtId4e;
    }

    public String getDmtId4e() {
        return dmtId4e;
    }

    public void setConId(String conId) {
        this.conId = conId;
    }

    public String getConId() {
        return conId;
    }

    public void setConId4e(String conId4e) {
        this.conId4e = conId4e;
    }

    public String getConId4e() {
        return conId4e;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setDiametro(String diametro) {
        this.diametro = diametro;
    }

    public String getDiametro() {
        return diametro;
    }

    public void setDmtIdAux(String dmtIdAux) {
        this.dmtIdAux = dmtIdAux;
    }

    public String getDmtIdAux() {
        return dmtIdAux;
    }


    public void setConIdAux(String conIdAux) {
        this.conIdAux = conIdAux;
    }

    public String getConIdAux() {
        return conIdAux;
    }
}


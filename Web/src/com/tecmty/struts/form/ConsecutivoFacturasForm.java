package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;

public class ConsecutivoFacturasForm extends FormBase{
    private static Log log = LogFactory.getLog(UserForm.class);
    
    private String periodo;
    private String tarifa;
    private String pdf;
    
    public void setLog(Log log) {
        this.log = log;
    }
    public Log getLog() {
        return log;
    }
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        tarifa = null;
        periodo = null;
    }
    
    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }
    public String getPeriodo() {
        return periodo;
    }
    
    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }
    public String getTarifa() {
        return tarifa;
    }
    
    public void setPdf(String pdf) {
        this.pdf = pdf;
    }
    public String getPdf() {
        return pdf;
    }
}

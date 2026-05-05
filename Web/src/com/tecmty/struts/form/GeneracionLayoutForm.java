package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class GeneracionLayoutForm extends FormBase {
    private static Log log = LogFactory.getLog(GeneracionLayoutForm.class);
    
    private String tipoLayout;
    private String fechaInicial;
    private String fechaFin;
    private String visitDate4e;
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        tipoLayout= null;
        fechaInicial = null;
        fechaFin = null;
        visitDate4e = null;
    }
    public GeneracionLayoutForm() {
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setFechaInicial(String fechaInicial) {
        this.fechaInicial = fechaInicial;
    }

    public String getFechaInicial() {
        return fechaInicial;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setVisitDate4e(String visitDate4e) {
        this.visitDate4e = visitDate4e;
    }

    public String getVisitDate4e() {
        return visitDate4e;
    }

    public void setTipoLayout(String tipoLayout) {
        this.tipoLayout = tipoLayout;
    }

    public String getTipoLayout() {
        return tipoLayout;
    }
}

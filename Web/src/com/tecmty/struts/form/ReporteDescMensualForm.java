package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class ReporteDescMensualForm extends FormBase {
    
    public String fechaInicial;
    public String fechaFinal;
    public String rteId;
    public String rteDescription;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        
    }

    public ActionErrors validate(ActionMapping mapping, 
                                 HttpServletRequest request) {
        return super.validate(mapping, request);
    }


    public void setFechaInicial(String fechaInicial) {
        this.fechaInicial = fechaInicial;
    }

    public String getFechaInicial() {
        return fechaInicial;
    }

    public void setFechaFinal(String fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getFechaFinal() {
        return fechaFinal;
    }

    public void setRteId(String rteId) {
        this.rteId = rteId;
    }

    public String getRteId() {
        return rteId;
    }

    public void setRteDescription(String rteDescription) {
        this.rteDescription = rteDescription;
    }

    public String getRteDescription() {
        return rteDescription;
    }
}

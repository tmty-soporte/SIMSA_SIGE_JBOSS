package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatConceptosGruposForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String gruposConceptosId;
    private String prioridad;
    private String descripcion;
    private String gruposConceptosId4e;
    private String prioridad4e;
    private String descripcion4e;
    private String system;
    private String system4e;
    private String modulo4e;
    private String ordenpresentacion4e;
    private String identificadorpresentacion4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        gruposConceptosId4e = null;
        prioridad4e = null;
        descripcion4e = null;
        modulo4e = null;
        ordenpresentacion4e = null;
        identificadorpresentacion4e = null;
        setAxn(null);
    }


    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setPrioridad4e(String prioridad4e) {
        this.prioridad4e = prioridad4e;
    }

    public String getPrioridad4e() {
        return prioridad4e;
    }

    public void setDescripcion4e(String descripcion4e) {
        this.descripcion4e = descripcion4e;
    }

    public String getDescripcion4e() {
        return descripcion4e;
    }


    public void setGruposConceptosId(String gruposConceptosId) {
        this.gruposConceptosId = gruposConceptosId;
    }

    public String getGruposConceptosId() {
        return gruposConceptosId;
    }

    public void setGruposConceptosId4e(String gruposConceptosId4e) {
        this.gruposConceptosId4e = gruposConceptosId4e;
    }

    public String getGruposConceptosId4e() {
        return gruposConceptosId4e;
    }

    public void setSystem(String system) {
        this.system = system;
    }

    public String getSystem() {
        return system;
    }

    public void setSystem4e(String system4e) {
        this.system4e = system4e;
    }

    public String getSystem4e() {
        return system4e;
    }

    public void setModulo4e(String modulo4e) {
        this.modulo4e = modulo4e;
    }

    public String getModulo4e() {
        return modulo4e;
    }

    public void setOrdenpresentacion4e(String ordenpresentacion4e) {
        this.ordenpresentacion4e = ordenpresentacion4e;
    }

    public String getOrdenpresentacion4e() {
        return ordenpresentacion4e;
    }

    public void setIdentificadorpresentacion4e(String identificadorpresentacion4e) {
        this.identificadorpresentacion4e = identificadorpresentacion4e;
    }

    public String getIdentificadorpresentacion4e() {
        return identificadorpresentacion4e;
    }
}


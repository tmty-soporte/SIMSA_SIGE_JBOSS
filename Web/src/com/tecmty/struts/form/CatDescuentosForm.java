package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatDescuentosForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String descuentoId;
    private String descripcion;
    private String descuentoId4e;
    private String descripcion4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        descuentoId4e = null;
        descripcion4e = null;
        setAxn(null);
    }

    public void setDescuentoId(String descuentoId) {
        this.descuentoId = descuentoId;
    }

    public String getDescuentoId() {
        return descuentoId;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescuentoId4e(String descuentoId4e) {
        this.descuentoId4e = descuentoId4e;
    }

    public String getDescuentoId4e() {
        return descuentoId4e;
    }

    public void setDescripcion4e(String descripcion4e) {
        this.descripcion4e = descripcion4e;
    }

    public String getDescripcion4e() {
        return descripcion4e;
    }
}


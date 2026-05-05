package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CargaFactoresForm extends FormBase {
    private static Log log = LogFactory.getLog(CargaFactoresForm.class);
    private String archivo;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        archivo = null;
        setAxn(null);
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public String getArchivo() {
        return archivo;
    }
}

package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatAnomaliesInfoForm extends FormBase {
    private static Log log = LogFactory.getLog(CatGirosForm.class);

    private String anmInfoId;
    private String anmInfoId4e;
    private String anmInfoEquiv;
    private String anmInfoEquiv4e;
    private String anmInfoDescripcion;
    private String anmInfoDescripcion4e;
    private String anmInfoStatus;
    private String anmInfoStatus4e;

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

    public void setAnmInfoId(String anmInfoId) {
        this.anmInfoId = anmInfoId;
    }

    public String getAnmInfoId() {
        return anmInfoId;
    }

    public void setAnmInfoId4e(String anmInfoId4e) {
        this.anmInfoId4e = anmInfoId4e;
    }

    public String getAnmInfoId4e() {
        return anmInfoId4e;
    }

    public void setAnmInfoEquiv(String anmInfoEquiv) {
        this.anmInfoEquiv = anmInfoEquiv;
    }

    public String getAnmInfoEquiv() {
        return anmInfoEquiv;
    }

    public void setAnmInfoEquiv4e(String anmInfoEquiv4e) {
        this.anmInfoEquiv4e = anmInfoEquiv4e;
    }

    public String getAnmInfoEquiv4e() {
        return anmInfoEquiv4e;
    }

    public void setAnmInfoDescripcion(String anmInfoDescripcion) {
        this.anmInfoDescripcion = anmInfoDescripcion;
    }

    public String getAnmInfoDescripcion() {
        return anmInfoDescripcion;
    }

    public void setAnmInfoDescripcion4e(String anmInfoDescripcion4e) {
        this.anmInfoDescripcion4e = anmInfoDescripcion4e;
    }

    public String getAnmInfoDescripcion4e() {
        return anmInfoDescripcion4e;
    }

    public void setAnmInfoStatus(String anmInfoStatus) {
        this.anmInfoStatus = anmInfoStatus;
    }

    public String getAnmInfoStatus() {
        return anmInfoStatus;
    }

    public void setAnmInfoStatus4e(String anmInfoStatus4e) {
        this.anmInfoStatus4e = anmInfoStatus4e;
    }

    public String getAnmInfoStatus4e() {
        return anmInfoStatus4e;
    }
}

package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatAnomaliasForm extends FormBase {
    private static Log log = LogFactory.getLog(CatAnomaliasForm.class);

    private String anmId;
    private String anmEquiv;
    private String anmDescription;
    private String anmStatus;
    private String anmId4e;
    private String anmEquiv4e;
    private String anmDescription4e;
    private String anmStatus4e;
    private String modulo4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setAnmId(String anmId) {
        this.anmId = anmId;
    }

    public String getAnmId() {
        return anmId;
    }

    public void setAnmEquiv(String anmEquiv) {
        this.anmEquiv = anmEquiv;
    }

    public String getAnmEquiv() {
        return anmEquiv;
    }

    public void setAnmDescription(String anmDescription) {
        this.anmDescription = anmDescription;
    }

    public String getAnmDescription() {
        return anmDescription;
    }

    public void setAnmStatus(String anmStatus) {
        this.anmStatus = anmStatus;
    }

    public String getAnmStatus() {
        return anmStatus;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        anmId4e = null;
        anmEquiv4e = null;
        anmDescription4e = null;
        anmStatus4e = null;
        setAxn(null);
    }

    public void setAnmId4e(String anmId4e) {
        this.anmId4e = anmId4e;
    }

    public String getAnmId4e() {
        return anmId4e;
    }

    public void setAnmEquiv4e(String anmEquiv4e) {
        this.anmEquiv4e = anmEquiv4e;
    }

    public String getAnmEquiv4e() {
        return anmEquiv4e;
    }

    public void setAnmDescription4e(String anmDescription4e) {
        this.anmDescription4e = anmDescription4e;
    }

    public String getAnmDescription4e() {
        return anmDescription4e;
    }

    public void setAnmStatus4e(String anmStatus4e) {
        this.anmStatus4e = anmStatus4e;
    }

    public String getAnmStatus4e() {
        return anmStatus4e;
    }

    public void setModulo4e(String modulo4e) {
        this.modulo4e = modulo4e;
    }

    public String getModulo4e() {
        return modulo4e;
    }
}

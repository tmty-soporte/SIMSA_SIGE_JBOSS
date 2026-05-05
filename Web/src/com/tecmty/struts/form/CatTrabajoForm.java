package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatTrabajoForm extends FormBase {
    private static Log log = LogFactory.getLog(CatTrabajoForm.class);

    private String trbId;
    private String trbDescription;
    private String trbStatus;
    private String trbId4e;
    private String trbDescription4e;
    private String trbStatus4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setTrbId(String trbId) {
        this.trbId = trbId;
    }

    public String getTrbId() {
        return trbId;
    }


    public void setTrbDescription(String trbDescription) {
        this.trbDescription = trbDescription;
    }

    public String getTrbDescription() {
        return trbDescription;
    }

    public void setTrbStatus(String trbStatus) {
        this.trbStatus = trbStatus;
    }

    public String getTrbStatus() {
        return trbStatus;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        trbId4e = null;
        trbDescription4e = null;
        trbStatus4e = null;
        setAxn(null);
    }

    public void setTrbId4e(String trbId4e) {
        this.trbId4e = trbId4e;
    }

    public String getTrbId4e() {
        return trbId4e;
    }


    public void setTrbDescription4e(String trbDescription4e) {
        this.trbDescription4e = trbDescription4e;
    }

    public String getTrbDescription4e() {
        return trbDescription4e;
    }

    public void setTrbStatus4e(String trbStatus4e) {
        this.trbStatus4e = trbStatus4e;
    }

    public String getTrbStatus4e() {
        return trbStatus4e;
    }
}

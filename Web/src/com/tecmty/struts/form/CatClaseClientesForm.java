package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatClaseClientesForm extends FormBase {
    private static Log log = LogFactory.getLog(CatClaseClientesForm.class);

    private String cacId;
    private String cacDescription;
    private String cacStatus;
    private String cacId4e;
    private String cacDescription4e;
    private String cacStatus4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        cacId4e = null;
        cacDescription4e = null;
        cacStatus4e = null;
        setAxn(null);
    }

    public void setCacDescription(String cacDescription) {
        this.cacDescription = cacDescription;
    }

    public String getCacDescription() {
        return cacDescription;
    }

    public void setCacStatus(String cacStatus) {
        this.cacStatus = cacStatus;
    }

    public String getCacStatus() {
        return cacStatus;
    }

    public void setCacId4e(String cacId4e) {
        this.cacId4e = cacId4e;
    }

    public String getCacId4e() {
        return cacId4e;
    }

    public void setCacDescription4e(String cacDescription4e) {
        this.cacDescription4e = cacDescription4e;
    }

    public String getCacDescription4e() {
        return cacDescription4e;
    }

    public void setCacStatus4e(String cacStatus4e) {
        this.cacStatus4e = cacStatus4e;
    }

    public String getCacStatus4e() {
        return cacStatus4e;
    }

    public void setCacId(String cacId) {
        this.cacId = cacId;
    }

    public String getCacId() {
        return cacId;
    }
}


package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatMedidoresForm extends FormBase {
    private static Log log = LogFactory.getLog(CatMedidoresForm.class);

    private String medId;
    private String medDescription;
    private String medStatus;
    private String medId4e;
    private String medDescription4e;
    private String medStatus4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setMedId(String medId) {
        this.medId = medId;
    }

    public String getMedId() {
        return medId;
    }

    public void setMedDescription(String medDescription) {
        this.medDescription = medDescription;
    }

    public String getMedDescription() {
        return medDescription;
    }

    public void setMedStatus(String medStatus) {
        this.medStatus = medStatus;
    }

    public String getMedStatus() {
        return medStatus;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        medId4e = null;
        medDescription4e = null;
        medStatus4e = null;
        setAxn(null);
    }

    public void setMedId4e(String medId4e) {
        this.medId4e = medId4e;
    }

    public String getMedId4e() {
        return medId4e;
    }

    public void setMedDescription4e(String medDescription4e) {
        this.medDescription4e = medDescription4e;
    }

    public String getMedDescription4e() {
        return medDescription4e;
    }

    public void setMedStatus4e(String medStatus4e) {
        this.medStatus4e = medStatus4e;
    }

    public String getMedStatus4e() {
        return medStatus4e;
    }
}


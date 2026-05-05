package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatConditionalMotiveForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String ccmId;
    private String ccmDescription;
    private String ccmId4e;
    private String ccmDescription4e;
    private String ccmStatus;
    private String ccmStatus4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        ccmId4e = null;
        ccmDescription4e = null;
        setAxn(null);
        ccmStatus4e = null;
    }

    public void setCcmId(String ccmId) {
        this.ccmId = ccmId;
    }

    public String getCcmId() {
        return ccmId;
    }

    public void setCcmDescription(String ccmDescription) {
        this.ccmDescription = ccmDescription;
    }

    public String getCcmDescription() {
        return ccmDescription;
    }

    public void setCcmId4e(String ccmId4e) {
        this.ccmId4e = ccmId4e;
    }

    public String getCcmId4e() {
        return ccmId4e;
    }

    public void setCcmDescription4e(String ccmDescription4e) {
        this.ccmDescription4e = ccmDescription4e;
    }

    public String getCcmDescription4e() {
        return ccmDescription4e;
    }

    public void setCcmStatus(String ccmStatus) {
        this.ccmStatus = ccmStatus;
    }

    public String getCcmStatus() {
        return ccmStatus;
    }

    public void setCcmStatus4e(String ccmStatus4e) {
        this.ccmStatus4e = ccmStatus4e;
    }

    public String getCcmStatus4e() {
        return ccmStatus4e;
    }
}

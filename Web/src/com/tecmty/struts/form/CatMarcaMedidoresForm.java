package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatMarcaMedidoresForm extends FormBase {
    private static Log log = LogFactory.getLog(CatMarcaMedidoresForm.class);

    private String mbrId;
    private String mbrDescription;
    private String mbrStatus;
    private String mbrId4e;
    private String mbrDescription4e;
    private String mbrStatus4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setMbrId(String mbrId) {
        this.mbrId = mbrId;
    }

    public String getMbrId() {
        return mbrId;
    }

    public void setMbrDescription(String mbrDescription) {
        this.mbrDescription = mbrDescription;
    }

    public String getMbrDescription() {
        return mbrDescription;
    }

    public void setMbrStatus(String mbrStatus) {
        this.mbrStatus = mbrStatus;
    }

    public String getMbrStatus() {
        return mbrStatus;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        mbrId4e = null;
        mbrDescription4e = null;
        mbrStatus4e = null;
        setAxn(null);
    }

    public void setMbrId4e(String mbrId4e) {
        this.mbrId4e = mbrId4e;
    }

    public String getMbrId4e() {
        return mbrId4e;
    }

    public void setMbrDescription4e(String mbrDescription4e) {
        this.mbrDescription4e = mbrDescription4e;
    }

    public String getMbrDescription4e() {
        return mbrDescription4e;
    }

    public void setMbrStatus4e(String mbrStatus4e) {
        this.mbrStatus4e = mbrStatus4e;
    }

    public String getMbrStatus4e() {
        return mbrStatus4e;
    }
}


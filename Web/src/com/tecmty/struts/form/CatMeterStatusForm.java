package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatMeterStatusForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);
    
    private String mtsId;
    private String mtsId4e;
    private String mtsDescription;
    private String mtsDescription4e;
    
    
    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        mtsId4e = null;
        mtsDescription4e= null;
        setAxn(null);
    }

    public void setMtsId(String mtsId) {
        this.mtsId = mtsId;
    }

    public String getMtsId() {
        return mtsId;
    }

    public void setMtsId4e(String mtsId4e) {
        this.mtsId4e = mtsId4e;
    }

    public String getMtsId4e() {
        return mtsId4e;
    }

    public void setMtsDescription(String mtsDescription) {
        this.mtsDescription = mtsDescription;
    }

    public String getMtsDescription() {
        return mtsDescription;
    }

    public void setMtsDescription4e(String mtsDescription4e) {
        this.mtsDescription4e = mtsDescription4e;
    }

    public String getMtsDescription4e() {
        return mtsDescription4e;
    }
}

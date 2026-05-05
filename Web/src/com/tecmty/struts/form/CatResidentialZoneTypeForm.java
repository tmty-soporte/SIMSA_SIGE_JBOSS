package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatResidentialZoneTypeForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);
    
    private String rznId;
    private String rznDescription;   
    private String rznId4e;
    private String rznDescription4e;    


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        rznId4e = null;
        rznDescription4e = null;        
        setAxn(null);
    }

    public void setRznId(String rznId) {
        this.rznId = rznId;
    }

    public String getRznId() {
        return rznId;
    }

    public void setRznDescription(String rznDescription) {
        this.rznDescription = rznDescription;
    }

    public String getRznDescription() {
        return rznDescription;
    }

    public void setRznId4e(String rznId4e) {
        this.rznId4e = rznId4e;
    }

    public String getRznId4e() {
        return rznId4e;
    }

    public void setRznDescription4e(String rznDescription4e) {
        this.rznDescription4e = rznDescription4e;
    }

    public String getRznDescription4e() {
        return rznDescription4e;
    }
}


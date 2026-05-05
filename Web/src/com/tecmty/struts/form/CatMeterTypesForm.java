package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatMeterTypesForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);
    
    private String mtypDescription;
    private String mtypId;
    private String mtypDescription4e;
    private String mtypId4e;
    
    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        mtypId4e = null;
        mtypDescription4e= null;
        setAxn(null);
    }
    public void setMtypDescription(String mtypDescription) {
        this.mtypDescription = mtypDescription;
    }

    public String getMtypDescription() {
        return mtypDescription;
    }

    public void setMtypId(String mtypId) {
        this.mtypId = mtypId;
    }

    public String getMtypId() {
        return mtypId;
    }

    public void setMtypDescription4e(String mtypDescription4e) {
        this.mtypDescription4e = mtypDescription4e;
    }

    public String getMtypDescription4e() {
        return mtypDescription4e;
    }

    public void setMtypId4e(String mtypId4e) {
        this.mtypId4e = mtypId4e;
    }

    public String getMtypId4e() {
        return mtypId4e;
    }
}

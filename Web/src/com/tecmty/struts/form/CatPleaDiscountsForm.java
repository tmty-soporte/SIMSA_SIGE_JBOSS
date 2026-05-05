package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatPleaDiscountsForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);
    
    private String pdiscId;
    private String pdiscDescription;
    private String pdiscStatus;
    private String pdiscEquiv;
    private String pdiscId4e;
    private String pdiscDescription4e;
    private String pdiscStatus4e;
    private String pdiscEquiv4e;
    


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        pdiscId4e = null;
        pdiscDescription4e = null;
        pdiscStatus4e = null;
        pdiscEquiv4e = null;    
        setAxn(null);
    }


    public void setPdiscId(String pdiscId) {
        this.pdiscId = pdiscId;
    }

    public String getPdiscId() {
        return pdiscId;
    }

    public void setPdiscDescription(String pdiscDescription) {
        this.pdiscDescription = pdiscDescription;
    }

    public String getPdiscDescription() {
        return pdiscDescription;
    }

    public void setPdiscId4e(String pdiscId4e) {
        this.pdiscId4e = pdiscId4e;
    }

    public String getPdiscId4e() {
        return pdiscId4e;
    }

    public void setPdiscDescription4e(String pdiscDescription4e) {
        this.pdiscDescription4e = pdiscDescription4e;
    }

    public String getPdiscDescription4e() {
        return pdiscDescription4e;
    }

    public void setPdiscStatus(String pdiscStatus) {
        this.pdiscStatus = pdiscStatus;
    }

    public String getPdiscStatus() {
        return pdiscStatus;
    }

    public void setPdiscStatus4e(String pdiscStatus4e) {
        this.pdiscStatus4e = pdiscStatus4e;
    }

    public String getPdiscStatus4e() {
        return pdiscStatus4e;
    }
    
    public void setPdiscEquiv(String pdiscEquiv) {
        this.pdiscEquiv = pdiscEquiv;
    }

    public String getPdiscEquiv() {
        return pdiscEquiv;
    }
    
    public void setPdiscEquiv4e(String pdiscEquiv4e) {
        this.pdiscEquiv4e = pdiscEquiv4e;
    }

    public String getPdiscEquiv4e() {
        return pdiscEquiv4e;
    }

}


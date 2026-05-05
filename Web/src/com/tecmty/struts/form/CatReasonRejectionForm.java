package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatReasonRejectionForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);
    
    private String rsnrId;
    private String rsnrDescription;
    private String rsnrStatus;    
    private String rsnrId4e;
    private String rsnrDescription4e;
    private String rsnrStatus4e;
    private String rsnrIdAux;
    


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        rsnrId4e = null;
        rsnrDescription4e = null;
        rsnrStatus4e = null;   
        setAxn(null);
    }


    public void setRsnrId(String rsnrId) {
        this.rsnrId = rsnrId;
    }

    public String getRsnrId() {
        return rsnrId;
    }

    public void setRsnrDescription(String rsnrDescription) {
        this.rsnrDescription = rsnrDescription;
    }

    public String getRsnrDescription() {
        return rsnrDescription;
    }

    public void setRsnrId4e(String rsnrId4e) {
        this.rsnrId4e = rsnrId4e;
    }

    public String getRsnrId4e() {
        return rsnrId4e;
    }

    public void setRsnrDescription4e(String rsnrDescription4e) {
        this.rsnrDescription4e = rsnrDescription4e;
    }

    public String getRsnrDescription4e() {
        return rsnrDescription4e;
    }

    public void setRsnrStatus(String rsnrStatus) {
        this.rsnrStatus = rsnrStatus;
    }

    public String getRsnrStatus() {
        return rsnrStatus;
    }

    public void setRsnrStatus4e(String rsnrStatus4e) {
        this.rsnrStatus4e = rsnrStatus4e;
    }

    public String getRsnrStatus4e() {
        return rsnrStatus4e;
    }

    public void setRsnrIdAux(String rsnrIdAux) {
        this.rsnrIdAux = rsnrIdAux;
    }

    public String getRsnrIdAux() {
        return rsnrIdAux;
    }
}


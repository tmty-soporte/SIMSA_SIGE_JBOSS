package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatTipoCalleForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String sttId;
    private String sttId4e;
    private String sttDescription;
    private String sttDescription4e;   
    private String sttEquiv;   
    private String sttEquiv4e;   


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

       sttId4e = null;
       sttDescription4e = null;
        sttEquiv4e=null;
        setAxn(null);
       
    }


    public void setSttId(String sttId) {
        this.sttId = sttId;
    }

    public String getSttId() {
        return sttId;
    }

    public void setSttId4e(String sttId4e) {
        this.sttId4e = sttId4e;
    }

    public String getSttId4e() {
        return sttId4e;
    }

    public void setSttDescription(String sttDescription) {
        this.sttDescription = sttDescription;
    }

    public String getSttDescription() {
        return sttDescription;
    }

    public void setSttDescription4e(String sttDescription4e) {
        this.sttDescription4e = sttDescription4e;
    }

    public String getSttDescription4e() {
        return sttDescription4e;
    }

    public void setSttEquiv(String sttEquiv) {
        this.sttEquiv = sttEquiv;
    }

    public String getSttEquiv() {
        return sttEquiv;
    }

    public void setSttEquiv4e(String sttEquiv4e) {
        this.sttEquiv4e = sttEquiv4e;
    }

    public String getSttEquiv4e() {
        return sttEquiv4e;
    }
}


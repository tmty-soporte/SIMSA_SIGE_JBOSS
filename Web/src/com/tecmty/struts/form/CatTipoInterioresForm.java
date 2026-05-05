package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatTipoInterioresForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String citId;
    private String citId4e;
    private String citName;
    private String citName4e;   


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

       citId4e = null;
       citName4e = null;
        setAxn(null);
       
    }


    public void setCitId(String citId) {
        this.citId = citId;
    }

    public String getCitId() {
        return citId;
    }

    public void setCitId4e(String citId4e) {
        this.citId4e = citId4e;
    }

    public String getCitId4e() {
        return citId4e;
    }

    public void setCitName(String citName) {
        this.citName = citName;
    }

    public String getCitName() {
        return citName;
    }

    public void setCitName4e(String citName4e) {
        this.citName4e = citName4e;
    }

    public String getCitName4e() {
        return citName4e;
    }
}


package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class ApplicationsForm extends FormBase {
    private static Log log = LogFactory.getLog(ApplicationsForm.class);

    private String appId;
    private String appName;
    private String appStatus;
    private String appId4e;
    private String appName4e;
    private String appStatus4e;


    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppStatus(String appStatus) {
        this.appStatus = appStatus;
    }

    public String getAppStatus() {
        return appStatus;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        appId4e = null;
        appName4e = null;
        appStatus4e = null;
        setAxn(null);
    }

    /* public ActionErrors validate(ActionMapping mapping,
                                 HttpServletRequest request) {


        ActionErrors x = new ActionErrors();
        try {
            Long.parseLong(appId);
        } catch (NumberFormatException e) {
            x.add("ERRORES", new ActionMessage("El dato debe ser numérico"));
        }
        return x;
    }*/


    public void setAppId4e(String appId4e) {
        this.appId4e = appId4e;
    }

    public String getAppId4e() {
        return appId4e;
    }

    public void setAppName4e(String appName4e) {
        this.appName4e = appName4e;
    }

    public String getAppName4e() {
        return appName4e;
    }

    public void setAppStatus4e(String appStatus4e) {
        this.appStatus4e = appStatus4e;
    }

    public String getAppStatus4e() {
        return appStatus4e;
    }
}

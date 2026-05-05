package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class ModulesForm extends FormBase {
    private static Log log = LogFactory.getLog(ModulesForm.class);

    private String appId;
    private String modId;
    private String modName;
    private String modStatus;
    private String appId4e;
    private String modId4e;
    private String modName4e;
    private String modStatus4e;


    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getAppId() {
        return appId;
    }

    public void setModId(String modId) {
        this.modId = modId;
    }

    public String getModId() {
        return modId;
    }

    public void setModName(String modName) {
        this.modName = modName;
    }

    public String getModName() {
        return modName;
    }

    public void setModStatus(String modStatus) {
        this.modStatus = modStatus;
    }

    public String getModStatus() {
        return modStatus;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        modId4e = null;
        appId4e = null;
        modName4e = null;
        modStatus4e = null;
        setAxn(null);
    }

    public void setAppId4e(String appId4e) {
        this.appId4e = appId4e;
    }

    public String getAppId4e() {
        return appId4e;
    }

    public void setModId4e(String modId4e) {
        this.modId4e = modId4e;
    }

    public String getModId4e() {
        return modId4e;
    }

    public void setModName4e(String modName4e) {
        this.modName4e = modName4e;
    }

    public String getModName4e() {
        return modName4e;
    }

    public void setModStatus4e(String modStatus4e) {
        this.modStatus4e = modStatus4e;
    }

    public String getModStatus4e() {
        return modStatus4e;
    }
}

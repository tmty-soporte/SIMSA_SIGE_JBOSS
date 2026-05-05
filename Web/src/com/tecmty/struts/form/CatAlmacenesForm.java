package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatAlmacenesForm extends FormBase {
    private static Log log = LogFactory.getLog(CatAlmacenesForm.class);

    private String wrhId;
    private String wrhDescription;
    private String wrhStatus;
    private String wrhId4e;
    private String wrhDescription4e;
    private String wrhStatus4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        wrhId4e = null;
        wrhDescription4e = null;
        wrhStatus4e = null;
        setAxn(null);
    }

    public void setWrhId(String wrhId) {
        this.wrhId = wrhId;
    }

    public String getWrhId() {
        return wrhId;
    }

    public void setWrhDescription(String wrhDescription) {
        this.wrhDescription = wrhDescription;
    }

    public String getWrhDescription() {
        return wrhDescription;
    }

    public void setWrhStatus(String wrhStatus) {
        this.wrhStatus = wrhStatus;
    }

    public String getWrhStatus() {
        return wrhStatus;
    }

    public void setWrhId4e(String wrhId4e) {
        this.wrhId4e = wrhId4e;
    }

    public String getWrhId4e() {
        return wrhId4e;
    }

    public void setWrhDescription4e(String wrhDescription4e) {
        this.wrhDescription4e = wrhDescription4e;
    }

    public String getWrhDescription4e() {
        return wrhDescription4e;
    }

    public void setWrhStatus4e(String wrhStatus4e) {
        this.wrhStatus4e = wrhStatus4e;
    }

    public String getWrhStatus4e() {
        return wrhStatus4e;
    }
}

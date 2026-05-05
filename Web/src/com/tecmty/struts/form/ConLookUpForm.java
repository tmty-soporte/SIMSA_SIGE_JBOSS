package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class ConLookUpForm extends FormBase {
    private static Log log = LogFactory.getLog(ConLookUpForm.class);

    private String conDescription;
    private String congTypeFilter;
    private String congId;

    private String actionRet;
    private String axnRet;
    private String fieldRet;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        conDescription = null;
    }

    public void setActionRet(String actionRet) {
        this.actionRet = actionRet;
    }

    public String getActionRet() {
        return actionRet;
    }

    public void setAxnRet(String axnRet) {
        this.axnRet = axnRet;
    }

    public String getAxnRet() {
        return axnRet;
    }

    public void setFieldRet(String fieldRet) {
        this.fieldRet = fieldRet;
    }

    public String getFieldRet() {
        return fieldRet;
    }

    public void setConDescription(String conDescription) {
        this.conDescription = conDescription;
    }

    public String getConDescription() {
        return conDescription;
    }

    public void setCongTypeFilter(String congTypeFilter) {
        this.congTypeFilter = congTypeFilter;
    }

    public String getCongTypeFilter() {
        return congTypeFilter;
    }

    public void setCongId(String congId) {
        this.congId = congId;
    }

    public String getCongId() {
        return congId;
    }
}

package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatComplaintTypeForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String ctId;
    private String description;
    private String ctId4e;
    private String description4e;
    private String status;
    private String status4e;
    private String cmptId;
    private String cmptId4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        ctId4e = null;
        cmptId4e=null;
        description4e = null;
        setAxn(null);
    }


    public void setCtId(String ctId) {
        this.ctId = ctId;
    }

    public String getCtId() {
        return ctId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setCtId4e(String ctId4e) {
        this.ctId4e = ctId4e;
    }

    public String getCtId4e() {
        return ctId4e;
    }

    public void setDescription4e(String description4e) {
        this.description4e = description4e;
    }

    public String getDescription4e() {
        return description4e;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus4e(String status4e) {
        this.status4e = status4e;
    }

    public String getStatus4e() {
        return status4e;
    }

    public void setCmptId(String cmptId) {
        this.cmptId = cmptId;
    }

    public String getCmptId() {
        return cmptId;
    }

    public void setCmptId4e(String cmptId4e) {
        this.cmptId4e = cmptId4e;
    }

    public String getCmptId4e() {
        return cmptId4e;
    }

}


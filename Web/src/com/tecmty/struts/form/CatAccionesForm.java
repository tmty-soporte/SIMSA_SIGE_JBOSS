package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class CatAccionesForm extends FormBase {


    private String cactId;
    private String cactDescription;
    private String cactStatus;
    private String cactId4e;
    private String cactDescription4e;
    private String cactSort4e;
    private String cactStatus4e;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        cactId4e = null;
        cactDescription4e = null;
        cactDescription = null;
        cactSort4e = null;
        cactStatus4e = null;
        setAxn(null);
    }

    public void setCactId(String cactId) {
        this.cactId = cactId;
    }

    public String getCactId() {
        return cactId;
    }

    public void setCactDescription(String cactDescription) {
        this.cactDescription = cactDescription;
    }

    public String getCactDescription() {
        return cactDescription;
    }

    public void setCactId4e(String cactId4e) {
        this.cactId4e = cactId4e;
    }

    public String getCactId4e() {
        return cactId4e;
    }

    public void setCactDescription4e(String cactDescription4e) {
        this.cactDescription4e = cactDescription4e;
    }

    public String getCactDescription4e() {
        return cactDescription4e;
    }

    public void setCactSort4e(String cactSort4e) {
        this.cactSort4e = cactSort4e;
    }

    public String getCactSort4e() {
        return cactSort4e;
    }

    public void setCactStatus(String cactStatus) {
        this.cactStatus = cactStatus;
    }

    public String getCactStatus() {
        return cactStatus;
    }

    public void setCactStatus4e(String cactStatus4e) {
        this.cactStatus4e = cactStatus4e;
    }

    public String getCactStatus4e() {
        return cactStatus4e;
    }
}

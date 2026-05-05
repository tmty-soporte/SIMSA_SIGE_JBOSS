package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class DespachosForm extends FormBase {

    private String ldeptId;
    private String ldeptDescription;
    private String ldeptBoss;
    private String ldeptStatus;
    private String ldeptId4e;
    private String ldeptDescription4e;
    private String ldeptBoss4e;
    private String ldeptStatus4e;
    private String userId;
    private String userId4e;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        ldeptId4e = null;
        ldeptDescription4e = null;
        ldeptBoss4e = null;
        ldeptStatus4e = null;
        ldeptDescription = null;
        ldeptBoss = null;
        ldeptStatus = null;
        userId = null;
        userId4e = null;
        setAxn(null);
    }

    public void setLdeptId4e(String ldeptId4e) {
        this.ldeptId4e = ldeptId4e;
    }

    public String getLdeptId4e() {
        return ldeptId4e;
    }

    public void setLdeptDescription4e(String ldeptDescription4e) {
        this.ldeptDescription4e = ldeptDescription4e;
    }

    public String getLdeptDescription4e() {
        return ldeptDescription4e;
    }

    public void setLdeptStatus4e(String ldeptStatus4e) {
        this.ldeptStatus4e = ldeptStatus4e;
    }

    public String getLdeptStatus4e() {
        return ldeptStatus4e;
    }

    public void setLdeptId(String ldeptId) {
        this.ldeptId = ldeptId;
    }

    public String getLdeptId() {
        return ldeptId;
    }

    public void setLdeptDescription(String ldeptDescription) {
        this.ldeptDescription = ldeptDescription;
    }

    public String getLdeptDescription() {
        return ldeptDescription;
    }

    public void setLdeptStatus(String ldeptStatus) {
        this.ldeptStatus = ldeptStatus;
    }

    public String getLdeptStatus() {
        return ldeptStatus;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId4e(String userId4e) {
        this.userId4e = userId4e;
    }

    public String getUserId4e() {
        return userId4e;
    }

    public void setLdeptBoss4e(String ldeptBoss4e) {
        this.ldeptBoss4e = ldeptBoss4e;
    }

    public String getLdeptBoss4e() {
        return ldeptBoss4e;
    }

    public void setLdeptBoss(String ldeptBoss) {
        this.ldeptBoss = ldeptBoss;
    }

    public String getLdeptBoss() {
        return ldeptBoss;
    }
}

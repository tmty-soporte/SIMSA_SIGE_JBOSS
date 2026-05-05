package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;

public class CatBuildersForm extends FormBase {

    private String bldId;
    private String bldDescription;
    private String bldStatus;
    private String bldId4e;
    private String bldDescription4e;
    private String bldStatus4e;
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        bldId = null;
        bldDescription = null;
        bldStatus = null;
        bldId4e  = null;
        bldDescription4e  = null;
        bldStatus4e  = null;
        setAxn(null);
    }

    public void setBldId(String bldId) {
        this.bldId = bldId;
    }

    public String getBldId() {
        return bldId;
    }

    public void setBldDescription(String bldDescription) {
        this.bldDescription = bldDescription;
    }

    public String getBldDescription() {
        return bldDescription;
    }

    public void setBldStatus(String bldStatus) {
        this.bldStatus = bldStatus;
    }

    public String getBldStatus() {
        return bldStatus;
    }

    public void setBldId4e(String bldId4e) {
        this.bldId4e = bldId4e;
    }

    public String getBldId4e() {
        return bldId4e;
    }

    public void setBldDescription4e(String bldDescription4e) {
        this.bldDescription4e = bldDescription4e;
    }

    public String getBldDescription4e() {
        return bldDescription4e;
    }

    public void setBldStatus4e(String bldStatus4e) {
        this.bldStatus4e = bldStatus4e;
    }

    public String getBldStatus4e() {
        return bldStatus4e;
    }
}
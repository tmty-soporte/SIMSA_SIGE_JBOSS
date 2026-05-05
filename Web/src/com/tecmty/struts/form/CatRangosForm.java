package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class CatRangosForm extends FormBase {

    private String ranId;
    private String ranId4e;
    private String ranMinVal;
    private String ranMinVal4e;
    private String ranMaxVal;
    private String ranMaxVal4e;
    private String ranDescription;
    private String ranDescription4e;
    private String ranStatus;
    private String ranStatus4e;
    private String billingTypeId;
    private String billingTypeId4e;
   
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        ranMinVal = null;
        ranMinVal4e = null;
        ranMaxVal = null;
        ranMaxVal4e = null;
        ranDescription = null;
        ranDescription4e = null;
        ranStatus = null;
        ranStatus4e = null;
        billingTypeId = null;
        billingTypeId4e = null;
        setAxn(null);
        
}

    public void setRanId(String ranId) {
        this.ranId = ranId;
    }

    public String getRanId() {
        return ranId;
    }

    public void setRanMinVal(String ranMinVal) {
        this.ranMinVal = ranMinVal;
    }

    public String getRanMinVal() {
        return ranMinVal;
    }

    public void setRanMaxVal(String ranMaxVal) {
        this.ranMaxVal = ranMaxVal;
    }

    public String getRanMaxVal() {
        return ranMaxVal;
    }

    public void setRanDescription(String ranDescription) {
        this.ranDescription = ranDescription;
    }

    public String getRanDescription() {
        return ranDescription;
    }

    public void setRanStatus(String ranStatus) {
        this.ranStatus = ranStatus;
    }

    public String getRanStatus() {
        return ranStatus;
    }

    public void setRanId4e(String ranId4e) {
        this.ranId4e = ranId4e;
    }

    public String getRanId4e() {
        return ranId4e;
    }

    public void setRanMinVal4e(String ranMinVal4e) {
        this.ranMinVal4e = ranMinVal4e;
    }

    public String getRanMinVal4e() {
        return ranMinVal4e;
    }

    public void setRanMaxVal4e(String ranMaxVal4e) {
        this.ranMaxVal4e = ranMaxVal4e;
    }

    public String getRanMaxVal4e() {
        return ranMaxVal4e;
    }

    public void setRanDescription4e(String ranDescription4e) {
        this.ranDescription4e = ranDescription4e;
    }

    public String getRanDescription4e() {
        return ranDescription4e;
    }

    public void setRanStatus4e(String ranStatus4e) {
        this.ranStatus4e = ranStatus4e;
    }

    public String getRanStatus4e() {
        return ranStatus4e;
    }

    public void setBillingTypeId4e(String billingTypeId4e) {
        this.billingTypeId4e = billingTypeId4e;
    }

    public String getBillingTypeId4e() {
        return billingTypeId4e;
    }

    public void setBillingTypeId(String billingTypeId) {
        this.billingTypeId = billingTypeId;
    }

    public String getBillingTypeId() {
        return billingTypeId;
    }
}

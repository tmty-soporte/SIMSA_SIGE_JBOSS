package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatTipoFacturacionForm extends FormBase{
    private static Log log = LogFactory.getLog(CatTipoFacturacionForm.class);
    
    private String billingTypeId;
    private String billingTypeDescription;
    private String billingTypeStatus;
    private String billingTypeId4e;
    private String billingTypeDescription4e;
    private String billingTypeStatus4e;
    
    public void reset(ActionMapping mapping, HttpServletRequest request){
        super.reset(mapping,request);
        this.billingTypeId = null;
        this.billingTypeDescription = null;
        this.billingTypeStatus = null;
        setAxn(null);
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setBillingTypeId(String billingTypeId) {
        this.billingTypeId = billingTypeId;
    }

    public String getBillingTypeId() {
        return billingTypeId;
    }

    public void setBillingTypeDescription(String billingTypeDescription) {
        this.billingTypeDescription = billingTypeDescription;
    }

    public String getBillingTypeDescription() {
        return billingTypeDescription;
    }

    public void setBillingTypeStatus(String billingTypeStatus) {
        this.billingTypeStatus = billingTypeStatus;
    }

    public String getBillingTypeStatus() {
        return billingTypeStatus;
    }

    public void setBillingTypeId4e(String billingTypeId4e) {
        this.billingTypeId4e = billingTypeId4e;
    }

    public String getBillingTypeId4e() {
        return billingTypeId4e;
    }

    public void setBillingTypeDescription4e(String billingTypeDescription4e) {
        this.billingTypeDescription4e = billingTypeDescription4e;
    }

    public String getBillingTypeDescription4e() {
        return billingTypeDescription4e;
    }

    public void setBillingTypeStatus4e(String billingTypeStatus4e) {
        this.billingTypeStatus4e = billingTypeStatus4e;
    }

    public String getBillingTypeStatus4e() {
        return billingTypeStatus4e;
    }
}

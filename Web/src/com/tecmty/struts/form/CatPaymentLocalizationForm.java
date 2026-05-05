package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatPaymentLocalizationForm extends FormBase {
    private static Log log = LogFactory.getLog(CatPaymentLocalizationForm.class);

    private String paymentLocId;
    private String paymentLocDescription;
    private String paymentLocSubnet;
    private String paymentLocSubnetMask;
    private String paymentLocStatus;
    private String paymentLocId4e;
    private String paymentLocDescription4e;
    private String paymentLocSubnet4e;
    private String paymentLocSubnetMask4e;
    private String paymentLocStatus4e;

    public void setPaymentLocId(String paymentLocId) {
        this.paymentLocId = paymentLocId;
    }

    public String getPaymentLocId() {
        return paymentLocId;
    }

    public void setPaymentLocDescription(String paymentLocDescription) {
        this.paymentLocDescription = paymentLocDescription;
    }

    public String getPaymentLocDescription() {
        return paymentLocDescription;
    }

    public void setPaymentLocSubnet(String paymentLocSubnet) {
        this.paymentLocSubnet = paymentLocSubnet;
    }

    public String getPaymentLocSubnet() {
        return paymentLocSubnet;
    }

    public void setPaymentLocSubnetMask(String paymentLocSubnetMask) {
        this.paymentLocSubnetMask = paymentLocSubnetMask;
    }

    public String getPaymentLocSubnetMask() {
        return paymentLocSubnetMask;
    }

    public void setPaymentLocStatus(String paymentLocStatus) {
        this.paymentLocStatus = paymentLocStatus;
    }

    public String getPaymentLocStatus() {
        return paymentLocStatus;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        paymentLocId4e=null;
        paymentLocDescription4e=null;
        paymentLocSubnet4e=null;
        paymentLocSubnetMask4e=null;
        paymentLocStatus4e=null;
        setAxn(null);
    }
    
    
    public void setPaymentLocId4e(String paymentLocId4e) {
        this.paymentLocId4e = paymentLocId4e;
    }

    public String getPaymentLocId4e() {
        return paymentLocId4e;
    }

    public void setPaymentLocDescription4e(String paymentLocDescription4e) {
        this.paymentLocDescription4e = paymentLocDescription4e;
    }

    public String getPaymentLocDescription4e() {
        return paymentLocDescription4e;
    }

    public void setPaymentLocSubnet4e(String paymentLocSubnet4e) {
        this.paymentLocSubnet4e = paymentLocSubnet4e;
    }

    public String getPaymentLocSubnet4e() {
        return paymentLocSubnet4e;
    }

    public void setPaymentLocSubnetMask4e(String paymentLocSubnetMask4e) {
        this.paymentLocSubnetMask4e = paymentLocSubnetMask4e;
    }

    public String getPaymentLocSubnetMask4e() {
        return paymentLocSubnetMask4e;
    }

    public void setPaymentLocStatus4e(String paymentLocStatus4e) {
        this.paymentLocStatus4e = paymentLocStatus4e;
    }

    public String getPaymentLocStatus4e() {
        return paymentLocStatus4e;
    }
}


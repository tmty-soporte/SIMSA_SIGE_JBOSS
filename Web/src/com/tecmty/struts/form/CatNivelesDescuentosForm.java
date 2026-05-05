package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatNivelesDescuentosForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String ldiscId;
    private String ldiscId4e;
    private String ldiscDescription;
    private String ldiscDescription4e;
    private String ldiscPermittedPercent;
    private String ldiscPermittedPercent4e;
    private String ldiscPermittedAmount;
    private String ldiscPermittedAmount4e;
    private String ldiscMaximumPartial;
    private String ldiscMaximumPartial4e;
    private String ldiscPercentPartial;
    private String ldiscPercentPartial4e;
    private String ldiscMwd;
    private String ldiscMwd4e;
    private String ldiscStatus;
    private String ldiscStatus4e;
    private String ldiscFreeAll;
    private String ldiscFreeAll4e;
    private String ldiscCondMonths;
    private String ldiscCondMonths4e;




    
    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

       
        ldiscId4e = null;
        ldiscDescription4e = null;
        ldiscPermittedPercent4e = null;
        ldiscPermittedAmount4e = null;
        ldiscMaximumPartial4e = null;
        ldiscPercentPartial4e = null;
        ldiscMwd4e = null;
        ldiscStatus4e = null;
        ldiscFreeAll4e = null;
        ldiscCondMonths4e = null;
        setAxn(null);
        
    }


    public void setLdiscId(String ldiscId) {
        this.ldiscId = ldiscId;
    }

    public String getLdiscId() {
        return ldiscId;
    }

    public void setLdiscId4e(String ldiscId4e) {
        this.ldiscId4e = ldiscId4e;
    }

    public String getLdiscId4e() {
        return ldiscId4e;
    }

   public void setLdiscDescription(String ldiscDescription) {
        this.ldiscDescription = ldiscDescription;
    }

    public String getLdiscDescription() {
        return ldiscDescription;
    }

    public void setLdiscDescription4e(String ldiscDescription4e) {
        this.ldiscDescription4e = ldiscDescription4e;
    }

    public String getLdiscDescription4e() {
        return ldiscDescription4e;
    }


    public void setLdiscPermittedPercent(String ldiscPermittedPercent) {
        this.ldiscPermittedPercent = ldiscPermittedPercent;
    }

    public String getLdiscPermittedPercent() {
        return ldiscPermittedPercent;
    }

    public void setLdiscPermittedPercent4e(String ldiscPermittedPercent4e) {
        this.ldiscPermittedPercent4e = ldiscPermittedPercent4e;
    }

    public String getLdiscPermittedPercent4e() {
        return ldiscPermittedPercent4e;
    }

    public void setLdiscPermittedAmount(String ldiscPermittedAmount) {
        this.ldiscPermittedAmount = ldiscPermittedAmount;
    }

    public String getLdiscPermittedAmount() {
        return ldiscPermittedAmount;
    }

    public void setLdiscPermittedAmount4e(String ldiscPermittedAmount4e) {
        this.ldiscPermittedAmount4e = ldiscPermittedAmount4e;
    }

    public String getLdiscPermittedAmount4e() {
        return ldiscPermittedAmount4e;
    }

    public void setLdiscMaximumPartial(String ldiscMaximumPartial) {
        this.ldiscMaximumPartial = ldiscMaximumPartial;
    }

    public String getLdiscMaximumPartial() {
        return ldiscMaximumPartial;
    }

    public void setLdiscMaximumPartial4e(String ldiscMaximumPartial4e) {
        this.ldiscMaximumPartial4e = ldiscMaximumPartial4e;
    }

    public String getLdiscMaximumPartial4e() {
        return ldiscMaximumPartial4e;
    }

    public void setLdiscPercentPartial(String ldiscPercentPartial) {
        this.ldiscPercentPartial = ldiscPercentPartial;
    }

    public String getLdiscPercentPartial() {
        return ldiscPercentPartial;
    }

    public void setLdiscPercentPartial4e(String ldiscPercentPartial4e) {
        this.ldiscPercentPartial4e = ldiscPercentPartial4e;
    }

    public String getLdiscPercentPartial4e() {
        return ldiscPercentPartial4e;
    }

    public void setLdiscMwd(String ldiscMwd) {
        this.ldiscMwd = ldiscMwd;
    }

    public String getLdiscMwd() {
        return ldiscMwd;
    }

    public void setLdiscMwd4e(String ldiscMwd4e) {
        this.ldiscMwd4e = ldiscMwd4e;
    }

    public String getLdiscMwd4e() {
        return ldiscMwd4e;
    }

    public void setLdiscStatus(String ldiscStatus) {
        this.ldiscStatus = ldiscStatus;
    }

    public String getLdiscStatus() {
        return ldiscStatus;
    }

    public void setLdiscStatus4e(String ldiscStatus4e) {
        this.ldiscStatus4e = ldiscStatus4e;
    }

    public String getLdiscStatus4e() {
        return ldiscStatus4e;
    }

    public void setLdiscFreeAll(String ldiscFreeAll) {
        this.ldiscFreeAll = ldiscFreeAll;
    }

    public String getLdiscFreeAll() {
        return ldiscFreeAll;
    }

    public void setLdiscFreeAll4e(String ldiscFreeAll4e) {
        this.ldiscFreeAll4e = ldiscFreeAll4e;
    }

    public String getLdiscFreeAll4e() {
        return ldiscFreeAll4e;
    }

    public void setLdiscCondMonths(String ldiscCondMonths) {
        this.ldiscCondMonths = ldiscCondMonths;
    }

    public String getLdiscCondMonths() {
        return ldiscCondMonths;
    }

    public void setLdiscCondMonths4e(String ldiscCondMonths4e) {
        this.ldiscCondMonths4e = ldiscCondMonths4e;
    }

    public String getLdiscCondMonths4e() {
        return ldiscCondMonths4e;
    }


}


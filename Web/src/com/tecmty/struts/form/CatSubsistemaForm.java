package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatSubsistemaForm extends FormBase {
    private static Log log = LogFactory.getLog(CatSubsistemaForm.class);

    private String subId;
    private String subName;
    private String subId4e;
    private String subName4e;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        subId4e = null;
        subName4e = null;
        setAxn(null);
    }

    public void setSubId(String subId) {
        this.subId = subId;
    }

    public String getSubId() {
        return subId;
    }

    public void setSubName(String subName) {
        this.subName = subName;
    }

    public String getSubName() {
        return subName;
    }

    public void setSubId4e(String subId4e) {
        this.subId4e = subId4e;
    }

    public String getSubId4e() {
        return subId4e;
    }

    public void setSubName4e(String subName4e) {
        this.subName4e = subName4e;
    }

    public String getSubName4e() {
        return subName4e;
    }
}
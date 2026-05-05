package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class MetLookUpForm extends FormBase {
    private static Log log = LogFactory.getLog(MetLookUpForm.class);

    private String metId;
    private String mbrId;
    private String dmtId;
    private String mtypId;
    private String metId4e;
    private String mbrId4e;
    private String dmtId4e;
    private String mtypId4e;
    private String estatus4e;

    private String rId;
    private String actionRet;
    private String axnRet;
    private String fieldRetMetId;
    private String fieldRetMbrId;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        metId4e = null;
        mbrId4e = null;
        dmtId4e = null;
        mtypId4e = null;
        metId = null;
        mbrId = null;
        dmtId = null;
        mtypId = null;
        estatus4e = null;
    }

    public void setMetId(String metId) {
        this.metId = metId;
    }

    public String getMetId() {
        return metId;
    }

    public void setMbrId(String mbrId) {
        this.mbrId = mbrId;
    }

    public String getMbrId() {
        return mbrId;
    }

    public void setMetId4e(String metId4e) {
        this.metId4e = metId4e;
    }

    public String getMetId4e() {
        return metId4e;
    }

    public void setMbrId4e(String mbrId4e) {
        this.mbrId4e = mbrId4e;
    }

    public String getMbrId4e() {
        return mbrId4e;
    }

    public void setDmtId(String dmtId) {
        this.dmtId = dmtId;
    }

    public String getDmtId() {
        return dmtId;
    }

    public void setDmtId4e(String dmtId4e) {
        this.dmtId4e = dmtId4e;
    }

    public String getDmtId4e() {
        return dmtId4e;
    }

    public void setRId(String rId) {
        this.rId = rId;
    }

    public String getRId() {
        return rId;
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

    public void setFieldRetMetId(String fieldRetMetId) {
        this.fieldRetMetId = fieldRetMetId;
    }

    public String getFieldRetMetId() {
        return fieldRetMetId;
    }

    public void setFieldRetMbrId(String fieldRetMbrId) {
        this.fieldRetMbrId = fieldRetMbrId;
    }

    public String getFieldRetMbrId() {
        return fieldRetMbrId;
    }

    public void setMtypId(String mtypId) {
        this.mtypId = mtypId;
    }

    public String getMtypId() {
        return mtypId;
    }

    public void setMtypId4e(String mtypId4e) {
        this.mtypId4e = mtypId4e;
    }

    public String getMtypId4e() {
        return mtypId4e;
    }

    public void setEstatus4e(String estatus4e) {
        this.estatus4e = estatus4e;
    }

    public String getEstatus4e() {
        return estatus4e;
    }

}

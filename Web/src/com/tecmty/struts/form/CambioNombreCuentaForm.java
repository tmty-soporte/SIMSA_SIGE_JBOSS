package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CambioNombreCuentaForm extends FormBase {
    private static Log log = LogFactory.getLog(CambioNombreCuentaForm.class);
    private String accId;
    private String axnPager;
    private String clnId;
    private String error;
    private String folio;

    private String rId;
    private String actionRet;
    private String axnRet;
    private String fieldRet;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        axnPager = null;
        setAxn(null);
        error = null;
        folio = null;
    }


    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }


    public void setAxnPager(String axnPager) {
        this.axnPager = axnPager;
    }

    public String getAxnPager() {
        return axnPager;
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

    public void setFieldRet(String fieldRet) {
        this.fieldRet = fieldRet;
    }

    public String getFieldRet() {
        return fieldRet;
    }


    public void setClnId(String clnId) {
        this.clnId = clnId;
    }

    public String getClnId() {
        return clnId;
    }


    public void setError(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getFolio() {
        return folio;
    }
}

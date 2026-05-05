package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatGirosForm extends FormBase {
    private static Log log = LogFactory.getLog(CatGirosForm.class);

    private String girId;
    private String trfId;
    private String girDescription;
    private String girStatus;
    private String girId4e;
    private String trfId4e;
    private String girDescription4e;
    private String girStatus4e;


    public void setGirId(String girId) {
        this.girId = girId;
    }

    public String getGirId() {
        return girId;
    }

    public void setTrfId(String trfId) {
        this.trfId = trfId;
    }

    public String getTrfId() {
        return trfId;
    }

    public void setGirDescription(String girDescription) {
        this.girDescription = girDescription;
    }

    public String getGirDescription() {
        return girDescription;
    }

    public void setGirStatus(String girStatus) {
        this.girStatus = girStatus;
    }

    public String getGirStatus() {
        return girStatus;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        girId4e = null;
        trfId4e = null;
        girDescription4e = null;
        girStatus4e = null;
        setAxn(null);
    }

    public void setGirId4e(String girId4e) {
        this.girId4e = girId4e;
    }

    public String getGirId4e() {
        return girId4e;
    }

    public void setTrfId4e(String trfId4e) {
        this.trfId4e = trfId4e;
    }

    public String getTrfId4e() {
        return trfId4e;
    }

    public void setGirDescription4e(String girDescription4e) {
        this.girDescription4e = girDescription4e;
    }

    public String getGirDescription4e() {
        return girDescription4e;
    }

    public void setGirStatus4e(String girStatus4e) {
        this.girStatus4e = girStatus4e;
    }

    public String getGirStatus4e() {
        return girStatus4e;
    }
}

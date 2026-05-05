package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatArticulosForm extends FormBase {
    private static Log log = LogFactory.getLog(CatArticulosForm.class);

    private String artId;
    private String dmtId;
    private String medId;
    private String artStatus;
    private String artId4e;
    private String dmtId4e;
    private String medId4e;
    private String artStatus4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        artId4e = null;
        dmtId4e = null;
        medId4e = null;
        artStatus4e = null;
        setAxn(null);
    }

    public void setArtId(String artId) {
        this.artId = artId;
    }

    public String getArtId() {
        return artId;
    }

    public void setArtStatus(String artStatus) {
        this.artStatus = artStatus;
    }

    public String getArtStatus() {
        return artStatus;
    }

    public void setArtId4e(String artId4e) {
        this.artId4e = artId4e;
    }

    public String getArtId4e() {
        return artId4e;
    }

    public void setArtStatus4e(String artStatus4e) {
        this.artStatus4e = artStatus4e;
    }

    public String getArtStatus4e() {
        return artStatus4e;
    }

    public void setDmtId(String dmtId) {
        this.dmtId = dmtId;
    }

    public String getDmtId() {
        return dmtId;
    }

    public void setMedId(String medId) {
        this.medId = medId;
    }

    public String getMedId() {
        return medId;
    }

    public void setDmtId4e(String dmtId4e) {
        this.dmtId4e = dmtId4e;
    }

    public String getDmtId4e() {
        return dmtId4e;
    }

    public void setMedId4e(String medId4e) {
        this.medId4e = medId4e;
    }

    public String getMedId4e() {
        return medId4e;
    }
}

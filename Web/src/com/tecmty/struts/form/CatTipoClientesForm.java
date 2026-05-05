package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatTipoClientesForm extends FormBase {
    private static Log log = LogFactory.getLog(CatTipoClientesForm.class);

    private String tacId;
    private String tacDescription;
    private String tacStatus;
    private String tacId4e;
    private String tacDescription4e;
    private String tacStatus4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        tacId4e = null;
        tacDescription4e = null;
        tacStatus4e = null;
        setAxn(null);
    }

    public void setTacId(String tacId) {
        this.tacId = tacId;
    }

    public String getTacId() {
        return tacId;
    }

    public void setTacDescription(String tacDescription) {
        this.tacDescription = tacDescription;
    }

    public String getTacDescription() {
        return tacDescription;
    }

    public void setTacStatus(String tacStatus) {
        this.tacStatus = tacStatus;
    }

    public String getTacStatus() {
        return tacStatus;
    }

    public void setTacId4e(String tacId4e) {
        this.tacId4e = tacId4e;
    }

    public String getTacId4e() {
        return tacId4e;
    }

    public void setTacDescription4e(String tacDescription4e) {
        this.tacDescription4e = tacDescription4e;
    }

    public String getTacDescription4e() {
        return tacDescription4e;
    }

    public void setTacStatus4e(String tacStatus4e) {
        this.tacStatus4e = tacStatus4e;
    }

    public String getTacStatus4e() {
        return tacStatus4e;
    }
}


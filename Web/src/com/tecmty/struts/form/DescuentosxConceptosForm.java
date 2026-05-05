package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class DescuentosxConceptosForm extends FormBase {
    private static Log log = LogFactory.getLog(DescuentosxConceptosForm.class);

    private String conId;
    private String discId;
    private String conId4e;
    private String discId4e;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        conId4e = null;
        discId4e = null;
        setAxn(null);
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setConId(String conId) {
        this.conId = conId;
    }

    public String getConId() {
        return conId;
    }

    public void setDiscId(String discId) {
        this.discId = discId;
    }

    public String getDiscId() {
        return discId;
    }

    public void setConId4e(String conId4e) {
        this.conId4e = conId4e;
    }

    public String getConId4e() {
        return conId4e;
    }

    public void setDiscId4e(String discId4e) {
        this.discId4e = discId4e;
    }

    public String getDiscId4e() {
        return discId4e;
    }
}

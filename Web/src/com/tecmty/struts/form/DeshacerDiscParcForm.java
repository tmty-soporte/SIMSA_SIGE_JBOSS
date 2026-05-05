package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class DeshacerDiscParcForm extends FormBase {
    private static Log log = LogFactory.getLog(DescuentosxConceptosForm.class);

    private String discId;
    private String hparId;
    private String accId;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        discId = null;
        hparId = null;
        accId = null;
        setAxn(null);
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setDiscId(String discId) {
        this.discId = discId;
    }

    public String getDiscId() {
        return discId;
    }

    public void setHparId(String hparId) {
        this.hparId = hparId;
    }

    public String getHparId() {
        return hparId;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }
}

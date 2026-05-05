package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatMeterPriceForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String dmtId;
    private String mtypId;
    private String conId;
    private String dmtId4e;
    private String mtypId4e;
    private String conId4e;
    private String dmtDescription;
    private String mtypDescription;
    private String conDescription;
    private String dmtDescription4e;
    private String mtypDescription4e;
    private String conDescription4e;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        dmtId4e = null;
        mtypId4e = null;
        conId4e = null;
        dmtId = null;
        mtypId = null;
        conId = null;
        dmtDescription4e = null;
        mtypDescription4e = null;
        conDescription4e = null;
        setAxn(null);
    }

    public void setDmtId(String dmtId) {
        this.dmtId = dmtId;
    }

    public String getDmtId() {
        return dmtId;
    }

    public void setMtypId(String mtypId) {
        this.mtypId = mtypId;
    }

    public String getMtypId() {
        return mtypId;
    }

    public void setConId(String conId) {
        this.conId = conId;
    }

    public String getConId() {
        return conId;
    }

    public void setDmtId4e(String dmtId4e) {
        this.dmtId4e = dmtId4e;
    }

    public String getDmtId4e() {
        return dmtId4e;
    }

    public void setMtypId4e(String mtypId4e) {
        this.mtypId4e = mtypId4e;
    }

    public String getMtypId4e() {
        return mtypId4e;
    }

    public void setConId4e(String conId4e) {
        this.conId4e = conId4e;
    }

    public String getConId4e() {
        return conId4e;
    }

    public void setDmtDescription(String dmtDescription) {
        this.dmtDescription = dmtDescription;
    }

    public String getDmtDescription() {
        return dmtDescription;
    }

    public void setMtypDescription(String mtypDescription) {
        this.mtypDescription = mtypDescription;
    }

    public String getMtypDescription() {
        return mtypDescription;
    }

    public void setConDescription(String conDescription) {
        this.conDescription = conDescription;
    }

    public String getConDescription() {
        return conDescription;
    }

    public void setDmtDescription4e(String dmtDescription4e) {
        this.dmtDescription4e = dmtDescription4e;
    }

    public String getDmtDescription4e() {
        return dmtDescription4e;
    }

    public void setMtypDescription4e(String mtypDescription4e) {
        this.mtypDescription4e = mtypDescription4e;
    }

    public String getMtypDescription4e() {
        return mtypDescription4e;
    }

    public void setConDescription4e(String conDescription4e) {
        this.conDescription4e = conDescription4e;
    }

    public String getConDescription4e() {
        return conDescription4e;
    }
}

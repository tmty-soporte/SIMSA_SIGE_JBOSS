package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatDiametrosForm extends FormBase {
    private static Log log = LogFactory.getLog(CatDiametrosForm.class);

    private String dmtId;
    private String dmtDescription;
    private String dmtDes2;
    private String dmtDes3;
    private String dmtStatus;
    private String dmtId4e;
    private String dmtDescription4e;
    private String dmtDes24e;
    private String dmtDes34e;
    private String dmtStatus4e;
    private String dmtValue;
    private String dmtValue4e;
    private String entero;
    private String decimal;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        dmtId4e = null;
        dmtDescription4e = null;
        dmtDes24e = null;
        dmtDes34e = null;
        dmtStatus4e = null;
        dmtValue4e =null;
        setAxn(null);
    }

    public void setDmtId(String dmtId) {
        this.dmtId = dmtId;
    }

    public String getDmtId() {
        return dmtId;
    }

    public void setDmtDescription(String dmtDescription) {
        this.dmtDescription = dmtDescription;
    }

    public String getDmtDescription() {
        return dmtDescription;
    }

    public void setDmtDes2(String dmtDes2) {
        this.dmtDes2 = dmtDes2;
    }

    public String getDmtDes2() {
        return dmtDes2;
    }

    public void setDmtDes3(String dmtDes3) {
        this.dmtDes3 = dmtDes3;
    }

    public String getDmtDes3() {
        return dmtDes3;
    }

    public void setDmtStatus(String dmtStatus) {
        this.dmtStatus = dmtStatus;
    }

    public String getDmtStatus() {
        return dmtStatus;
    }

    public void setDmtId4e(String dmtId4e) {
        this.dmtId4e = dmtId4e;
    }

    public String getDmtId4e() {
        return dmtId4e;
    }

    public void setDmtDescription4e(String dmtDescription4e) {
        this.dmtDescription4e = dmtDescription4e;
    }

    public String getDmtDescription4e() {
        return dmtDescription4e;
    }

    public void setDmtDes24e(String dmtDes24e) {
        this.dmtDes24e = dmtDes24e;
    }

    public String getDmtDes24e() {
        return dmtDes24e;
    }

    public void setDmtDes34e(String dmtDes34e) {
        this.dmtDes34e = dmtDes34e;
    }

    public String getDmtDes34e() {
        return dmtDes34e;
    }

    public void setDmtStatus4e(String dmtStatus4e) {
        this.dmtStatus4e = dmtStatus4e;
    }

    public String getDmtStatus4e() {
        return dmtStatus4e;
    }

    public void setDmtValue(String dmtValue) {
        this.dmtValue = dmtValue;
    }

    public String getDmtValue() {
        return dmtValue;
    }

    public void setDmtValue4e(String dmtValue4e) {
        this.dmtValue4e = dmtValue4e;
    }

    public String getDmtValue4e() {
        return dmtValue4e;
    }

    public void setEntero(String entero) {
        this.entero = entero;
    }

    public String getEntero() {
        return entero;
    }

    public void setDdecimal(String ddecimal) {
        this.decimal = ddecimal;
    }

    public String getDdecimal() {
        return decimal;
    }
}

package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class ClnLookUpForm extends FormBase {
    private static Log log = LogFactory.getLog(ClnLookUpForm.class);

    private String clnId;
    private String clnRFC;
    private String clnCURP;
    private String clnApPat;
    private String clnApMat;
    private String clnName;
    private String clnDirFis;
    private String clnEMail;
    private String clnTel;
    private String clnTel2;
    private String clnTelCel;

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
        setAxn(null);
        clnId = null;
        clnRFC = null;
        clnCURP = null;
        clnApPat = null;
        clnApMat = null;
        clnName = null;
        clnDirFis = null;
        clnEMail = null;
        clnTel = null;
        clnTel2 = null;
        clnTelCel = null;
    }

    public void setClnRFC(String clnRFC) {
        this.clnRFC = clnRFC;
    }

    public String getClnRFC() {
        return clnRFC;
    }

    public void setClnCURP(String clnCURP) {
        this.clnCURP = clnCURP;
    }

    public String getClnCURP() {
        return clnCURP;
    }

    public void setClnApPat(String clnApPat) {
        this.clnApPat = clnApPat;
    }

    public String getClnApPat() {
        return clnApPat;
    }

    public void setClnApMat(String clnApMat) {
        this.clnApMat = clnApMat;
    }

    public String getClnApMat() {
        return clnApMat;
    }

    public void setClnName(String clnName) {
        this.clnName = clnName;
    }

    public String getClnName() {
        return clnName;
    }

    public void setClnDirFis(String clnDirFis) {
        this.clnDirFis = clnDirFis;
    }

    public String getClnDirFis() {
        return clnDirFis;
    }

    public void setClnTel(String clnTel) {
        this.clnTel = clnTel;
    }

    public String getClnTel() {
        return clnTel;
    }

    public void setClnTel2(String clnTel2) {
        this.clnTel2 = clnTel2;
    }

    public String getClnTel2() {
        return clnTel2;
    }

    public void setClnEMail(String clnEMail) {
        this.clnEMail = clnEMail;
    }

    public String getClnEMail() {
        return clnEMail;
    }

    public void setClnTelCel(String clnTelCel) {
        this.clnTelCel = clnTelCel;
    }

    public String getClnTelCel() {
        return clnTelCel;
    }

    public void setClnId(String clnId) {
        this.clnId = clnId;
    }

    public String getClnId() {
        return clnId;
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
}

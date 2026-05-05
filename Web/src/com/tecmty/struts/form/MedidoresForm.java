package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class MedidoresForm extends FormBase {
    private static Log log = LogFactory.getLog(MedidoresForm.class);

    private String metId;
    private String mbrId;
    private String dmtId;
    private String mtypId;
    private String metInvoice;
    private String mtsId;
    private String metPO;
    private String metInvoiceDate;
    private String metCreatedDate;
    private String metComments;
    private String lastUpdateDateTime;
    private String lastUpdateUser;
    private String metId4e;
    private String mbrId4e;
    private String dmtId4e;
    private String mtypId4e;
    private String metInvoice4e;
    private String mtsId4e;
    private String metPO4e;
    private String metInvoiceDate4e;
    private String metCreatedDate4e;
    private String metComments4e;
    private String lastUpdateDateTime4e;
    private String lastUpdateUser4e;
    private String inicialId;
    private String finalId;
    private String maxTope;
    //private String prefijoId;
    //private String sufijoId;
    private String prefijoId4e;
    private String sufijoId4e;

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
        metInvoice4e = null;
        mtsId4e = null;
        metPO4e = null;
        metInvoiceDate4e = null;
        metCreatedDate4e = null;
        metComments4e = null;
        lastUpdateDateTime4e = null;
        lastUpdateUser4e = null;
        inicialId = null;
        finalId = null;
        maxTope = null;
        //prefijoId = null;
        //sufijoId = null;
        prefijoId4e = null;
        sufijoId4e = null;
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

    public void setMetInvoice(String metInvoice) {
        this.metInvoice = metInvoice;
    }

    public String getMetInvoice() {
        return metInvoice;
    }

    public void setMetPO(String metPO) {
        this.metPO = metPO;
    }

    public String getMetPO() {
        return metPO;
    }

    public void setMetInvoiceDate(String metInvoiceDate) {
        this.metInvoiceDate = metInvoiceDate;
    }

    public String getMetInvoiceDate() {
        return metInvoiceDate;
    }

    public void setMetCreatedDate(String metCreatedDate) {
        this.metCreatedDate = metCreatedDate;
    }

    public String getMetCreatedDate() {
        return metCreatedDate;
    }

    public void setMetComments(String metComments) {
        this.metComments = metComments;
    }

    public String getMetComments() {
        return metComments;
    }

    public void setLastUpdateDateTime(String lastUpdateDateTime) {
        this.lastUpdateDateTime = lastUpdateDateTime;
    }

    public String getLastUpdateDateTime() {
        return lastUpdateDateTime;
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        this.lastUpdateUser = lastUpdateUser;
    }

    public String getLastUpdateUser() {
        return lastUpdateUser;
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

    public void setMetInvoice4e(String metInvoice4e) {
        this.metInvoice4e = metInvoice4e;
    }

    public String getMetInvoice4e() {
        return metInvoice4e;
    }

    public void setMetPO4e(String metPO4e) {
        this.metPO4e = metPO4e;
    }

    public String getMetPO4e() {
        return metPO4e;
    }

    public void setMetInvoiceDate4e(String metInvoiceDate4e) {
        this.metInvoiceDate4e = metInvoiceDate4e;
    }

    public String getMetInvoiceDate4e() {
        return metInvoiceDate4e;
    }

    public void setMetCreatedDate4e(String metCreatedDate4e) {
        this.metCreatedDate4e = metCreatedDate4e;
    }

    public String getMetCreatedDate4e() {
        return metCreatedDate4e;
    }

    public void setMetComments4e(String metComments4e) {
        this.metComments4e = metComments4e;
    }

    public String getMetComments4e() {
        return metComments4e;
    }

    public void setLastUpdateDateTime4e(String lastUpdateDateTime4e) {
        this.lastUpdateDateTime4e = lastUpdateDateTime4e;
    }

    public String getLastUpdateDateTime4e() {
        return lastUpdateDateTime4e;
    }

    public void setLastUpdateUser4e(String lastUpdateUser4e) {
        this.lastUpdateUser4e = lastUpdateUser4e;
    }

    public String getLastUpdateUser4e() {
        return lastUpdateUser4e;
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

    public void setInicialId(String inicialId) {
        this.inicialId = inicialId;
    }

    public String getInicialId() {
        return inicialId;
    }

    public void setFinalId(String finalId) {
        this.finalId = finalId;
    }

    public String getFinalId() {
        return finalId;
    }

    public void setMtsId(String mtsId) {
        this.mtsId = mtsId;
    }

    public String getMtsId() {
        return mtsId;
    }

    public void setMtsId4e(String mtsId4e) {
        this.mtsId4e = mtsId4e;
    }

    public String getMtsId4e() {
        return mtsId4e;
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

    public void setMaxTope(String maxTope) {
        this.maxTope = maxTope;
    }

    public String getMaxTope() {
        return maxTope;
    }
    
    public void setPrefijoId4e(String prefijoId4e) {
        this.prefijoId4e = prefijoId4e;
    }

    public String getPrefijoId4e() {
        return prefijoId4e;
    }

    public void setSufijoId4e(String sufijoId4e) {
        this.sufijoId4e = sufijoId4e;
    }

    public String getSufijoId4e() {
        return sufijoId4e;
    }
}

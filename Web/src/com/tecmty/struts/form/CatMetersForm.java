package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatMetersForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String metId;
    private String metId4e;
    private String mbrId;
    private String mbrId4e;
    private String dmtId;
    private String dmtId4e;
    private String metInvoice;
    private String metInvoice4e;
    private String mtsId;
    private String mtsId4e;
    private String metPo;
    private String metPo4e;
    private String metInvoiceDate;
    private String metInvoiceDate4e;
    private String metCreatedDate;
    private String metCreatedDate4e;
    private String metComments;
    private String metComments4e;
    private String lastUpdateDateTime;
    private String lastUpdateDateTime4e;
    private String lastUpdateUser;
    private String lastUpdateUser4e;
    private String mtypId;
    private String mtypId4e;
    private String metCapMax;
    private String metCapMax4e;
    private String mbrDescription;
    private String dmtDescription;
    private String mtsDescription;
    private String mtypDescription;
    private String afterInsert;
    private String auxiliar;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        metId=null;
        metId4e=null;
        mbrId=null;
        mbrId4e=null;
        dmtId=null;
        dmtId4e=null;
        metInvoice=null;
        metInvoice4e=null;
        mtsId=null;
        mtsId4e=null;
        metPo=null;
        metPo4e=null;
        metInvoiceDate=null;
        metInvoiceDate4e=null;
        metCreatedDate=null;
        metCreatedDate4e=null;
        metComments=null;
        metComments4e=null;
        mtypId=null;
        mtypId4e=null;
        metCapMax=null;
        metCapMax4e=null;


       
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

    public void setDmtId(String dmtId) {
        this.dmtId = dmtId;
    }

    public String getDmtId() {
        return dmtId;
    }

    public void setMetInvoice(String metInvoice) {
        this.metInvoice = metInvoice;
    }

    public String getMetInvoice() {
        return metInvoice;
    }

    public void setMtsId(String mtsId) {
        this.mtsId = mtsId;
    }

    public String getMtsId() {
        return mtsId;
    }

    public void setMetPo(String metPo) {
        this.metPo = metPo;
    }

    public String getMetPo() {
        return metPo;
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

    public void setMtypId(String mtypId) {
        this.mtypId = mtypId;
    }

    public String getMtypId() {
        return mtypId;
    }

    public void setMetCapMax(String metCapMax) {
        this.metCapMax = metCapMax;
    }

    public String getMetCapMax() {
        return metCapMax;
    }

    public void setMbrDescription(String mbrDescription) {
        this.mbrDescription = mbrDescription;
    }

    public String getMbrDescription() {
        return mbrDescription;
    }

    public void setDmtDescription(String dmtDescription) {
        this.dmtDescription = dmtDescription;
    }

    public String getDmtDescription() {
        return dmtDescription;
    }

    public void setMtsDescription(String mtsDescription) {
        this.mtsDescription = mtsDescription;
    }

    public String getMtsDescription() {
        return mtsDescription;
    }

    public void setMtypDescription(String mtypDescription) {
        this.mtypDescription = mtypDescription;
    }

    public String getMtypDescription() {
        return mtypDescription;
    }

    public void setMbrId4e(String mbrId4e) {
        this.mbrId4e = mbrId4e;
    }

    public String getMbrId4e() {
        return mbrId4e;
    }

    public void setDmtId4e(String dmtId4e) {
        this.dmtId4e = dmtId4e;
    }

    public String getDmtId4e() {
        return dmtId4e;
    }

    public void setMetInvoice4e(String metInvoice4e) {
        this.metInvoice4e = metInvoice4e;
    }

    public String getMetInvoice4e() {
        return metInvoice4e;
    }

    public void setMtsId4e(String mtsId4e) {
        this.mtsId4e = mtsId4e;
    }

    public String getMtsId4e() {
        return mtsId4e;
    }

    public void setMetPo4e(String metPo4e) {
        this.metPo4e = metPo4e;
    }

    public String getMetPo4e() {
        return metPo4e;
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

    public void setMtypId4e(String mtypId4e) {
        this.mtypId4e = mtypId4e;
    }

    public String getMtypId4e() {
        return mtypId4e;
    }

    public void setMetCapMax4e(String metCapMax4e) {
        this.metCapMax4e = metCapMax4e;
    }

    public String getMetCapMax4e() {
        return metCapMax4e;
    }

    public void setMetId4e(String metId4e) {
        this.metId4e = metId4e;
    }

    public String getMetId4e() {
        return metId4e;
    }

    public void setAfterInsert(String afterInsert) {
        this.afterInsert = afterInsert;
    }

    public String getAfterInsert() {
        return afterInsert;
    }

    public void setAuxiliar(String auxiliar) {
        this.auxiliar = auxiliar;
    }

    public String getAuxiliar() {
        return auxiliar;
    }
}



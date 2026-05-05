package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;

public class UuidStatusForm extends FormBase {
    private static Log log = LogFactory.getLog(UuidStatusForm.class);
    String uuId;
    String accId;
    String folioId;
    String responseDateI;
    String responseDateF;
    String cancelledStatus;
    String paymentId;
    String invoiceId;
    String noteId;
    String tipo;
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
            uuId = null;
            accId = null;
            folioId = null;
            responseDateI = null;
            responseDateF = null;
            cancelledStatus = null;
            paymentId = null;
            invoiceId = null;
            noteId = null;
            tipo = null;
        }
        
    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }
    
    public void setUuId(String uuId) {
        this.uuId = uuId;
    }
    public String getUuId() {
        return uuId;
    }
    
    public void setAccId(String accId) {
        this.accId = accId;
    }
    public String getAccId() {
        return accId;
    }
    
    public void setFolioId(String folioId) {
        this.folioId = folioId;
    }
    public String getFolioId() {
        return folioId;
    }
    
    public void setResponseDateI(String responseDateI) {
        this.responseDateI = responseDateI;
    }
    public String getResponseDateI() {
        return responseDateI;
    }
    public void setResponseDateF(String responseDateF) {
        this.responseDateF = responseDateF;
    }
    public String getResponseDateF() {
        return responseDateF;
    }
    
    public void setCancelledStatus(String cancelledStatus) {
        this.cancelledStatus = cancelledStatus;
    }
    public String getCancelledStatus() {
        return cancelledStatus;
    }
    
    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }
    public String getPaymentId() {
        return paymentId;
    }
    
    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }
    public String getInvoiceId() {
        return invoiceId;
    }
    
    public void setNoteId(String noteId) {
        this.noteId = noteId;
    }
    public String getNoteId() {
        return noteId;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public String getTipo() {
        return tipo;
    }
}

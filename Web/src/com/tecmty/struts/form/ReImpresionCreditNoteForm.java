package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class ReImpresionCreditNoteForm extends FormBase {
    private String accId;
    private String folId;
    private String creditNoteId;
    private String valAux;
    private String movId;
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
    }

    public ReImpresionCreditNoteForm() {
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setMovId(String movId) {
        this.movId = movId;
    }

    public String getMovId() {
        return movId;
    }

    public void setFolId(String folId) {
        this.folId = folId;
    }

    public String getFolId() {
        return folId;
    }

    public void setCreditNoteId(String creditNoteId) {
        this.creditNoteId = creditNoteId;
    }

    public String getCreditNoteId() {
        return creditNoteId;
    }

    public void setValAux(String valAux) {
        this.valAux = valAux;
    }

    public String getValAux() {
        return valAux;
    }
}

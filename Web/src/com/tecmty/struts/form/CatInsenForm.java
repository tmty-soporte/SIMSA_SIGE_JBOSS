package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatInsenForm extends FormBase {
    private static Log log = LogFactory.getLog(CatInsenForm.class);

    private String inseId;
    private String accId;
    private String inseIfeFolio;
    private String inseInsenFolio;
    private String inseStatus;
    private String inseVerificationDate;
    private String inseInscriptionDate;
    private String inseExpireDate;
    private String inseId4e;
    private String accId4e;
    private String inseIfeFolio4e;
    private String inseInsenFolio4e;
    private String inseStatus4e;
    private String inseVerificationDate4e;
    private String inseInscriptionDate4e;
    private String inseExpireDate4e;
    private String comments4e;
    private String fVerificacionBus;
    private String fVencimientoBus;
    private String fInscripcionBus;

    private String buscaActualizado;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        inseId4e = null;
        //accId4e = null;
        inseIfeFolio4e = null;
        inseInsenFolio4e = null;
        inseStatus4e = null;
        inseVerificationDate4e = null;
        inseInscriptionDate4e = null;
        inseExpireDate4e = null;
        fVerificacionBus = null;
        fVencimientoBus = null;
        fInscripcionBus = null;
        setAxn(null);
    }

    public void setInseId(String inseId) {
        this.inseId = inseId;
    }

    public String getInseId() {
        return inseId;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setInseIfeFolio(String inseIfeFolio) {
        this.inseIfeFolio = inseIfeFolio;
    }

    public String getInseIfeFolio() {
        return inseIfeFolio;
    }

    public void setInseStatus(String inseStatus) {
        this.inseStatus = inseStatus;
    }

    public String getInseStatus() {
        return inseStatus;
    }

    public void setInseVerificationDate(String inseVerificationDate) {
        this.inseVerificationDate = inseVerificationDate;
    }

    public String getInseVerificationDate() {
        return inseVerificationDate;
    }

    public void setInseInscriptionDate(String inseInscriptionDate) {
        this.inseInscriptionDate = inseInscriptionDate;
    }

    public String getInseInscriptionDate() {
        return inseInscriptionDate;
    }

    public void setInseExpireDate(String inseExpireDate) {
        this.inseExpireDate = inseExpireDate;
    }

    public String getInseExpireDate() {
        return inseExpireDate;
    }

    public void setInseId4e(String inseId4e) {
        this.inseId4e = inseId4e;
    }

    public String getInseId4e() {
        return inseId4e;
    }

    public void setAccId4e(String accId4e) {
        this.accId4e = accId4e;
    }

    public String getAccId4e() {
        return accId4e;
    }

    public void setInseIfeFolio4e(String inseIfeFolio4e) {
        this.inseIfeFolio4e = inseIfeFolio4e;
    }

    public String getInseIfeFolio4e() {
        return inseIfeFolio4e;
    }

    public void setInseStatus4e(String inseStatus4e) {
        this.inseStatus4e = inseStatus4e;
    }

    public String getInseStatus4e() {
        return inseStatus4e;
    }

    public void setInseVerificationDate4e(String inseVerificationDate4e) {
        this.inseVerificationDate4e = inseVerificationDate4e;
    }

    public String getInseVerificationDate4e() {
        return inseVerificationDate4e;
    }

    public void setInseInscriptionDate4e(String inseInscriptionDate4e) {
        this.inseInscriptionDate4e = inseInscriptionDate4e;
    }

    public String getInseInscriptionDate4e() {
        return inseInscriptionDate4e;
    }

    public void setInseExpireDate4e(String inseExpireDate4e) {
        this.inseExpireDate4e = inseExpireDate4e;
    }

    public String getInseExpireDate4e() {
        return inseExpireDate4e;
    }

    public void setBuscaActualizado(String buscaActualizado) {
        this.buscaActualizado = buscaActualizado;
    }

    public String getBuscaActualizado() {
        return buscaActualizado;
    }

    public void setInseInsenFolio(String inseInsenFolio) {
        this.inseInsenFolio = inseInsenFolio;
    }

    public String getInseInsenFolio() {
        return inseInsenFolio;
    }

    public void setInseInsenFolio4e(String inseInsenFolio4e) {
        this.inseInsenFolio4e = inseInsenFolio4e;
    }

    public String getInseInsenFolio4e() {
        return inseInsenFolio4e;
    }

    public void setComments4e(String comments4e) {
        this.comments4e = comments4e;
    }

    public String getComments4e() {
        return comments4e;
    }


    public void setFVerificacionBus(String fVerificacionBus) {
        this.fVerificacionBus = fVerificacionBus;
    }

    public String getFVerificacionBus() {
        return fVerificacionBus;
    }

    public void setFVencimientoBus(String fVencimientoBus) {
        this.fVencimientoBus = fVencimientoBus;
    }

    public String getFVencimientoBus() {
        return fVencimientoBus;
    }

    public void setFInscripcionBus(String fInscripcionBus) {
        this.fInscripcionBus = fInscripcionBus;
    }

    public String getFInscripcionBus() {
        return fInscripcionBus;
    }
}

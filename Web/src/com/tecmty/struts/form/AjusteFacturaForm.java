package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class AjusteFacturaForm extends FormBase {
    private String accId;
    private String invoiceId;
    private String periodo;
    private String movId;
    private String ajusteLect;
    private String lecturaAnt;
    private String lecturaAct;
    private String anmId;
    private String fechaMicExecution;
    private String fechaLectDate;
    private String fechaLastDate;
    private String promedioConsumo;
    private String accIdAux;

    public AjusteFacturaForm() {
    }
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        accId = null;
        invoiceId = null;
        periodo = null;
        movId = null;
        ajusteLect = null;
        lecturaAnt = null;
        lecturaAct = null;
        anmId = null;
        fechaMicExecution = null;
        fechaLectDate = null;
        fechaLastDate = null;
        promedioConsumo = null;
        accIdAux = null;
        setAxn(null);
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setMovId(String movId) {
        this.movId = movId;
    }

    public String getMovId() {
        return movId;
    }

    public void setAjusteLect(String ajusteLect) {
        this.ajusteLect = ajusteLect;
    }

    public String getAjusteLect() {
        return ajusteLect;
    }

    public void setLecturaAct(String lecturaAct) {
        this.lecturaAct = lecturaAct;
    }

    public String getLecturaAct() {
        return lecturaAct;
    }

    public void setLecturaAnt(String lecturaAnt) {
        this.lecturaAnt = lecturaAnt;
    }

    public String getLecturaAnt() {
        return lecturaAnt;
    }

    public void setAnmId(String anmId) {
        this.anmId = anmId;
    }

    public String getAnmId() {
        return anmId;
    }

    public void setFechaMicExecution(String fechaMicExecution) {
        this.fechaMicExecution = fechaMicExecution;
    }

    public String getFechaMicExecution() {
        return fechaMicExecution;
    }

    public void setFechaLectDate(String fechaLectDate) {
        this.fechaLectDate = fechaLectDate;
    }

    public String getFechaLectDate() {
        return fechaLectDate;
    }

    public void setFechaLastDate(String fechaLastDate) {
        this.fechaLastDate = fechaLastDate;
    }

    public String getFechaLastDate() {
        return fechaLastDate;
    }

    public void setPromedioConsumo(String promedioConsumo) {
        this.promedioConsumo = promedioConsumo;
    }

    public String getPromedioConsumo() {
        return promedioConsumo;
    }

    public void setAccIdAux(String accIdAux) {
        this.accIdAux = accIdAux;
    }

    public String getAccIdAux() {
        return accIdAux;
    }
}

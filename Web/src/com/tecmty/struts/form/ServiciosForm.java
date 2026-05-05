package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class ServiciosForm extends FormBase {
    private static Log log = LogFactory.getLog(ServiciosForm.class);

    private String accId;
    private String clnId;
    private String enganche; //downpayment
    private String numMensualidad; //monthly_payments
    private String intMensual; //monthly_interest
    private String monMensual;
    private String feaId;
    private String folId;
    private String totFact;

    //para el CNA
    private String cnaId;
    private String cnaStatus;
    //


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        accId = null;
        clnId = null;
        cnaId = null;
        cnaStatus = null;
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setEnganche(String enganche) {
        this.enganche = enganche;
    }

    public String getEnganche() {
        return enganche;
    }

    public void setNumMensualidad(String numMensualidad) {
        this.numMensualidad = numMensualidad;
    }

    public String getNumMensualidad() {
        return numMensualidad;
    }

    public void setMonMensual(String monMensual) {
        this.monMensual = monMensual;
    }

    public String getMonMensual() {
        return monMensual;
    }

    public void setIntMensual(String intMensual) {
        this.intMensual = intMensual;
    }

    public String getIntMensual() {
        return intMensual;
    }

    public void setClnId(String clnId) {
        this.clnId = clnId;
    }

    public String getClnId() {
        return clnId;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setFeaId(String feaId) {
        this.feaId = feaId;
    }

    public String getFeaId() {
        return feaId;
    }

    public void setFolId(String folId) {
        this.folId = folId;
    }

    public String getFolId() {
        return folId;
    }

    public void setTotFact(String totFact) {
        this.totFact = totFact;
    }

    public String getTotFact() {
        return totFact;
    }

    public void setCnaId(String cnaId) {
        this.cnaId = cnaId;
    }

    public String getCnaId() {
        return cnaId;
    }

    public void setCnaStatus(String cnaStatus) {
        this.cnaStatus = cnaStatus;
    }

    public String getCnaStatus() {
        return cnaStatus;
    }
}

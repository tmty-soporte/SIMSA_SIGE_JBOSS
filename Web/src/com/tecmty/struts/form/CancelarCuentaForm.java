package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CancelarCuentaForm extends FormBase {
    private static Log log = LogFactory.getLog(CambioNombreCuentaForm.class);
    private String accId;
    private String axnPager;
    private String clnId;
    private String error;
    private String folio;
    private String medidor;
    private String metId;
    private String metId4R;
    private String mbrId;
    private String accMeter;
    private String totalDue;
    private String consumo;
    private String rId;
    private String actionRet;
    private String axnRet;
    private String fieldRet;
    private String precioMedidor;
    private String totalConceptos;
    private String total;
    private String rcanId;
    private String comments;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        axnPager = null;
        setAxn(null);
        error = null;
        folio = null;
        accId = null;
        rcanId = null;
        comments = null;
    }


    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }


    public void setAxnPager(String axnPager) {
        this.axnPager = axnPager;
    }

    public String getAxnPager() {
        return axnPager;
    }

    public void setRId(String rId) {
        this.rId = rId;
    }

    public String getRId() {
        return rId;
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


    public void setClnId(String clnId) {
        this.clnId = clnId;
    }

    public String getClnId() {
        return clnId;
    }


    public void setError(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getFolio() {
        return folio;
    }

    public void setMedidor(String medidor) {
        this.medidor = medidor;
    }

    public String getMedidor() {
        return medidor;
    }

    public void setMetId(String metId) {
        this.metId = metId;
    }

    public String getMetId() {
        return metId;
    }

    public void setMetId4R(String metId4R) {
        this.metId4R = metId4R;
    }

    public String getMetId4R() {
        return metId4R;
    }

    public void setMbrId(String mbrId) {
        this.mbrId = mbrId;
    }

    public String getMbrId() {
        return mbrId;
    }

    public void setAccMeter(String accMeter) {
        this.accMeter = accMeter;
    }

    public String getAccMeter() {
        return accMeter;
    }

    public void setTotalDue(String totalDue) {
        this.totalDue = totalDue;
    }

    public String getTotalDue() {
        return totalDue;
    }

    public void setConsumo(String consumo) {
        this.consumo = consumo;
    }

    public String getConsumo() {
        return consumo;
    }

    public void setPrecioMedidor(String precioMedidor) {
        this.precioMedidor = precioMedidor;
    }

    public String getPrecioMedidor() {
        return precioMedidor;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getTotal() {
        return total;
    }

    public void setTotalConceptos(String totalConceptos) {
        this.totalConceptos = totalConceptos;
    }

    public String getTotalConceptos() {
        return totalConceptos;
    }

    public void setRcanId(String rcanId) {
        this.rcanId = rcanId;
    }

    public String getRcanId() {
        return rcanId;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getComments() {
        return comments;
    }
}

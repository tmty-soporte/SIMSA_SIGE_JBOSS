package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatComercialCalendarForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String subsistema;
    private String sector;
    private String periodo;
    private String subsistema4e;
    private String sector4e;
    private String periodo4e;
    private String lectura4e;
    private String validacion4e;
    private String facturacion4e;
    private String emision4e;
    private String entrega4e;
    private String vencimiento4e;
    private String suspension4e;
    private String domicializacion4e;
    private String estatus4e;
    private String periodo24e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        subsistema = null;
        sector = null;
        periodo = null;
        subsistema4e = null;
        sector4e = null;
        periodo4e = null;
        lectura4e = null;
        validacion4e = null;
        facturacion4e = null;
        emision4e = null;
        entrega4e = null;
        vencimiento4e = null;
        suspension4e = null;
        domicializacion4e = null;
        estatus4e = null;
        periodo24e = null;
        setAxn(null);

    }


    public void setSubsistema(String subsistema) {
        this.subsistema = subsistema;
    }

    public String getSubsistema() {
        return subsistema;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getSector() {
        return sector;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setSubsistema4e(String subsistema4e) {
        this.subsistema4e = subsistema4e;
    }

    public String getSubsistema4e() {
        return subsistema4e;
    }

    public void setSector4e(String sector4e) {
        this.sector4e = sector4e;
    }

    public String getSector4e() {
        return sector4e;
    }

    public void setPeriodo4e(String periodo4e) {
        this.periodo4e = periodo4e;
    }

    public String getPeriodo4e() {
        return periodo4e;
    }

    public void setLectura4e(String lectura4e) {
        this.lectura4e = lectura4e;
    }

    public String getLectura4e() {
        return lectura4e;
    }

    public void setValidacion4e(String validacion4e) {
        this.validacion4e = validacion4e;
    }

    public String getValidacion4e() {
        return validacion4e;
    }

    public void setFacturacion4e(String facturacion4e) {
        this.facturacion4e = facturacion4e;
    }

    public String getFacturacion4e() {
        return facturacion4e;
    }

    public void setEmision4e(String emision4e) {
        this.emision4e = emision4e;
    }

    public String getEmision4e() {
        return emision4e;
    }

    public void setEntrega4e(String entrega4e) {
        this.entrega4e = entrega4e;
    }

    public String getEntrega4e() {
        return entrega4e;
    }

    public void setVencimiento4e(String vencimiento4e) {
        this.vencimiento4e = vencimiento4e;
    }

    public String getVencimiento4e() {
        return vencimiento4e;
    }

    public void setSuspension4e(String suspension4e) {
        this.suspension4e = suspension4e;
    }

    public String getSuspension4e() {
        return suspension4e;
    }

    public void setDomicializacion4e(String domicializacion4e) {
        this.domicializacion4e = domicializacion4e;
    }

    public String getDomicializacion4e() {
        return domicializacion4e;
    }

    public void setEstatus4e(String estatus4e) {
        this.estatus4e = estatus4e;
    }

    public String getEstatus4e() {
        return estatus4e;
    }

    public void setPeriodo24e(String periodo24e) {
        this.periodo24e = periodo24e;
    }

    public String getPeriodo24e() {
        return periodo24e;
    }
}


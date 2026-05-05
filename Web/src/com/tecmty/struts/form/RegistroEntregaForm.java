package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;

public class RegistroEntregaForm extends FormBase {
    private static Log log = LogFactory.getLog(RegistroEntregaForm.class);

    public RegistroEntregaForm() {}
    private String cuenta;
    private String subsistema;
    private String sector;
    private String tarifa;
    private String fechaEntrega;
    private String fechaEntregaInicial;
    private String fechaEntregaFinal;
    private String userId;
    private String periodoEntrega;
    
    private String deliveryLongitud;
    private String deliveryLatitud;
    private String estatusEntregas;
    private String estatusEntrega;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        cuenta = null;
        subsistema = null;
        sector = null;
        tarifa = null;
        fechaEntrega = null;
        fechaEntregaInicial = null;
        fechaEntregaFinal = null;
        userId = null;
        periodoEntrega = null;
        deliveryLongitud = null;
        deliveryLatitud = null;
        estatusEntregas = null;
        estatusEntrega = null;
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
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

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }
    public void setFechaEntregaInicial(String fechaEntregaInicial) {
        this.fechaEntregaInicial = fechaEntregaInicial;
    }

    public String getFechaEntregaInicial() {
        return fechaEntregaInicial;
    }

    public void setFechaEntregaFinal(String fechaEntregaFinal) {
        this.fechaEntregaFinal = fechaEntregaFinal;
    }

    public String getFechaEntregaFinal() {
        return fechaEntregaFinal;
    }

    public void setUsuarioEntrega(String userId) {
        this.userId = userId;
    }

    public String getUsuarioEntrega() {
        return userId;
    }

    public void setPeriodoEntrega(String periodoEntrega) {
        this.periodoEntrega = periodoEntrega;
    }

    public String getPeriodoEntrega() {
        return periodoEntrega;
    }
    
    public void setDeliveryLongitud(String deliveryLongitud){
        this.deliveryLongitud = deliveryLongitud;
    }
    public String getDeliveryLongitud(){
        return deliveryLongitud;
    }
    
    public void setDeliveryLatitud(String deliveryLatitud){
        this.deliveryLatitud = deliveryLatitud;
    }
    public String getDeliveryLatitud(){
        return deliveryLatitud;
    }
    
    public void setEstatusEntregas(String estatusEntregas){
        this.estatusEntregas = estatusEntregas;
    }
    public String getEstatusEntregas(){
        return estatusEntregas;
    }
    
    public void setEstatusEntrega(String estatusEntrega){
        this.estatusEntrega = estatusEntrega;
    }
    public String getEstatusEntrega(){
        return estatusEntrega;
    }
}
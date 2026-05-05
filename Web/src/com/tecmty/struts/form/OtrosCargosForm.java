package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class OtrosCargosForm extends FormBase {
    private static Log log = LogFactory.getLog(OtrosCargosForm.class);

    private String accId;
    private String conId;
    private String plazos;
    private String cantidad;
    private String descuento;
    private String precio;
    private String preBand;
    private String canBand;
    private String plaBand;
    private String desBand;
    private String focusHabilita;
    private String camposHabilita;
    private String radioOpcion;
    private String tipoOpcion;
    private String radioIva;
    private String tipoOpcionIva;
    private String folId;
    private String actionRetOtrosCargos;
    private String axnRetOtrosCargos;
    private String validStatus;
    private String reqId;
    private String valPrecioAbajo;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        plazos = null;
        cantidad = null;
        descuento = null;
        precio = null;
        setAxn(null);
        validStatus = null;
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }


    public void setConId(String conId) {
        this.conId = conId;
    }

    public String getConId() {
        return conId;
    }

    public void setPlazos(String plazos) {
        this.plazos = plazos;
    }

    public String getPlazos() {
        return plazos;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setDescuento(String descuento) {
        this.descuento = descuento;
    }

    public String getDescuento() {
        return descuento;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPreBand(String preBand) {
        this.preBand = preBand;
    }

    public String getPreBand() {
        return preBand;
    }

    public void setCanBand(String canBand) {
        this.canBand = canBand;
    }

    public String getCanBand() {
        return canBand;
    }

    public void setPlaBand(String plaBand) {
        this.plaBand = plaBand;
    }

    public String getPlaBand() {
        return plaBand;
    }

    public void setDesBand(String desBand) {
        this.desBand = desBand;
    }

    public String getDesBand() {
        return desBand;
    }

    public void setFocusHabilita(String focusHabilita) {
        this.focusHabilita = focusHabilita;
    }

    public String getFocusHabilita() {
        return focusHabilita;
    }

    public void setCamposHabilita(String camposHabilita) {
        this.camposHabilita = camposHabilita;
    }

    public String getCamposHabilita() {
        return camposHabilita;
    }

    public void setRadioOpcion(String radioOpcion) {
        this.radioOpcion = radioOpcion;
    }

    public String getRadioOpcion() {
        return radioOpcion;
    }

    public void setTipoOpcion(String tipoOpcion) {
        this.tipoOpcion = tipoOpcion;
    }

    public String getTipoOpcion() {
        return tipoOpcion;
    }

    public void setFolId(String folId) {
        this.folId = folId;
    }

    public String getFolId() {
        return folId;
    }

    public void setActionRetOtrosCargos(String actionRetOtrosCargos) {
        this.actionRetOtrosCargos = actionRetOtrosCargos;
    }

    public String getActionRetOtrosCargos() {
        return actionRetOtrosCargos;
    }

    public void setAxnRetOtrosCargos(String axnRetOtrosCargos) {
        this.axnRetOtrosCargos = axnRetOtrosCargos;
    }

    public String getAxnRetOtrosCargos() {
        return axnRetOtrosCargos;
    }

    public void setValidStatus(String validStatus) {
        this.validStatus = validStatus;
    }

    public String getValidStatus() {
        return validStatus;
    }

    public void setReqId(String reqId) {
        this.reqId = reqId;
    }

    public String getReqId() {
        return reqId;
    }

    public void setValPrecioAbajo(String valPrecioAbajo) {
        this.valPrecioAbajo = valPrecioAbajo;
    }

    public String getValPrecioAbajo() {
        return valPrecioAbajo;
    }

    public void setTipoOpcionIva(String tipoOpcionIva) {
        this.tipoOpcionIva = tipoOpcionIva;
    }

    public String getTipoOpcionIva() {
        return tipoOpcionIva;
    }

    public void setRadioIva(String radioIva) {
        this.radioIva = radioIva;
    }

    public String getRadioIva() {
        return radioIva;
    }
}

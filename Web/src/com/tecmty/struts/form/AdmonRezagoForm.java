package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class AdmonRezagoForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String ubicacionToma4e;
    private String atendio4e;
    private String lectura4e;
    private String estadoMedidor4e;
    private String diametroMedidor4e;
    private String materialMedidor4e;
    private String dispositivoLimitador4e;
    private String comments4e;
    private String fechaRealizacion4e;
    private String nOrden4e;
    private String nOrden;
    private String tipoOrden4e;
    private String accId4e;
    private String accId;
    private String norInicial;
    private String norFinal;
    private String fechaRealizacionInicial;
    private String fechaRealizacionFinal;
    private String fechaImpInicial;
    private String fechaImpFinal;
    private String mesesAdeudoInicial;
    private String mesesAdeudoFinal;
    private String colonia;
    private String subsistema;
    private String sector;
    private String sucursalId;
    private String status;
    private String tarifa;
    private String devId;
    private String tipoOrden;
    
    private String closedValve4e;
    private String padLocked4e;
    private String meterRemoval4e;
    private String otherCommentsF4e;
    private String otherComments;
    private String cancelComment;
    private String rcanWOId;
    private String flagCancel;
    private String fechaCreacionInicial;
    private String fechaCreacionFinal;
    

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        //setAxn(null);
        tipoOrden = "1";
        devId = null;
        cancelComment = "";
        rcanWOId ="-1";
    }


    public void setUbicacionToma4e(String ubicacionToma4e) {
        this.ubicacionToma4e = ubicacionToma4e;
    }

    public String getUbicacionToma4e() {
        return ubicacionToma4e;
    }

    public void setAtendio4e(String atendio4e) {
        this.atendio4e = atendio4e;
    }

    public String getAtendio4e() {
        return atendio4e;
    }

    public void setLectura4e(String lectura4e) {
        this.lectura4e = lectura4e;
    }

    public String getLectura4e() {
        return lectura4e;
    }

    public void setEstadoMedidor4e(String estadoMedidor4e) {
        this.estadoMedidor4e = estadoMedidor4e;
    }

    public String getEstadoMedidor4e() {
        return estadoMedidor4e;
    }

    public void setDiametroMedidor4e(String diametroMedidor4e) {
        this.diametroMedidor4e = diametroMedidor4e;
    }

    public String getDiametroMedidor4e() {
        return diametroMedidor4e;
    }

    public void setMaterialMedidor4e(String materialMedidor4e) {
        this.materialMedidor4e = materialMedidor4e;
    }

    public String getMaterialMedidor4e() {
        return materialMedidor4e;
    }

    public void setDispositivoLimitador4e(String dispositivoLimitador4e) {
        this.dispositivoLimitador4e = dispositivoLimitador4e;
    }

    public String getDispositivoLimitador4e() {
        return dispositivoLimitador4e;
    }

    public void setComments4e(String comments4e) {
        this.comments4e = comments4e;
    }

    public String getComments4e() {
        return comments4e;
    }

    public void setFechaRealizacion4e(String fechaRealizacion4e) {
        this.fechaRealizacion4e = fechaRealizacion4e;
    }

    public String getFechaRealizacion4e() {
        return fechaRealizacion4e;
    }

    public void setNOrden4e(String nOrden4e) {
        this.nOrden4e = nOrden4e;
    }

    public String getNOrden4e() {
        return nOrden4e;
    }

    public void setTipoOrden4e(String tipoOrden4e) {
        this.tipoOrden4e = tipoOrden4e;
    }

    public String getTipoOrden4e() {
        return tipoOrden4e;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setMesesAdeudoInicial(String mesesAdeudoInicial) {
        this.mesesAdeudoInicial = mesesAdeudoInicial;
    }

    public String getMesesAdeudoInicial() {
        return mesesAdeudoInicial;
    }

    public void setMesesAdeudoFinal(String mesesAdeudoFinal) {
        this.mesesAdeudoFinal = mesesAdeudoFinal;
    }

    public String getMesesAdeudoFinal() {
        return mesesAdeudoFinal;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getColonia() {
        return colonia;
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

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setSucursalId(String sucursalId) {
        this.sucursalId = sucursalId;
    }

    public String getSucursalId() {
        return sucursalId;
    }

    public void setFechaRealizacionInicial(String fechaRealizacionInicial) {
        this.fechaRealizacionInicial = fechaRealizacionInicial;
    }

    public String getFechaRealizacionInicial() {
        return fechaRealizacionInicial;
    }

    public void setFechaRealizacionFinal(String fechaRealizacionFinal) {
        this.fechaRealizacionFinal = fechaRealizacionFinal;
    }

    public String getFechaRealizacionFinal() {
        return fechaRealizacionFinal;
    }

    public void setFechaImpInicial(String fechaImpInicial) {
        this.fechaImpInicial = fechaImpInicial;
    }

    public String getFechaImpInicial() {
        return fechaImpInicial;
    }

    public void setFechaImpFinal(String fechaImpFinal) {
        this.fechaImpFinal = fechaImpFinal;
    }

    public String getFechaImpFinal() {
        return fechaImpFinal;
    }

    public void setNorInicial(String norInicial) {
        this.norInicial = norInicial;
    }

    public String getNorInicial() {
        return norInicial;
    }

    public void setNorFinal(String norFinal) {
        this.norFinal = norFinal;
    }

    public String getNorFinal() {
        return norFinal;
    }

    public void setDevId(String devId) {
        this.devId = devId;
    }

    public String getDevId() {
        return devId;
    }

    public void setTipoOrden(String tipoOrden) {
        this.tipoOrden = tipoOrden;
    }

    public String getTipoOrden() {
        return tipoOrden;
    }
    
    public void setAccId4e(String accId4e) {
        this.accId4e = accId4e;
    }

    public String getAccId4e() {
        return accId4e;
    }

    public void setNOrden(String nOrden) {
        this.nOrden = nOrden;
    }

    public String getNOrden() {
        return nOrden;
    }

    public void setClosedValve4e(String closedValve4e) {
        this.closedValve4e = closedValve4e;
    }

    public String getClosedValve4e() {
        return closedValve4e;
    }

    public void setPadLocked4e(String padLocked4e) {
        this.padLocked4e = padLocked4e;
    }

    public String getPadLocked4e() {
        return padLocked4e;
    }

    public void setMeterRemoval4e(String meterRemoval4e) {
        this.meterRemoval4e = meterRemoval4e;
    }

    public String getMeterRemoval4e() {
        return meterRemoval4e;
    }

    public void setOtherCommentsF4e(String otherCommentsF4e) {
        this.otherCommentsF4e = otherCommentsF4e;
    }

    public String getOtherCommentsF4e() {
        return otherCommentsF4e;
    }

    public void setOtherComments(String otherComments) {
        this.otherComments = otherComments;
    }

    public String getOtherComments() {
        return otherComments;
    }

    public void setCancelComment(String cancelComment) {
        this.cancelComment = cancelComment;
    }

    public String getCancelComment() {
        return cancelComment;
    }

    public void setRcanWOId(String rcanWOId) {
        this.rcanWOId = rcanWOId;
    }

    public String getRcanWOId() {
        return rcanWOId;
    }

    public void setFlagCancel(String flagCancel) {
        this.flagCancel = flagCancel;
    }

    public String getFlagCancel() {
        return flagCancel;
    }

    public void setFechaCreacionInicial(String fechaCreacionInicial) {
        this.fechaCreacionInicial = fechaCreacionInicial;
    }

    public String getFechaCreacionInicial() {
        return fechaCreacionInicial;
    }

    public void setFechaCreacionFinal(String fechaCreacionFinal) {
        this.fechaCreacionFinal = fechaCreacionFinal;
    }

    public String getFechaCreacionFinal() {
        return fechaCreacionFinal;
    }
}


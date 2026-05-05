package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class JuridicoForm extends FormBase {
    private static Log log = LogFactory.getLog(JuridicoForm.class);

    private String accId;
    private String secId;
    private String subId;
    private String ldeptId;
    private String ldeptId4e;
    private String accion;
    private String fechaIngreso;
    private String mesesAdeudo;
    private String mesesAdeudoActules;
    private String saldo;
    private String saldoActual;
    private String motivo;
    private String ldeptDescription;
    private String accion4e;
    private String comments4e;
    private String saldoFinal;
    private String fechaIngresoFinal;
    private String mesesAdeudoFinal;
    private String accId4e;
    private String rteId;
    private String fechaAviso;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        accId = null;
        secId = null;
        subId = null;
        ldeptId = null;
        accion = null;
        fechaIngreso = null;
        mesesAdeudo = null;
        mesesAdeudoActules = null;
        saldo = null;
        saldoActual = null;
        motivo = null;
        ldeptDescription = null;
        saldoFinal = null;
        fechaIngresoFinal = null;
        mesesAdeudoFinal = null;
        rteId = null;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setSecId(String secId) {
        this.secId = secId;
    }

    public String getSecId() {
        return secId;
    }

    public void setSubId(String subId) {
        this.subId = subId;
    }

    public String getSubId() {
        return subId;
    }

    public void setLdeptId(String ldeptId) {
        this.ldeptId = ldeptId;
    }

    public String getLdeptId() {
        return ldeptId;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getAccion() {
        return accion;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setMesesAdeudo(String mesesAdeudo) {
        this.mesesAdeudo = mesesAdeudo;
    }

    public String getMesesAdeudo() {
        return mesesAdeudo;
    }

    public void setSaldo(String saldo) {
        this.saldo = saldo;
    }

    public String getSaldo() {
        return saldo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setLdeptDescription(String ldeptDescription) {
        this.ldeptDescription = ldeptDescription;
    }

    public String getLdeptDescription() {
        return ldeptDescription;
    }

    public void setAccion4e(String accion4e) {
        this.accion4e = accion4e;
    }

    public String getAccion4e() {
        return accion4e;
    }

    public void setComments4e(String comments4e) {
        this.comments4e = comments4e;
    }

    public String getComments4e() {
        return comments4e;
    }

    public void setSaldoFinal(String saldoFinal) {
        this.saldoFinal = saldoFinal;
    }

    public String getSaldoFinal() {
        return saldoFinal;
    }

    public void setAccId4e(String accId4e) {
        this.accId4e = accId4e;
    }

    public String getAccId4e() {
        return accId4e;
    }

    public void setFechaIngresoFinal(String fechaIngresoFinal) {
        this.fechaIngresoFinal = fechaIngresoFinal;
    }

    public String getFechaIngresoFinal() {
        return fechaIngresoFinal;
    }

    public void setMesesAdeudoFinal(String mesesAdeudoFinal) {
        this.mesesAdeudoFinal = mesesAdeudoFinal;
    }

    public String getMesesAdeudoFinal() {
        return mesesAdeudoFinal;
    }

    public void setLdeptId4e(String ldeptId4e) {
        this.ldeptId4e = ldeptId4e;
    }

    public String getLdeptId4e() {
        return ldeptId4e;
    }

    public void setMesesAdeudoActules(String mesesAdeudoActules) {
        this.mesesAdeudoActules = mesesAdeudoActules;
    }

    public String getMesesAdeudoActules() {
        return mesesAdeudoActules;
    }

    public void setSaldoActual(String saldoActual) {
        this.saldoActual = saldoActual;
    }

    public String getSaldoActual() {
        return saldoActual;
    }

    public void setRteId(String rteId) {
        this.rteId = rteId;
    }

    public String getRteId() {
        return rteId;
    }

    public void setFechaAviso(String fechaAviso) {
        this.fechaAviso = fechaAviso;
    }

    public String getFechaAviso() {
        return fechaAviso;
    }
}

package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class OrdenaRutasForm extends FormBase {

    public OrdenaRutasForm() {
    }

    private String subsistema;
    private String sector;
    private String subRuta;
    private String lecturista;
    private String[] asignados;
    private String[] sinAsignar;
    private long numCuentas;
    private long totalRangos;
    private String cuentasFaltantes;
    private String pasaAsignar;
    private String listaTarget;
    private String listaSource;
    private String cuentaTarget;
    private String cuentasSource;
    private String elementosSeleccionadosSource;
    private String elementosSeleccionadosSourceAux;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        subsistema = null;
        sector = null;
        subRuta = null;
        pasaAsignar = null;
    }

    public void setSinAsignar(String[] sinAsignar) {
        this.sinAsignar = sinAsignar;
    }

    public String[] getSinAsignar() {
        return sinAsignar;
    }

    public void setAsignados(String[] asignados) {
        this.asignados = asignados;
    }

    public String[] getAsignados() {
        return asignados;
    }

    public void setSubRuta(String subRuta) {
        this.subRuta = subRuta;
    }

    public String getSubRuta() {
        return subRuta;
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

    public void setNumCuentas(long numCuentas) {
        this.numCuentas = numCuentas;
    }

    public long getNumCuentas() {
        return numCuentas;
    }

    public void setLecturista(String lecturista) {
        this.lecturista = lecturista;
    }

    public String getLecturista() {
        return lecturista;
    }

    public void setTotalRangos(long totalRangos) {
        this.totalRangos = totalRangos;
    }

    public long getTotalRangos() {
        return totalRangos;
    }

    public void setCuentasFaltantes(String cuentasFaltantes) {
        this.cuentasFaltantes = cuentasFaltantes;
    }

    public String getCuentasFaltantes() {
        return cuentasFaltantes;
    }

    public void setPasaAsignar(String pasaAsignar) {
        this.pasaAsignar = pasaAsignar;
    }

    public String getPasaAsignar() {
        return pasaAsignar;
    }

    public void setListaTarget(String listaTarget) {
        this.listaTarget = listaTarget;
    }

    public String getListaTarget() {
        return listaTarget;
    }

    public void setListaSource(String listaSource) {
        this.listaSource = listaSource;
    }

    public String getListaSource() {
        return listaSource;
    }

    public void setCuentaTarget(String cuentaTarget) {
        this.cuentaTarget = cuentaTarget;
    }

    public String getCuentaTarget() {
        return cuentaTarget;
    }

    public void setCuentasSource(String cuentasSource) {
        this.cuentasSource = cuentasSource;
    }

    public String getCuentasSource() {
        return cuentasSource;
    }

    public void setElementosSeleccionadosSource(String elementosSeleccionadosSource) {
        this.elementosSeleccionadosSource = elementosSeleccionadosSource;
    }

    public String getElementosSeleccionadosSource() {
        return elementosSeleccionadosSource;
    }
    public void setElementosSeleccionadosSourceAux(String elementosSeleccionadosSourceAux) {
        this.elementosSeleccionadosSourceAux = elementosSeleccionadosSourceAux;
    }

    public String getElementosSeleccionadosSourceAux() {
        return elementosSeleccionadosSourceAux;
    }
}

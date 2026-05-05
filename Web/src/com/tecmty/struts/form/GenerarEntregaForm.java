package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class GenerarEntregaForm extends FormBase {

    public GenerarEntregaForm() {
    }

    private String subsistema;
    private String sector;
    private String subRuta;
    private String lecturista;
    private long numCuentas;
    private long totalRangos;
    private String cuentasFaltantes;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        subsistema = null;
        sector = null;
        subRuta = null;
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
}

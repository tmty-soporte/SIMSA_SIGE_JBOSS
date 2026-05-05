package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class AltaCorteReconexionForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);


    private String cuenta;
    private String cuentaFinal;
    private String colonia;
    private String coloniaFinal;
    private String medidor;
    private String marcaMedidor;
    private String diametroToma;
    private String tipoMedidor;
    private String mesesAdeudo;
    private String mesesAdeudoFinal;
    private String subsistema;
    private String sector;
    private String manzana;
    private String lote;
    private String fraccion;
    private String claseUsuario;
    private String tipoUsuario;
    private String consumo;
    private String consumoFinal;
    private String tarifa;
    private String giro;
    private String importe;
    private String importeFinal;
    private String servicios;
    private String agrupacion;
    private String trabajo;
    private String anomalia;
    private String tipoOrden;
    private String cactId;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

   

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        tipoOrden = null;
        cactId = null;
        setAxn(null);
    }


    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuentaFinal(String cuentaFinal) {
        this.cuentaFinal = cuentaFinal;
    }

    public String getCuentaFinal() {
        return cuentaFinal;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getColonia() {
        return colonia;
    }

    public void setColoniaFinal(String coloniaFinal) {
        this.coloniaFinal = coloniaFinal;
    }

    public String getColoniaFinal() {
        return coloniaFinal;
    }

    public void setMedidor(String medidor) {
        this.medidor = medidor;
    }

    public String getMedidor() {
        return medidor;
    }

    public void setMarcaMedidor(String marcaMedidor) {
        this.marcaMedidor = marcaMedidor;
    }

    public String getMarcaMedidor() {
        return marcaMedidor;
    }

    public void setDiametroToma(String diametroToma) {
        this.diametroToma = diametroToma;
    }

    public String getDiametroToma() {
        return diametroToma;
    }

    public void setTipoMedidor(String tipoMedidor) {
        this.tipoMedidor = tipoMedidor;
    }

    public String getTipoMedidor() {
        return tipoMedidor;
    }

    public void setMesesAdeudo(String mesesAdeudo) {
        this.mesesAdeudo = mesesAdeudo;
    }

    public String getMesesAdeudo() {
        return mesesAdeudo;
    }

    public void setMesesAdeudoFinal(String mesesAdeudoFinal) {
        this.mesesAdeudoFinal = mesesAdeudoFinal;
    }

    public String getMesesAdeudoFinal() {
        return mesesAdeudoFinal;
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

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getManzana() {
        return manzana;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getLote() {
        return lote;
    }

    public void setFraccion(String fraccion) {
        this.fraccion = fraccion;
    }

    public String getFraccion() {
        return fraccion;
    }

    public void setClaseUsuario(String claseUsuario) {
        this.claseUsuario = claseUsuario;
    }

    public String getClaseUsuario() {
        return claseUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setConsumo(String consumo) {
        this.consumo = consumo;
    }

    public String getConsumo() {
        return consumo;
    }

    public void setConsumoFinal(String consumoFinal) {
        this.consumoFinal = consumoFinal;
    }

    public String getConsumoFinal() {
        return consumoFinal;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setGiro(String giro) {
        this.giro = giro;
    }

    public String getGiro() {
        return giro;
    }

    public void setImporte(String importe) {
        this.importe = importe;
    }

    public String getImporte() {
        return importe;
    }

    public void setImporteFinal(String importeFinal) {
        this.importeFinal = importeFinal;
    }

    public String getImporteFinal() {
        return importeFinal;
    }

    public void setServicios(String servicios) {
        this.servicios = servicios;
    }

    public String getServicios() {
        return servicios;
    }

    public void setAgrupacion(String agrupacion) {
        this.agrupacion = agrupacion;
    }

    public String getAgrupacion() {
        return agrupacion;
    }

    public void setTrabajo(String trabajo) {
        this.trabajo = trabajo;
    }

    public String getTrabajo() {
        return trabajo;
    }

    public void setAnomalia(String anomalia) {
        this.anomalia = anomalia;
    }

    public String getAnomalia() {
        return anomalia;
    }

    public void setTipoOrden(String tipoOrden) {
        this.tipoOrden = tipoOrden;
    }

    public String getTipoOrden() {
        return tipoOrden;
    }

    public void setCactId(String cactId) {
        this.cactId = cactId;
    }

    public String getCactId() {
        return cactId;
    }
}


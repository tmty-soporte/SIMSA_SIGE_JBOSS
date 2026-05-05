package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class FactibilidadForm extends FormBase {
    private static Log log = LogFactory.getLog(FactibilidadForm.class);

    private String accId;
    private String clnId;
    private String enganche;
    private String numMensualidad;
    private String intMensual;
    private String monMensual;
    private String feaId;
    private String folId;
    private String totFact;
    private String colonia;
    private String direccion;
    private String fraccionamiento;
    private String tipoObra;
    private String ubicacionObra;
    private String descripcionObra;
    private String constructor;
    private String superficieTerreno;
    private String metrosConstruir;
    private String totalLotes;
    private String totalViviendas;
    private String requisito;
    private String codigo;
    private String descripcion;
    private String precio;
    private String cantidad;
    private String preBand;
    private String canBand;
    private String condicionespago;
    private String lotesIncluidos;
    private String manzana;
    private String valPrecioAbajo;
    private String radioIva;
    private String tipoOpcionIva;
    private String interes;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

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


    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getColonia() {
        return colonia;
    }


    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setFraccionamiento(String fraccionamiento) {
        this.fraccionamiento = fraccionamiento;
    }

    public String getFraccionamiento() {
        return fraccionamiento;
    }

    public void setTipoObra(String tipoObra) {
        this.tipoObra = tipoObra;
    }

    public String getTipoObra() {
        return tipoObra;
    }

    public void setUbicacionObra(String ubicacionObra) {
        this.ubicacionObra = ubicacionObra;
    }

    public String getUbicacionObra() {
        return ubicacionObra;
    }

    public void setDescripcionObra(String descripcionObra) {
        this.descripcionObra = descripcionObra;
    }

    public String getDescripcionObra() {
        return descripcionObra;
    }

    public void setConstructor(String constructor) {
        this.constructor = constructor;
    }

    public String getConstructor() {
        return constructor;
    }

    public void setSuperficieTerreno(String superficieTerreno) {
        this.superficieTerreno = superficieTerreno;
    }

    public String getSuperficieTerreno() {
        return superficieTerreno;
    }

    public void setMetrosConstruir(String metrosConstruir) {
        this.metrosConstruir = metrosConstruir;
    }

    public String getMetrosConstruir() {
        return metrosConstruir;
    }

    public void setTotalLotes(String totalLotes) {
        this.totalLotes = totalLotes;
    }

    public String getTotalLotes() {
        return totalLotes;
    }

    public void setTotalViviendas(String totalViviendas) {
        this.totalViviendas = totalViviendas;
    }

    public String getTotalViviendas() {
        return totalViviendas;
    }

    public void setRequisito(String requisito) {
        this.requisito = requisito;
    }

    public String getRequisito() {
        return requisito;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getPrecio() {
        return precio;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public String getCantidad() {
        return cantidad;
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

    public void setCondicionespago(String condicionespago) {
        this.condicionespago = condicionespago;
    }

    public String getCondicionespago() {
        return condicionespago;
    }

    public void setLotesIncluidos(String lotesIncluidos) {
        this.lotesIncluidos = lotesIncluidos;
    }

    public String getLotesIncluidos() {
        return lotesIncluidos;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getManzana() {
        return manzana;
    }

    public void setValPrecioAbajo(String valPrecioAbajo) {
        this.valPrecioAbajo = valPrecioAbajo;
    }

    public String getValPrecioAbajo() {
        return valPrecioAbajo;
    }

    public void setRadioIva(String radioIva) {
        this.radioIva = radioIva;
    }

    public String getRadioIva() {
        return radioIva;
    }

    public void setTipoOpcionIva(String tipoOpcionIva) {
        this.tipoOpcionIva = tipoOpcionIva;
    }

    public String getTipoOpcionIva() {
        return tipoOpcionIva;
    }

    public void setInteres(String interes) {
        this.interes = interes;
    }

    public String getInteres() {
        return interes;
    }
}

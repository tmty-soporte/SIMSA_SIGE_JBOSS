package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class LotesForm extends FormBase {
    private static Log log = LogFactory.getLog(LotesForm.class);
    String lotCircuitNum;
    String lotCircuitNum4e;
    String subsistema;
    String sector;
    String manzana;
    String lote;
    String fraccion;
    String circHidraulico;
    String tipoCalle;
    String calle;
    String numExt;
    String tipoInt;
    String numInt;
    String orientacion;
    String codigoPostal;
    String ciudad;
    String numCatastral;
    String colonia;
    String clnId;
    String accId;
    String estatus;
    String lotId;
    String torre;

    String subsistema4e;
    String sector4e;
    String manzana4e;
    String lote4e;
    String fraccion4e;
    String circHidraulico4e;
    String tipoCalle4e;
    String calle4e;
    String numExt4e;
    String tipoInt4e;
    String numInt4e;
    String orientacion4e;
    String codigoPostal4e;
    String numCatastral4e;
    String colonia4e;
    String ciudad4e;
    String estatus4e;
    String lotId4e;
    String tower;
    String betweenStreets4e;
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        betweenStreets4e = null;
        subsistema = null;
        sector = null;
        manzana = null;
        lote = null;
        fraccion = null;
        circHidraulico = null;
        tipoCalle = null;
        calle = null;
        numExt = null;
        tipoInt = null;
        numInt = null;
        orientacion = null;
        codigoPostal = null;
        ciudad = null;
        numCatastral = null;
        colonia = null;
        torre = null;
        lotCircuitNum = null;
        lotCircuitNum4e = null;
        subsistema4e = null;
        sector4e = null;
        manzana4e = null;
        lote4e = null;
        fraccion4e = null;
        circHidraulico4e = null;
        tipoCalle4e = null;
        calle4e = null;
        numExt4e = null;
        tipoInt4e = null;
        numInt4e = null;
        orientacion4e = null;
        codigoPostal4e = null;
        ciudad4e = null;
        numCatastral4e = null;
        colonia4e = null;
        setAxn(null);
        tower = null;
    }


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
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

    public void setCircHidraulico(String circHidraulico) {
        this.circHidraulico = circHidraulico;
    }

    public String getCircHidraulico() {
        return circHidraulico;
    }

    public void setTipoCalle(String tipoCalle) {
        this.tipoCalle = tipoCalle;
    }

    public String getTipoCalle() {
        return tipoCalle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCalle() {
        return calle;
    }

    public void setNumExt(String numExt) {
        this.numExt = numExt;
    }

    public String getNumExt() {
        return numExt;
    }

    public void setTipoInt(String tipoInt) {
        this.tipoInt = tipoInt;
    }

    public String getTipoInt() {
        return tipoInt;
    }

    public void setNumInt(String numInt) {
        this.numInt = numInt;
    }

    public String getNumInt() {
        return numInt;
    }

    public void setOrientacion(String orientacion) {
        this.orientacion = orientacion;
    }

    public String getOrientacion() {
        return orientacion;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setNumCatastral(String numCatastral) {
        this.numCatastral = numCatastral;
    }

    public String getNumCatastral() {
        return numCatastral;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getColonia() {
        return colonia;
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

    public void setManzana4e(String manzana4e) {
        this.manzana4e = manzana4e;
    }

    public String getManzana4e() {
        return manzana4e;
    }

    public void setLote4e(String lote4e) {
        this.lote4e = lote4e;
    }

    public String getLote4e() {
        return lote4e;
    }

    public void setFraccion4e(String fraccion4e) {
        this.fraccion4e = fraccion4e;
    }

    public String getFraccion4e() {
        return fraccion4e;
    }

    public void setCircHidraulico4e(String circHidraulico4e) {
        this.circHidraulico4e = circHidraulico4e;
    }

    public String getCircHidraulico4e() {
        return circHidraulico4e;
    }

    public void setTipoCalle4e(String tipoCalle4e) {
        this.tipoCalle4e = tipoCalle4e;
    }

    public String getTipoCalle4e() {
        return tipoCalle4e;
    }

    public void setCalle4e(String calle4e) {
        this.calle4e = calle4e;
    }

    public String getCalle4e() {
        return calle4e;
    }

    public void setNumExt4e(String numExt4e) {
        this.numExt4e = numExt4e;
    }

    public String getNumExt4e() {
        return numExt4e;
    }

    public void setTipoInt4e(String tipoInt4e) {
        this.tipoInt4e = tipoInt4e;
    }

    public String getTipoInt4e() {
        return tipoInt4e;
    }

    public void setNumInt4e(String numInt4e) {
        this.numInt4e = numInt4e;
    }

    public String getNumInt4e() {
        return numInt4e;
    }

    public void setOrientacion4e(String orientacion4e) {
        this.orientacion4e = orientacion4e;
    }

    public String getOrientacion4e() {
        return orientacion4e;
    }

    public void setCodigoPostal4e(String codigoPostal4e) {
        this.codigoPostal4e = codigoPostal4e;
    }

    public String getCodigoPostal4e() {
        return codigoPostal4e;
    }

    public void setNumCatastral4e(String numCatastral4e) {
        this.numCatastral4e = numCatastral4e;
    }

    public String getNumCatastral4e() {
        return numCatastral4e;
    }

    public void setColonia4e(String colonia4e) {
        this.colonia4e = colonia4e;
    }

    public String getColonia4e() {
        return colonia4e;
    }

    public void setCiudad4e(String ciudad4e) {
        this.ciudad4e = ciudad4e;
    }

    public String getCiudad4e() {
        return ciudad4e;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus4e(String estatus4e) {
        this.estatus4e = estatus4e;
    }

    public String getEstatus4e() {
        return estatus4e;
    }

    public void setLotId(String lotId) {
        this.lotId = lotId;
    }

    public String getLotId() {
        return lotId;
    }

    public void setLotId4e(String lotId4e) {
        this.lotId4e = lotId4e;
    }

    public String getLotId4e() {
        return lotId4e;
    }

    public void setBetweenStreets4e(String betweenStreets4e) {
        this.betweenStreets4e = betweenStreets4e;
    }

    public String getBetweenStreets4e() {
        return betweenStreets4e;
    }
    
    
    //
    
    
     public void setLotCircuitNum(String lotCircuitNum) {
         this.lotCircuitNum = lotCircuitNum;
     }

     public String getLotCircuitNum() {
         return lotCircuitNum;
     }

     public void setLotCircuitNum4e(String lotCircuitNum4e) {
         this.lotCircuitNum4e = lotCircuitNum4e;
     }

     public String getLotCircuitNum4e() {
         return lotCircuitNum4e;
     }
    public void setTorre(String torre) {
        this.torre = torre;
    }

    public String getTorre() {
        return torre;
    }
    public void setTower(String tower) {
        this.tower = tower;
    }

    public String getTower() {
        return tower;
    }
}


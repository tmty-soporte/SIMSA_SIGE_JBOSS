package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatConceptosForm extends FormBase {
    private static Log log = LogFactory.getLog(CatConceptosForm.class);

    private String conId;
    private String congId;
    private String conDescription;
    private String conStatus;
    private String conId4e;
    private String congId4e;
    private String conDescription4e;
    private String checkincrementalPrice4e;
    private String incrementalPrice4e;
    private String conStatus4e;
    private String conTypeCharching4e;
    private String conType4e;
    private String conIdReplicar;
    private String periodoReplicar;
    private String precioReplicar;
    private String billingBlockFlag;
    private String facturaPorBloque4e;
    private String unitId;
    private String unitId4e;
    private String unit_description;
    private String unitCve;
    private String unitCveName;
    private String prodCve;
    private String prodDescription;
    private String serviceId4e;
    private String condicion;
    private String cadena;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        conId4e = null;
        congId4e = null;
        conDescription4e = null;
        conStatus4e = null;
        conTypeCharching4e = null;
        conType4e = null;
        facturaPorBloque4e = null;
        unitId4e = null;
        setAxn(null);
        setCadena(null);
        setCondicion(null);
        unitCveName = null;
        prodDescription = null;
        serviceId4e = null;
    }


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setConId(String conId) {
        this.conId = conId;
    }

    public String getConId() {
        return conId;
    }

    public void setCongId(String congId) {
        this.congId = congId;
    }

    public String getCongId() {
        return congId;
    }

    public void setConDescription(String conDescription) {
        this.conDescription = conDescription;
    }

    public String getConDescription() {
        return conDescription;
    }

    public void setConId4e(String conId4e) {
        this.conId4e = conId4e;
    }

    public String getConId4e() {
        return conId4e;
    }

    public void setCongId4e(String congId4e) {
        this.congId4e = congId4e;
    }

    public String getCongId4e() {
        return congId4e;
    }

    public void setConDescription4e(String conDescription4e) {
        this.conDescription4e = conDescription4e;
    }

    public String getConDescription4e() {
        return conDescription4e;
    }

    public void setCheckincrementalPrice4e(String checkincrementalPrice4e) {
        this.checkincrementalPrice4e = checkincrementalPrice4e;
    }

    public String getCheckincrementalPrice4e() {
        return checkincrementalPrice4e;
    }

    public void setIncrementalPrice4e(String incrementalPrice4e) {
        this.incrementalPrice4e = incrementalPrice4e;
    }

    public String getIncrementalPrice4e() {
        return incrementalPrice4e;
    }

    public void setConStatus(String conStatus) {
        this.conStatus = conStatus;
    }

    public String getConStatus() {
        return conStatus;
    }

    public void setConStatus4e(String conStatus4e) {
        this.conStatus4e = conStatus4e;
    }

    public String getConStatus4e() {
        return conStatus4e;
    }

    public void setConTypeCharching4e(String conTypeCharching4e) {
        this.conTypeCharching4e = conTypeCharching4e;
    }

    public String getConTypeCharching4e() {
        return conTypeCharching4e;
    }

    public void setConType4e(String conType4e) {
        this.conType4e = conType4e;
    }

    public String getConType4e() {
        return conType4e;
    }

    public void setConIdReplicar(String conIdReplicar) {
        this.conIdReplicar = conIdReplicar;
    }

    public String getConIdReplicar() {
        return conIdReplicar;
    }

    public void setPeriodoReplicar(String periodoReplicar) {
        this.periodoReplicar = periodoReplicar;
    }

    public String getPeriodoReplicar() {
        return periodoReplicar;
    }

    public void setPrecioReplicar(String precioReplicar) {
        this.precioReplicar = precioReplicar;
    }

    public String getPrecioReplicar() {
        return precioReplicar;
    }

    public void setBillingBlockFlag(String billingBlockFlag) {
        this.billingBlockFlag = billingBlockFlag;
    }

    public String getBillingBlockFlag() {
        return billingBlockFlag;
    }
    public void setFacturaPorBloque4e(String facturaPorBloque4e) {
        this.facturaPorBloque4e = facturaPorBloque4e;
    }

    public String getFacturaPorBloque4e() {
        return facturaPorBloque4e;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public String getUnitId() {
        return unitId;
    }

    public void setUnitId4e(String unitId4e) {
        this.unitId4e = unitId4e;
    }

    public String getUnitId4e() {
        return unitId4e;
    }

    public void setUnitDescription(String unit_description) {
        this.unit_description = unit_description;
    }

    public String getUnitDescription() {
        return unit_description;
    }
    public void setUnitCve(String unitCve) {
        this.unitCve = unitCve;
    }

    public String getUnitCve() {
        return unitCve;
    }
    public void setUnitCveName(String unitCveName) {
        this.unitCveName = unitCveName;
    }

    public String getUnitCveName() {
        return unitCveName;
    }
    
    public void setProdCve(String prodCve) {
        this.prodCve = prodCve;
    }

    public String getProdCve() {
        return prodCve;
    }
    public void setProdDescription(String prodDescription) {
        this.prodDescription = prodDescription;
    }

    public String getProdDescription() {
        return prodDescription;
    }
    public void setServiceId4e(String serviceId4e) {
        this.serviceId4e = serviceId4e;
    }

    public String getServiceId4e() {
        return serviceId4e;
    }
    public String getCadena() {
        return cadena;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }
    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }

}

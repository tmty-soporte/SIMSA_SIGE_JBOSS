package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CorteParcialForm extends FormBase {
    private static Log log = LogFactory.getLog(CorteParcialForm.class);

    private String montoMonedas;
    private String montoBilletes;
    //private String montoVales;
    private String montoVouchers;
    private String montoCheques;
    //private String cantidadVales;
    private String cantidadVouchers;
    private String cantidadCheques;
    private String total;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        log.debug("Reset Forma Corte Parcial");
        montoMonedas = null;
        montoBilletes = null;
        //montoVales = null;
        montoVouchers = null;
        montoCheques = null;
        //cantidadVales = null;
        cantidadVouchers = null;
        cantidadCheques = null;
        total = null;
        setAxn(null);
    }

    public void setMontoMonedas(String montoMonedas) {
        this.montoMonedas = montoMonedas;
    }

    public String getMontoMonedas() {
        return montoMonedas;
    }

    public void setMontoBilletes(String montoBilletes) {
        this.montoBilletes = montoBilletes;
    }

    public String getMontoBilletes() {
        return montoBilletes;
    }
    /*
    public void setMontoVales(String montoVales) {
        this.montoVales = montoVales;
    }

    public String getMontoVales() {
        return montoVales;
    }
    */

    public void setMontoVouchers(String montoVouchers) {
        this.montoVouchers = montoVouchers;
    }

    public String getMontoVouchers() {
        return montoVouchers;
    }

    public void setMontoCheques(String montoCheques) {
        this.montoCheques = montoCheques;
    }

    public String getMontoCheques() {
        return montoCheques;
    }
    /*
    public void setCantidadVales(String cantidadVales) {
        this.cantidadVales = cantidadVales;
    }

    public String getCantidadVales() {
        return cantidadVales;
    }
    */

    public void setCantidadVouchers(String cantidadVouchers) {
        this.cantidadVouchers = cantidadVouchers;
    }

    public String getCantidadVouchers() {
        return cantidadVouchers;
    }

    public void setCantidadCheques(String cantidadCheques) {
        this.cantidadCheques = cantidadCheques;
    }

    public String getCantidadCheques() {
        return cantidadCheques;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getTotal() {
        return total;
    }
}

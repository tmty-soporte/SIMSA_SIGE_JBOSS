package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class CalculationParametersForm extends FormBase {

    private String factorCorreccion;
    private String poderCalorifico;
    private String factorCorreccion4e;
    private String poderCalorifico4e;
    private String periodoComercial;
    private String periodoComercial4e;
    private String inSys;
    private String inSys4e;
    private String insysDescription4e;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        factorCorreccion4e = null;
        poderCalorifico4e = null;
        periodoComercial4e = null;
        insysDescription4e = null;
        setAxn(null);
    }

    public void setFactorCorreccion(String factorCorreccion) {
        this.factorCorreccion = factorCorreccion;
    }

    public String getFactorCorreccion() {
        return factorCorreccion;
    }

    public void setPoderCalorifico(String poderCalorifico) {
        this.poderCalorifico = poderCalorifico;
    }

    public String getPoderCalorifico() {
        return poderCalorifico;
    }

    public void setFactorCorreccion4e(String factorCorreccion4e) {
        this.factorCorreccion4e = factorCorreccion4e;
    }

    public String getFactorCorreccion4e() {
        return factorCorreccion4e;
    }

    public void setPoderCalorifico4e(String poderCalorifico4e) {
        this.poderCalorifico4e = poderCalorifico4e;
    }

    public String getPoderCalorifico4e() {
        return poderCalorifico4e;
    }

    public void setPeriodoComercial(String periodoComercial) {
        this.periodoComercial = periodoComercial;
    }

    public String getPeriodoComercial() {
        return periodoComercial;
    }

    public void setPeriodoComercial4e(String periodoComercial4e) {
        this.periodoComercial4e = periodoComercial4e;
    }

    public String getPeriodoComercial4e() {
        return periodoComercial4e;
    }

    public void setInSys(String inSys) {
        this.inSys = inSys;
    }

    public String getInSys() {
        return inSys;
    }

    public void setInSys4e(String inSys4e) {
        this.inSys4e = inSys4e;
    }

    public String getInSys4e() {
        return inSys4e;
    }

    public void setInsysDescription4e(String insysDescription4e) {
        this.insysDescription4e = insysDescription4e;
    }

    public String getInsysDescription4e() {
        return insysDescription4e;
    }
}

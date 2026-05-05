package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class CatPrecioConceptoForm extends FormBase {


    private String conId;
    private String rteId;
    private String ranId;
    private String ccpPrice;
    private String ccpPercentTax1;
    private String ccpPercentTax2;
    private String ccpPercentTaxt3;
    private String cccPeriod;
    private String cccPeriodpopup;
    private String tarifa;
    private String conId4e;
    private String rteId4e;
    private String ranIde4e;
    private String ccpPrice4e;
    private String ccpPercentTax14e;
    private String ccpPercentTax24e;
    private String conPercentTax34e;
    private String cccPeriod4e;
    private String periodo24e;
    private String periodo4e;
    private String Tarifa4e;
    private String porciento4e;
    private String conDescription;
    private String rteDescription;
    private String rteDescription4e;
    private String cccPeriodduplica;
    private String mes;
    private String año;
    private boolean primera;
    private String conId4Alta;
    private String ranId4Alta;
    private String rteId4Alta;
    private String precio4Alta;
    private String impuesto4Alta;
    private String impuesto24Alta;
    private String impuesto34Alta;
    private String periodo4Alta;    
    private String plazoPag4Alta;
    private String modPlazo4Alta;
    private String modDesc4Alta;
    private String modPrecio4Alta;
    private String modCantidad4Alta;
    private String precioMin4Alta;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        conId = null;
        // CON_ID =null;
        rteId = null;
        ranId = null;
        //cccPeriod= null;

    }

    public void setConId(String conId) {
        this.conId = conId;
    }

    public String getConId() {
        return conId;
    }


    public void setRteId(String rteId) {
        this.rteId = rteId;
    }

    public String getRteId() {
        return rteId;
    }

    public void setRanId(String ranId) {
        this.ranId = ranId;
    }

    public String getRanId() {
        return ranId;
    }

    public void setCcpPrice(String ccpPrice) {
        this.ccpPrice = ccpPrice;
    }

    public String getCcpPrice() {
        return ccpPrice;
    }

    public void setCcpPercentTax1(String ccpPercentTax1) {
        this.ccpPercentTax1 = ccpPercentTax1;
    }

    public String getCcpPercentTax1() {
        return ccpPercentTax1;
    }

    public void setCcpPercentTax2(String ccpPercentTax2) {
        this.ccpPercentTax2 = ccpPercentTax2;
    }

    public String getCcpPercentTax2() {
        return ccpPercentTax2;
    }

    public void setCcpPercentTaxt3(String ccpPercentTaxt3) {
        this.ccpPercentTaxt3 = ccpPercentTaxt3;
    }

    public String getCcpPercentTaxt3() {
        return ccpPercentTaxt3;
    }

    public void setCccPeriod(String cccPeriod) {
        this.cccPeriod = cccPeriod;
    }

    public String getCccPeriod() {
        return cccPeriod;
    }

    public void setConId4e(String conId4e) {
        this.conId4e = conId4e;
    }

    public String getConId4e() {
        return conId4e;
    }

    public void setRteId4e(String rteId4e) {
        this.rteId4e = rteId4e;
    }

    public String getRteId4e() {
        return rteId4e;
    }

    public void setRanIde4e(String ranIde4e) {
        this.ranIde4e = ranIde4e;
    }

    public String getRanIde4e() {
        return ranIde4e;
    }

    public void setCcpPrice4e(String ccpPrice4e) {
        this.ccpPrice4e = ccpPrice4e;
    }

    public String getCcpPrice4e() {
        return ccpPrice4e;
    }

    public void setCcpPercentTax14e(String ccpPercentTax14e) {
        this.ccpPercentTax14e = ccpPercentTax14e;
    }

    public String getCcpPercentTax14e() {
        return ccpPercentTax14e;
    }

    public void setCcpPercentTax24e(String ccpPercentTax24e) {
        this.ccpPercentTax24e = ccpPercentTax24e;
    }

    public String getCcpPercentTax24e() {
        return ccpPercentTax24e;
    }

    public void setCcpPercentTax34e(String conPercentTax34e) {
        this.conPercentTax34e = conPercentTax34e;
    }

    public String getCcpPercentTax34e() {
        return conPercentTax34e;
    }

    public void setCccPeriod4e(String cccPeriod4e) {
        this.cccPeriod4e = cccPeriod4e;
    }

    public String getCccPeriod4e() {
        return cccPeriod4e;
    }

    public void setConPercentTax34e(String conPercentTax34e) {
        this.conPercentTax34e = conPercentTax34e;
    }

    public String getConPercentTax34e() {
        return conPercentTax34e;
    }

    public void setPeriodo4e(String periodo4e) {
        this.periodo4e = periodo4e;
    }

    public String getPeriodo4e() {
        return periodo4e;
    }

    public void setTarifa4e(String tarifa4e) {
        this.Tarifa4e = tarifa4e;
    }

    public String getTarifa4e() {
        return Tarifa4e;
    }

    public void setPorciento4e(String porciento4e) {
        this.porciento4e = porciento4e;
    }

    public String getPorciento4e() {
        return porciento4e;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setConDescription(String conDescription) {
        this.conDescription = conDescription;
    }

    public String getConDescription() {
        return conDescription;
    }

    public void setCccPeriodpopup(String cccPeriodpopup) {
        this.cccPeriodpopup = cccPeriodpopup;

    }

    public String getCccPeriodpopup() {
        return cccPeriodpopup;
    }

    public void setCccPeriodduplica(String cccPeriodduplica) {
        this.cccPeriodduplica = cccPeriodduplica;
    }

    public String getCccPeriodduplica() {
        return cccPeriodduplica;
    }


    public void setPeriodo24e(String periodo24e) {
        this.periodo24e = periodo24e;
    }

    public String getPeriodo24e() {
        return periodo24e;
    }

    public void setRteDescription(String rteDescription) {
        this.rteDescription = rteDescription;
    }

    public String getRteDescription() {
        return rteDescription;
    }

    public void setRteDescription4e(String rteDescription4e) {
        this.rteDescription4e = rteDescription4e;
    }

    public String getRteDescription4e() {
        return rteDescription4e;
    }

    public void setPrimera(boolean primera) {
        this.primera = primera;
    }

    public boolean isPrimera() {
        return primera;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public String getMes() {
        return mes;
    }

    public void setAño(String año) {
        this.año = año;
    }

    public String getAño() {
        return año;
    }
    
    public void setConId4Alta(String conId4Alta) {
        this.conId4Alta = conId4Alta;
    }

    public String getConId4Alta() {
        return conId4Alta;
    }

    public void setRanId4Alta(String ranId4Alta) {
        this.ranId4Alta = ranId4Alta;
    }

    public String getRanId4Alta() {
        return ranId4Alta;
    }

    public void setRteId4Alta(String rteId4Alta) {
        this.rteId4Alta = rteId4Alta;
    }

    public String getRteId4Alta() {
        return rteId4Alta;
    }

    public void setPrecio4Alta(String precio4Alta) {
        this.precio4Alta = precio4Alta;
    }

    public String getPrecio4Alta() {
        return precio4Alta;
    }

    public void setImpuesto4Alta(String impuesto4Alta) {
        this.impuesto4Alta = impuesto4Alta;
    }

    public String getImpuesto4Alta() {
        return impuesto4Alta;
    }

    public void setModPlazo4Alta(String modPlazo4Alta) {
        this.modPlazo4Alta = modPlazo4Alta;
    }

    public String getModPlazo4Alta() {
        return modPlazo4Alta;
    }

    public void setModPrecio4Alta(String modPrecio4Alta) {
        this.modPrecio4Alta = modPrecio4Alta;
    }

    public String getModPrecio4Alta() {
        return modPrecio4Alta;
    }

    public void setModCantidad4Alta(String modCantidad4Alta) {
        this.modCantidad4Alta = modCantidad4Alta;
    }

    public String getModCantidad4Alta() {
        return modCantidad4Alta;
    }

    public void setPrecioMin4Alta(String precioMin4Alta) {
        this.precioMin4Alta = precioMin4Alta;
    }

    public String getPrecioMin4Alta() {
        return precioMin4Alta;
    }

    public void setPeriodo4Alta(String periodo4Alta) {
        this.periodo4Alta = periodo4Alta;
    }

    public String getPeriodo4Alta() {
        return periodo4Alta;
    }

    public void setImpuesto24Alta(String impuesto24Alta) {
        this.impuesto24Alta = impuesto24Alta;
    }

    public String getImpuesto24Alta() {
        return impuesto24Alta;
    }

    public void setImpuesto34Alta(String impuesto34Alta) {
        this.impuesto34Alta = impuesto34Alta;
    }

    public String getImpuesto34Alta() {
        return impuesto34Alta;
    }
}

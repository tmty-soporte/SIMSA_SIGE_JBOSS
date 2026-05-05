package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;


public class CajaExternaForm extends FormBase {
    private String cuenta;
    private String paymentBarCode;
    private String saldoEmpresa;
    //private String saldoLimpieza;
    private String pagoEmpresa;
    //private String pagoLimpieza;
    private String storeDescription;
    private String storeId;
    private String storeFileFormat;
    private String archivo;
    //private String cobroLimpieza;
    private String checkbox;
    private String importe;
    private FormFile userFile;
    private String payTypeId;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        cuenta = null;
        paymentBarCode = null;
        saldoEmpresa = null;
        //saldoLimpieza = null;
        pagoEmpresa = null;
        //pagoLimpieza = null;
        storeDescription = null;
        // storeId=null;
        archivo = null;
        storeFileFormat = null;
        checkbox = null;
        userFile = null;
        payTypeId = null;
    }


    public ActionErrors validate(ActionMapping mapping, 
                                 HttpServletRequest request) {
        return super.validate(mapping, request);
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setSaldoEmpresa(String saldoEmpresa) {
        this.saldoEmpresa = saldoEmpresa;
    }

    public String getSaldoEmpresa() {
        return saldoEmpresa;
    }
    /*
    public void setSaldoLimpieza(String saldoLimpieza) {
        this.saldoLimpieza = saldoLimpieza;
    }

    public String getSaldoLimpieza() {
        return saldoLimpieza;
    }*/

    public void setPagoEmpresa(String pagoEmpresa) {
        this.pagoEmpresa = pagoEmpresa;
    }

    public String getPagoEmpresa() {
        return pagoEmpresa;
    }
    /*
    public void setPagoLimpieza(String pagoLimpieza) {
        this.pagoLimpieza = pagoLimpieza;
    }

    public String getPagoLimpieza() {
        return pagoLimpieza;
    }
    */
    public void setStoreDescription(String storeDescription) {
        this.storeDescription = storeDescription;
    }

    public String getStoreDescription() {
        return storeDescription;
    }

    public void setPaymentBarCode(String paymentBarCode) {
        this.paymentBarCode = paymentBarCode;
    }

    public String getPaymentBarCode() {
        return paymentBarCode;
    }

    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setStoreFileFormat(String storeFileFormat) {
        this.storeFileFormat = storeFileFormat;
    }

    public String getStoreFileFormat() {
        return storeFileFormat;
    }
    /*
    public void setCobroLimpieza(String cobroLimpieza) {
        this.cobroLimpieza = cobroLimpieza;
    }

    public String getCobroLimpieza() {
        return cobroLimpieza;
    }
    */
    public void setImporte(String importe) {
        this.importe = importe;
    }

    public String getImporte() {
        return importe;
    }

    public void setCheckbox(String checkbox) {
        this.checkbox = checkbox;
    }

    public String getCheckbox() {
        return checkbox;
    }

    public void setUserFile(FormFile userFile) {
        this.userFile = userFile;
    }

    public FormFile getUserFile() {
        return userFile;
    }

    public void setPayTypeId(String payTypeId) {
        this.payTypeId = payTypeId;
    }

    public String getPayTypeId() {
        return payTypeId;
    }
}

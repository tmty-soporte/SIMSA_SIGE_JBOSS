package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CancelarDescuentosForm extends FormBase {
    private static Log log = LogFactory.getLog(CancelarDescuentosForm.class);

    private String cuenta;
    private String tipoId;
    private String accId;
    private String folId;
    private String hdiscId;
    private String whitLag;
    private String radioDescuento;
    private String tipoDescuento;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        accId = null;
        folId = null;
        hdiscId = null;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setACC_ID(String aCC_ID) {
        this.accId = aCC_ID;
    }

    public String getACC_ID() {
        return accId;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setWhitLag(String whitLag) {
        this.whitLag = whitLag;
    }

    public String getWhitLag() {
        return whitLag;
    }

    public void setFolId(String folId) {
        this.folId = folId;
    }

    public String getFolId() {
        return folId;
    }

    public void setTipoId(String tipoId) {
        this.tipoId = tipoId;
    }

    public String getTipoId() {
        return tipoId;
    }

    public void setRadioDescuento(String radioDescuento) {
        this.radioDescuento = radioDescuento;
    }

    public String getRadioDescuento() {
        return radioDescuento;
    }

    public void setTipoDescuento(String tipoDescuento) {
        this.tipoDescuento = tipoDescuento;
    }

    public String getTipoDescuento() {
        return tipoDescuento;
    }

    public void setHdiscId(String hdiscId) {
        this.hdiscId = hdiscId;
    }

    public String getHdiscId() {
        return hdiscId;
    }
}

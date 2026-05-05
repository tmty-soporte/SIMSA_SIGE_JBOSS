package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class FixDueForm extends FormBase {
    private static Log log = LogFactory.getLog(FixDueForm.class);

    private String cuenta;
    private String tipoId;
    private String accId;
    private String folId;
    private String movId;
    private String radioFix;
    private String tipoFix;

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
        movId = null;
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

    public void setMovId(String movId) {
        this.movId = movId;
    }

    public String getMovId() {
        return movId;
    }

    public void setRadioFix(String radioFix) {
        this.radioFix = radioFix;
    }

    public String getRadioFix() {
        return radioFix;
    }

    public void setTipoFix(String tipoFix) {
        this.tipoFix = tipoFix;
    }

    public String getTipoFix() {
        return tipoFix;
    }
}

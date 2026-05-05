package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CertNoAdeudoForm extends FormBase {
    private static Log log = LogFactory.getLog(CertNoAdeudoForm.class);

    private String accId;
    private String cnaId;
    private String cnaStatus;
    private String estatusCambiar;

    private String accId4e;
    private String radioOpcion;
    private String tipoOpcion;
    private String locProp;

    private String cnaId4e;
    
    public void serCnaId4e(String cnaId4e){
        this.cnaId4e = cnaId4e;
    }

    public String getCnaId4e(){
        return cnaId4e;
    }
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        accId = null;
        accId4e = null;
        cnaId = null;
        cnaStatus = null;
        locProp = null;
        setAxn(null);
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setCnaId(String cnaId) {
        this.cnaId = cnaId;
    }

    public String getCnaId() {
        return cnaId;
    }

    public void setCnaStatus(String cnaStatus) {
        this.cnaStatus = cnaStatus;
    }

    public String getCnaStatus() {
        return cnaStatus;
    }

    public void setEstatusCambiar(String estatusCambiar) {
        this.estatusCambiar = estatusCambiar;
    }

    public String getEstatusCambiar() {
        return estatusCambiar;
    }

    public void setAccId4e(String accId4e) {
        this.accId4e = accId4e;
    }

    public String getAccId4e() {
        return accId4e;
    }

    public void setRadioOpcion(String radioOpcion) {
        this.radioOpcion = radioOpcion;
    }

    public String getRadioOpcion() {
        return radioOpcion;
    }

    public void setTipoOpcion(String tipoOpcion) {
        this.tipoOpcion = tipoOpcion;
    }

    public String getTipoOpcion() {
        return tipoOpcion;
    }

    public void setLocProp(String locProp) {
        this.locProp = locProp;
    }

    public String getLocProp() {
        return locProp;
    }
}

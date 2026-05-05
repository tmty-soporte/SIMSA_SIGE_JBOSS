package com.tecmty.struts.form;

import com.tecmty.Constants;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class LigarCuentasLotesForm extends FormBase {

    private String reqId;
    private String reqStatus;
    private String axnRet;
    private String axnPager;
    private String locationNum;
    private String actionRet;
    private String fieldRet;
    private String sector;
    private String subsistema;
    private String lotId;
    private String accId;
    private String accept;
    private String folId;
    private String retLigarCuentasLaxn;
    private String retLigarCuentasLdo;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        axnPager = null;
        setAxn(null);
    }

    public LigarCuentasLotesForm() {
        setReqStatus(Constants.STATUS_POR_ASIGNAR_LOCALIZACION);
    }

    public void setReqId(String reqId) {
        this.reqId = reqId;
    }

    public String getReqId() {
        return reqId;
    }

    public void setReqStatus(String reqStatus) {
        this.reqStatus = reqStatus;
    }

    public String getReqStatus() {
        return reqStatus;
    }

    public void setAxnRet(String axnRet) {
        this.axnRet = axnRet;
    }

    public String getAxnRet() {
        return axnRet;
    }

    public void setAxnPager(String axnPager) {
        this.axnPager = axnPager;
    }

    public String getAxnPager() {
        return axnPager;
    }

    public void setLocationNum(String locationNum) {
        this.locationNum = locationNum;
    }

    public String getLocationNum() {
        return locationNum;
    }

    public void setActionRet(String actionRet) {
        this.actionRet = actionRet;
    }

    public String getActionRet() {
        return actionRet;
    }

    public void setFieldRet(String fieldRet) {
        this.fieldRet = fieldRet;
    }

    public String getFieldRet() {
        return fieldRet;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getSector() {
        return sector;
    }

    public void setSubsistema(String subsistema) {
        this.subsistema = subsistema;
    }

    public String getSubsistema() {
        return subsistema;
    }

    public void setLotId(String lotId) {
        this.lotId = lotId;
    }

    public String getLotId() {
        return lotId;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }


    public void setFolId(String folId) {
        this.folId = folId;
    }

    public String getFolId() {
        return folId;
    }

    public void setAccept(String accept) {
        this.accept = accept;
    }

    public String getAccept() {
        return accept;
    }

    public void setRetLigarCuentasLaxn(String retLigarCuentasLaxn) {
        this.retLigarCuentasLaxn = retLigarCuentasLaxn;
    }

    public String getRetLigarCuentasLaxn() {
        return retLigarCuentasLaxn;
    }

    public void setRetLigarCuentasLdo(String retLigarCuentasLdo) {
        this.retLigarCuentasLdo = retLigarCuentasLdo;
    }

    public String getRetLigarCuentasLdo() {
        return retLigarCuentasLdo;
    }
}



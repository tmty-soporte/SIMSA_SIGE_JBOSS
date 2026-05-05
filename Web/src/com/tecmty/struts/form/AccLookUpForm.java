package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class AccLookUpForm extends FormBase {
    private static Log log = LogFactory.getLog(AccLookUpForm.class);

    private String accId;
    private String lotId;
    private String clnId;
    private String trfId;
    private String girId;
    private String accMeter;
    private String accDiameter;

    private String clnRFC;
    private String clnCURP;
    private String clnApPat;
    private String clnApMat;
    private String clnName;
    private String clnDirFis;
    private String clnEMail;
    private String clnTel;
    private String clnTel2;
    private String clnTelCel;

    private String lotLocationNum;
    private String lotStreet;
    private String lotStreetNum;
    private String lotZipCode;
    private String lotMeter;

    private String rId;
    private String actionRet;
    private String axnRet;
    private String fieldRet;

    private String subsistemalupacuenta;
    private String sectorlupacuenta;
    private String manzanalupacuenta;
    private String lotelupacuenta;
    private String fraccionlupacuenta;
    
    private String rcanId;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        accId = null;
        lotId = null;
        clnId = null;
        trfId = null;
        girId = null;
        accMeter = null;
        accDiameter = null;
        clnRFC = null;
        clnCURP = null;
        clnApPat = null;
        clnApMat = null;
        clnName = null;
        clnDirFis = null;
        clnEMail = null;
        clnTel = null;
        clnTel2 = null;
        clnTelCel = null;
        lotLocationNum = null;
        lotStreet = null;
        lotStreetNum = null;
        lotZipCode = null;
        lotMeter = null;
        subsistemalupacuenta = null;
        sectorlupacuenta = null;
        manzanalupacuenta = null;
        lotelupacuenta = null;
        fraccionlupacuenta = null;
        rcanId = null;
        setAxn(null);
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

    public void setClnId(String clnId) {
        this.clnId = clnId;
    }

    public String getClnId() {
        return clnId;
    }

    public void setTrfId(String trfId) {
        this.trfId = trfId;
    }

    public String getTrfId() {
        return trfId;
    }

    public void setGirId(String girId) {
        this.girId = girId;
    }

    public String getGirId() {
        return girId;
    }

    public void setAccMeter(String accMeter) {
        this.accMeter = accMeter;
    }

    public String getAccMeter() {
        return accMeter;
    }

    public void setAccDiameter(String accDiameter) {
        this.accDiameter = accDiameter;
    }

    public String getAccDiameter() {
        return accDiameter;
    }

    public void setClnRFC(String clnRFC) {
        this.clnRFC = clnRFC;
    }

    public String getClnRFC() {
        return clnRFC;
    }

    public void setClnCURP(String clnCURP) {
        this.clnCURP = clnCURP;
    }

    public String getClnCURP() {
        return clnCURP;
    }

    public void setClnApPat(String clnApPat) {
        this.clnApPat = clnApPat;
    }

    public String getClnApPat() {
        return clnApPat;
    }

    public void setClnApMat(String clnApMat) {
        this.clnApMat = clnApMat;
    }

    public String getClnApMat() {
        return clnApMat;
    }

    public void setClnName(String clnName) {
        this.clnName = clnName;
    }

    public String getClnName() {
        return clnName;
    }

    public void setClnDirFis(String clnDirFis) {
        this.clnDirFis = clnDirFis;
    }

    public String getClnDirFis() {
        return clnDirFis;
    }

    public void setClnTel(String clnTel) {
        this.clnTel = clnTel;
    }

    public String getClnTel() {
        return clnTel;
    }

    public void setClnTel2(String clnTel2) {
        this.clnTel2 = clnTel2;
    }

    public String getClnTel2() {
        return clnTel2;
    }

    public void setClnEMail(String clnEMail) {
        this.clnEMail = clnEMail;
    }

    public String getClnEMail() {
        return clnEMail;
    }

    public void setLotLocationNum(String lotLocationNum) {
        this.lotLocationNum = lotLocationNum;
    }

    public String getLotLocationNum() {
        return lotLocationNum;
    }

    public void setLotStreet(String lotStreet) {
        this.lotStreet = lotStreet;
    }

    public String getLotStreet() {
        return lotStreet;
    }

    public void setLotMeter(String lotMeter) {
        this.lotMeter = lotMeter;
    }

    public String getLotMeter() {
        return lotMeter;
    }

    public void setLotZipCode(String lotZipCode) {
        this.lotZipCode = lotZipCode;
    }

    public String getLotZipCode() {
        return lotZipCode;
    }

    public void setClnTelCel(String clnTelCel) {
        this.clnTelCel = clnTelCel;
    }

    public String getClnTelCel() {
        return clnTelCel;
    }

    public void setRId(String rId) {
        this.rId = rId;
    }

    public String getRId() {
        return rId;
    }

    public void setActionRet(String actionRet) {
        this.actionRet = actionRet;
    }

    public String getActionRet() {
        return actionRet;
    }

    public void setAxnRet(String axnRet) {
        this.axnRet = axnRet;
    }

    public String getAxnRet() {
        return axnRet;
    }

    public void setFieldRet(String fieldRet) {
        this.fieldRet = fieldRet;
    }

    public String getFieldRet() {
        return fieldRet;
    }

    public void setLotStreetNum(String lotStreetNum) {
        this.lotStreetNum = lotStreetNum;
    }

    public String getLotStreetNum() {
        return lotStreetNum;
    }


    public void setSubsistemalupacuenta(String subsistemalupacuenta) {
        this.subsistemalupacuenta = subsistemalupacuenta;
    }

    public String getSubsistemalupacuenta() {
        return subsistemalupacuenta;
    }

    public void setSectorlupacuenta(String sectorlupacuenta) {
        this.sectorlupacuenta = sectorlupacuenta;
    }

    public String getSectorlupacuenta() {
        return sectorlupacuenta;
    }

    public void setManzanalupacuenta(String manzanalupacuenta) {
        this.manzanalupacuenta = manzanalupacuenta;
    }

    public String getManzanalupacuenta() {
        return manzanalupacuenta;
    }

    public void setLotelupacuenta(String lotelupacuenta) {
        this.lotelupacuenta = lotelupacuenta;
    }

    public String getLotelupacuenta() {
        return lotelupacuenta;
    }

    public void setFraccionlupacuenta(String fraccionlupacuenta) {
        this.fraccionlupacuenta = fraccionlupacuenta;
    }

    public String getFraccionlupacuenta() {
        return fraccionlupacuenta;
    }

    public void setRcanId(String rcanId) {
        this.rcanId = rcanId;
    }

    public String getRcanId() {
        return rcanId;
    }
}

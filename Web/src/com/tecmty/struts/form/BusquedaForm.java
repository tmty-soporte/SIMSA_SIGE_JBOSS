package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class BusquedaForm extends FormBase{

    //metodos utilizados en busqueda de cliente
    private String clnId;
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
    private String AccId;
    
    //metodos utilizados en buequeda de conceptos
    private String conDescription;
    private String congTypeFilter;

    private String actionRet;
    private String axnRet;
    private String fieldRet;
    
    
    //key's y property's utlizados en busqueda.jsp para los radio butons
    private String concepto;
    private String medidor;
    private String cliente;
    private String cuenta;
    private String opciones;
    private String opcion;
    
    private String metId;
    private String mbrId;
    private String dmtId;
    private String mtypId;
    private String metId4e;
    private String mbrId4e;
    private String dmtId4e;
    private String mtypId4e;
    private String estatus4e;

    private String rId;
    private String fieldRetMetId;
    private String fieldRetMbrId;

    private String lotId;
    private String trfId;
    private String girId;
    private String accMeter;
    private String accDiameter;


    private String lotLocationNum;
    private String lotStreet;
    private String lotStreetNum;
    private String lotZipCode;
    private String lotMeter;

    private String subsistemalupacuenta;
    private String sectorlupacuenta;
    private String manzanalupacuenta;
    private String lotelupacuenta;
    private String fraccionlupacuenta;
    public BusquedaForm() {
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
         clnId = null;
         clnRFC = "";
         clnCURP = null;
         clnApPat = null;
         clnApMat = null;
         clnName = null;
         clnDirFis = null;
         clnEMail= null;
         clnTel = null;
         clnTel2 = null;
         clnTelCel = null;
         AccId = null;
         conDescription = null;
         congTypeFilter = null;
         actionRet = null;
         axnRet = null;
         fieldRet = null;
         //concepto = null;
         //medidor = null;
         //cliente = null;
         //cuenta = null;
         metId = null;
         mbrId = null;
         dmtId = null;
         mtypId = null;
         dmtId4e = null;
         rId  = null;
         fieldRetMetId = null;
         fieldRetMbrId = null;
         lotId = null;
         trfId = null;
         girId = null;
         accMeter = null;
         accDiameter = null;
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
         setAxn(null);
    }


    public void setClnId(String clnId) {
        this.clnId = clnId;
    }

    public String getClnId() {
        return clnId;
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

    public void setClnEMail(String clnEMail) {
        this.clnEMail = clnEMail;
    }

    public String getClnEMail() {
        return clnEMail;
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

    public void setClnTelCel(String clnTelCel) {
        this.clnTelCel = clnTelCel;
    }

    public String getClnTelCel() {
        return clnTelCel;
    }

    public void setAccId(String accId) {
        this.AccId = accId;
    }

    public String getAccId() {
        return AccId;
    }

    public void setConDescription(String conDescription) {
        this.conDescription = conDescription;
    }

    public String getConDescription() {
        return conDescription;
    }

    public void setCongTypeFilter(String congTypeFilter) {
        this.congTypeFilter = congTypeFilter;
    }

    public String getCongTypeFilter() {
        return congTypeFilter;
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

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setMedidor(String medidor) {
        this.medidor = medidor;
    }

    public String getMedidor() {
        return medidor;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setOpciones(String opciones) {
        this.opciones = opciones;
    }

    public String getOpciones() {
        return opciones;
    }

    public void setOpcion(String opcion) {
        this.opcion = opcion;
    }

    public String getOpcion() {
        return opcion;
    }

    public void setMetId(String metId) {
        this.metId = metId;
    }

    public String getMetId() {
        return metId;
    }

    public void setMbrId(String mbrId) {
        this.mbrId = mbrId;
    }

    public String getMbrId() {
        return mbrId;
    }

    public void setDmtId(String dmtId) {
        this.dmtId = dmtId;
    }

    public String getDmtId() {
        return dmtId;
    }

    public void setMtypId(String mtypId) {
        this.mtypId = mtypId;
    }

    public String getMtypId() {
        return mtypId;
    }

    public void setMetId4e(String metId4e) {
        this.metId4e = metId4e;
    }

    public String getMetId4e() {
        return metId4e;
    }

    public void setMbrId4e(String mbrId4e) {
        this.mbrId4e = mbrId4e;
    }

    public String getMbrId4e() {
        return mbrId4e;
    }

    public void setDmtId4e(String dmtId4e) {
        this.dmtId4e = dmtId4e;
    }

    public String getDmtId4e() {
        return dmtId4e;
    }

    public void setMtypId4e(String mtypId4e) {
        this.mtypId4e = mtypId4e;
    }

    public String getMtypId4e() {
        return mtypId4e;
    }

    public void setEstatus4e(String estatus4e) {
        this.estatus4e = estatus4e;
    }

    public String getEstatus4e() {
        return estatus4e;
    }

    public void setRId(String rId) {
        this.rId = rId;
    }

    public String getRId() {
        return rId;
    }

    public void setFieldRetMetId(String fieldRetMetId) {
        this.fieldRetMetId = fieldRetMetId;
    }

    public String getFieldRetMetId() {
        return fieldRetMetId;
    }

    public void setFieldRetMbrId(String fieldRetMbrId) {
        this.fieldRetMbrId = fieldRetMbrId;
    }

    public String getFieldRetMbrId() {
        return fieldRetMbrId;
    }

    public void setLotId(String lotId) {
        this.lotId = lotId;
    }

    public String getLotId() {
        return lotId;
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

    public void setLotStreetNum(String lotStreetNum) {
        this.lotStreetNum = lotStreetNum;
    }

    public String getLotStreetNum() {
        return lotStreetNum;
    }

    public void setLotZipCode(String lotZipCode) {
        this.lotZipCode = lotZipCode;
    }

    public String getLotZipCode() {
        return lotZipCode;
    }

    public void setLotMeter(String lotMeter) {
        this.lotMeter = lotMeter;
    }

    public String getLotMeter() {
        return lotMeter;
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
}

package com.tecmty.struts.form;

import java.sql.Blob;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;


public class AclaracionesForm extends FormBase {
    private static Log log = LogFactory.getLog(AclaracionesForm.class);

    private String accId;
    private String folId;
    private String ACC_ID;
    private String FOL_ID;
    private String CONG_ID;
    private String PAYMENT_ID;
    private String CCC_PERIOD;
    private String HDISC_ID;
    private String HPAR_ID;
    private String servicios;
    private String axnPager;

    private String emrId4e;
    private String emrId;
    private String cmplsId4e; 
    private String cmplsId; 

    private String rId;
    private String actionRet;
    private String axnRet;
    private String fieldRet;
    private String tipoCobro;
    private String tipoId;
    private String radioCobro;

    private String retId;
    private String mtsCubicos;
    private String cantMeses;
    private String focus;
    private String nombreTabla;
    private String nombreColumna;
    private String valorAnterior;
    private String valorActual;
    private String operaciondml;
    private String ultimamodificacionUser;
    private String ultimamodificacionFecha;
    private String cccPeriod;

    private String metInvoiceDate;
    private String metInvoiceDate4e;
    private String fecha;
    private FormFile userImage;
    private String imageId;
    private Blob lotImage;
    private boolean bandera;
    private String imlaComments;
    private String payMasterId;
    private String banderas;
    private String lecturaAnterior;
    private String factorCorrecion;
    private String poderCalorifico;
    private String lectura;
    private String ccpId;
    
    private String deliveryLongitud;
    private String deliveryLatitud;
    
    private String betweenStreets;
    
    private String rutaQR;

    public void setCcpId(String ccpId) {
        this.ccpId = ccpId;
    }

    public String getCcpId() {
        return ccpId;
    }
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
        ACC_ID = null;
        FOL_ID = null;
        CONG_ID = null;
        PAYMENT_ID = null;
        CCC_PERIOD = null;
        axnPager = null;
        mtsCubicos = null;
        cantMeses = null;
        metInvoiceDate4e = null;
        cccPeriod = null;
        imlaComments = null;
        lectura = null;
        betweenStreets = null;
        rutaQR = null;
        ccpId = null;
    }

    public void resetTarifas(ActionMapping mapping, 
                             HttpServletRequest request) {
        super.reset(mapping, request);
        mtsCubicos = null;
        cantMeses = null;
        lectura = null;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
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

    public void setTipoCobro(String tipoCobro) {
        this.tipoCobro = tipoCobro;
    }

    public String getTipoCobro() {
        return tipoCobro;
    }

    public void setTipoId(String tipoId) {
        this.tipoId = tipoId;
    }

    public String getTipoId() {
        return tipoId;
    }

    public void setRadioCobro(String radioCobro) {
        this.radioCobro = radioCobro;
    }

    public String getRadioCobro() {
        return radioCobro;
    }

    public void setFolId(String folId) {
        this.folId = folId;
    }

    public String getFolId() {
        return folId;
    }

    public void setACC_ID(String aCC_ID) {
        this.accId = aCC_ID;
    }

    public String getACC_ID() {
        return accId;
    }

    public void setCONG_ID(String cONG_ID) {
        this.CONG_ID = cONG_ID;
    }

    public String getCONG_ID() {
        return CONG_ID;
    }

    public void setServicios(String servicios) {
        this.servicios = servicios;
    }

    public String getServicios() {
        return servicios;
    }

    public void setAxnPager(String axnPager) {
        this.axnPager = axnPager;
    }

    public String getAxnPager() {
        return axnPager;
    }

    public void setPAYMENT_ID(String pAYMENT_ID) {
        this.PAYMENT_ID = pAYMENT_ID;
    }

    public String getPAYMENT_ID() {
        return PAYMENT_ID;
    }

    public void setCCC_PERIOD(String cCC_PERIOD) {
        this.CCC_PERIOD = cCC_PERIOD;
    }

    public String getCCC_PERIOD() {
        return CCC_PERIOD;
    }

    public void setRetId(String retId) {
        this.retId = retId;
    }

    public String getRetId() {
        return retId;
    }

    public void setMtsCubicos(String mtsCubicos) {
        this.mtsCubicos = mtsCubicos;
    }

    public String getMtsCubicos() {
        return mtsCubicos;
    }

    public void setCantMeses(String cantMeses) {
        this.cantMeses = cantMeses;
    }

    public String getCantMeses() {
        return cantMeses;
    }

    public void setFOL_ID(String fOL_ID) {
        this.folId = fOL_ID;
    }

    public String getFOL_ID() {
        return folId;
    }

    public void setHDISC_ID(String hDISC_ID) {
        this.HDISC_ID = hDISC_ID;
    }

    public String getHDISC_ID() {
        return HDISC_ID;
    }

    public void setFocus(String focus) {
        this.focus = focus;
    }

    public String getFocus() {
        return focus;
    }

    public void setHPAR_ID(String hPAR_ID) {
        this.HPAR_ID = hPAR_ID;
    }

    public String getHPAR_ID() {
        return HPAR_ID;
    }


    public void setNombreTabla(String nombreTabla) {
        this.nombreTabla = nombreTabla;
    }

    public String getNombreTabla() {
        return nombreTabla;
    }

    public void setNombreColumna(String nombreColumna) {
        this.nombreColumna = nombreColumna;
    }

    public String getNombreColumna() {
        return nombreColumna;
    }

    public void setValorAnterior(String valorAnterior) {
        this.valorAnterior = valorAnterior;
    }

    public String getValorAnterior() {
        return valorAnterior;
    }

    public void setValorActual(String valorActual) {
        this.valorActual = valorActual;
    }

    public String getValorActual() {
        return valorActual;
    }

    public void setOperaciondml(String operaciondml) {
        this.operaciondml = operaciondml;
    }

    public String getOperaciondml() {
        return operaciondml;
    }

    public void setUltimamodificacionUser(String ultimamodificacionUser) {
        this.ultimamodificacionUser = ultimamodificacionUser;
    }

    public String getUltimamodificacionUser() {
        return ultimamodificacionUser;
    }

    public void setUltimamodificacionFecha(String ultimamodificacionFecha) {
        this.ultimamodificacionFecha = ultimamodificacionFecha;
    }

    public String getUltimamodificacionFecha() {
        return ultimamodificacionFecha;
    }

    public void setMetInvoiceDate(String metInvoiceDate) {
        this.metInvoiceDate = metInvoiceDate;
    }

    public String getMetInvoiceDate() {
        return metInvoiceDate;
    }

    public void setMetInvoiceDate4e(String metInvoiceDate4e) {
        this.metInvoiceDate4e = metInvoiceDate4e;
    }

    public String getMetInvoiceDate4e() {
        return metInvoiceDate4e;
    }


    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getFecha() {
        return fecha;
    }

    public void setCccPeriod(String cccPeriod) {
        this.cccPeriod = cccPeriod;
    }

    public String getCccPeriod() {
        return cccPeriod;
    }

    public void setUserImage(FormFile userImage) {
        this.userImage = userImage;
    }

    public FormFile getUserImage() {
        return userImage;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public String getImageId() {
        return imageId;
    }

    public void setLotImage(Blob lotImage) {
        this.lotImage = lotImage;
    }

    public Blob getLotImage() {
        return lotImage;
    }

    public void setBandera(boolean bandera) {
        this.bandera = bandera;
    }

    public boolean isBandera() {
        return bandera;
    }

    public void setImlaComments(String imlaComments) {
        this.imlaComments = imlaComments;
    }

    public String getImlaComments() {
        return imlaComments;
    }

    public void setPayMasterId(String payMasterId) {
        this.payMasterId = payMasterId;
    }

    public String getPayMasterId() {
        return payMasterId;
    }

    public void setEmrId4e(String emrId4e) {
        this.emrId4e = emrId4e;
    }

    public String getEmrId4e() {
        return emrId4e;
    }

    public void setEmrId(String emrId) {
        this.emrId = emrId;
    }

    public String getEmrId() {
        return emrId;
    }

    public void set_ACC_ID(String _ACC_ID) {
        this.ACC_ID = _ACC_ID;
    }

    public String get_ACC_ID() {
        return ACC_ID;
    }

    public void set_FOL_ID(String _FOL_ID) {
        this.FOL_ID = _FOL_ID;
    }

    public String get_FOL_ID() {
        return FOL_ID;
    }

    public void setCmplsId4e(String cmplsId4e) {
        this.cmplsId4e = cmplsId4e;
    }

    public String getCmplsId4e() {
        return cmplsId4e;
    }

    public void setCmplsId(String cmplsId) {
        this.cmplsId = cmplsId;
    }

    public String getCmplsId() {
        return cmplsId;
    }

    public void setBanderas(String banderas) {
        this.banderas = banderas;
    }

    public String getBanderas() {
        return banderas;
    }

   

    public void setFactorCorrecion(String factorCorrecion) {
        this.factorCorrecion = factorCorrecion;
    }

    public String getFactorCorrecion() {
        return factorCorrecion;
    }

    public void setPoderCalorifico(String poderCalorifico) {
        this.poderCalorifico = poderCalorifico;
    }

    public String getPoderCalorifico() {
        return poderCalorifico;
    }

    public void setLecturaAnterior(String lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public String getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLectura(String lectura) {
        this.lectura = lectura;
    }

    public String getLectura() {
        return lectura;
    }

    public void setBetweenStreets(String betweenStreets) {
        this.betweenStreets = betweenStreets;
    }

    public String getBetweenStreets() {
        return betweenStreets;
    }
    
    public void setDeliveryLongitud(String deliveryLongitud){
        this.deliveryLongitud = deliveryLongitud;
    }
    public String getDeliveryLongitud(){
        return deliveryLongitud;
    }
    
    public void setDeliveryLatitud(String deliveryLatitud){
        this.deliveryLatitud = deliveryLatitud;
    }
    public String getDeliveryLatitud(){
        return deliveryLatitud;
    }
    
    public void setRutaQR (String rutaQR) {
        this.rutaQR = rutaQR;
    }
    public String getRutaQR() {
        return rutaQR;
    }
}

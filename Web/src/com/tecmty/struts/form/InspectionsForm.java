package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class InspectionsForm extends FormBase {
    private static Log log = LogFactory.getLog(InspectionsForm.class);

    private String insId4e;
    private String accId4e;
    private String titular4e;
    private String direccion4e;
    private String localizacion4e;
    private String originDep4e;
    private String status4e;
    private String folId4e;
    private String anomaly4e;
    private String telefono4e;
    private String telefono24e;
    private String tel24e;
    private String telCel4e;
    private String tarifa4e;

    private String tarifaCombo;
    private String pipeDiameter4e;
    private String subsistema4e;
    private String sector4e;
    private String applicant4e;
    private String attendant4e;
    private String realAttendant4e;
    private String pipeDiametertoma4e;
    private String meter4e;
    private String clientType4e;
    private String personas4e;
    private String adults4e;
    private String children4e;
    private String wc4e;
    private String apAire4e;
    private String tanque4e;
    private String cisterna4e;
    private String hidro4e;
    private String bomba4e;
    private String jardin4e;
    private String irrigationType4e;
    private String washingMachine4e;
    private String fugaInterna4e;
    private String fugaInterna;
    private String alberca4e;
    private String inspector4e;
    private String lectureMeter4e;
    private String fecha4e;
    private String promSug4e;
    private String lotComments4e;
    private String result4e;
    private String comments4e;
    private String checkActivado;
    private String celular4e;
    private String giro4e;
    private String marca4e;
    private String accId;
    private String notiInicial;
    private String fechaInicial;
    private String status;
    private String inspector;
    private String lotComments;
    private String result;
    private String originDep;
    private String folId;
    private String notiFinal;
    private String fechaFinal;
    private String meter;
    private String anomaly;
    private String anomalyMeter4e;
    private String subsistema;
    private String sector;
    private String cambiarMedidor;
    private String cambiarDiametro;
    private String cambiarGiro;
    private String comercialCal;
    private String folio;
    private String source;
    private String tipo;
    private String prioridadCuenta;
    private String prioridadTemporal;
    private String folioContrato;
    private String bandTarifa;
    private String bandTarifa2;
    private String combolavadoras4e;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        notiInicial = null;
        fechaInicial = null;
        folioContrato = null;
        status = null;
        inspector = null;
        lotComments = null;
        result = null;
        originDep = null;
        notiFinal = null;
        fechaFinal = null;
        meter = null;
        anomaly = null;
        anomalyMeter4e = null;
        subsistema = null;
        sector = null;
        titular4e = null;
        //giro4e = null;
        direccion4e = null;
        localizacion4e = null;
        originDep4e = null;
        status4e = null;
        anomaly4e = null;
        comercialCal = null;
        tel24e = null;
        telCel4e = null;
        telefono4e = null;
        telefono24e = null;
        tarifa4e = null;
        pipeDiameter4e = null;
        subsistema4e = null;
        sector4e = null;
        applicant4e = null;
        attendant4e = null;
        meter4e = null;
        clientType4e = null;
        personas4e = null;
        adults4e = null;
        children4e = null;
        wc4e = null;
        apAire4e = null;
        tanque4e = null;
        cisterna4e = null;
        hidro4e = null;
        bomba4e = null;
        irrigationType4e = null;
        washingMachine4e = null;
        alberca4e = null;
        lectureMeter4e = null;
        fecha4e = null;
        promSug4e = null;
        lotComments4e = null;
        result4e = null;
        comments4e = null;
        marca4e = null;
        cambiarMedidor = null;
        cambiarDiametro = null;
        cambiarGiro = null;
        setAxn(null);
        tipo = null;
        fugaInterna4e = "0";
        combolavadoras4e = null;
    }

    public void setTitular4e(String titular4e) {
        this.titular4e = titular4e;
    }

    public String getTitular4e() {
        return titular4e;
    }

    public void setDireccion4e(String direccion4e) {
        this.direccion4e = direccion4e;
    }

    public String getDireccion4e() {
        return direccion4e;
    }


    public void setOriginDep4e(String originDep4e) {
        this.originDep4e = originDep4e;
    }

    public String getOriginDep4e() {
        return originDep4e;
    }

    public void setStatus4e(String status4e) {
        this.status4e = status4e;
    }

    public String getStatus4e() {
        return status4e;
    }

    public void setAnomaly4e(String anomaly4e) {
        this.anomaly4e = anomaly4e;
    }

    public String getAnomaly4e() {
        return anomaly4e;
    }

    public void setTelefono4e(String telefono4e) {
        this.telefono4e = telefono4e;
    }

    public String getTelefono4e() {
        return telefono4e;
    }

    public void setTelefono24e(String telefono24e) {
        this.telefono24e = telefono24e;
    }

    public String getTelefono24e() {
        return telefono24e;
    }

    public void setTarifa4e(String tarifa4e) {
        this.tarifa4e = tarifa4e;
    }

    public String getTarifa4e() {
        return tarifa4e;
    }

    public void setPipeDiameter4e(String pipeDiameter4e) {
        this.pipeDiameter4e = pipeDiameter4e;
    }

    public String getPipeDiameter4e() {
        return pipeDiameter4e;
    }

    public void setSubsistema4e(String subsistema4e) {
        this.subsistema4e = subsistema4e;
    }

    public String getSubsistema4e() {
        return subsistema4e;
    }

    public void setSector4e(String sector4e) {
        this.sector4e = sector4e;
    }

    public String getSector4e() {
        return sector4e;
    }

    public void setApplicant4e(String applicant4e) {
        this.applicant4e = applicant4e;
    }

    public String getApplicant4e() {
        return applicant4e;
    }

    public void setAttendant4e(String attendant4e) {
        this.attendant4e = attendant4e;
    }

    public String getAttendant4e() {
        return attendant4e;
    }

    public void setMeter4e(String meter4e) {
        this.meter4e = meter4e;
    }

    public String getMeter4e() {
        return meter4e;
    }

    public void setClientType4e(String clientType4e) {
        this.clientType4e = clientType4e;
    }

    public String getClientType4e() {
        return clientType4e;
    }

    public void setPersonas4e(String personas4e) {
        this.personas4e = personas4e;
    }

    public String getPersonas4e() {
        return personas4e;
    }

    public void setAdults4e(String adults4e) {
        this.adults4e = adults4e;
    }

    public String getAdults4e() {
        return adults4e;
    }

    public void setChildren4e(String children4e) {
        this.children4e = children4e;
    }

    public String getChildren4e() {
        return children4e;
    }

    public void setWc4e(String wc4e) {
        this.wc4e = wc4e;
    }

    public String getWc4e() {
        return wc4e;
    }

    public void setApAire4e(String apAire4e) {
        this.apAire4e = apAire4e;
    }

    public String getApAire4e() {
        return apAire4e;
    }

    public void setTanque4e(String tanque4e) {
        this.tanque4e = tanque4e;
    }

    public String getTanque4e() {
        return tanque4e;
    }

    public void setCisterna4e(String cisterna4e) {
        this.cisterna4e = cisterna4e;
    }

    public String getCisterna4e() {
        return cisterna4e;
    }

    public void setHidro4e(String hidro4e) {
        this.hidro4e = hidro4e;
    }

    public String getHidro4e() {
        return hidro4e;
    }

    public void setBomba4e(String bomba4e) {
        this.bomba4e = bomba4e;
    }

    public String getBomba4e() {
        return bomba4e;
    }

    public void setIrrigationType4e(String irrigationType4e) {
        this.irrigationType4e = irrigationType4e;
    }

    public String getIrrigationType4e() {
        return irrigationType4e;
    }

    public void setWashingMachine4e(String washingMachine4e) {
        this.washingMachine4e = washingMachine4e;
    }

    public String getWashingMachine4e() {
        return washingMachine4e;
    }

    public void setAlberca4e(String alberca4e) {
        this.alberca4e = alberca4e;
    }

    public String getAlberca4e() {
        return alberca4e;
    }

    public void setInspector4e(String inspector4e) {
        this.inspector4e = inspector4e;
    }

    public String getInspector4e() {
        return inspector4e;
    }

    public void setLectureMeter4e(String lectureMeter4e) {
        this.lectureMeter4e = lectureMeter4e;
    }

    public String getLectureMeter4e() {
        return lectureMeter4e;
    }

    public void setFecha4e(String fecha4e) {
        this.fecha4e = fecha4e;
    }

    public String getFecha4e() {
        return fecha4e;
    }

    public void setPromSug4e(String promSug4e) {
        this.promSug4e = promSug4e;
    }

    public String getPromSug4e() {
        return promSug4e;
    }

    public void setLotComments4e(String lotComments4e) {
        this.lotComments4e = lotComments4e;
    }

    public String getLotComments4e() {
        return lotComments4e;
    }

    public void setResult4e(String result4e) {
        this.result4e = result4e;
    }

    public String getResult4e() {
        return result4e;
    }

    public void setComments4e(String comments4e) {
        this.comments4e = comments4e;
    }

    public String getComments4e() {
        return comments4e;
    }

    public void setNotiInicial(String notiInicial) {
        this.notiInicial = notiInicial;
    }

    public String getNotiInicial() {
        return notiInicial;
    }

    public void setFechaInicial(String fechaInicial) {
        this.fechaInicial = fechaInicial;
    }

    public String getFechaInicial() {
        return fechaInicial;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    public String getInspector() {
        return inspector;
    }

    public void setLotComments(String lotComments) {
        this.lotComments = lotComments;
    }

    public String getLotComments() {
        return lotComments;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getResult() {
        return result;
    }

    public void setOriginDep(String originDep) {
        this.originDep = originDep;
    }

    public String getOriginDep() {
        return originDep;
    }

    public void setNotiFinal(String notiFinal) {
        this.notiFinal = notiFinal;
    }

    public String getNotiFinal() {
        return notiFinal;
    }

    public void setFechaFinal(String fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getFechaFinal() {
        return fechaFinal;
    }

    public void setMeter(String meter) {
        this.meter = meter;
    }

    public String getMeter() {
        return meter;
    }

    public void setAnomaly(String anomaly) {
        this.anomaly = anomaly;
    }

    public String getAnomaly() {
        return anomaly;
    }

    public void setSubsistema(String subsistema) {
        this.subsistema = subsistema;
    }

    public String getSubsistema() {
        return subsistema;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getSector() {
        return sector;
    }

    public void setPipeDiametertoma4e(String pipeDiametertoma4e) {
        this.pipeDiametertoma4e = pipeDiametertoma4e;
    }

    public String getPipeDiametertoma4e() {
        return pipeDiametertoma4e;
    }

    public void setCheckActivado(String checkActivado) {
        this.checkActivado = checkActivado;
    }

    public String getCheckActivado() {
        return checkActivado;
    }

    public void setCelular4e(String celular4e) {
        this.celular4e = celular4e;
    }

    public String getCelular4e() {
        return celular4e;
    }

    public void setInsId4e(String insId4e) {
        this.insId4e = insId4e;
    }

    public String getInsId4e() {
        return insId4e;
    }

    public void setAccId4e(String accId4e) {
        this.accId4e = accId4e;
    }

    public String getAccId4e() {
        return accId4e;
    }

    public void setFolId4e(String folId4e) {
        this.folId4e = folId4e;
    }

    public String getFolId4e() {
        return folId4e;
    }


    public void setFugaInterna4e(String fugaInterna4e) {
        this.fugaInterna4e = fugaInterna4e;
    }

    public String getFugaInterna4e() {
        return fugaInterna4e;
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

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void setLocalizacion4e(String localizacion4e) {
        this.localizacion4e = localizacion4e;
    }

    public String getLocalizacion4e() {
        return localizacion4e;
    }

    public void setRealAttendant4e(String realAttendant4e) {
        this.realAttendant4e = realAttendant4e;
    }

    public String getRealAttendant4e() {
        return realAttendant4e;
    }

    public void setFugaInterna(String fugaInterna) {
        this.fugaInterna = fugaInterna;
    }

    public String getFugaInterna() {
        return fugaInterna;
    }

    public void setTel24e(String tel24e) {
        this.tel24e = tel24e;
    }

    public String getTel24e() {
        return tel24e;
    }

    public void setTelCel4e(String telCel4e) {
        this.telCel4e = telCel4e;
    }

    public String getTelCel4e() {
        return telCel4e;
    }

    public void setJardin4e(String jardin4e) {
        this.jardin4e = jardin4e;
    }

    public String getJardin4e() {
        return jardin4e;
    }

    public void setGiro4e(String giro4e) {
        this.giro4e = giro4e;
    }

    public String getGiro4e() {
        return giro4e;
    }

    public void setTarifaCombo(String tarifaCombo) {
        this.tarifaCombo = tarifaCombo;
    }

    public String getTarifaCombo() {
        return tarifaCombo;
    }

    public void setMarca4e(String marca4e) {
        this.marca4e = marca4e;
    }

    public String getMarca4e() {
        return marca4e;
    }

    public void setCambiarMedidor(String cambiarMedidor) {
        this.cambiarMedidor = cambiarMedidor;
    }

    public String getCambiarMedidor() {
        return cambiarMedidor;
    }

    public void setCambiarDiametro(String cambiarDiametro) {
        this.cambiarDiametro = cambiarDiametro;
    }

    public String getCambiarDiametro() {
        return cambiarDiametro;
    }

    public void setCambiarGiro(String cambiarGiro) {
        this.cambiarGiro = cambiarGiro;
    }

    public String getCambiarGiro() {
        return cambiarGiro;
    }

    public void setComercialCal(String comercialCal) {
        this.comercialCal = comercialCal;
    }

    public String getComercialCal() {
        return comercialCal;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getFolio() {
        return folio;
    }

    public void setAnomalyMeter4e(String anomalyMeter4e) {
        this.anomalyMeter4e = anomalyMeter4e;
    }

    public String getAnomalyMeter4e() {
        return anomalyMeter4e;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getSource() {
        return source;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setPrioridadCuenta(String prioridadCuenta) {
        this.prioridadCuenta = prioridadCuenta;
    }

    public String getPrioridadCuenta() {
        return prioridadCuenta;
    }

    public void setPrioridadTemporal(String prioridadTemporal) {
        this.prioridadTemporal = prioridadTemporal;
    }

    public String getPrioridadTemporal() {
        return prioridadTemporal;
    }

    public void setBandTarifa(String bandTarifa) {
        this.bandTarifa = bandTarifa;
    }

    public String getBandTarifa() {
        return bandTarifa;
    }

    public void setCombolavadoras4e(String combolavadoras4e) {
        this.combolavadoras4e = combolavadoras4e;
    }

    public String getCombolavadoras4e() {
        return combolavadoras4e;
    }

    public void setFolioContrato(String folioContrato) {
        this.folioContrato = folioContrato;
    }

    public String getFolioContrato() {
        return folioContrato;
    }

    public void setBandTarifa2(String bandTarifa2) {
        this.bandTarifa2 = bandTarifa2;
    }

    public String getBandTarifa2() {
        return bandTarifa2;
    }
}

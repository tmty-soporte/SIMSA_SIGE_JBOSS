package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class MicromedicionForm extends FormBase {


    private String accId;
    private String notmInicial; //MIC_ID
    private String fechaInstInicial; //EXECUTION_DATE
    private String fechaAltaInicial;
    private String fechaRealizacionInicial;
    private String consumoInicial;
    private String importeInicial;
    private String status;
    private String fontanero;
    private String marca;
    private String tarifa;
    private String giro;
    private String condicionamiento;
    private String trabajo;
    private String motivo;
    private String diametro;
    private String domiciliados;
    private String colonia;
    private String mesesAdeudoInicial;
    private String mesesAdeudoFinal;
    private String result;
    private String originDep;
    private String notmFinal; //MIC_ID
    private String fechaInstFinal; //EXECUTION_DATE
    private String fechaAltaFinal; //INSERT_DATE
    private String fechaRealizacionFinal;
    private String consumoFinal;
    private String importeFinal;
    private String meter;
    private String anomaly;
    private String subsistema; //NO PERTENECE A LA CLASE
    private String sector; //NO PERTENECE A LA CLASE 
    private String trabajo4e;
    private String trabajo4e2;
    private String anomaly4e;
    //mios		 
    private String accId4e;
    private String micId4e;
    private String medidorRet4e;
    private String medidorIns4e;
    private String fechaRealizacion4e;
    private String fechaInstalacion4e;
    private String fontanero4e;
    private String empleado4e;
    private String nomina4e;
    private String motivo4e;
    private String promsug4e;
    private String tarsug4e;
    private String promfijo4e;
    private String observaciones4e;
    private String condicionamiento4e;
    private String conversionEquipo;
    private String lecturaRet4e;
    private String lecturaIns4e;
    private String otro4e;
    private String fechaCondicionamiento4e;
    private String estatusRet4e;
    private String estatusIns4e;
    private String diametroRet4e;
    private String diametroIns4e;
    private String marcaRet4e;
    private String marcaIns4e;
    private String estatusOTM4e;
    private String estatusRetCombo4e;
    private String estatusInsCombo4e;
    private String job4e;
    private String result4e;
    private String result4e2;

    private String checkotro4e;
    private String checkcondicionamiento4e;
    private String checkConversionEquipo;
    private String tipoMedidor;
    private String tipoRet4e;
    private String tipoIns4e;

    private String conId;
    private String bandTerminada;
    private String bandBorraIns;

    
    private String equipoConversion;
    //mios

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        notmInicial = null;
        fechaInstInicial = null;
        fechaAltaInicial = null;
        colonia = null;
        mesesAdeudoInicial = null;
        mesesAdeudoFinal = null;
        marca = null;
        trabajo = null;
        //		trabajo4e = null;
        status = null;
        fontanero = null;
        motivo = null;
        result = null;
        originDep = null;
        notmFinal = null;
        fechaInstFinal = null;
        fechaAltaFinal = null;
        meter = null;
        subsistema = null;
        sector = null;
        //anomaly4e = null;
        //trabajo4e = null;
        accId4e = null;

        //mios
        //medidorRet4e = null;
        //medidorIns4e = null;
        //fechaRealizacion4e = null;
        //job4e = null;
        //fontanero4e = null;
        //empleado4e = null;
        //nomina4e = null;
        promsug4e = null;
        tarsug4e = null;
        promsug4e = null;
        promfijo4e = null;
        observaciones4e = null;
        condicionamiento4e = "0";
        conversionEquipo = "0";
        //lecturaRet4e = null;
        //lecturaIns4e = null;
        //otro4e = null;
        //fechaCondicionamiento4e = null;
        //estatusRet4e = null;
        //estatusIns4e = null;
        //diametroRet4e = null;
        //diametroIns4e = null;
        //marcaRet4e = null;
        //marcaIns4e = null;
        //estatusOTM4e = null;
        //estatusRetCombo4e = null;
        //estatusInsCombo4e = null;
        //mios
        result4e = null;
        result4e2 = null;
        bandTerminada = null;
        bandBorraIns = null;
        
        equipoConversion =  null;

        //		anomaly4e = null;
        setAxn(null);
    }


    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setNotmInicial(String notmInicial) {
        this.notmInicial = notmInicial;
    }

    public String getNotmInicial() {
        return notmInicial;
    }

    public void setFechaInstInicial(String fechaInstInicial) {
        this.fechaInstInicial = fechaInstInicial;
    }

    public String getFechaInstInicial() {
        return fechaInstInicial;
    }


    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }


    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void setTrabajo(String trabajo) {
        this.trabajo = trabajo;
    }

    public String getTrabajo() {
        return trabajo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setDiametro(String diametro) {
        this.diametro = diametro;
    }

    public String getDiametro() {
        return diametro;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getColonia() {
        return colonia;
    }

    public void setMesesAdeudoInicial(String mesesAdeudoInicial) {
        this.mesesAdeudoInicial = mesesAdeudoInicial;
    }

    public String getMesesAdeudoInicial() {
        return mesesAdeudoInicial;
    }

    public void setMesesAdeudoFinal(String mesesAdeudoFinal) {
        this.mesesAdeudoFinal = mesesAdeudoFinal;
    }

    public String getMesesAdeudoFinal() {
        return mesesAdeudoFinal;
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

    public void setNotmFinal(String notmFinal) {
        this.notmFinal = notmFinal;
    }

    public String getNotmFinal() {
        return notmFinal;
    }

    public void setFechaInstFinal(String fechaInstFinal) {
        this.fechaInstFinal = fechaInstFinal;
    }

    public String getFechaInstFinal() {
        return fechaInstFinal;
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

    public void setTrabajo4e(String trabajo4e) {
        this.trabajo4e = trabajo4e;
    }

    public String getTrabajo4e() {
        return trabajo4e;
    }

    public void setAnomaly4e(String anomaly4e) {
        this.anomaly4e = anomaly4e;
    }

    public String getAnomaly4e() {
        return anomaly4e;
    }

    public void setConsumoInicial(String consumoInicial) {
        this.consumoInicial = consumoInicial;
    }

    public String getConsumoInicial() {
        return consumoInicial;
    }

    public void setConsumoFinal(String consumoFinal) {
        this.consumoFinal = consumoFinal;
    }

    public String getConsumoFinal() {
        return consumoFinal;
    }

    public void setImporteInicial(String importeInicial) {
        this.importeInicial = importeInicial;
    }

    public String getImporteInicial() {
        return importeInicial;
    }

    public void setImporteFinal(String importeFinal) {
        this.importeFinal = importeFinal;
    }

    public String getImporteFinal() {
        return importeFinal;
    }

    public void setMicId4e(String micId4e) {
        this.micId4e = micId4e;
    }

    public String getMicId4e() {
        return micId4e;
    }

    public void setFechaRealizacion4e(String fechaRealizacion4e) {
        this.fechaRealizacion4e = fechaRealizacion4e;
    }

    public String getFechaRealizacion4e() {
        return fechaRealizacion4e;
    }

    public void setFontanero4e(String fontanero4e) {
        this.fontanero4e = fontanero4e;
    }

    public String getFontanero4e() {
        return fontanero4e;
    }

    public void setEmpleado4e(String empleado4e) {
        this.empleado4e = empleado4e;
    }

    public String getEmpleado4e() {
        return empleado4e;
    }

    public void setNomina4e(String nomina4e) {
        this.nomina4e = nomina4e;
    }

    public String getNomina4e() {
        return nomina4e;
    }

    public void setMotivo4e(String motivo4e) {
        this.motivo4e = motivo4e;
    }

    public String getMotivo4e() {
        return motivo4e;
    }

    public void setTarsug4e(String tarsug4e) {
        this.tarsug4e = tarsug4e;
    }

    public String getTarsug4e() {
        return tarsug4e;
    }

    public void setPromsug4e(String promsug4e) {
        this.promsug4e = promsug4e;
    }

    public String getPromsug4e() {
        return promsug4e;
    }

    public void setPromfijo4e(String promfijo4e) {
        this.promfijo4e = promfijo4e;
    }

    public String getPromfijo4e() {
        return promfijo4e;
    }

    public void setObservaciones4e(String observaciones4e) {
        this.observaciones4e = observaciones4e;
    }

    public String getObservaciones4e() {
        return observaciones4e;
    }

    public void setCondicionamiento4e(String condicionamiento4e) {
        this.condicionamiento4e = condicionamiento4e;
    }

    public String getCondicionamiento4e() {
        return condicionamiento4e;
    }

    public void setLecturaRet4e(String lecturaRet4e) {
        this.lecturaRet4e = lecturaRet4e;
    }

    public String getLecturaRet4e() {
        return lecturaRet4e;
    }

    public void setLecturaIns4e(String lecturaIns4e) {
        this.lecturaIns4e = lecturaIns4e;
    }

    public String getLecturaIns4e() {
        return lecturaIns4e;
    }

    public void setOtro4e(String otro4e) {
        this.otro4e = otro4e;
    }

    public String getOtro4e() {
        return otro4e;
    }

    public void setFechaCondicionamiento4e(String fechaCondicionamiento4e) {
        this.fechaCondicionamiento4e = fechaCondicionamiento4e;
    }

    public String getFechaCondicionamiento4e() {
        return fechaCondicionamiento4e;
    }

    public void setEstatusRet4e(String estatusRet4e) {
        this.estatusRet4e = estatusRet4e;
    }

    public String getEstatusRet4e() {
        return estatusRet4e;
    }

    public void setEstatusIns4e(String estatusIns4e) {
        this.estatusIns4e = estatusIns4e;
    }

    public String getEstatusIns4e() {
        return estatusIns4e;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setFechaAltaInicial(String fechaAltaInicial) {
        this.fechaAltaInicial = fechaAltaInicial;
    }

    public String getFechaAltaInicial() {
        return fechaAltaInicial;
    }

    public void setFechaAltaFinal(String fechaAltaFinal) {
        this.fechaAltaFinal = fechaAltaFinal;
    }

    public String getFechaAltaFinal() {
        return fechaAltaFinal;
    }

    public void setGiro(String giro) {
        this.giro = giro;
    }

    public String getGiro() {
        return giro;
    }

    public void setCondicionamiento(String condicionamiento) {
        this.condicionamiento = condicionamiento;
    }

    public String getCondicionamiento() {
        return condicionamiento;
    }

    public void setDomiciliados(String domiciliados) {
        this.domiciliados = domiciliados;
    }

    public String getDomiciliados() {
        return domiciliados;
    }

    public void setFechaRealizacionInicial(String fechaRealizacionInicial) {
        this.fechaRealizacionInicial = fechaRealizacionInicial;
    }

    public String getFechaRealizacionInicial() {
        return fechaRealizacionInicial;
    }

    public void setFechaRealizacionFinal(String fechaRealizacionFinal) {
        this.fechaRealizacionFinal = fechaRealizacionFinal;
    }

    public String getFechaRealizacionFinal() {
        return fechaRealizacionFinal;
    }

    public void setFontanero(String fontanero) {
        this.fontanero = fontanero;
    }

    public String getFontanero() {
        return fontanero;
    }

    public void setDiametroRet4e(String diametroRet4e) {
        this.diametroRet4e = diametroRet4e;
    }

    public String getDiametroRet4e() {
        return diametroRet4e;
    }

    public void setDiametroIns4e(String diametroIns4e) {
        this.diametroIns4e = diametroIns4e;
    }

    public String getDiametroIns4e() {
        return diametroIns4e;
    }

    public void setMarcaRet4e(String marcaRet4e) {
        this.marcaRet4e = marcaRet4e;
    }

    public String getMarcaRet4e() {
        return marcaRet4e;
    }

    public void setMarcaIns4e(String marcaIns4e) {
        this.marcaIns4e = marcaIns4e;
    }

    public String getMarcaIns4e() {
        return marcaIns4e;
    }

    public void setEstatusOTM4e(String estatusOTM4e) {
        this.estatusOTM4e = estatusOTM4e;
    }

    public String getEstatusOTM4e() {
        return estatusOTM4e;
    }

    public void setMedidorRet4e(String medidorRet4e) {
        this.medidorRet4e = medidorRet4e;
    }

    public String getMedidorRet4e() {
        return medidorRet4e;
    }

    public void setMedidorIns4e(String medidorIns4e) {
        this.medidorIns4e = medidorIns4e;
    }

    public String getMedidorIns4e() {
        return medidorIns4e;
    }

    public void setEstatusRetCombo4e(String estatusRetCombo4e) {
        this.estatusRetCombo4e = estatusRetCombo4e;
    }

    public String getEstatusRetCombo4e() {
        return estatusRetCombo4e;
    }

    public void setEstatusInsCombo4e(String estatusInsCombo4e) {
        this.estatusInsCombo4e = estatusInsCombo4e;
    }

    public String getEstatusInsCombo4e() {
        return estatusInsCombo4e;
    }

    public void setJob4e(String job4e) {
        this.job4e = job4e;
    }

    public String getJob4e() {
        return job4e;
    }

    public void setAccId4e(String accId4e) {
        this.accId4e = accId4e;
    }

    public String getAccId4e() {
        return accId4e;
    }

    public void setCheckotro4e(String checkotro4e) {
        this.checkotro4e = checkotro4e;
    }

    public String getCheckotro4e() {
        return checkotro4e;
    }

    public void setCheckcondicionamiento4e(String checkcondicionamiento4e) {
        this.checkcondicionamiento4e = checkcondicionamiento4e;
    }

    public String getCheckcondicionamiento4e() {
        return checkcondicionamiento4e;
    }

    public void setResult4e(String result4e) {
        this.result4e = result4e;
    }

    public String getResult4e() {
        return result4e;
    }

    public void setTipoRet4e(String tipoRet4e) {
        this.tipoRet4e = tipoRet4e;
    }

    public String getTipoRet4e() {
        return tipoRet4e;
    }

    public void setTipoIns4e(String tipoIns4e) {
        this.tipoIns4e = tipoIns4e;
    }

    public String getTipoIns4e() {
        return tipoIns4e;
    }

    public void setTipoMedidor(String tipoMedidor) {
        this.tipoMedidor = tipoMedidor;
    }

    public String getTipoMedidor() {
        return tipoMedidor;
    }

    public void setFechaInstalacion4e(String fechaInstalacion4e) {
        this.fechaInstalacion4e = fechaInstalacion4e;
    }

    public String getFechaInstalacion4e() {
        return fechaInstalacion4e;
    }

    public void setConId(String conId) {
        this.conId = conId;
    }

    public String getConId() {
        return conId;
    }

    public void setTrabajo4e2(String trabajo4e2) {
        this.trabajo4e2 = trabajo4e2;
    }

    public String getTrabajo4e2() {
        return trabajo4e2;
    }

    public void setBandTerminada(String bandTerminada) {
        this.bandTerminada = bandTerminada;
    }

    public String getBandTerminada() {
        return bandTerminada;
    }

    public void setBandBorraIns(String bandBorraIns) {
        this.bandBorraIns = bandBorraIns;
    }

    public String getBandBorraIns() {
        return bandBorraIns;
    }

    public void setResult4e2(String result4e2) {
        this.result4e2 = result4e2;
    }

    public String getResult4e2() {
        return result4e2;
    }
    
    public String getConversionEquipo() {
        return conversionEquipo;
    }

    public void setConversionEquipo(String conversionEquipo) {
        this.conversionEquipo = conversionEquipo;
    }

    public String getEquipoConversion() {
        return equipoConversion;
    }

    public void setEquipoConversion(String equipoConversion) {
        this.equipoConversion = equipoConversion;
    }
    
    public void setCheckConversionEquipo(String checkConversionEquipo) {
        this.checkConversionEquipo = checkConversionEquipo;
    }

    public String getCheckConversionEquipo() {
        return checkConversionEquipo;
    }
        
}

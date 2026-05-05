package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class AltaContratoForm extends FormBase {
    /**Reset all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     */
    public void resetform(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        setAxn(null);
        clnDirFis=null;
        clnDirFisAux=null;
        numcliente = null;
        numclienteAnon = null;
        solicitud = null;
        folio = null;
        cuenta = null;
        numcliente = null;
        rfc = null;
        nombre = null;
        appaterno = null;
        apmaterno = null;
        telefono = null;
        celular = null;
        email = null;

        tarifa = null;

        cbanonimo = null;
        anonimo = null;
        irregular = null;
        claveCatastral = null;
        tipoCalle = null;
        calle = null;
        tipoInterior = null;
        num = null;
        orientacion = null;
        colonia = null;
        ciudad = null;
        codigoPostal = null;
        colindanciaSur = null;
        colindanciaNorte = null;
        colindanciaEste = null;
        colindanciaOeste = null;
        subsistema = null;
        sector = null;
        manzana = null;
        lote = null;
        fraccion = null;

        direccionFiscal = null;
        razonSocial = null;
        envioRecibo = null;

        sttId = null;
        sttdescription = null;
        citId = null;
        citName = null;

        idConcepto = null;
        concepto = null;

        cmbDirFis = null;
        cmbDirEnt = null;
        clnCveUsoCfdi4e = null; 
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        setAxn(null);
    }

    /**Validate all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     * @return ActionErrors A list of all errors found.
     */
    public ActionErrors validate(ActionMapping mapping, 
                                 HttpServletRequest request) {
        return super.validate(mapping, request);
    }
    private String clnDirFis;
    private String clnDirFisAux;
    private String solicitud;
    private String folio;
    private String cuenta;
    private String numcliente;
    private String numclienteAnon;
    private String rfc;
    private String nombre;
    private String appaterno;
    private String apmaterno;
    private String telefono;
    private String celular;
    private String email;

    private String giro;
    private String tarifa;

    private String cbanonimo;
    private String anonimo;
    private String irregular;
    private String checkIrregular;


    private String claveCatastral;
    private String tipoCalle;
    private String calle;
    private String tipoInterior;
    private String num;
    private String orientacion;
    private String colonia;
    private String ciudad;
    private String codigoPostal;
    private String colindanciaSur;
    private String colindanciaNorte;
    private String colindanciaEste;
    private String colindanciaOeste;
    private String subsistema;
    private String sector;
    private String manzana;
    private String lote;
    private String fraccion;

    private String direccionFiscal;
    private String razonSocial;
    private String envioRecibo;

    private String sttId;
    private String sttdescription;
    private String citId;
    private String citName;

    private String idConcepto;
    private String concepto;

    private String cmbDirFis;
    private String cmbDirEnt;
    private String indexPos;
    private String clnUsoCfdi;
    private String clndescription;
    private String clnCveUsoCfdi;
    
    private String clnId4e;
    private String clnFactibilidad4e;
    private String clnType4e;
    private String clnApPat4e;
    private String clnApMat4e;
    private String clnCURP4e;
    private String clnRFC4e;
    private String clnName4e;
    private String checkclnFactibilidad4e;
    private String clnEMail4e;
    private String clnDirFis4e;
    private String clnTel4e;
    private String clnTel24e;
    private String clnTelcel4e;
    private String actionRetAltaContrato;
    private String axnRetAltaContrato;
    private String reqId;

    private String clnTipoClnFis4e;
    private String clnCalleFis4e;
    private String clnColoniaFis4e;
    private String clnNumExtFis4e;
    private String clnNumIntFis4e;
    private String clnCPFis4e;
    private String clnCiudadFis4e;
    private String clnEstadoFis4e;
    private String clnUsoCfdi4e;
    private String clndescription4e;
    private String clnCveUsoCfdi4e;
    private String fechaBday;
    
    private String auxAction;


    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getFolio() {
        return folio;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setGiro(String giro) {
        this.giro = giro;
    }

    public String getGiro() {
        return giro;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setAppaterno(String appaterno) {
        this.appaterno = appaterno;
    }

    public String getAppaterno() {
        return appaterno;
    }

    public void setApmaterno(String apmaterno) {
        this.apmaterno = apmaterno;
    }

    public String getApmaterno() {
        return apmaterno;
    }

    public void setAnonimo(String anonimo) {
        this.anonimo = anonimo;
    }

    public String getAnonimo() {
        return anonimo;
    }

    public void setIrregular(String irregular) {
        this.irregular = irregular;
    }

    public String getIrregular() {
        return irregular;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getCelular() {
        return celular;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setTipoCalle(String tipoCalle) {
        this.tipoCalle = tipoCalle;
    }

    public String getTipoCalle() {
        return tipoCalle;
    }

    public void setTipoInterior(String tipoInterior) {
        this.tipoInterior = tipoInterior;
    }

    public String getTipoInterior() {
        return tipoInterior;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getColonia() {
        return colonia;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setClaveCatastral(String claveCatastral) {
        this.claveCatastral = claveCatastral;
    }

    public String getClaveCatastral() {
        return claveCatastral;
    }

    public void setColindanciaNorte(String colindanciaNorte) {
        this.colindanciaNorte = colindanciaNorte;
    }

    public String getColindanciaNorte() {
        return colindanciaNorte;
    }


    public void setDireccionFiscal(String direccionFiscal) {
        this.direccionFiscal = direccionFiscal;
    }

    public String getDireccionFiscal() {
        return direccionFiscal;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getRfc() {
        return rfc;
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

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getManzana() {
        return manzana;
    }

    public void setEnvioRecibo(String envioRecibo) {
        this.envioRecibo = envioRecibo;
    }

    public String getEnvioRecibo() {
        return envioRecibo;
    }

    public void setOrientacion(String orientacion) {
        this.orientacion = orientacion;
    }

    public String getOrientacion() {
        return orientacion;
    }

    public void setColindanciaSur(String colindanciaSur) {
        this.colindanciaSur = colindanciaSur;
    }

    public String getColindanciaSur() {
        return colindanciaSur;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setNumcliente(String numcliente) {
        this.numcliente = numcliente;
    }

    public String getNumcliente() {
        return numcliente;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getLote() {
        return lote;
    }

    public void setFraccion(String fraccion) {
        this.fraccion = fraccion;
    }

    public String getFraccion() {
        return fraccion;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public String getNum() {
        return num;
    }

    public void setSttId(String stttId) {
        this.sttId = stttId;
    }

    public String getSttId() {
        return sttId;
    }

    public void setSttdescription(String sttdescription) {
        this.sttdescription = sttdescription;
    }

    public String getSttdescription() {
        return sttdescription;
    }

    public void setCitId(String citId) {
        this.citId = citId;
    }

    public String getCitId() {
        return citId;
    }

    public void setCitName(String citName) {
        this.citName = citName;
    }

    public String getCitName() {
        return citName;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCalle() {
        return calle;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setIdConcepto(String idConcepto) {
        this.idConcepto = idConcepto;
    }

    public String getIdConcepto() {
        return idConcepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setCmbDirFis(String cmbDirFis) {
        this.cmbDirFis = cmbDirFis;
    }

    public String getCmbDirFis() {
        return cmbDirFis;
    }

    public void setCmbDirEnt(String cmbDirEnt) {
        this.cmbDirEnt = cmbDirEnt;
    }

    public String getCmbDirEnt() {
        return cmbDirEnt;
    }

    public void setColindanciaEste(String colindanciaEste) {
        this.colindanciaEste = colindanciaEste;
    }

    public String getColindanciaEste() {
        return colindanciaEste;
    }

    public void setColindanciaOeste(String colindanciaOeste) {
        this.colindanciaOeste = colindanciaOeste;
    }

    public String getColindanciaOeste() {
        return colindanciaOeste;
    }

    public void setSolicitud(String solicitud) {
        this.solicitud = solicitud;
    }

    public String getSolicitud() {
        return solicitud;
    }

    public void setCbanonimo(String cbanonimo) {
        this.cbanonimo = cbanonimo;
    }

    public String getCbanonimo() {
        return cbanonimo;
    }

    public void setNumclienteAnon(String numclienteAnon) {
        this.numclienteAnon = numclienteAnon;
    }


    public String getNumclienteAnon() {
        return numclienteAnon;
    }

    public void setClnDirFis(String clnDirFis) {
        this.clnDirFis = clnDirFis;
    }

    public String getClnDirFis() {
        return clnDirFis;
    }

    public void setClnId4e(String clnId4e) {
        this.clnId4e = clnId4e;
    }

    public String getClnId4e() {
        return clnId4e;
    }

    public void setClnFactibilidad4e(String clnFactibilidad4e) {
        this.clnFactibilidad4e = clnFactibilidad4e;
    }

    public String getClnFactibilidad4e() {
        return clnFactibilidad4e;
    }

    public void setClnType4e(String clnType4e) {
        this.clnType4e = clnType4e;
    }

    public String getClnType4e() {
        return clnType4e;
    }

    public void setClnApPat4e(String clnApPat4e) {
        this.clnApPat4e = clnApPat4e;
    }

    public String getClnApPat4e() {
        return clnApPat4e;
    }

    public void setClnApMat4e(String clnApMat4e) {
        this.clnApMat4e = clnApMat4e;
    }

    public String getClnApMat4e() {
        return clnApMat4e;
    }

    public void setClnCURP4e(String clnCURP4e) {
        this.clnCURP4e = clnCURP4e;
    }

    public String getClnCURP4e() {
        return clnCURP4e;
    }

    public void setClnRFC4e(String clnRFC4e) {
        this.clnRFC4e = clnRFC4e;
    }

    public String getClnRFC4e() {
        return clnRFC4e;
    }

    public void setClnName4e(String clnName4e) {
        this.clnName4e = clnName4e;
    }

    public String getClnName4e() {
        return clnName4e;
    }

    public void setCheckclnFactibilidad4e(String checkclnFactibilidad4e) {
        this.checkclnFactibilidad4e = checkclnFactibilidad4e;
    }

    public String getCheckclnFactibilidad4e() {
        return checkclnFactibilidad4e;
    }

    public void setClnEMail4e(String clnEMail4e) {
        this.clnEMail4e = clnEMail4e;
    }

    public String getClnEMail4e() {
        return clnEMail4e;
    }

    public void setClnDirFis4e(String clnDirFis4e) {
        this.clnDirFis4e = clnDirFis4e;
    }

    public String getClnDirFis4e() {
        return clnDirFis4e;
    }

    public void setClnTel4e(String clnTel4e) {
        this.clnTel4e = clnTel4e;
    }

    public String getClnTel4e() {
        return clnTel4e;
    }

    public void setClnTel24e(String clnTel24e) {
        this.clnTel24e = clnTel24e;
    }

    public String getClnTel24e() {
        return clnTel24e;
    }

    public void setClnTelcel4e(String clnTelcel4e) {
        this.clnTelcel4e = clnTelcel4e;
    }

    public String getClnTelcel4e() {
        return clnTelcel4e;
    }

    public void setIndexPos(String indexPos) {
        this.indexPos = indexPos;
    }

    public String getIndexPos() {
        return indexPos;
    }

    public void setActionRetAltaContrato(String actionRetAltaContrato) {
        this.actionRetAltaContrato = actionRetAltaContrato;
    }

    public String getActionRetAltaContrato() {
        return actionRetAltaContrato;
    }

    public void setAxnRetAltaContrato(String axnRetAltaContrato) {
        this.axnRetAltaContrato = axnRetAltaContrato;
    }

    public String getAxnRetAltaContrato() {
        return axnRetAltaContrato;
    }

    public void setReqId(String reqId) {
        this.reqId = reqId;
    }

    public String getReqId() {
        return reqId;
    }

    public void setClnDirFisAux(String clnDirFisAux) {
        this.clnDirFisAux = clnDirFisAux;
    }

    public String getClnDirFisAux() {
        return clnDirFisAux;
    }

    public void setCheckIrregular(String checkIrregular) {
        this.checkIrregular = checkIrregular;
    }

    public String getCheckIrregular() {
        return checkIrregular;
    }

    public void setClnTipoClnFis4e(String clnTipoClnFis4e) {
        this.clnTipoClnFis4e = clnTipoClnFis4e;
    }

    public String getClnTipoClnFis4e() {
        return clnTipoClnFis4e;
    }

    public void setClnCalleFis4e(String clnCalleFis4e) {
        this.clnCalleFis4e = clnCalleFis4e;
    }

    public String getClnCalleFis4e() {
        return clnCalleFis4e;
    }

    public void setClnColoniaFis4e(String clnColoniaFis4e) {
        this.clnColoniaFis4e = clnColoniaFis4e;
    }

    public String getClnColoniaFis4e() {
        return clnColoniaFis4e;
    }

    public void setClnNumExtFis4e(String clnNumExtFis4e) {
        this.clnNumExtFis4e = clnNumExtFis4e;
    }

    public String getClnNumExtFis4e() {
        return clnNumExtFis4e;
    }

    public void setClnNumIntFis4e(String clnNumIntFis4e) {
        this.clnNumIntFis4e = clnNumIntFis4e;
    }

    public String getClnNumIntFis4e() {
        return clnNumIntFis4e;
    }

    public void setClnCPFis4e(String clnCPFis4e) {
        this.clnCPFis4e = clnCPFis4e;
    }

    public String getClnCPFis4e() {
        return clnCPFis4e;
    }

    public void setClnCiudadFis4e(String clnCiudadFis4e) {
        this.clnCiudadFis4e = clnCiudadFis4e;
    }

    public String getClnCiudadFis4e() {
        return clnCiudadFis4e;
    }

    public void setClnEstadoFis4e(String clnEstadoFis4e) {
        this.clnEstadoFis4e = clnEstadoFis4e;
    }

    public String getClnEstadoFis4e() {
        return clnEstadoFis4e;
    }

    public void setAuxAction(String auxAction) {
        this.auxAction = auxAction;
    }

    public String getAuxAction() {
        return auxAction;
    }
    public void setClnUsoCfdi(String clnUsoCfdi) {
        this.clnUsoCfdi = clnUsoCfdi;
    }

    public String getClnUsoCfdi() {
        return clnUsoCfdi;
    }
    public void setClnCveUsoCfdi(String clnCveUsoCfdi) {
        this.clnCveUsoCfdi = clnCveUsoCfdi;
    }

    public String getClnCveUsoCfdi() {
        return clnCveUsoCfdi;
    }
    public void setClndescription(String clndescription) {
        this.clndescription = clndescription;
    }

    public String getClndescription() {
        return clndescription;
    }
    public void setClnUsoCfdi4e(String clnUsoCfdi4e) {
        this.clnUsoCfdi4e = clnUsoCfdi4e;
    }

    public String getClnUsoCfdi4e() {
        return clnUsoCfdi4e;
    }
    public void setClndescription4e(String clndescription4e) {
        this.clndescription4e = clndescription4e;
    }

    public String getClndescription4e() {
        return clndescription4e;
    }
    public void setClnCveUsoCfdi4e(String clnCveUsoCfdi4e) {
        this.clnCveUsoCfdi4e = clnCveUsoCfdi4e;
    }

    public String getClnCveUsoCfdi4e() {
        return clnCveUsoCfdi4e;
    }
    public void setFechaBday(String fechaBday) {
        this.fechaBday = fechaBday;
    }
    
    public String getFechaBday() {
        return fechaBday;
    }
}

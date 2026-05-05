package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class AdmonCuentasForm extends FormBase {
    private static Log log = LogFactory.getLog(AdmonCuentasForm.class);

    private String accId;
    private String clnId;
    private String metId;
    private String tipoCuenta;
    private String claseCuenta;
    private String tipoCliente;
    private String lotId;
    private String localizacion;
    private String userId;
    private String estatus;
    private String tarifa;
    private String giro;
    private String nombre;
    private String apPaterno;
    private String apMaterno;
    private String rfc;
    private String curp;
    private String subsistema;
    private String sector;
    private String manzana;
    private String lote;
    private String fraccion;
    private String ctohdr;
    private String calle;
    private String numero;
    private String numCatastral;
    private String colonia;
    private String rteind;
    private String diametroToma4e;
    private String accId4e;
    private String tipoCuenta4e;
    private String userId4e;
    private String fechaGracia4e;
    private String fechaGraciaFinal4e;
    private String claseCuenta4e;
    private String tarifa4e;
    private String bandTarifa;
    private String giro4e;
    private String meterId4e;
    private String marca4e;
    private String marcaId4e;
    private String accIdGrouped;
    private String direccionEntrega;
    private String direccionEntrega4e;
    private String llamaLupaMedidor;
    private String llamaLupaCuentaEntrega;
    private String tieneMedidor;
    private String ultimoPeriodo;
    private String fechaRetMed;
    private String fechaRetMed4e;



    /*private String cambiarCliente;
	private String cambiarLote;
	private String cambiarAccIdGrouped;
	private String cambiarTipoCuenta;*/
    private String cambiarFechaGracia;
    //private String cambiarNomina;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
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

    public void setClnId(String clnId) {
        this.clnId = clnId;
    }

    public String getClnId() {
        return clnId;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setAccIdGrouped(String accIdGrouped) {
        this.accIdGrouped = accIdGrouped;
    }

    public String getAccIdGrouped() {
        return accIdGrouped;
    }

    public void setLotId(String lotId) {
        this.lotId = lotId;
    }

    public String getLotId() {
        return lotId;
    }

    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }

    public String getLocalizacion() {
        return localizacion;
    }

    /*public void setCambiarCliente(String cambiarCliente) {
		this.cambiarCliente = cambiarCliente;
	}

	public String getCambiarCliente() {
		return cambiarCliente;
	}

	public void setCambiarLote(String cambiarLote) {
		this.cambiarLote = cambiarLote;
	}

	public String getCambiarLote() {
		return cambiarLote;
	}

	public void setCambiarAccIdGrouped(String cambiarAccIdGrouped) {
		this.cambiarAccIdGrouped = cambiarAccIdGrouped;
	}

	public String getCambiarAccIdGrouped() {
		return cambiarAccIdGrouped;
	}

	public void setCambiarTipoCuenta(String cambiarTipoCuenta) {
		this.cambiarTipoCuenta = cambiarTipoCuenta;
	}

	public String getCambiarTipoCuenta() {
		return cambiarTipoCuenta;
	}*/

    public void setCambiarFechaGracia(String cambiarFechaGracia) {
        this.cambiarFechaGracia = cambiarFechaGracia;
    }

    public String getCambiarFechaGracia() {
        return cambiarFechaGracia;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    /*public void setCambiarNomina(String cambiarNomina) {
		this.cambiarNomina = cambiarNomina;
	}

	public String getCambiarNomina() {
		return cambiarNomina;
	}*/

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setClaseCuenta(String claseCuenta) {
        this.claseCuenta = claseCuenta;
    }

    public String getClaseCuenta() {
        return claseCuenta;
    }

    public void setGiro(String giro) {
        this.giro = giro;
    }

    public String getGiro() {
        return giro;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setMetId(String metId) {
        this.metId = metId;
    }

    public String getMetId() {
        return metId;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setApPaterno(String apPaterno) {
        this.apPaterno = apPaterno;
    }

    public String getApPaterno() {
        return apPaterno;
    }

    public void setApMaterno(String apMaterno) {
        this.apMaterno = apMaterno;
    }

    public String getApMaterno() {
        return apMaterno;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getRfc() {
        return rfc;
    }

    public void setCurp(String curp) {
        this.curp = curp;
    }

    public String getCurp() {
        return curp;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public String getTipoCliente() {
        return tipoCliente;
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

    public void setCtohdr(String ctohdr) {
        this.ctohdr = ctohdr;
    }

    public String getCtohdr() {
        return ctohdr;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCalle() {
        return calle;
    }


    public void setNumCatastral(String numCatastral) {
        this.numCatastral = numCatastral;
    }

    public String getNumCatastral() {
        return numCatastral;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getColonia() {
        return colonia;
    }

    public void setTipoCuenta4e(String tipoCuenta4e) {
        this.tipoCuenta4e = tipoCuenta4e;
    }

    public String getTipoCuenta4e() {
        return tipoCuenta4e;
    }

    public void setUserId4e(String userId4e) {
        this.userId4e = userId4e;
    }

    public String getUserId4e() {
        return userId4e;
    }

    public void setFechaGracia4e(String fechaGracia4e) {
        this.fechaGracia4e = fechaGracia4e;
    }

    public String getFechaGracia4e() {
        return fechaGracia4e;
    }

    public void setClaseCuenta4e(String claseCuenta4e) {
        this.claseCuenta4e = claseCuenta4e;
    }

    public String getClaseCuenta4e() {
        return claseCuenta4e;
    }

    public void setTarifa4e(String tarifa4e) {
        this.tarifa4e = tarifa4e;
    }

    public String getTarifa4e() {
        return tarifa4e;
    }

    public void setGiro4e(String giro4e) {
        this.giro4e = giro4e;
    }

    public String getGiro4e() {
        return giro4e;
    }


    public void setMarca4e(String marca4e) {
        this.marca4e = marca4e;
    }

    public String getMarca4e() {
        return marca4e;
    }

    public void setRteind(String rteind) {
        this.rteind = rteind;
    }

    public String getRteind() {
        return rteind;
    }

    public void setMarcaId4e(String marcaId4e) {
        this.marcaId4e = marcaId4e;
    }

    public String getMarcaId4e() {
        return marcaId4e;
    }

    public void setAccId4e(String accId4e) {
        this.accId4e = accId4e;
    }

    public String getAccId4e() {
        return accId4e;
    }

    public void setDireccionEntrega4e(String direccionEntrega4e) {
        this.direccionEntrega4e = direccionEntrega4e;
    }

    public String getDireccionEntrega4e() {
        return direccionEntrega4e;
    }

    public void setMeterId4e(String meterId4e) {
        this.meterId4e = meterId4e;
    }

    public String getMeterId4e() {
        return meterId4e;
    }

    public void setLlamaLupaMedidor(String llamaLupaMedidor) {
        this.llamaLupaMedidor = llamaLupaMedidor;
    }

    public String getLlamaLupaMedidor() {
        return llamaLupaMedidor;
    }

    public void setLlamaLupaCuentaEntrega(String llamaLupaCuentaEntrega) {
        this.llamaLupaCuentaEntrega = llamaLupaCuentaEntrega;
    }

    public String getLlamaLupaCuentaEntrega() {
        return llamaLupaCuentaEntrega;
    }

    public void setFechaGraciaFinal4e(String fechaGraciaFinal4e) {
        this.fechaGraciaFinal4e = fechaGraciaFinal4e;
    }

    public String getFechaGraciaFinal4e() {
        return fechaGraciaFinal4e;
    }

    public void setBandTarifa(String bandTarifa) {
        this.bandTarifa = bandTarifa;
    }

    public String getBandTarifa() {
        return bandTarifa;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }

    public void setDiametroToma4e(String diametroToma4e) {
        this.diametroToma4e = diametroToma4e;
    }

    public String getDiametroToma4e() {
        return diametroToma4e;
    }
    
    public void setTieneMedidor(String tieneMedidor) {
        this.tieneMedidor = tieneMedidor;
    }

    public String getTieneMedidor() {
        return tieneMedidor;
    }
    
    public void setUltimoPeriodo(String ultimoPeriodo) {
        this.ultimoPeriodo = ultimoPeriodo;
    }

    public String getUltimoPeriodo() {
        return ultimoPeriodo;
    }
    
    public void setFechaRetMet(String retmed) {
        this.fechaRetMed = retmed;
    }

    public String getFechaRetMet() {
        return fechaRetMed;
    }
    public void setFechaRetMet4e(String retmed) {
        this.fechaRetMed = retmed;
    }

    public String getFechaRetMet4e() {
        return fechaRetMed;
    }
}

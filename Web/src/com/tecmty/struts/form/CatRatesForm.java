package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class CatRatesForm extends FormBase {
    private String juridicMonths;
    private String billingTypeI;
    private String billingTypeId;
    private String auxiliar;
    private String id;
    private String descripcion;
    private String status;
    private String monthsJuridico;
    private String porcentajeRecargos;
    private String ivaPorcentajeRecargos;
    private String tarifaAplicableCuenta;
    private String checkTarifaAplicableCuenta;
    private String rteCorrFact;
    private String id4e;
    private String descripcion4e;
    private String status4e;
    private String monthsJuridico4e;
    private String porcentajeRecargos4e;
    private String ivaPorcentajeRecargos4e;
    private String tarifaAplicableCuenta4e;
    private String checkTarifaAplicableCuenta4e;
    private String rteCorrFact4e;
    private String rteCorrFactCheck;

    /**Reset all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     */
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        descripcion4e = null;
        status4e = null;
        billingTypeI = null;
        billingTypeId = null;
        juridicMonths = null;
        monthsJuridico4e = null;
        porcentajeRecargos4e = null;
        ivaPorcentajeRecargos4e = null;
        tarifaAplicableCuenta4e = null;
        checkTarifaAplicableCuenta4e = null;
        rteCorrFact4e = null;
        rteCorrFactCheck = null;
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

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
    
    public void setAuxiliar(String auxiliar) {
        this.auxiliar = auxiliar;
    }

    public String getAuxiliar() {
        return auxiliar;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setId4e(String id4e) {
        this.id4e = id4e;
    }

    public String getId4e() {
        return id4e;
    }

    public void setDescripcion4e(String descripcion4e) {
        this.descripcion4e = descripcion4e;
    }

    public String getDescripcion4e() {
        return descripcion4e;
    }

    public void setStatus4e(String status4e) {
        this.status4e = status4e;
    }
    public String getStatus4e() {
        return status4e;
    } 
  

    public void setBillingTypeI(String billingTypeI) {
        this.billingTypeI = billingTypeI;
    }
    public String getBillingTypeI() {
        return billingTypeI;
    }
    
    public void setBillingTypeId(String billingTypeId) {
        this.billingTypeId = billingTypeId;
    }
    public String getBillingTypeId() {
        return billingTypeId;
    }    
    

    public void setMonthsJuridico(String monthsJuridico) {
        this.monthsJuridico = monthsJuridico;
    }

    public String getMonthsJuridico() {
        return monthsJuridico;
    }

    public void setPorcentajeRecargos(String porcentajeRecargos) {
        this.porcentajeRecargos = porcentajeRecargos;
    }

    public String getPorcentajeRecargos() {
        return porcentajeRecargos;
    }

    public void setIvaPorcentajeRecargos(String ivaPorcentajeRecargos) {
        this.ivaPorcentajeRecargos = ivaPorcentajeRecargos;
    }

    public String getIvaPorcentajeRecargos() {
        return ivaPorcentajeRecargos;
    }

    public void setTarifaAplicableCuenta(String tarifaAplicableCuenta) {
        this.tarifaAplicableCuenta = tarifaAplicableCuenta;
    }

    public String getTarifaAplicableCuenta() {
        return tarifaAplicableCuenta;
    }

    public void setMonthsJuridico4e(String monthsJuridico4e) {
        this.monthsJuridico4e = monthsJuridico4e;
    }

    public String getMonthsJuridico4e() {
        return monthsJuridico4e;
    }

    public void setPorcentajeRecargos4e(String porcentajeRecargos4e) {
        this.porcentajeRecargos4e = porcentajeRecargos4e;
    }

    public String getPorcentajeRecargos4e() {
        return porcentajeRecargos4e;
    }

    public void setIvaPorcentajeRecargos4e(String ivaPorcentajeRecargos4e) {
        this.ivaPorcentajeRecargos4e = ivaPorcentajeRecargos4e;
    }

    public String getIvaPorcentajeRecargos4e() {
        return ivaPorcentajeRecargos4e;
    }

    public void setTarifaAplicableCuenta4e(String tarifaAplicableCuenta4e) {
        this.tarifaAplicableCuenta4e = tarifaAplicableCuenta4e;
    }

    public String getTarifaAplicableCuenta4e() {
        return tarifaAplicableCuenta4e;
    }

    public void setCheckTarifaAplicableCuenta(String checkTarifaAplicableCuenta) {
        this.checkTarifaAplicableCuenta = checkTarifaAplicableCuenta;
    }

    public String getCheckTarifaAplicableCuenta() {
        return checkTarifaAplicableCuenta;
    }

    public void setCheckTarifaAplicableCuenta4e(String checkTarifaAplicableCuenta4e) {
        this.checkTarifaAplicableCuenta4e = checkTarifaAplicableCuenta4e;
    }

    public String getCheckTarifaAplicableCuenta4e() {
        return checkTarifaAplicableCuenta4e;
    }

    public void setRteCorrFact(String rteCorrFact) {
        this.rteCorrFact = rteCorrFact;
    }

    public String getRteCorrFact() {
        return rteCorrFact;
    }

    public void setRteCorrFact4e(String rteCorrFact4e) {
        this.rteCorrFact4e = rteCorrFact4e;
    }

    public String getRteCorrFact4e() {
        return rteCorrFact4e;
    }

    public void setRteCorrFactCheck(String rteCorrFactCheck) {
        this.rteCorrFactCheck = rteCorrFactCheck;
    }

    public String getRteCorrFactCheck() {
        return rteCorrFactCheck;
    }
    
    public void setRteJuridicMonths(String monthsJuridico) {
        this.monthsJuridico = monthsJuridico;
    }

    public String getRteJuridicMonths() {
        return monthsJuridico;
    }
 
}

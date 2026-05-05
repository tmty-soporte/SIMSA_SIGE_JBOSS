package com.tecmty.struts.form;

import com.tecmty.db.bean.PaysVO;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CobrosForm extends FormBase {
    private static Log log = LogFactory.getLog(CobrosForm.class);

    private String payingAccount;
    private String payTypeId;
    private String operationNumber;
    private String payId;
    private String accId;
    private String userId;
    private String paylocId;
    private String payDate;
    private int primeraEntrada;
    private String currentDate;
    private String payAmount;
    private String payAmountApplied;
    private String accId4suma;
    private String bankIdTarjeta;
    private String bankIdCheque;
    private String clnId;
    private String montoTotal;
    private String payMasterId;

    private String montoInicial;
    private String folId;
    private String tipoCobro;
    private String tipoId;
    private String radioCobro;
    //private String cobroLimpieza;
    //private String limpieza1;
    //private String limpieza2;
    private String minimoPagar;
    private String totalPagar;
    private String totalPagar2;
    private String totalTicket;
    private String pagoParcial;
    private String periodoPago;
    private String focusPago;
    private String imprimiendoTicket;

    private String efectivo;
    private String tarjeta;
    private String voucher;
    private String cheque;
    private String ccheques;
    private String abono;
    private String amount;

    private String montoEfectivo;
    private String montoTarjeta;
    private String montoCheque;

    private String tipoCobroPM;
    private List sumaCuentas;
    private String sumaReset;
    private String sumaTOTAL;

    private String inspeccion;
    private String aplazoVencido;
    private String fecha;

    private String storeId;
    private String payingAccountOption;
    
    private String token; 

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        log.debug("Limpieza de Forma");
        tipoId = null;
        accId4suma = tipoId;
        montoInicial = null;
        efectivo = null;
        tarjeta = null;
        voucher = null;
        cheque = null;
        ccheques = null;
        abono = null;
        amount = null;
        minimoPagar = null;
        pagoParcial = null;
        folId = tipoId;
        inspeccion = null;
        setAxn(null);
        payMasterId = null;
        sumaTOTAL = null;
        tipoCobroPM = null;
        storeId = null;
        payTypeId = null;
        operationNumber = null;
        payingAccount = null;
        currentDate = null;
        token = null;
    }

    public void setPayId(String payId) {
        this.payId = payId;
    }

    public String getPayId() {
        return payId;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setPaylocId(String paylocId) {
        this.paylocId = paylocId;
    }

    public String getPaylocId() {
        return paylocId;
    }

    public void setPayDate(String payDate) {
        this.payDate = payDate;
    }

    public String getPayDate() {
        return payDate;
    }

    public void setPayAmount(String payAmount) {
        this.payAmount = payAmount;
    }

    public String getPayAmount() {
        return payAmount;
    }

    public void setPayAmountApplied(String payAmountApplied) {
        this.payAmountApplied = payAmountApplied;
    }

    public String getPayAmountApplied() {
        return payAmountApplied;
    }

    public void setAccId4suma(String accId4suma) {
        this.accId4suma = accId4suma;
    }

    public String getAccId4suma() {
        return accId4suma;
    }

    public void setMontoInicial(String montoInicial) {
        this.montoInicial = montoInicial;
    }

    public String getMontoInicial() {
        return montoInicial;
    }

    public void setFolId(String folId) {
        this.folId = folId;
    }

    public String getFolId() {
        return folId;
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

    public void setTotalPagar(String totalPagar) {
        this.totalPagar = totalPagar;
    }

    public String getTotalPagar() {
        return totalPagar;
    }

    public void setEfectivo(String efectivo) {
        this.efectivo = efectivo;
    }

    public String getEfectivo() {
        return efectivo;
    }

    public void setCcheques(String ccheques) {
        this.ccheques = ccheques;
    }

    public String getCcheques() {
        return ccheques;
    }

    public void setAbono(String abono) {
        this.abono = abono;
    }

    public String getAbono() {
        return abono;
    }

    public void setTarjeta(String tarjeta) {
        this.tarjeta = tarjeta;
    }

    public String getTarjeta() {
        return tarjeta;
    }

    public void setCheque(String cheque) {
        this.cheque = cheque;
    }

    public String getCheque() {
        return cheque;
    }

    public void setVoucher(String voucher) {
        this.voucher = voucher;
    }

    public String getVoucher() {
        return voucher;
    }

    public void setTotalPagar2(String totalPagar2) {
        this.totalPagar2 = totalPagar2;
    }

    public String getTotalPagar2() {
        return totalPagar2;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getAmount() {
        return amount;
    }

    public void setPeriodoPago(String periodoPago) {
        this.periodoPago = periodoPago;
    }

    public String getPeriodoPago() {
        return periodoPago;
    }
    /*
    public void setCobroLimpieza(String cobroLimpieza) {
        this.cobroLimpieza = cobroLimpieza;
    }

    public String getCobroLimpieza() {
        return cobroLimpieza;
    }

    public void setLimpieza1(String limpieza1) {
        this.limpieza1 = limpieza1;
    }

    public String getLimpieza1() {
        return limpieza1;
    }

    public void setLimpieza2(String limpieza2) {
        this.limpieza2 = limpieza2;
    }

    public String getLimpieza2() {
        return limpieza2;
    }
    */
    public void setMontoEfectivo(String montoEfectivo) {
        this.montoEfectivo = montoEfectivo;
    }

    public String getMontoEfectivo() {
        return montoEfectivo;
    }

    public void setMontoTarjeta(String montoTarjeta) {
        this.montoTarjeta = montoTarjeta;
    }

    public String getMontoTarjeta() {
        return montoTarjeta;
    }

    public void setMontoCheque(String montoCheque) {
        this.montoCheque = montoCheque;
    }

    public String getMontoCheque() {
        return montoCheque;
    }

    public void setBankIdTarjeta(String bankIdTarjeta) {
        this.bankIdTarjeta = bankIdTarjeta;
    }

    public String getBankIdTarjeta() {
        return bankIdTarjeta;
    }

    public void setBankIdCheque(String bankIdCheque) {
        this.bankIdCheque = bankIdCheque;
    }

    public String getBankIdCheque() {
        return bankIdCheque;
    }

    public void setSumaCuentas(List sumaCuentas) {
        this.sumaCuentas = sumaCuentas;
    }

    /**
     * Limpia la Lista
     */
    public void setSumaCuentasReset() {
        if (this.sumaCuentas != null)
            this.sumaCuentas.clear();
    }

    public void quitAccSumaCuentas(long cuenta) {
        for (int i = 0; i < sumaCuentas.size(); i++) {
            PaysVO voTmp = (PaysVO)sumaCuentas.get(i);
            if (voTmp.getAccId() == cuenta) {
                sumaCuentas.remove(i);
                break;
            }
        }
    }

    public List getSumaCuentas() {
        return sumaCuentas;
    }

    public void setSumaReset(String sumaReset) {
        this.sumaReset = sumaReset;
    }

    public String getSumaReset() {
        return sumaReset;
    }

    public void setFocusPago(String focusPago) {
        this.focusPago = focusPago;
    }

    public String getFocusPago() {
        return focusPago;
    }

    public void setMinimoPagar(String minimoPagar) {
        this.minimoPagar = minimoPagar;
    }

    public String getMinimoPagar() {
        return minimoPagar;
    }

    public void setPagoParcial(String pagoParcial) {
        this.pagoParcial = pagoParcial;
    }

    public String getPagoParcial() {
        return pagoParcial;
    }

    public void setInspeccion(String inspeccion) {
        this.inspeccion = inspeccion;
    }

    public String getInspeccion() {
        return inspeccion;
    }

    public void setClnId(String clnId) {
        this.clnId = clnId;
    }

    public String getClnId() {
        return clnId;
    }

    public void setMontoTotal(String montoTotal) {
        this.montoTotal = montoTotal;
    }

    public String getMontoTotal() {
        return montoTotal;
    }

    public void setPayMasterId(String payMasterId) {
        this.payMasterId = payMasterId;
    }

    public String getPayMasterId() {
        return payMasterId;
    }

    public void setSumaTOTAL(String sumaTOTAL) {
        this.sumaTOTAL = sumaTOTAL;
    }

    public String getSumaTOTAL() {
        return sumaTOTAL;
    }

    public void setTotalTicket(String totalTicket) {
        this.totalTicket = totalTicket;
    }

    public String getTotalTicket() {
        return totalTicket;
    }

    public void setImprimiendoTicket(String imprimiendoTicket) {
        this.imprimiendoTicket = imprimiendoTicket;
    }

    public String getImprimiendoTicket() {
        return imprimiendoTicket;
    }

    public void setTipoCobroPM(String tipoCobroPM) {
        this.tipoCobroPM = tipoCobroPM;
    }

    public String getTipoCobroPM() {
        return tipoCobroPM;
    }

    public void setAplazoVencido(String aplazoVencido) {
        this.aplazoVencido = aplazoVencido;
    }

    public String getAplazoVencido() {
        return aplazoVencido;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

    public String getStoreId() {
        return storeId;
    }
    public void setpayTypeId(String payTypeId) {
        this.payTypeId = payTypeId;
    }

    public String getPayTypeId() {
        return payTypeId;
    }
    

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getFecha() {
        return fecha;
    }
    public void setOperationNumber(String operationNumber) {
        this.operationNumber = operationNumber;
    }
    public String getOperationNumber() {
        return operationNumber;
    }
    public void setPayingAccount(String payingAccount) {
        this.payingAccount = payingAccount;
    }
    public String getPayingAccount() {
        return payingAccount;
    }

    public void setPayingAccountOption(String payingAccountOption) {
        this.payingAccountOption = payingAccountOption;
    }

    public String getPayingAccountOption() {
        return payingAccountOption;
    }

    public void setCurrentDate(String currentDate) {
        this.currentDate = currentDate;
    }

    public String getCurrentDate() {
        return currentDate;
    }
     public int getPrimeraEntrada() {
        return primeraEntrada;
    }

    public void setPrimeraEntrada(int primeraEntrada) {
        this.primeraEntrada = primeraEntrada;
    }
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}

package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatMovimientoForm extends FormBase {
    private static Log log = LogFactory.getLog(CatMovimientoForm.class);

    private String movId;
    private String movDescription;
    private String movStatus;
    private String movId4e;
    private String movDescription4e;
    private String movStatus4e;
    private String fechaInicial;
    private String fechaFinal;
    private String conId;
    private String total;
    private String pagado;
    private String pagparcialmente;
    private String saldopendiente;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        movId4e = null;
        movDescription4e = null;
        movStatus4e = null;
        fechaInicial = null;
        fechaFinal = null;
        setAxn(null);
    }

    public void setMovId(String movId) {
        this.movId = movId;
    }

    public String getMovId() {
        return movId;
    }

    public void setMovDescription(String movDescription) {
        this.movDescription = movDescription;
    }

    public String getMovDescription() {
        return movDescription;
    }

    public void setMovStatus(String movStatus) {
        this.movStatus = movStatus;
    }

    public String getMovStatus() {
        return movStatus;
    }

    public void setMovId4e(String movId4e) {
        this.movId4e = movId4e;
    }

    public String getMovId4e() {
        return movId4e;
    }

    public void setMovDescription4e(String movDescription4e) {
        this.movDescription4e = movDescription4e;
    }

    public String getMovDescription4e() {
        return movDescription4e;
    }

    public void setMovStatus4e(String movStatus4e) {
        this.movStatus4e = movStatus4e;
    }

    public String getMovStatus4e() {
        return movStatus4e;
    }


    public void setFechaInicial(String fechaInicial) {
        this.fechaInicial = fechaInicial;
    }

    public String getFechaInicial() {
        return fechaInicial;
    }


    public void setFechaFinal(String fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getFechaFinal() {
        return fechaFinal;
    }

    public void setConId(String conId) {
        this.conId = conId;
    }

    public String getConId() {
        return conId;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getTotal() {
        return total;
    }

    public void setPagado(String pagado) {
        this.pagado = pagado;
    }

    public String getPagado() {
        return pagado;
    }

    public void setPagparcialmente(String pagparcialmente) {
        this.pagparcialmente = pagparcialmente;
    }

    public String getPagparcialmente() {
        return pagparcialmente;
    }

    public void setSaldopendiente(String saldopendiente) {
        this.saldopendiente = saldopendiente;
    }

    public String getSaldopendiente() {
        return saldopendiente;
    }
}

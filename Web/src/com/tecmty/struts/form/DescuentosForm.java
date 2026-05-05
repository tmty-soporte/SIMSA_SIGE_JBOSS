package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class DescuentosForm extends FormBase {
    private static Log log = LogFactory.getLog(DescuentosForm.class);

    private String cuenta;
    private String tipoId;
    private String accId;
    private String folId;
    private String hdiscComments;
    private String totalAmount;
    private String totalPercent;
    private String whitLag;
    private String amountDiscount;
    private String percentDiscount;
    private String pdiscDescription;
    private String jdiscDescription;
    private String radioDescuento;
    private String tipoDescuento;
    private String isTotalDiscount;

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
        hdiscComments = null;
        totalAmount = null;
        totalPercent = null;
        pdiscDescription = null;
        jdiscDescription = null;
        amountDiscount = null;
        percentDiscount = null;
        isTotalDiscount = null;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setACC_ID(String aCC_ID) {
        this.accId = aCC_ID;
    }

    public String getACC_ID() {
        return accId;
    }

    public void setHdiscComments(String hdiscComments) {
        this.hdiscComments = hdiscComments;
    }

    public String getHdiscComments() {
        return hdiscComments;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalPercent(String totalPercent) {
        this.totalPercent = totalPercent;
    }

    public String getTotalPercent() {
        return totalPercent;
    }

    public void setPdiscDescription(String pdiscDescription) {
        this.pdiscDescription = pdiscDescription;
    }

    public String getPdiscDescription() {
        return pdiscDescription;
    }

    public void setJdiscDescription(String jdiscDescription) {
        this.jdiscDescription = jdiscDescription;
    }

    public String getJdiscDescription() {
        return jdiscDescription;
    }

    public void setAmountDiscount(String amountDiscount) {
        this.amountDiscount = amountDiscount;
    }

    public String getAmountDiscount() {
        return amountDiscount;
    }

    public void setPercentDiscount(String percentDiscount) {
        this.percentDiscount = percentDiscount;
    }

    public String getPercentDiscount() {
        return percentDiscount;
    }

    public void setWhitLag(String whitLag) {
        this.whitLag = whitLag;
    }

    public String getWhitLag() {
        return whitLag;
    }

    public void setFolId(String folId) {
        this.folId = folId;
    }

    public String getFolId() {
        return folId;
    }

    public void setTipoId(String tipoId) {
        this.tipoId = tipoId;
    }

    public String getTipoId() {
        return tipoId;
    }

    public void setRadioDescuento(String radioDescuento) {
        this.radioDescuento = radioDescuento;
    }

    public String getRadioDescuento() {
        return radioDescuento;
    }

    public void setTipoDescuento(String tipoDescuento) {
        this.tipoDescuento = tipoDescuento;
    }

    public String getTipoDescuento() {
        return tipoDescuento;
    }

    public void setIsTotalDiscount(String isTotalDiscount) {
        this.isTotalDiscount = isTotalDiscount;
    }

    public String getIsTotalDiscount() {
        return isTotalDiscount;
    }
}

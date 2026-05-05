package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class LecturesSummaryForm extends FormBase {


    public LecturesSummaryForm() {
    }


    private String subId;
    private String secId;
    private String comercialCal;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        subId = null;
        secId = null;
        comercialCal = null;
        setAxn(null);
    }

    public void setSubId(String subId) {
        this.subId = subId;
    }

    public String getSubId() {
        return subId;
    }

    public void setSecId(String secId) {
        this.secId = secId;
    }

    public String getSecId() {
        return secId;
    }

    public void setComercialCal(String comercialCal) {
        this.comercialCal = comercialCal;
    }

    public String getComercialCal() {
        return comercialCal;
    }
}

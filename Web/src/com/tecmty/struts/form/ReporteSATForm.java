package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;

public class ReporteSATForm extends FormBase{
    //private String periodo;
    private String mes;
    private String mesDesc;
    private String ano;
    //private String period;
    private String nameH;
    private String anosH;
    private String mesesH;
    
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
    }
    
  

    

    public void setMes(String mes) {
        this.mes = mes;
    }

    public String getMes() {
        return mes;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public String getAno() {
        return ano;
    }

    public void setMesDesc(String mesDesc) {
        this.mesDesc = mesDesc;
    }

    public String getMesDesc() {
        return mesDesc;
    }

    public void setNameH(String nameH) {
        this.nameH = nameH;
    }

    public String getNameH() {
        return nameH;
    }

    public void setAnosH(String anosH) {
        this.anosH = anosH;
    }

    public String getAnosH() {
        return anosH;
    }

    public void setMesesH(String mesesH) {
        this.mesesH = mesesH;
    }

    public String getMesesH() {
        return mesesH;
    }
}

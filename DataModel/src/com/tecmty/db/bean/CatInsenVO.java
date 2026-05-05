package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatInsenVO extends CatInsenDO {
    private static final String CLN_NAME = "CLN_NAME";
    private static final String CLN_LNAME_1 = "CLN_LNAME_1";
    private static final String CLN_LNAME_2 = "CLN_LNAME_2";
    private static final String CLN_FISCAL_ADDR = "CLN_FISCAL_ADDR";
    private static final String CLIENTE_NAME = "CLIENTE_NAME";


    private static final String[] fields = 
    { CLN_NAME, CLN_LNAME_1, CLN_LNAME_2, CLN_FISCAL_ADDR, CLIENTE_NAME };

    private String buscaActualizado;


    public CatInsenVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatInsenVO());
    }

    public String getClnName() {
        return (String)get(CLN_NAME);
    }

    public void setClnName(String clnName) {
        put(CLN_NAME, clnName);
    }

    public String getClnLname() {
        return (String)get(CLN_LNAME_1);
    }

    public void setClnLname(String clnLname) {
        put(CLN_LNAME_1, clnLname);
    }

    public String getClnLname2() {
        return (String)get(CLN_LNAME_2);
    }

    public void setClnLname2(String clnLname2) {
        put(CLN_LNAME_2, clnLname2);
    }

    public String getClnFiscalAddr() {
        return (String)get(CLN_FISCAL_ADDR);
    }

    public void setClnFiscalAddr(String clnFiscalAddr) {
        put(CLN_FISCAL_ADDR, clnFiscalAddr);
    }

    public String getBuscaActualizado() {
        return buscaActualizado;
    }

    public void setBuscaActualizado(String buscaActualizado) {
        this.buscaActualizado = buscaActualizado;
    }

    public String getInseVerificationDateString() {
        Date d = getInseVerificationDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getInseInscriptionDateString() {
        Date d = getInseInscriptionDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getInseExpireDateString() {
        Date d = getInseExpireDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getClienteName() {
        return (String)get(CLIENTE_NAME);
    }

    public void setClienteName(String clienteName) {
        put(CLIENTE_NAME, clienteName);
    }
}

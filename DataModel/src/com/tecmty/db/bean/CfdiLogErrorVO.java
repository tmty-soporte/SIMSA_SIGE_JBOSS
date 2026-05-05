package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class CfdiLogErrorVO extends CfdiLogErrorDO {
    public CfdiLogErrorVO() {
    }
    
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String ACC_FOL = "ACC_FOL";

    private static final String[] fields = { SUB_ID, SEC_ID, ACC_FOL};


    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CfdiLogErrorVO());
    }

    public void setSubId(String subId) {
        put(SUB_ID, subId);
    }

    public String getSubId() {
        return (String)get(SUB_ID);
    }

    public void setSecId(String secId) {
        put(SEC_ID, secId);
    }

    public String getSecId() {
        return (String)get(SEC_ID);
    
     }
     
    public String getErrorDateString() {
        Date d = getErrorDate();
        return d == null ? Constants.CAD_VACIO : Constants.REPORTS_FORMAT.format(d);
     
    }
    
    public void setAccFol(String accFol) {
        put(ACC_FOL, accFol);
    }

    public String getAccFol() {
        return (String)get(ACC_FOL);
    }
}

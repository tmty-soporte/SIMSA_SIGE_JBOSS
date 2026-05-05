package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatSectorxResidentialZoneVO extends SubSecDO {
    private static final String EDO = "EDO";
    private static final String SUB_NAME = "SUB_NAME";
    private static final String SEC_NAME = "SEC_NAME";
    private static final String[] fields = { EDO,SUB_NAME,SEC_NAME };

    public CatSectorxResidentialZoneVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatSectorxResidentialZoneVO());
    }

    public long getEdo() {
        Double dTmp = (Double)get(EDO);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }


    public void setEdo(long edo) {
        put(EDO, new Double(edo));
    }
    
    public void setSubName(String subName) {
        put(SUB_NAME, subName);
    }

    public String getSubName() {
        return (String)get(SUB_NAME);
    }
    
    public void setSecName(String secName) {
        put(SEC_NAME, secName);
    }

    public String getSecName() {
        return (String)get(SEC_NAME);
    }

}

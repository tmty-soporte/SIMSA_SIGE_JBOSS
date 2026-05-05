package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatResidentialZoneVO extends CatResidentialZoneDO {


    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String RZN_TYPE_DESCRIPTION = "RZN_TYPE_DESCRIPTION";

    private static final String[] fields = 
    { SUB_ID, SEC_ID, RZN_TYPE_DESCRIPTION };

    public CatResidentialZoneVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatResidentialZoneVO());
    }


    public long getSubID() {
        Double dTmp = (Double)get(SUB_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSubID(long subId) {
        put(SUB_ID, new Double(subId));
    }


    public long getSecID() {
        Double dTmp = (Double)get(SEC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSecID(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public String getRznTypeDescription() {
        return (String)get(RZN_TYPE_DESCRIPTION);

    }

    public void setRznTypeDescription(String rznTypeDescription) {
        put(RZN_TYPE_DESCRIPTION, rznTypeDescription);
    }
}

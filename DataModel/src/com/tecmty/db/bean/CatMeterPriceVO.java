package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatMeterPriceVO extends CatMeterPriceDO {
    private static final String DMT_DESCRIPTION = "DMT_DESCRIPTION";
    private static final String MTYP_DESCRIPTION = "MTYP_DESCRIPTION";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";

    private static final String[] fields = 
    { DMT_DESCRIPTION, MTYP_DESCRIPTION, CON_DESCRIPTION };

    public CatMeterPriceVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatMeterPriceVO());
    }


    public void setDmtDescription(String dmtDescription) {
        put(DMT_DESCRIPTION, dmtDescription);
    }

    public String getDmtDescription() {
        return (String)get(DMT_DESCRIPTION);
    }

    public void setMtypDescription(String mtypDescription) {
        put(MTYP_DESCRIPTION, mtypDescription);
    }
    public String getMtypDescription() {
        return (String)get(MTYP_DESCRIPTION);
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }
}
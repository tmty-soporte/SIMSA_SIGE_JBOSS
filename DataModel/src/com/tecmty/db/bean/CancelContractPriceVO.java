package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CancelContractPriceVO extends CancelContractPriceDO {
    private static final String DMT_DESCRIPTION = "DMT_DESCRIPTION";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    

    private static final String[] fields = 
    {  DMT_DESCRIPTION, CON_DESCRIPTION};

    public CancelContractPriceVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CancelContractPriceVO());
    }

    public void setDmtDescription(String dmtDescription) {
        put(DMT_DESCRIPTION, dmtDescription);
    }

    public String getDmtDescription() {
        return (String)get(DMT_DESCRIPTION);
    }
    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }
   
}

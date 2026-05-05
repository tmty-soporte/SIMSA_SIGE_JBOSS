package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatSeriesFoliosVO extends CfdSeriesFoliosDO {

    private static final String INSYS_DESCRIPTION = "INSYS_DESCRIPTION";
    private static final String[] fields = { 
    INSYS_DESCRIPTION
    };

    public CatSeriesFoliosVO() {
        }
        
    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatSeriesFoliosVO());
    }
    public String getInsysDescription() {
        return (String)get(INSYS_DESCRIPTION);
    }

    public void setInsysDescription(String insysDescription) {
        put(INSYS_DESCRIPTION, insysDescription);
    }
}

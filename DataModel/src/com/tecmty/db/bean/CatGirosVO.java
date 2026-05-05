package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatGirosVO extends CatGirosDO {
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String RTE_IND = "RTE_IND";

    private static final String[] fields = { RTE_DESCRIPTION, RTE_IND };

    public CatGirosVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatGirosVO());
    }

    public void setRteInd(String val) {
        put(RTE_IND, val);
    }

    public String getRteInd() {
        return (String)get(RTE_IND);
    }

    public void setRteDescription(String val) {
        put(RTE_DESCRIPTION, val);
    }

    public String getRteDescription() {
        return (String)get(RTE_DESCRIPTION);
    }
}

package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class FunctionalitiesVO extends FunctionalitiesDO {
    private static final String SCR_NAME = "SCR_NAME";

    private static final String[] fields = { SCR_NAME };

    public FunctionalitiesVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new FunctionalitiesVO());
    }

    public void setScrName(String scrName) {
        put(SCR_NAME, scrName);
    }

    public String getScrName() {
        return (String)get(SCR_NAME);
    }

}

package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatResultsVO extends CatResultsDO {
    private static final String MOD_NAME = "MOD_NAME";

    private static final String[] fields = { MOD_NAME };

    public CatResultsVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatResultsVO());
    }

    public void setModName(String modName) {
        put(MOD_NAME, modName);
    }

    public String getModName() {
        return (String)get(MOD_NAME);
    }

}

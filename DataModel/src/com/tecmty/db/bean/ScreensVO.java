package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class ScreensVO extends ScreensDO {
    private static final String MOD_NAME = "MOD_NAME";
    private static final String ROL_ID = "ROL_ID";

    private static final String[] fields = { MOD_NAME , ROL_ID};

    public ScreensVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ScreensVO());
    }

    public void setModName(String modName) {
        put(MOD_NAME, modName);
    }

    public String getModName() {
        return (String)get(MOD_NAME);
    }
    
    public long getRolId() {
        Double lTmp = (Double)get(ROL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setRolId(long rolId) {
        put(ROL_ID, new Double(rolId));
    }

}

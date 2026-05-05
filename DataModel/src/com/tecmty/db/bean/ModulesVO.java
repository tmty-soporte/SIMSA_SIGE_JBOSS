package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class ModulesVO extends ModulesDO {
    private static final String APP_NAME = "APP_NAME";
    private static final String ROL_ID = "ROL_ID";

    private static final String[] fields = { APP_NAME, ROL_ID };

    public ModulesVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ModulesVO());
    }

    public void setAppName(String appName) {
        put(APP_NAME, appName);
    }

    public String getAppName() {
        return (String)get(APP_NAME);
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

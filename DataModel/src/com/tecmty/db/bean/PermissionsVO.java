package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class PermissionsVO extends PermissionsDO {
    private static final String ROL_NAME = "ROL_NAME";
    private static final String TPER_NAME = "TPER_NAME";
    private static final String FUN_NAME = "FUN_NAME";
    private static final String TPER_DESCRIPTION = "TPER_DESCRIPTION";
    private static final String FUN_DESCRIPTION = "FUN_DESCRIPTION";
    private static final String CONT="CONT";
    
    private static final String[] fields = { ROL_NAME, TPER_NAME, FUN_NAME, TPER_DESCRIPTION, FUN_DESCRIPTION, CONT };

    public PermissionsVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PermissionsVO());
    }

    public String getRolName() {
        return (String)get(ROL_NAME);
    }

    public void setAppName(String rolName) {
        put(ROL_NAME, rolName);
    }

    public void setTperName(String tperName) {
        put(TPER_NAME, tperName);
    }

    public String getTperName() {
        return (String)get(TPER_NAME);
    }

    public void setFunName(String funName) {
        put(FUN_NAME, funName);
    }

    public String getFunName() {
        return (String)get(FUN_NAME);
    }
    
   
    public void setTperDescription(String tperDescription) {
        put(TPER_DESCRIPTION, tperDescription);
    }

    public String getTperDescription() {
        return (String)get(TPER_DESCRIPTION);
    }
    
    public void setFunDescription(String funDescription) {
        put(FUN_DESCRIPTION, funDescription);
    }

    public String getFunDescription() {
        return (String)get(FUN_DESCRIPTION);
    }
    
    public void setCont(long cont) {
        put(CONT, new Double(cont));
    }

    public long getCont() {
        Double lRet = (Double)get(CONT);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }

}

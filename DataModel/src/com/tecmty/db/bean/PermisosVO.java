package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class PermisosVO extends PermissionsDO {
    private static final String MOD_ID = "MOD_ID";
    private static final String SCR_ID = "SCR_ID";
    private static final String ROL_NAME = "ROL_NAME";
    private static final String MOD_NAME = "MOD_NAME";
    private static final String SCR_TITLE = "SCR_TITLE";
    private static final String TPER_DESCRIPTION = "TPER_DESCRIPTION";
    private static final String ROL_STATUS = "ROL_STATUS";
    
    private static final String[] fields = {MOD_ID,SCR_ID,ROL_NAME,MOD_NAME,SCR_TITLE,TPER_DESCRIPTION, ROL_STATUS};
   
    public PermisosVO() {
    }
    
    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PermisosVO());
    }
    
    public void setRolName(String rolName) {
        put(ROL_NAME, rolName);
    }
    
    public String getRolName() {
        return (String)get(ROL_NAME);
    }
    
    public void setTperDescription(String tperDescription) {
        put(TPER_DESCRIPTION, tperDescription);
    }

    public String getTperDescription() {
        return (String)get(TPER_DESCRIPTION);
    }
    
    public void setScrTitle(String scrTitle) {
        put(SCR_TITLE, scrTitle);
    }
    
    public String getScrTitle() {
        return (String)get(SCR_TITLE);
    }
    
    public void setModName(String modName) {
        put(MOD_NAME, modName);
    }
    
    public String getModName() {
        return (String)get(MOD_NAME);
    }
    
    public void setModId(long modId) {
        put(MOD_ID, new Double(modId));
    }

    public long getModId() {
        Double lRet = (Double)get(MOD_ID);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }
    
    public void setScrId(long scrId) {
        put(SCR_ID, new Double(scrId));
    }

    public long getScrId() {
        Double lRet = (Double)get(SCR_ID);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }
    
    
    
   
    
    public String getRolStatus() {
        return (String)get(ROL_STATUS);
    }
    
    public void setRolStatus(String rolStatus) {
        put(ROL_STATUS, rolStatus);
    }
}

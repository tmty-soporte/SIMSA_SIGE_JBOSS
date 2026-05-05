package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class UserXRolesVO extends UserXRolesDO {
    private static final String ROL="ROL";
    private static final String CONT="CONT";
    private static final String[] fields = 
    { ROL, CONT };
    
    public UserXRolesVO() {
    }
    
    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new UserXRolesVO());
    }
    
    public String getRol() {
        return (String)get(ROL);
    }

    public void setRol(String rol) {
        put(ROL, rol);
    }
    
    
    public void setCont(long cont) {
        put(CONT, new Double(cont));
    }

    public long getCont() {
        Double lRet = (Double)get(CONT);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }}

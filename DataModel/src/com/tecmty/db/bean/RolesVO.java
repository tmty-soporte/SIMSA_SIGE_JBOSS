package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class RolesVO extends RolesDO {
    private static final String CONT="CONT";
    private static final String[] fields = 
    { CONT };
    
    public RolesVO() {
    }
    
    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new RolesVO());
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

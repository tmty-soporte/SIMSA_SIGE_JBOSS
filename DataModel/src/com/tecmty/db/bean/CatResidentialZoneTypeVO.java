package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatResidentialZoneTypeVO extends CatResidentialZoneTypeDO {
    public static final String RZN_TYPE_DESCRIPTION = "RZN_TYPE_DESCRIPTION";
    
    private static final String[] fields={RZN_TYPE_DESCRIPTION};

    public CatResidentialZoneTypeVO() {
    }
    
    public List getFields (){
        List lTmp= super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }
    
    public static DataObject buildFromDO(HashMap hmOrg){
        return buildFromDO(hmOrg, new CatResidentialZoneTypeVO());
    }
   
   
    public void setRznDescription(String RznDescription) {
        put(RZN_TYPE_DESCRIPTION, RznDescription);
    }

    public String getRznDescription() {
        return (String)get(RZN_TYPE_DESCRIPTION);
    }
    
}

package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatComplaintTypeVO extends CatComplaintTypeDO {
    public static final String CT_DESCRIPTION = "CT_DESCRIPTION";
    
    private static final String[] fields={CT_DESCRIPTION};

    public CatComplaintTypeVO() {
    }
    
    public List getFields (){
        List lTmp= super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }
    
    public static DataObject buildFromDO(HashMap hmOrg){
        return buildFromDO(hmOrg, new CatComplaintTypeVO());
    }
   
   
    public void setCtDescription(String CtDescription) {
        put(CT_DESCRIPTION, CtDescription);
    }

    public String getCtDescription() {
        return (String)get(CT_DESCRIPTION);
    }
    
}

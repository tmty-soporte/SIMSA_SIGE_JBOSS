package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatComplaintType2VO extends CatComplaintType2DO {
    public static final String CT_DESCRIPTION = "CT_DESCRIPTION";
    public static final String CMPT_DESCRIPTION = "CMPT_DESCRIPTION";
    
    private static final String[] fields={CT_DESCRIPTION,CMPT_DESCRIPTION};

    public CatComplaintType2VO() {
    }
    
    public List getFields (){
        List lTmp= super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }
    
    public static DataObject buildFromDO(HashMap hmOrg){
        return buildFromDO(hmOrg, new CatComplaintType2VO());
    }
   
   
    public void setCtDescription(String CtDescription) {
        put(CT_DESCRIPTION, CtDescription);
    }

    public String getCtDescription() {
        return (String)get(CT_DESCRIPTION);
    }
    public void setCmptDescription(String CmptDescription) {
        put(CMPT_DESCRIPTION, CmptDescription);
    }

    public String getCmptDescription() {
        return (String)get(CMPT_DESCRIPTION);
    }
    
}

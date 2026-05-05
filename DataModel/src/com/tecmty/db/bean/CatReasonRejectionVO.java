package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatReasonRejectionVO extends CatReasonRejectionDO {
    public static final String RSNR_DESCRIPTION = "RSNR_DESCRIPTION";
    
    private static final String[] fields={RSNR_DESCRIPTION};

    public CatReasonRejectionVO() {
    }
    
    public List getFields (){
        List lTmp= super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }
    
    public static DataObject buildFromDO(HashMap hmOrg){
        return buildFromDO(hmOrg, new CatReasonRejectionVO());
    }
   
   
    public void setRsnrDescription(String RsnrDescription) {
        put(RSNR_DESCRIPTION, RsnrDescription);
    }

    public String getRsnrDescription() {
        return (String)get(RSNR_DESCRIPTION);
    }
    
}

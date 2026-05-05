package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatTipoCalleVO extends CatTipoCalleDO {
    private static final String STT_ID_DESCRIPTION = "STT_ID_DESCRIPTION";
    
     private static final String[] fields = 
    { STT_ID_DESCRIPTION  };

    public CatTipoCalleVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatTipoCalleVO());
    }

    public void setSttIdDescription(String sttIdDescription) {
        put(STT_ID_DESCRIPTION, sttIdDescription);
    }

    public String getSttIdDescription() {
        return (String)get(STT_ID_DESCRIPTION);
    }

   
}

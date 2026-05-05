package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatPleaDiscountsVO extends CatPleaDiscountsDO {
    public static final String PDISC_DESCRIPTION = "PDISC_DESCRIPTION";
    
    private static final String[] fields={PDISC_DESCRIPTION};

    public CatPleaDiscountsVO() {
    }
    
    public List getFields (){
        List lTmp= super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }
    
    public static DataObject buildFromDO(HashMap hmOrg){
        return buildFromDO(hmOrg, new CatPleaDiscountsVO());
    }
   
   
    public void setPdiscDescription(String PdiscDescription) {
        put(PDISC_DESCRIPTION, PdiscDescription);
    }

    public String getPdiscDescription() {
        return (String)get(PDISC_DESCRIPTION);
    }
    
}

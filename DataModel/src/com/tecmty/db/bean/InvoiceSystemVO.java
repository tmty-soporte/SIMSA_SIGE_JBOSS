package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class InvoiceSystemVO extends InvoiceSystemDO {
    
     private static final String[] fields = {};
  

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new InvoiceSystemVO());
    }
}

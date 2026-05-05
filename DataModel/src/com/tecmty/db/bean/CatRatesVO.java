package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CatRatesVO extends CatRatesDO {

    private static final String BILLING_TYPE_DESCRIPTION = "BILLING_TYPE_DESCRIPTION";
    private static final String POR_REC = "POR_REC"; 
    private static final String IVA_REC = "IVA_REC";     
    private static final String MES_MAX = "MES_MAX"; 
    
    private static final String[] fields = 
    { BILLING_TYPE_DESCRIPTION,POR_REC,IVA_REC,MES_MAX};
    
    public CatRatesVO() {}
    
    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatRatesVO());
    }
    
    
    
    public void setBillingTypeDescription(String billingTypeDescription) {
        put(BILLING_TYPE_DESCRIPTION, billingTypeDescription);
    }

    public String getBillingTypeDescription() {
        return (String)get(BILLING_TYPE_DESCRIPTION);
    }
 
    public void setPorRec(String porRec) {
        put(POR_REC, porRec);
    }

    public String getPorRec() {
        return (String)get(POR_REC);
    }
   
    public void setIvaRec(String ivaRec) {
        put(IVA_REC, ivaRec);
    }

    public String getIvaRec() {
        return (String)get(IVA_REC);
    }
    
    public void setMesMax(String mesMax) {
        put(MES_MAX, mesMax);
    }

    public String getMesMax() {
        return (String)get(MES_MAX);
    }
   
    
}

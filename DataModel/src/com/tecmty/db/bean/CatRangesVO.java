package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatRangesVO extends CatRangesDO {
    
    private static final String BILLING_TYPE_DESCRIPTION = "BILLING_TYPE_DESCRIPTION";
    private static final String MIN_VALUE = "MIN_VALUE";
    private static final String MAX_VALUE = "MAX_VALUE";

    private static final String[] fields = 
    { BILLING_TYPE_DESCRIPTION, MIN_VALUE, MAX_VALUE };

    public CatRangesVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatRangesVO());
    }


    public void setBillingTypeDescription(String billingTypeDescription) {
        put(BILLING_TYPE_DESCRIPTION, billingTypeDescription);
    }

    public String getBillingTypeDescription() {
        return (String)get(BILLING_TYPE_DESCRIPTION);
    }
    
    public void setMinValue(String minValue) {
        put(MIN_VALUE, minValue);
    }

    public String getMinValue() {
        return (String)get(MIN_VALUE);
    }
    
    public void setMaxValue(String maxValue) {
        put(MAX_VALUE, maxValue);
    }

    public String getMaxValue() {
        return (String)get(MAX_VALUE);
    }
}

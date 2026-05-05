package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatConceptsVO extends CatConceptsDO {
    private static final String CONG_DESCRIPTION = "CONG_DESCRIPTION";
    private static final String CONG_TYPE_FILTER = "CONG_TYPE_FILTER";
    private static final String UNIT_DESCRIPTION = "UNIT_DESCRIPTION";

    private static final String[] fields = 
    { CONG_DESCRIPTION, CONG_TYPE_FILTER, UNIT_DESCRIPTION };

    public CatConceptsVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatConceptsVO());
    }

    public void setCongDescription(String congDescription) {
        put(CONG_DESCRIPTION, congDescription);
    }

    public String getCongDescription() {
        return (String)get(CONG_DESCRIPTION);
    }

    public void setCongTypeFilter(String congTypeFilter) {
        put(CONG_TYPE_FILTER, congTypeFilter);
    }

    public String getCongTypeFilter() {
        return (String)get(CONG_TYPE_FILTER);
    }
    
    public void setUnitDescription(String unitDescription) {
        put(UNIT_DESCRIPTION, unitDescription);
    }

    public String getUnitDescription() {
        return (String)get(UNIT_DESCRIPTION);
    }
  
    public String getBillingBlockFlagName() {
        long lTmp = getBillingBlockFlag();
        if (lTmp == 1)
            return "SI";
        else
            return "NO";
    }
    
    public String getTransformationUnityFlagName() {
        long lTmp = getTransformationUnityFlag();
        
        return lTmp == 1 ? "SI" : "NO"; 
    }

}

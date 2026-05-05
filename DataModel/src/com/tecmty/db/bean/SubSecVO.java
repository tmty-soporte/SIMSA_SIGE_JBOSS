package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class SubSecVO extends SubSecDO {
    private static final String SUB_NAME = "SUB_NAME";
    private static final String SEC_NAME = "SEC_NAME";
    private static final String INSYS_DESCRIPTION = "INSYS_DESCRIPTION";
    private static final String PERIOD_FLAG_STATUS = "PERIOD_FLAG_STATUS";
    private static final String PERIOD_INFO_STATUS = "PERIOD_INFO_STATUS";

  private static final String[] fields = {SUB_NAME, SEC_NAME, INSYS_DESCRIPTION, PERIOD_FLAG_STATUS, PERIOD_INFO_STATUS};

    public SubSecVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new SubSecVO());
    }

    public void setsubName(String subName) {
        put(SUB_NAME, subName);
    }

    public String getsubName() {
        return (String)get(SUB_NAME);
    }

    public void setSecName(String secName) {
        put(SEC_NAME, secName);
    }

    public String getSecName() {
        return (String)get(SEC_NAME);
    }
    
    public void setInsysDescription(String insysDescription) {
        put(INSYS_DESCRIPTION, insysDescription);
    }

    public String getInsysDescription() {
        return (String)get(INSYS_DESCRIPTION);
    }
    
    public String getPeriodFlagStatus()
    {
      return (String.valueOf(super.getPeriodFlag()).equals("0") ? "INACTIVO" : "ACTIVO");
    }
    
    public String getPeriodInfoStatus()
    {
      return (String.valueOf(super.getPeriodInfo()).equals("0") ? "INACTIVO" : "ACTIVO");
    }
}

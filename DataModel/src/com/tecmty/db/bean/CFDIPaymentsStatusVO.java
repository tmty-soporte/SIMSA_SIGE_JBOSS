package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class CFDIPaymentsStatusVO  extends CFDIPaymentsStatusDO{
    public CFDIPaymentsStatusVO() {
    }
    private static final String[] fields = { };
    
    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }
    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CFDIPaymentsStatusVO());
    }
    
    public String getStartedDateTimeString() {
        Date d = getStartedDateTime();
        return d == null ? Constants.CAD_VACIO : Constants.REPORTS_FORMAT.format(d);
    }
    
    public String getFinishDateString() {
        Date d = getFinishDate();
        return d == null ? Constants.CAD_VACIO : Constants.REPORTS_FORMAT.format(d);
    }    
}

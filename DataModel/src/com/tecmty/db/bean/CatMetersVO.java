package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatMetersVO extends CatMetersDO {
    private static final String MBR_DESCRIPTION = "MBR_DESCRIPTION";
    private static final String DMT_DESCRIPTION = "DMT_DESCRIPTION";
    private static final String MTS_DESCRIPTION = "MTS_DESCRIPTION";
    private static final String MTYP_DESCRIPTION = "MTYP_DESCRIPTION";
    private static final String ACC_ID = "ACC_ID";
    
    
    private static final String[] fields = 
    { MBR_DESCRIPTION,DMT_DESCRIPTION,MTS_DESCRIPTION,MTYP_DESCRIPTION,ACC_ID };

    public CatMetersVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatMetersVO());
    }
    
    public String getMbrDescription() {
        return (String)get(MBR_DESCRIPTION);
    }

    public void setMbrDescription(String mbrDescription) {
        put(MBR_DESCRIPTION, mbrDescription);
    }
    
    public String getDmtDescription() {
        return (String)get(DMT_DESCRIPTION);
    }

    public void setDmtDescription(String dmtDescription) {
        put(DMT_DESCRIPTION, dmtDescription);
    }

    public String getMtsDescription() {
        return (String)get(MTS_DESCRIPTION);
    }

    public void setMtsDescription(String mtsDescription) {
        put(MTS_DESCRIPTION, mtsDescription);
    }    
    
    public String getMtypDescription() {
        return (String)get(MTYP_DESCRIPTION);
    }

    public void setMtypDescription(String mtypDescription) {
        put(MTYP_DESCRIPTION, mtypDescription);
    }    
    public String getMetInvoiceDateString() {
        Date d = getMetInvoiceDate();
        return d == null ? Constants.CAD_VACIO :
               Constants.DATE_FORMAT.format(d);
    }
    
    public void setAccId(long accId) {
        put(ACC_ID, new Double (accId));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
   

}

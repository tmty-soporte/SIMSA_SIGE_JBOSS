package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatConceptPriceVO extends CatConceptPriceDO {
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String CCP_PRICE = "CCP_PRICE";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String RTE_ID = "RTE_ID";
    private static final String RTE_ID_4E = "RTE_ID_4E";
    private static final String RAN_ID = "RAN_ID";
    private static final String RAN_DESCRIPTION = "RAN_DESCRIPTION";
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String RTE_DESCRIPTION_4E = "RTE_DESCRIPTION_4E";
    private static final String CON_TYPE = "CON_TYPE";


    private static final String[] fields = 
    { CON_DESCRIPTION, CCP_PRICE, CCC_PERIOD, RTE_ID, RAN_ID, RAN_DESCRIPTION, 
      RTE_DESCRIPTION, RTE_ID_4E, RTE_DESCRIPTION_4E, CON_TYPE };


    public CatConceptPriceVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatConceptPriceVO());
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, new String(conDescription));
    }

    public String getConDescription() {
        String sTmp = (String)get(CON_DESCRIPTION);
        if (sTmp != null)
            return sTmp;
        return "";

    }

    public void setCcpPrice(double ccpPrice) {
        put(CCP_PRICE, new Double(ccpPrice));
    }

    public double getCcpPrice() {
        Double dTmp = (Double)get(CCP_PRICE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;

    }

    public void setRanId(long ranId) {
        put(RAN_ID, new Double(ranId));
    }

    public long getRanId() {
        Double lTmp = (Double)get(RAN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;

    }

    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }

    public long getRteId() {
        Double dTmp = (Double)get(RTE_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;

    }

    public void setRteId4e(long rteId4e) {
        put(RTE_ID_4E, new Double(rteId4e));
    }

    public long getRteId4e() {
        Double dTmp = (Double)get(RTE_ID_4E);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;

    }

    public void setRanDescription(String ranDescription) {
        put(RAN_DESCRIPTION, new String(ranDescription));
    }

    public String getRanDescription() {
        String sTmp = (String)get(RAN_DESCRIPTION);
        if (sTmp != null)
            return sTmp;
        return "";

    }

    public void setRteDescription(String rteDescription) {
        put(RTE_DESCRIPTION, new String(rteDescription));
    }

    public String getRteDescription() {
        String sTmp = (String)get(RTE_DESCRIPTION);
        if (sTmp != null)
            return sTmp;
        return "";

    }

    public void setRteDescription4e(String rteDescription4e) {
        put(RTE_DESCRIPTION_4E, new String(rteDescription4e));
    }

    public String getRteDescription4e() {
        String sTmp = (String)get(RTE_DESCRIPTION_4E);
        if (sTmp != null)
            return sTmp;
        return "";

    }

    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, new String(cccPeriod));
    }

    public String getCccPeriod() {
        String sTmp = (String)get(CCC_PERIOD);
        if (sTmp != null)
            return sTmp;
        return "";
    }
    
    public void setConType(long conType) {
        put(CON_TYPE, new Double(conType));
    }

    public long getConType() {
        Double dTmp = (Double)get(CON_TYPE);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }
}


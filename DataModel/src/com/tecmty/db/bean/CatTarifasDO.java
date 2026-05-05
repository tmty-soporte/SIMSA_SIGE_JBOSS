package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatTarifasDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatTarifasDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_RATES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String RTE_ID = "RTE_ID";
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String RTE_STATUS = "RTE_STATUS";
    private static final String RTE_JURIDIC_MONTHS = "RTE_JURIDIC_MONTHS";
    private static final String RTE_PERCENT_FEE = "RTE_PERCENT_FEE";
    private static final String RTE_PERCENT_FEE_TAX = "RTE_PERCENT_FEE_TAX";
    private static final String RTE_PRIORITY = "RTE_PRIORITY";
    private static final String RTE_ACC_FLAG = "RTE_ACC_FLAG";

    private static final String[] fields = 
    { RTE_ID, RTE_DESCRIPTION, RTE_STATUS, RTE_JURIDIC_MONTHS, RTE_PERCENT_FEE, RTE_PERCENT_FEE_TAX, RTE_PRIORITY, RTE_ACC_FLAG };

    private HashMap pk;

    public CatTarifasDO() {
    }

    public String getDOSchema() {
        return DO_SCHEMA;
    }

    public String getDOTable() {
        return DO_TABLE;
    }

    public String getDOScTab() {
        return DO_SCTAB;
    }

    public String getClassName() {
        return CLASS_NAME;
    }

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    protected void setPk(HashMap pk) {
        setRteId(Long.parseLong((String)pk.get(RTE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(RTE_ID, new Long(getRteId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatTarifasDO());
    }

    public long getRteId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }

    public String getRteDescription() {
        return (String)get(RTE_DESCRIPTION);
    }
    
    public void setRteDescription(String rteDescription) {
        put(RTE_DESCRIPTION, rteDescription);
    }
    
    public String getRteStatus() {
        return (String)get(RTE_STATUS);
    }
    
    public void setRteStatus(String rteStatus) {
        put(RTE_STATUS, rteStatus);
    }
    
    public long getRteJuridicMonths() {
        Double lTmp = (Double)get(RTE_JURIDIC_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setRteJuridicMonths(long rteJuridicMonths) {
        put(RTE_JURIDIC_MONTHS, new Double(rteJuridicMonths));
    }
    
    public long getRtePercentFee() {
        Double lTmp = (Double)get(RTE_PERCENT_FEE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setRtePercentFee(long rtePercentFee) {
        put(RTE_PERCENT_FEE, new Double(rtePercentFee));
    }
    
    public long getRtePercentFeeTax() {
        Double lTmp = (Double)get(RTE_PERCENT_FEE_TAX);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setRtePercentFeeTax(long rtePercentFeeTax) {
        put(RTE_PERCENT_FEE_TAX, new Double(rtePercentFeeTax));
    }
    
    public long getRtePriority() {
        Double lTmp = (Double)get(RTE_PRIORITY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setRtePriority(long rtePriority) {
        put(RTE_PRIORITY, new Double(rtePriority));
    }
    
    public long getRteAccFlag() {
        Double lTmp = (Double)get(RTE_ACC_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setRteAccFlag(long rteAccFlag) {
        put(RTE_ACC_FLAG, new Double(rteAccFlag));
    }
}

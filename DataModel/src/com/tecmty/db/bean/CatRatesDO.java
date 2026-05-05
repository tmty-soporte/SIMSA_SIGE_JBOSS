package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatRatesDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatRatesDO"; // nombre de la clase que estamos haciendo con todo y paquete
    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_RATES"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String RTE_ID = "RTE_ID";
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String RTE_STATUS = "RTE_STATUS";
    private static final String BILLING_TYPE_ID = "BILLING_TYPE_ID"; 
    private static final String RTE_JURIDIC_MONTHS = "RTE_JURIDIC_MONTHS";
    private static final String RTE_PERCENT_FEE = "RTE_PERCENT_FEE";
    private static final String RTE_PERCENT_FEE_TAX = "RTE_PERCENT_FEE_TAX";
    private static final String RTE_PRIORITY = "RTE_PRIORITY";
    private static final String RTE_ACC_FLAG = "RTE_ACC_FLAG";
    private static final String RTE_CORRECTION_FACTOR = "RTE_CORRECTION_FACTOR";
    
    

    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = 
    { RTE_ID, RTE_DESCRIPTION, RTE_STATUS,BILLING_TYPE_ID, RTE_JURIDIC_MONTHS, RTE_PERCENT_FEE, 
      RTE_PERCENT_FEE_TAX, RTE_PRIORITY, RTE_ACC_FLAG, RTE_CORRECTION_FACTOR };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatRatesDO() {
    }

    public String getClassName() {
        return CLASS_NAME;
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

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    public HashMap getPk() {
        return pk;
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(RTE_ID, new Long(getRteId()));
    }

    protected void setPk(HashMap pk) {
        setRteId(Long.parseLong((String)pk.get(RTE_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatRatesDO());
    }
    
    public long getRteId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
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

    public void setBillingTypeId(long billingTypeId) {
        put(BILLING_TYPE_ID, new Double(billingTypeId));
    }
    
    public long getBillingTypeId() {
        Double lTmp = (Double)get(BILLING_TYPE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }


    public void setRteJuridicMonths(double juridicMonths) {
        put(RTE_JURIDIC_MONTHS, new Double(juridicMonths));
    }

    public long getRteJuridicMonths() {
        Double lTmp = (Double)get(RTE_JURIDIC_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }

    public void setRtePercentFEE(double percentFEE) {
        put(RTE_PERCENT_FEE, new Double(percentFEE));
    }

    public long getRtePercentFEE() {
        Double lTmp = (Double)get(RTE_PERCENT_FEE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }

    public void setRtePercentFEETax(double percentFEETax) {
        put(RTE_PERCENT_FEE_TAX, new Double(percentFEETax));
    }

    public long getRtePercentFEETax() {
        Double lTmp = (Double)get(RTE_PERCENT_FEE_TAX);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }

    public void setRtePriority(long rtePriority) {
        put(RTE_PRIORITY, new Double(rtePriority));
    }

    public long getRtePriority() {
        Double lTmp = (Double)get(RTE_PRIORITY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }

    public void setRteAccFlag(long accFlag) {
        put(RTE_ACC_FLAG, new Double(accFlag));
    }

    public long getRteAccFlag() {
        Double lTmp = (Double)get(RTE_ACC_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }
    
    public long getRteCorrectionFactor() {
        Double lTmp = (Double)get(RTE_CORRECTION_FACTOR);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRteCorrectionFactor(long rteCorrectionFactor) {
        put(RTE_CORRECTION_FACTOR, new Double(rteCorrectionFactor));
    }
}



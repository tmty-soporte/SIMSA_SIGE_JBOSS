package com.tecmty.db.bean;


import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatConceptsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatConceptsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CONCEPTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CON_ID = "CON_ID";
    private static final String CONG_ID = "CONG_ID";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String CON_TYPE = "CON_TYPE";
    private static final String CON_TYPE_CHARGING = "CON_TYPE_CHARGING";
    private static final String CON_INCREMENTAL_PRICE = 
        "CON_INCREMENTAL_PRICE";
    private static final String CON_STATUS = "CON_STATUS";
    private static final String UNIT_ID = "UNIT_ID";
    private static final String BILLING_BLOCK_FLAG = "BILLING_BLOCK_FLAG";
    private static final String UNIT_CVE = "UNIT_CVE";
    private static final String PROD_SERV_CVE = "PROD_SERV_CVE"; 
    private static final String TRANSFORMATION_UNITY_FLAG = "TRANSFORMATION_UNITY_FLAG";
    
    private static final String[] fields = 
    { CON_ID, CONG_ID, CON_DESCRIPTION, CON_TYPE, CON_TYPE_CHARGING, 
      CON_INCREMENTAL_PRICE, CON_STATUS, UNIT_ID, BILLING_BLOCK_FLAG,UNIT_CVE,PROD_SERV_CVE,
      TRANSFORMATION_UNITY_FLAG};

    private HashMap pk;

    public CatConceptsDO() {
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
        setConId(Long.parseLong((String)pk.get(CON_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CON_ID, new Long(getConId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatConceptsDO());
    }

    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getCongId() {
        Double lTmp = (Double)get(CONG_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public void setCongId(long congId) {
        put(CONG_ID, new Double(congId));
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }

    public void setConType(long conType) {
        put(CON_TYPE, new Double(conType));
    }

    public long getConType() {
        Double lTmp = (Double)get(CON_TYPE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setConTypeCharching(long conTypeCharching) {
        put(CON_TYPE_CHARGING, new Double(conTypeCharching));
    }

    public long getConTypeCharching() {
        Double lTmp = (Double)get(CON_TYPE_CHARGING);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setConIncrementalPrice(long conIncrementalPrice) {
        put(CON_INCREMENTAL_PRICE, new Double(conIncrementalPrice));
    }

    public long getConIncrementalPrice() {
        Double lTmp = (Double)get(CON_INCREMENTAL_PRICE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getConStatus() {
        return (String)get(CON_STATUS);
    }

    public void setConStatus(String conStatus) {
        put(CON_STATUS, conStatus);
    }
    
    public void setUnitId(long unitId) {
        put(UNIT_ID, new Double(unitId));
    }

    public long getUnitId() {
        Double lTmp = (Double)get(UNIT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setBillingBlockFlag(long billingBlockFlag) {
        put(BILLING_BLOCK_FLAG, new Double(billingBlockFlag));
    }

    public long getBillingBlockFlag() {
        Double lTmp = (Double)get(BILLING_BLOCK_FLAG);
        if (lTmp != null)
        
            return lTmp.longValue();
        return 0L;
    }
    public String getUnitCve() {
        return (String)get(UNIT_CVE);
    }

    public void setUnitCve(String unitCve) {
        put(UNIT_CVE, unitCve);
    }
    
    public String getProdServCve() {
        return (String)get(PROD_SERV_CVE);
    }

    public void setProdServCve(String prodServCve) {
        put(PROD_SERV_CVE, prodServCve);
    }
    
    
    public void setTransformationUnityFlag(long transformationUnityFlag) {
        put(TRANSFORMATION_UNITY_FLAG, new Double(transformationUnityFlag));
    }

    public long getTransformationUnityFlag() {
        Double lTmp = (Double)get(TRANSFORMATION_UNITY_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    
}

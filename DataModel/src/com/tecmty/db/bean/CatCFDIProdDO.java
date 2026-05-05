package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CatCFDIProdDO extends DataObject{
    private static final String CLASS_NAME = "com.tecmty.bean.CatCFDIProdDO";
    
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CFDI_PROD_SERVICE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CVE_PROD_SERV = "CVE_PROD_SERV";
    private static final String DESCRIPTION = "DESCRIPTION";
    private static final String VIGENCY_START_DATE = "VIGENCY_START_DATE";
    private static final String VIGENCY_FINAL_DATE = "VIGENCY_FINAL_DATE";
    private static final String TAXES_TRANSFERED = "TAXES_TRANSFERED";
    private static final String IEPS_TRANSFERED = "IEPS_TRANSFERED";
    private static final String COMPLEMENT_TO_BE_INCLUDED = "COMPLEMENT_TO_BE_INCLUDED";
    
    private static final String[] fields = 
    { CVE_PROD_SERV, DESCRIPTION, VIGENCY_START_DATE, VIGENCY_FINAL_DATE, TAXES_TRANSFERED, IEPS_TRANSFERED, COMPLEMENT_TO_BE_INCLUDED};

    private HashMap pk;
    
    public CatCFDIProdDO() {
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
        setProdCve(Long.parseLong((String)pk.get(CVE_PROD_SERV)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CVE_PROD_SERV, new Long(getProdCve()));
    }

    public HashMap getPk() {
        return pk;
    }
    
    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatCFDIProdDO());
    }

    public long getProdCve() {
        Double lTmp = (Double)get(CVE_PROD_SERV);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setProdCve(long prodCve) {
        put(CVE_PROD_SERV, new Double(prodCve));
    }
    
    public String getProdDescription() {
        return (String)get(DESCRIPTION);
    }
    public void setProdDescription(String prodDescription) {
        put(DESCRIPTION, prodDescription);
    }

}

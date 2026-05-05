package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatUsoCfdiDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatUsoCfdiDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CFDI_USE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CFDI_USE_ID = "CFDI_USE_ID";
    private static final String CVE_CFDI_USE = "CVE_CFDI_USE";
    private static final String DESCRIPTION = "DESCRIPTION";

    private static final String[] fields = 
    { CFDI_USE_ID, CVE_CFDI_USE, DESCRIPTION };

    private HashMap pk;

    public CatUsoCfdiDO() {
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
        setCfdiUseId(Long.parseLong((String)pk.get(CFDI_USE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CFDI_USE_ID, new Long(getCfdiUseId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatUsoCfdiDO());
    }

    public long getCfdiUseId() {
        Double lTmp = (Double)get(CFDI_USE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getCveCfdiUse() {
        return (String)get(CVE_CFDI_USE);
    }

    public String getDescription() {
        return (String)get(DESCRIPTION);
    }

    public void setCfdiUseId(long CfdiUseId) {
        put(CFDI_USE_ID, new Double(CfdiUseId));
    }

    public void setDescription(String Description) {
        put(DESCRIPTION, Description);
    }

    public void setCveCfdiUse(String CveCfdiUse) {
        put(CVE_CFDI_USE, CveCfdiUse);
    }
}

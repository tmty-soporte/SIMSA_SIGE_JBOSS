package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatGirosDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatGirosDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_INDUSTRIES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String IND_ID = "IND_ID";
    private static final String IND_DESCRIPTION = "IND_DESCRIPTION";
    private static final String RTE_ID = "RTE_ID";
    private static final String IND_STATUS = "IND_STATUS";

    private static final String[] fields = 
    { IND_ID, IND_DESCRIPTION, RTE_ID, IND_STATUS };

    private HashMap pk;

    public CatGirosDO() {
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
        setIndId(Long.parseLong((String)pk.get(IND_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(IND_ID, new Long(getIndId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatGirosDO());
    }

    public long getIndId() {
        Double lTmp = (Double)get(IND_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getIndDescription() {
        return (String)get(IND_DESCRIPTION);
    }

    public long getRteId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getIndStatus() {
        return (String)get(IND_STATUS);
    }

    public void setIndId(long indId) {
        put(IND_ID, new Double(indId));
    }

    public void setIndDescription(String indDescription) {
        put(IND_DESCRIPTION, indDescription);
    }

    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }

    public void setIndStatus(String indStatus) {
        put(IND_STATUS, indStatus);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatTipoClientesDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatTipoClientesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_TYPE_ACCOUNTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String TAC_ID = "TAC_ID";
    private static final String TAC_DESCRIPTION = "TAC_DESCRIPTION";
    private static final String TAC_STATUS = "TAC_STATUS";
    private static final String SUBSIDY_ID = "SUBSIDY_ID";

    private static final String[] fields = 
    { TAC_ID, TAC_DESCRIPTION, TAC_STATUS, SUBSIDY_ID };

    private HashMap pk;

    public CatTipoClientesDO() {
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
        setTacId(Long.parseLong((String)pk.get(TAC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(TAC_ID, new Long(getTacId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatTipoClientesDO());
    }

    public long getTacId() {
        Double lTmp = (Double)get(TAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getTacDescription() {
        return (String)get(TAC_DESCRIPTION);
    }

    public String getTacStatus() {
        return (String)get(TAC_STATUS);
    }

    public void setTacId(long tacId) {
        put(TAC_ID, new Double(tacId));
    }

    public void setTacDescription(String tacDescription) {
        put(TAC_DESCRIPTION, tacDescription);
    }

    public void setTacStatus(String tacStatus) {
        put(TAC_STATUS, tacStatus);
    }


    public long getSubsidyId() {
        Double lTmp = (Double)get(SUBSIDY_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubsidyId(long subsidyId) {
        put(SUBSIDY_ID, new Double(subsidyId));
    }
}

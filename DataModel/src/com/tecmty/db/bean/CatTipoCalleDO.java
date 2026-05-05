package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatTipoCalleDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatTipoCalleDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_STREET_TYPES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String STT_ID = "STT_ID";
    private static final String STT_DESCRIPTION = "STT_DESCRIPTION";
    private static final String STT_EQUIV = "STT_EQUIV";

    private static final String[] fields = 
    { STT_ID, STT_DESCRIPTION, STT_EQUIV };

    private HashMap pk;

    public CatTipoCalleDO() {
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
        setSttId(Long.parseLong((String)pk.get(STT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(STT_ID, new Long(getSttId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatTipoCalleDO());
    }

    public long getSttId() {
        Double dTmp = (Double)get(STT_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSttId(long sttId) {
        put(STT_ID, new Double(sttId));
    }

    public String getSttDescription() {
        return (String)get(STT_DESCRIPTION);
    }

    public String getSttEquiv() {
        return (String)get(STT_EQUIV);
    }

    public void setSttDescription(String sttDescription) {
        put(STT_DESCRIPTION, sttDescription);
    }

    public void setSttEquiv(String sttEquiv) {
        put(STT_EQUIV, sttEquiv);
    }
}

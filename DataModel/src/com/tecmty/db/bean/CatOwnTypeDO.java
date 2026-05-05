package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatOwnTypeDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatOwnTypeDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_OWN_TYPE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String OWN_ID = "OWN_ID";
    private static final String OWN_DESCRIPTION = "OWN_DESCRIPTION";


    private static final String[] fields = { OWN_ID, OWN_DESCRIPTION };

    private HashMap pk;

    public CatOwnTypeDO() {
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
        setOwnId(Long.parseLong((String)pk.get(OWN_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(OWN_ID, new Long(getOwnId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatOwnTypeDO());
    }

    public long getOwnId() {
        Double lTmp = (Double)get(OWN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getOwnDescription() {
        return (String)get(OWN_DESCRIPTION);
    }

    public void setOwnId(long value) {
        put(OWN_ID, new Double(value));
    }


    public void setOwnDescription(String value) {
        put(OWN_DESCRIPTION, value);
    }

}

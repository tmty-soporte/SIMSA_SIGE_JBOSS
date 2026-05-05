package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatAnomaliesInfoDO extends DataObject {

    private static final String CLASS_NAME = "CatAnomaliesInfoDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_ANOMALIES_INFO";
    private static final String DO_SCTAB = DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String ANM_INFO_STATUS = "ANM_INFO_STATUS";
    private static final String ANM_INFO_EQUIV = "ANM_INFO_EQUIV";
    private static final String ANM_INFO_DESCRIPTION = "ANM_INFO_DESCRIPTION";
    private static final String ANM_INFO_ID = "ANM_INFO_ID";
    private static final String[] fields = {ANM_INFO_STATUS,ANM_INFO_EQUIV,ANM_INFO_DESCRIPTION,ANM_INFO_ID};

    private HashMap pk;

    public CatAnomaliesInfoDO() {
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

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatAnomaliesInfoDO());
    }

    protected void setPk(HashMap pk) {
        setAnmInfoId(Long.parseLong((String)pk.get(ANM_INFO_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ANM_INFO_ID, new Long(getAnmInfoId()));

    }

    public String getAnmInfoStatus() {
        return (String)get(ANM_INFO_STATUS);
    }

    public void setAnmInfoStatus(String anmInfoStatus) {
        put(ANM_INFO_STATUS, anmInfoStatus);
    }

    public String getAnmInfoEquiv() {
        return (String)get(ANM_INFO_EQUIV);
    }

    public void setAnmInfoEquiv(String anmInfoEquiv) {
        put(ANM_INFO_EQUIV, anmInfoEquiv);
    }

    public String getAnmInfoDescription() {
        return (String)get(ANM_INFO_DESCRIPTION);
    }

    public void setAnmInfoDescription(String anmInfoDescription) {
        put(ANM_INFO_DESCRIPTION, anmInfoDescription);
    }

    public long getAnmInfoId() {
        Double lTmp = (Double)get(ANM_INFO_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAnmInfoId(long anmInfoId) {
        put(ANM_INFO_ID, new Double(anmInfoId));
    }

}
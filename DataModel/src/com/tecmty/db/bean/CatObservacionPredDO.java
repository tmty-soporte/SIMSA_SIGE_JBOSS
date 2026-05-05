package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatObservacionPredDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatObservacionPredDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_OBSPRED";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String OBS_ID = "OBS_ID";
    private static final String OBS_EQUIV = "OBS_EQUIV";
    private static final String OBS_DESCRIPTION = "OBS_DESCRIPTION";
    private static final String OBS_STATUS = "OBS_STATUS";

    private static final String[] fields = 
    { OBS_ID, OBS_EQUIV, OBS_DESCRIPTION, OBS_STATUS };

    private HashMap pk;

    public CatObservacionPredDO() {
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
        setObsId(Long.parseLong((String)pk.get(OBS_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(OBS_ID, new Long(getObsId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatObservacionPredDO());
    }

    public long getObsId() {
        Double lTmp = (Double)get(OBS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getObsEquiv() {
        return (String)get(OBS_EQUIV);
    }

    public String getObsDescription() {
        return (String)get(OBS_DESCRIPTION);
    }

    public String getObsStatus() {
        return (String)get(OBS_STATUS);
    }

    public void setObsId(long obsId) {
        put(OBS_ID, new Double(obsId));
    }

    public void setObsEquiv(String obsEquiv) {
        put(OBS_EQUIV, obsEquiv);
    }

    public void setObsDescription(String obsDescription) {
        put(OBS_DESCRIPTION, obsDescription);
    }

    public void setObsStatus(String obsStatus) {
        put(OBS_STATUS, obsStatus);
    }
}

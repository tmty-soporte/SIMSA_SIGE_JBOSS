package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatAnomaliasDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatAnomaliasDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_ANOMALIES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ANM_ID = "ANM_ID";
    private static final String ANM_EQUIV = "ANM_EQUIV";
    private static final String ANM_DESCRIPTION = "ANM_DESCRIPTION";
    private static final String ANM_STATUS = "ANM_STATUS";
    private static final String JOB_ID = "JOB_ID";
    private static final String MOD_ID = "MOD_ID";
    private static final String[] fields = 
    { ANM_ID, ANM_EQUIV, ANM_DESCRIPTION, ANM_STATUS, JOB_ID, MOD_ID };

    private HashMap pk;

    public CatAnomaliasDO() {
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
        setAnmId(Long.parseLong((String)pk.get(ANM_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ANM_ID, new Long(getAnmId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatAnomaliasDO());
    }

    public long getAnmId() {
        Double lTmp = (Double)get(ANM_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getAnmEquiv() {
        return (String)get(ANM_EQUIV);
    }

    public String getAnmDescription() {
        return (String)get(ANM_DESCRIPTION);
    }

    public String getAnmStatus() {
        return (String)get(ANM_STATUS);
    }

    public void setAnmId(long anmId) {
        put(ANM_ID, new Double(anmId));
    }

    public void setAnmEquiv(String anmEquiv) {
        put(ANM_EQUIV, anmEquiv);
    }

    public void setAnmDescription(String anmDescription) {
        put(ANM_DESCRIPTION, anmDescription);
    }

    public void setAnmStatus(String anmStatus) {
        put(ANM_STATUS, anmStatus);
    }

    public long getJobId() {
        Double lTmp = (Double)get(JOB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setJobId(long jobId) {
        put(JOB_ID, new Double(jobId));
    }

    public long getModId() {
        Double lTmp = (Double)get(MOD_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setModId(long modId) {
        put(MOD_ID, new Double(modId));
    }


}

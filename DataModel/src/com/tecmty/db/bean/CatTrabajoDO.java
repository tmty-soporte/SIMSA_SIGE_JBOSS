package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatTrabajoDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatTrabajoDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_JOBS_MICRO";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String JOB_ID = "JOB_ID";
    private static final String JOB_DESCRIPTION = "JOB_DESCRIPTION";
    private static final String JOB_STATUS = "JOB_STATUS";
    private static final String JOB_FLAG = "JOB_FLAG";

    private static final String[] fields = 
    { JOB_ID, JOB_DESCRIPTION, JOB_STATUS, JOB_FLAG };

    private HashMap pk;

    public CatTrabajoDO() {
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
        setJobId(Long.parseLong((String)pk.get(JOB_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(JOB_ID, new Long(getJobId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatTrabajoDO());
    }

    public long getJobId() {
        Double lTmp = (Double)get(JOB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getJobDescription() {
        return (String)get(JOB_DESCRIPTION);
    }

    public String getJobStatus() {
        return (String)get(JOB_STATUS);
    }

    public void setJobId(long jobId) {
        put(JOB_ID, new Double(jobId));
    }


    public void setJobDescription(String jobDescription) {
        put(JOB_DESCRIPTION, jobDescription);
    }

    public void setJobStatus(String jobStatus) {
        put(JOB_STATUS, jobStatus);
    }

    public long getJobFlag() {
        Double lTmp = (Double)get(JOB_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setJobFlag(long jobFlag) {
        put(JOB_FLAG, new Double(jobFlag));
    }
}

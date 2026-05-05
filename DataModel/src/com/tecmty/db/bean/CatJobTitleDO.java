package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatJobTitleDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatJobTitleDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_JOBTITLE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String JOBTITLE_ID = "JOBTITLE_ID";
    private static final String JOBTITLE_NAME = "JOBTITLE_NAME";

    private static final String[] fields = { JOBTITLE_ID, JOBTITLE_NAME };

    private HashMap pk;

    public CatJobTitleDO() {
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
        setJobTitleId(Long.parseLong((String)pk.get(JOBTITLE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(JOBTITLE_ID, new Long(getJobTitleId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatJobTitleDO());
    }

    public long getJobTitleId() {
        Double lTmp = (Double)get(JOBTITLE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public String getJobTitleName() {
        return (String)get(JOBTITLE_NAME);
    }

    public void setJobTitleId(long jobTitleId) {
        put(JOBTITLE_ID, new Double(jobTitleId));
    }


    public void setJobTitleName(String jobTitleName) {
        put(JOBTITLE_NAME, jobTitleName);
    }
}

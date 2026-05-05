package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class LegalDepartmentDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.LegalDepartmentDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "LEGAL_DEPARTMENT";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String LDEPT_ID = "LDEPT_ID";
    private static final String LDEPT_DESCRIPTION = "LDEPT_DESCRIPTION";
    private static final String LDEPT_STATUS = "LDEPT_STATUS";
    private static final String LDEPT_BOSS = "LDEPT_BOSS";
    private static final String USER_ID = "USER_ID";

    private static final String[] fields = 
    { LDEPT_ID, LDEPT_DESCRIPTION, LDEPT_STATUS, LDEPT_BOSS, USER_ID };


    private HashMap pk;

    public LegalDepartmentDO() {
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
        setLdeptId(Long.parseLong((String)pk.get(LDEPT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(LDEPT_ID, new Long(getLdeptId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new LegalDepartmentDO());
    }

    public long getLdeptId() {
        Double lTmp = (Double)get(LDEPT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLdeptId(long ldeptId) {
        put(LDEPT_ID, new Double(ldeptId));
    }


    public String getLdeptDescription() {
        return (String)get(LDEPT_DESCRIPTION);
    }

    public void setLdeptDescription(String ldeptDescription) {
        put(LDEPT_DESCRIPTION, ldeptDescription);

    }

    public String getLdeptBoss() {
        return (String)get(LDEPT_BOSS);
    }

    public void setLdeptBoss(String ldeptBoss) {
        put(LDEPT_BOSS, ldeptBoss);

    }

    public void setLdeptStatus(String ldeptStatus) {
        put(LDEPT_STATUS, ldeptStatus);
    }

    public String getLdeptStatus() {
        return (String)get(LDEPT_STATUS);
    }

    public void setUserId(String userId) {
        put(USER_ID, userId);
    }

    public String getUserId() {
        String lTmp = (String)get(USER_ID);
        if (lTmp != null)
            return lTmp;
        return "";
    }
}

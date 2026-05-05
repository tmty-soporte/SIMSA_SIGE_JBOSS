package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class RolesDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.RolesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "ROLES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ROL_ID = "ROL_ID";
    private static final String ROL_NAME = "ROL_NAME";
    private static final String ROL_STATUS = "ROL_STATUS";

    private static final String[] fields = { ROL_ID, ROL_NAME, ROL_STATUS };


    private HashMap pk;

    public RolesDO() {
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
        setRolId(Long.parseLong((String)pk.get(ROL_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ROL_ID, new Long(getRolId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new RolesDO());
    }

    public long getRolId() {
        Double lTmp = (Double)get(ROL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getRolStatus() {
        return (String)get(ROL_STATUS);
    }

    public String getRolName() {
        return (String)get(ROL_NAME);
    }

    public void setRolId(long rolId) {
        put(ROL_ID, new Double(rolId));
    }

    public void setRolStatus(String rolStatus) {
        put(ROL_STATUS, rolStatus);
    }

    public void setRolName(String rolName) {
        put(ROL_NAME, rolName);
    }
}

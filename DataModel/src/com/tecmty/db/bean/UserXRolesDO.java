package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class UserXRolesDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.UserXRolesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "USER_X_ROLES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String USER_ID = "USER_ID";
    private static final String ROL_ID = "ROL_ID";
    private static final String UXR_STATUS = "UXR_STATUS";

    private static final String[] fields = { USER_ID, ROL_ID, UXR_STATUS };

    private HashMap pk;

    public UserXRolesDO() {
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
        setUserId((String)pk.get(USER_ID));
        setRolId(Long.parseLong((String)pk.get(ROL_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(USER_ID, new String(getUserId()));
        pk.put(ROL_ID, new Long(getRolId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new UserXRolesDO());
    }

    public void setUserId(String userId) {
        put(USER_ID, userId);
    }

    public String getUserId() {
        return (String)get(USER_ID);
    }

    public void setRolId(long rolId) {
        put(ROL_ID, new Double(rolId));
    }

    public long getRolId() {
        Double lRet = (Double)get(ROL_ID);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }

    public void setUxrStatus(String uxrStatus) {
        put(UXR_STATUS, uxrStatus);
    }

    public String getUxrStatus() {
        return (String)get(UXR_STATUS);
    }
}

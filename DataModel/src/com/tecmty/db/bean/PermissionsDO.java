package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class PermissionsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.PermissionsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "PERMISSIONS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ROL_ID = "ROL_ID";
    private static final String TPER_ID = "TPER_ID";
    private static final String FUN_ID = "FUN_ID";


    private static final String[] fields = { ROL_ID, TPER_ID, FUN_ID };

    private HashMap pk;

    public PermissionsDO() {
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
        setTperId(Long.parseLong((String)pk.get(TPER_ID)));
        setFunId(Long.parseLong((String)pk.get(FUN_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ROL_ID, new Long(getRolId()));
        pk.put(TPER_ID, new Long(getTperId()));
        pk.put(FUN_ID, new Long(getFunId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PermissionsDO());
    }

    public long getRolId() {
        Double lTmp = (Double)get(ROL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getTperId() {
        Double lTmp = (Double)get(TPER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getFunId() {
        Double lTmp = (Double)get(FUN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRolId(long rolId) {
        put(ROL_ID, new Double(rolId));
    }

    public void setTperId(long teperId) {
        put(TPER_ID, new Double(teperId));
    }

    public void setFunId(long funId) {
        put(FUN_ID, new Double(funId));
    }
}

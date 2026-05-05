package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class TecnicosDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.TecnicosDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "TECHNICIANS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String TCHN_ID = "TCHN_ID";
    private static final String USER_ID = "USER_ID";
    private static final String TCHN_STATUS = "TCHN_STATUS";
    private static final String DEPT_ID = "DEPT_ID";

    private static final String[] fields = 
    { TCHN_ID, USER_ID, TCHN_STATUS, DEPT_ID };

    private HashMap pk;

    public TecnicosDO() {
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
        setTchnId(Long.parseLong((String)pk.get(TCHN_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(TCHN_ID, new Long(getTchnId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new TecnicosDO());
    }
  

    public long getTchnId() {
        Double lTmp = (Double)get(TCHN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setTchnId(long tchnId) {
        put(TCHN_ID, new Double(tchnId));
    }
    
    public void setUserId(String userId) {
        put(USER_ID, userId);
    }
    public String getUserId() {
        return (String)get(USER_ID);
    }
    
    public String getTchnStatus() {
        return (String)get(TCHN_STATUS);
    }
    public void setTchnStatus(String tchnStatus) {
        put(TCHN_STATUS, tchnStatus);
    }
    
    public long getDeptId() {
        Double lTmp = (Double)get(DEPT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setDeptId(long deptId) {
        put(DEPT_ID, new Double(deptId));
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class NotificadorDO extends DataObject {
    
    private static final String CLASS_NAME = "com.tecmty.bean.NotificadorDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "DELIVERERS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String DLV_ID = "DLV_ID";
    private static final String USER_ID = "USER_ID";
    private static final String DLV_STATUS = "DLV_STATUS";

    private static final String[] fields = 
    { DLV_ID, USER_ID, DLV_STATUS };

    private HashMap pk;
    public NotificadorDO() {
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
        setDlvId(Long.parseLong((String)pk.get(DLV_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(DLV_ID, new Long(getDlvId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new NotificadorDO());
    }
    

    public long getDlvId() {
        Double lTmp = (Double)get(DLV_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setDlvId(long dlvId) {
        put(DLV_ID, new Double(dlvId));
    }


    public void setUserId(String userId) {
        put(USER_ID, userId);
    }

    public String getUserId() {
        return (String)get(USER_ID);
    }
    

    public String getDlvStatus() {
        return (String)get(DLV_STATUS);
    }

    public void setDlvStatus(String dlvStatus) {
        put(DLV_STATUS, dlvStatus);
    }
}

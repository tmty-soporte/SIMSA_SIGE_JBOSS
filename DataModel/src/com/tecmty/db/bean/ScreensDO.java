package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class ScreensDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.ScreensDO ";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "SCREENS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String SCR_ID = "SCR_ID";
    private static final String SCR_NAME = "SCR_NAME";
    private static final String SCR_TITLE = "SCR_TITLE";
    private static final String SCR_STATUS = "SCR_STATUS";
    private static final String MOD_ID = "MOD_ID";
    private static final String SCR_SORT = "SCR_SORT";
    private static final String SCR_EXTERN_FLAG = "SCR_EXTERN_FLAG";
    private static final String SCR_PATH_EXTERNAL = "SCR_PATH_EXTERNAL";
    private static final String EXTERNAL_DISPLAY_FLAG = "EXTERNAL_DISPLAY_FLAG";

    private static final String[] fields = 
    { SCR_ID, SCR_NAME, SCR_TITLE, SCR_STATUS, MOD_ID, SCR_SORT, SCR_EXTERN_FLAG, SCR_PATH_EXTERNAL, EXTERNAL_DISPLAY_FLAG };


    private HashMap pk;

    public ScreensDO() {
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
        setScrId(Long.parseLong((String)pk.get(SCR_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(SCR_ID, new Long(getScrId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ScreensDO());
    }

    public long getScrId() {
        Double lTmp = (Double)get(SCR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getScrName() {
        return (String)get(SCR_NAME);
    }

    public String getScrTitle() {
        return (String)get(SCR_TITLE);
    }

    public String getScrStatus() {
        return (String)get(SCR_STATUS);
    }

    public long getModId() {
        Double lTmp = (Double)get(MOD_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public long getScrSort() {
    	Double lTmp = (Double)get(SCR_SORT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public long getScrExternFlag() {
    	Double lTmp = (Double)get(SCR_EXTERN_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public String getScrPathExternal() {
    	return (String)get(SCR_PATH_EXTERNAL);
    }

    public void setScrId(long scrId) {
        put(SCR_ID, Double.valueOf(scrId));
    }

    public void setScrName(String scrName) {
        put(SCR_NAME, scrName);
    }

    public void setScrTitle(String scrTitle) {
        put(SCR_TITLE, scrTitle);
    }

    public void setScrStatus(String scrStatus) {
        put(SCR_STATUS, scrStatus);
    }

    public void setModId(long modId) {
        put(MOD_ID, Double.valueOf(modId));
    }
    
    public void setScrSort(long scrSort) {
    	put(SCR_SORT, Double.valueOf(scrSort));
    }
    
    public void setScrExternFlag(long scrExternFlag) {
    	put(SCR_EXTERN_FLAG, Double.valueOf(scrExternFlag));
    }
    
    public void setScrPathExternal(String scrPathExternal) {
    	put(SCR_PATH_EXTERNAL, scrPathExternal);
    }
    
    public void setExternalDisplayFlag(long externalDisplayFlag) {
    	put(EXTERNAL_DISPLAY_FLAG, Double.valueOf(externalDisplayFlag));
    }
}

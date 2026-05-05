package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class DepartamentosDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.DepartamentosDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_DEPARTMENTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String DEPT_ID = "DEPT_ID";
    private static final String DEPT_NAME = "DEPT_NAME";

    private static final String[] fields = { DEPT_ID, DEPT_NAME };

    private HashMap pk;

    public DepartamentosDO() {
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
        setDeptoId(Long.parseLong((String)pk.get(DEPT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(DEPT_ID, new Long(getDeptoId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new DepartamentosDO());
    }

    public long getDeptoId() {
        Double lTmp = (Double)get(DEPT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public String getDeptoName() {
        return (String)get(DEPT_NAME);
    }

    public void setDeptoId(long deptoId) {
        put(DEPT_ID, new Double(deptoId));
    }


    public void setDeptoName(String deptoName) {
        put(DEPT_NAME, deptoName);
    }
}

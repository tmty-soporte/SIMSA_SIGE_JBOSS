package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatDepartmentsDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatDepartmentsDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_DEPARTMENTS"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String DEPT_ID = "DEPT_ID";
    private static final String DEPT_NAME = "DEPT_NAME";
    private static final String TARGET_COMPLAINT = "TARGET_COMPLAINT";
    private static final String DEPT_STATUS = "DEPT_STATUS";


    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { DEPT_ID, DEPT_NAME, TARGET_COMPLAINT, DEPT_STATUS };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatDepartmentsDO() {
    }

    public String getClassName() {
        return CLASS_NAME;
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

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    public HashMap getPk() {
        return pk;
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(DEPT_ID, new Long(getDeptId()));
    }

    protected void setPk(HashMap pk) {
        setDeptId(Long.parseLong((String)pk.get(DEPT_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatDepartmentsDO());
    }

    public void setDeptId(long deptId) {
        put(DEPT_ID, new Double(deptId));
    }

    public void setDeptName(String deptName) {
        put(DEPT_NAME, deptName);
    }

    public long getDeptId() {
        Double lTmp = (Double)get(DEPT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getDeptName() {
        return (String)get(DEPT_NAME);
    }
    
    public void setTargetComplaint(long targetComplaint) {
        put(TARGET_COMPLAINT, new Double(targetComplaint));
    }

    public long getTargetComplaint() {
        Double lTmp = (Double)get(TARGET_COMPLAINT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setDeptStatus(String deptStatus){
        put(DEPT_STATUS, new String(deptStatus));
    }
    public String getDeptStatus() {
        return (String)get(DEPT_STATUS);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatComplaintTypeDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatComplaintTypeDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_COMPLAINT_TYPE"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String CT_ID = "CT_ID";
    private static final String CMPT_ID = "CMPT_ID";
    private static final String CMPT_DESCRIPTION = "CMPT_DESCRIPTION";
    private static final String CMPT_STATUS = "CMPT_STATUS";

    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { CT_ID,CMPT_ID, CMPT_DESCRIPTION, CMPT_STATUS };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatComplaintTypeDO() {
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
     pk.put(CT_ID, new Long(getCtId()));
        pk.put(CMPT_ID, new Long(getCmptId()));
    }

    protected void setPk(HashMap pk) {
        setCtId(Long.parseLong((String)pk.get(CT_ID)));
        setCmptId(Long.parseLong((String)pk.get(CMPT_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatComplaintTypeDO());
    }

    public void setCtId(long ctId) {
        put(CT_ID, new Double(ctId));
    }
    
    public void setCmptId(long cmptId) {
        put(CMPT_ID, new Double(cmptId));
    }
    public void setCmptDescription(String CmptDescription) {
        put(CMPT_DESCRIPTION, CmptDescription);
    }

    public long getCtId() {
        Double lTmp = (Double)get(CT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public long getCmptId() {
        Double lTmp = (Double)get(CMPT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getCmptDescription() {
        return (String)get(CMPT_DESCRIPTION);
    }
    public void setCmptStatus(String CmptStatus) {
        put(CMPT_STATUS, CmptStatus);
    }
    public String getCmptStatus() {
        return (String)get(CMPT_STATUS);
    }
}
package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatComplaintType2DO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatComplaintType2DO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_COMPLAINT_TYPE_2"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String CT_ID = "CT_ID";
    private static final String CMPT_ID = "CMPT_ID";
    private static final String CMPT2_ID = "CMPT2_ID";
    private static final String CMPT2_DESCRIPTION = "CMPT2_DESCRIPTION";
    private static final String CMPT2_STATUS = "CMPT2_STATUS";

    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { CT_ID,CMPT_ID,CMPT2_ID, CMPT2_DESCRIPTION, CMPT2_STATUS };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatComplaintType2DO() {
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
        pk.put(CMPT2_ID, new Long(getCmpt2Id()));
    }

    protected void setPk(HashMap pk) {
        setCtId(Long.parseLong((String)pk.get(CT_ID)));
        setCmptId(Long.parseLong((String)pk.get(CMPT_ID)));
        setCmpt2Id(Long.parseLong((String)pk.get(CMPT2_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatComplaintType2DO());
    }

    public void setCtId(long ctId) {
        put(CT_ID, new Double(ctId));
    }
    
    public void setCmptId(long cmptId) {
        put(CMPT_ID, new Double(cmptId));
        
    }
    public void setCmpt2Id(long cmpt2Id) {
        put(CMPT2_ID, new Double(cmpt2Id));
        
    }

    public void setCmpt2Description(String Cmpt2Description) {
        put(CMPT2_DESCRIPTION, Cmpt2Description);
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
    public long getCmpt2Id() {
        Double lTmp = (Double)get(CMPT2_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getCmpt2Description() {
        return (String)get(CMPT2_DESCRIPTION);
    }
    public void setCmpt2Status(String Cmpt2Status) {
        put(CMPT2_STATUS, Cmpt2Status);
    }
    public String getCmpt2Status() {
        return (String)get(CMPT2_STATUS);
    }
}
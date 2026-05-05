package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatOrigenFugaDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatOrigenFugaDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_LEAK_ORIGIN"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String LO_ID = "LO_ID";
    private static final String LO_DESCRIPTION = "LO_DESCRIPTION";
    private static final String LO_STATUS = "LO_STATUS";
    
    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { LO_ID, LO_DESCRIPTION, LO_STATUS };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatOrigenFugaDO() {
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
        pk.put(LO_ID, new Long(getLoId()));
    }

    protected void setPk(HashMap pk) {
        setLoId(Long.parseLong((String)pk.get(LO_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatOrigenFugaDO());
    }

    public void setLoId(long loId) {
        put(LO_ID, new Double(loId));
    }

    public void setLoDescription(String loDescription) {
        put(LO_DESCRIPTION, loDescription);
    }
    public void setLoStatus(String loStatus) {
        put(LO_STATUS, loStatus);
    }
    public long getLoId() {
        Double lTmp = (Double)get(LO_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getLoDescription() {
        return (String)get(LO_DESCRIPTION);
    }
    public String getLoStatus() {
        return (String)get(LO_STATUS);
    }
}

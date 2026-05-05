package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatInteriorTypesDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatInteriorTypesDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_INTERIOR_TYPES"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String CIT_ID = "CIT_ID";
    private static final String CIT_NAME = "CIT_NAME";


    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { CIT_ID, CIT_NAME };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatInteriorTypesDO() {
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
        pk.put(CIT_ID, new Long(getCitId()));
    }

    protected void setPk(HashMap pk) {
        setCitId(Long.parseLong((String)pk.get(CIT_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatInteriorTypesDO());
    }

    public void setCitId(long citId) {
        put(CIT_ID, new Double(citId));
    }

    public void setCitName(String citName) {
        put(CIT_NAME, citName);
    }

    public long getCitId() {
        Double lTmp = (Double)get(CIT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getCitName() {
        return (String)get(CIT_NAME);
    }

}

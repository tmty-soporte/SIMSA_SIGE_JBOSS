package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatStreetTypesDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatStreetTypesDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_STREET_TYPES"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String STT_ID = "STT_ID";
    private static final String STT_DESCRIPTION = "STT_DESCRIPTION";
    private static final String STT_EQUIV = "STT_EQUIV";

    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { STT_ID, STT_DESCRIPTION,STT_EQUIV };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatStreetTypesDO() {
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
        pk.put(STT_ID, new Long(getSttId()));
    }

    protected void setPk(HashMap pk) {
        setSttId(Long.parseLong((String)pk.get(STT_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatStreetTypesDO());
    }

    public void setSttId(long sttId) {
        put(STT_ID, new Double(sttId));
    }

    public void setSttDescription(String sttDescription) {
        put(STT_DESCRIPTION, sttDescription);
    }

    public long getSttId() {
        Double lTmp = (Double)get(STT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getSttDescription() {
        return (String)get(STT_DESCRIPTION);
    }
    public void setSttEquiv(String sttEquiv) {
        put(STT_EQUIV, sttEquiv);
    }
    public String getSttEquiv() {
        return (String)get(STT_EQUIV);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CatTowersDO extends DataObject{
    
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatTowersDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_PHONE_TYPE"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String TO_ID = "TO_ID";
    private static final String TO_NAME = "TO_NAME";
    private static final String TO_DESCRIPTION = "TO_DESCRIPTION";
    private static final String TO_STATUS = "TO_STATUS";
    
    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { TO_ID, TO_NAME, TO_DESCRIPTION, TO_STATUS };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatTowersDO() {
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
        pk.put(TO_ID, new Long(getToId()));
    }

    protected void setPk(HashMap pk) {
        setToId(Long.parseLong((String)pk.get(TO_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatTowersDO());
    }

    public void setToId(long toId) {
        put(TO_ID, new Double(toId));
    }
    public void setToName(String toName) {
        put(TO_NAME, toName);
    }
    public void setToDescription(String toDescription) {
        put(TO_DESCRIPTION, toDescription);
    }
    public void setToStatus(String toStatus) {
        put(TO_STATUS, toStatus);
    }
    public long getToId() {
        Double lTmp = (Double)get(TO_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public String getToName() {
        return (String)get(TO_NAME);
    }
    public String getToDescription() {
        return (String)get(TO_DESCRIPTION);
    }
    public String getPtStatus() {
        return (String)get(TO_STATUS);
    }
    public long getTowerId() {
        Double lTmp = (Double)get(TO_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public String getTowerName() {
        return (String)get(TO_NAME);
    }
    public void setTowerId(long towerId) {
        put(TO_ID, new Double(towerId));
    }
    public void setTowerName(String towerName) {
        put(TO_NAME, towerName);
    }
}

package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatHouseTypeDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatHouseTypeDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_HOUSE_TYPE"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String HT_ID = "HT_ID";
    private static final String HT_DESCRIPTION = "HT_DESCRIPTION";

    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { HT_ID, HT_DESCRIPTION };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatHouseTypeDO() {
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
        pk.put(HT_ID, new Long(getHtId()));
    }

    protected void setPk(HashMap pk) {
        setHtId(Long.parseLong((String)pk.get(HT_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatHouseTypeDO());
    }

    public void setHtId(long htId) {
        put(HT_ID, new Double(htId));
    }

    public void setHtDescription(String htDescription) {
        put(HT_DESCRIPTION, htDescription);
    }

    public long getHtId() {
        Double lTmp = (Double)get(HT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getHtDescription() {
        return (String)get(HT_DESCRIPTION);
    }
}

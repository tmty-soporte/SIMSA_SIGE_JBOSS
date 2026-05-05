package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatTipoTelefonoDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatTipoTelefonoDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_PHONE_TYPE"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String PT_ID = "PT_ID";
    private static final String PT_DESCRIPTION = "PT_DESCRIPTION";
    private static final String PT_STATUS = "PT_STATUS";
    
    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { PT_ID, PT_DESCRIPTION, PT_STATUS };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatTipoTelefonoDO() {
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
        pk.put(PT_ID, new Long(getPtId()));
    }

    protected void setPk(HashMap pk) {
        setPtId(Long.parseLong((String)pk.get(PT_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatTipoTelefonoDO());
    }

    public void setPtId(long ptId) {
        put(PT_ID, new Double(ptId));
    }

    public void setPtDescription(String ptDescription) {
        put(PT_DESCRIPTION, ptDescription);
    }
    public void setPtStatus(String ptStatus) {
        put(PT_STATUS, ptStatus);
    }
    public long getPtId() {
        Double lTmp = (Double)get(PT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getPtDescription() {
        return (String)get(PT_DESCRIPTION);
    }
    public String getPtStatus() {
        return (String)get(PT_STATUS);
    }
}

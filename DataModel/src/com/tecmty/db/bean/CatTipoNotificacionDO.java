package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatTipoNotificacionDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatTipoNotificacionDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_NOTIFICATION_TYPE"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String NT_ID = "NT_ID";
    private static final String NT_DESCRIPTION = "NT_DESCRIPTION";
    private static final String NT_STATUS = "NT_STATUS";
    
    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { NT_ID, NT_DESCRIPTION, NT_STATUS };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatTipoNotificacionDO() {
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
        pk.put(NT_ID, new Long(getNtId()));
    }

    protected void setPk(HashMap pk) {
        setNtId(Long.parseLong((String)pk.get(NT_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatTipoNotificacionDO());
    }

    public void setNtId(long ntId) {
        put(NT_ID, new Double(ntId));
    }

    public void setNtDescription(String ntDescription) {
        put(NT_DESCRIPTION, ntDescription);
    }
    public void setNtStatus(String ntStatus) {
        put(NT_STATUS, ntStatus);
    }
    public long getNtId() {
        Double lTmp = (Double)get(NT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getNtDescription() {
        return (String)get(NT_DESCRIPTION);
    }
    public String getNtStatus() {
        return (String)get(NT_STATUS);
    }
}

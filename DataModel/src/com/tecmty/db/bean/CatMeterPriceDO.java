package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatMeterPriceDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatMeterPriceDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_METER_PRICE"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String DMT_ID = "DMT_ID";
    private static final String MTYP_ID = "MTYP_ID";
    private static final String CON_ID = "CON_ID";

    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { DMT_ID,MTYP_ID, CON_ID, };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatMeterPriceDO() {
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
        pk.put(DMT_ID, new Long(getDmtId()));
        pk.put(MTYP_ID, new Long(getMtypId()));
        pk.put(CON_ID, new Long(getConId()));
    }

    protected void setPk(HashMap pk) {
        setDmtId(Long.parseLong((String)pk.get(DMT_ID)));
        setMtypId(Long.parseLong((String)pk.get(MTYP_ID)));
        setConId(Long.parseLong((String)pk.get(CON_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatMeterPriceDO());
    }

    public void setDmtId(long dmtId) {
        put(DMT_ID, new Double(dmtId));
    }
    
    public void setMtypId(long mtypId) {
        put(MTYP_ID, new Double(mtypId));
    }
    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getDmtId() {
        Double lTmp = (Double)get(DMT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }
    
    public long getMtypId() {
        Double lTmp = (Double)get(MTYP_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public long getConId() {
        Double lTmp = (Double)get(CON_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}
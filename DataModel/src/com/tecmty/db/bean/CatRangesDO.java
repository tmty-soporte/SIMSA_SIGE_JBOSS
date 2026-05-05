package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatRangesDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatRangesDO"; // nombre de la clase que estamos haciendo con todo y paquete
    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_RANGES"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String RAN_ID = "RAN_ID";
    private static final String RAN_MIN_VAL = "RAN_MIN_VAL";
    private static final String RAN_MAX_VAL = "RAN_MAX_VAL";
    private static final String RAN_DESCRIPTION = "RAN_DESCRIPTION";
    private static final String RAN_STATUS = "RAN_STATUS";
    private static final String BILLING_TYPE_ID = "BILLING_TYPE_ID";

    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = 
    { RAN_ID, RAN_DESCRIPTION, RAN_STATUS,RAN_MIN_VAL, RAN_MAX_VAL, BILLING_TYPE_ID };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatRangesDO() {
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
        pk.put(RAN_ID, new Long(getRanId()));
    }

    protected void setPk(HashMap pk) {
        setRanId(Long.parseLong((String)pk.get(RAN_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatRangesDO());
    }

    public void setRanId(long ranId) {
        put(RAN_ID, new Double(ranId));
    }
    public void setRanMinVal( double ranMinVal){
        put(RAN_MIN_VAL, new Double(ranMinVal));
    }
    public void setRanMaxVal( double ranMaxVal){
        put(RAN_MAX_VAL, new Double(ranMaxVal));
    }
    public void setRanDescription(String ranDescription) {
        put(RAN_DESCRIPTION, ranDescription);
    }

    public void setRanStatus(String ranStatus) {
        put(RAN_STATUS, ranStatus);
    }

    public long getRanId() {
        Double lTmp = (Double)get(RAN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }
    public double getRanMinVal() {
        Double lTmp = (Double)get(RAN_MIN_VAL);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0;
    }
    public double getRanMaxVal() {
        Double lTmp = (Double)get(RAN_MAX_VAL);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0;
    }
    public String getRanDescription() {
        return (String)get(RAN_DESCRIPTION);
    }

    public String getRanStatus() {
        return (String)get(RAN_STATUS);
    }
    
    public void setBillingTypeId(long billingTypeId) {
        put(BILLING_TYPE_ID, new Double(billingTypeId));
    }
    
    public long getBillingTypeId() {
        Double lTmp = (Double)get(BILLING_TYPE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }
}



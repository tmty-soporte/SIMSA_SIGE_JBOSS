package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class NeighborhoodDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.NeighborhoodDO"; // nombre de la clase que estamos haciendo con todo y paquete
    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "NEIGHBORHOODS"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String NBHD_ID = "NBHD_ID";
    private static final String NBHD_NAME = "NBHD_NAME";
    private static final String NBHD_TOTAL_AREA = "NBHD_TOTAL_AREA";
    private static final String RZN_TYPE_ID = "RZN_TYPE_ID";
    private static final String RZN_ID = "RZN_ID";

    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = 
    { NBHD_ID, NBHD_NAME, NBHD_TOTAL_AREA, RZN_TYPE_ID, RZN_ID };

    // variable que guarda la llave primaria
    private HashMap pk;

    public NeighborhoodDO() {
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
        pk.put(NBHD_ID, new Long(getNbhdId()));
    }

    protected void setPk(HashMap pk) {
        setNbhdId(Long.parseLong((String)pk.get(NBHD_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new NeighborhoodDO());
    }

    public void setNbhdId(long nbhdId) {
        put(NBHD_ID, new Double(nbhdId));
    }

    public void setNbhdName(String nbhdName) {
        put(NBHD_NAME, nbhdName);
    }

    public void setNbhdTotalArea(double nbhdTotalArea) {
        put(NBHD_TOTAL_AREA, new Double(nbhdTotalArea));
    }

    public void setRznTypeId(long rznTypeId) {
        put(RZN_TYPE_ID, new Double(rznTypeId));
    }

    public void setRznId(long rznTypeId) {
        put(RZN_ID, new Double(rznTypeId));
    }

    public long getNbhdId() {
        Double lTmp = (Double)get(NBHD_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getNbhdName() {
        return (String)get(NBHD_NAME);
    }

    public double getNbhdTotalArea() {
        Double dTmp = (Double)get(NBHD_TOTAL_AREA);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0;
    }

    public long getRznId() {
        Double lTmp = (Double)get(RZN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }

    public long getRznTypeId() {
        Double lTmp = (Double)get(RZN_TYPE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }
}

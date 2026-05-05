package com.tecmty.mariadb.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class AccountsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.mariadb.bean.AccountsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "ACCOUNT";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CUENTA_ID = "CUENTA_ID";
    private static final String CALLE = "CALLE";
    private static final String COLONIA = "COLONIA";
    private static final String LOCALIZACION = "LOCALIZACION";
    private static final String MUNICIPIO = "MUNICIPIO";
    private static final String NOMBRE_CLIENTE = "NOMBRE_CLIENTE";
    private static final String NUM_MEDIDOR = "NUM_MEDIDOR";
    private static final String NUMERO = "NUMERO";
    private static final String NUMERO_INT = "NUMERO_INT";
    private static final String STATUS = "STATUS";
    private static final String ZIP_CODE = "ZIP_CODE";


    private static final String[] fields = 
    { CUENTA_ID, CALLE, COLONIA, MUNICIPIO, NOMBRE_CLIENTE, NUM_MEDIDOR, NUMERO_INT, 
      NUMERO, ZIP_CODE, STATUS, LOCALIZACION };

    private HashMap pk;

    public AccountsDO() {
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

    public String getClassName() {
        return CLASS_NAME;
    }

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    protected void setPk(HashMap pk) {
        setCuentaId(Long.parseLong((String)pk.get(CUENTA_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CUENTA_ID, new Long(getCuentaId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new AccountsDO());
    }

    public long getCuentaId() {
        Double dTmp = (Double)get(CUENTA_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCuentaId(long accId) {
        put(CUENTA_ID, new Double(accId));
    }
    
    public String getCalle() {
        return (String)get(CALLE);
    }

    public void setCalle(String calle) {
        put(CALLE, calle);
    }
    
    public void setLoc(String loc) {
        put(LOCALIZACION, loc);
    }
    
    public void setColonia(String colonia) {
        put(COLONIA, colonia);
    }
    
    public String getColonia() {
        return (String)get(COLONIA);
    }
    
    public void setMunicipio(String municipio) {
        put(MUNICIPIO, municipio);
    }
    
    public String getMunicipio() {
        return (String)get(MUNICIPIO);
    }
    
    public String getNombreCliente() {
        return (String)get(NOMBRE_CLIENTE);
    }
    
    public void setNombreCliente(String nombreCliente) {
        put(NOMBRE_CLIENTE, nombreCliente);
    }
    
    public String getNumMedidor() {
        return (String)get(NUM_MEDIDOR);
    }
    
    public void setNumMedidor(String numMedidor) {
        put(NUM_MEDIDOR, numMedidor);
    }
    
    public String getNumero() {
        return (String)get(NUMERO);
    }
    
    public void setNumero(String numero) {
        put(NUMERO, numero);
    }
    
    public String getNumeroInt() {
        return (String)get(NUMERO_INT);
    }
    
    public void setNumeroInt(String numeroInt) {
        put(NUMERO_INT, numeroInt);
    }
    
    public String getStatus() {
        return (String)get(STATUS);
    }
    
    public void setStatus(String status) {
        put(STATUS, status);
    }
    
    public String getZipCode() {
        return (String)get(ZIP_CODE);
    }
    
    public String getLoc() {
        return (String)get(LOCALIZACION);
    }
    
    public void setZipCode(String zipCode) {
        put(ZIP_CODE, zipCode);
    }
}

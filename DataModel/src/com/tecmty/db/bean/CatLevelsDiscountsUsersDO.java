package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatLevelsDiscountsUsersDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatLevelsDiscountsUsersDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_LEVELS_DISCOUNTS_X_USERS"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String LDISC_ID = "LDISC_ID";
    private static final String USER_ID = "USER_ID";
    

    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { LDISC_ID,USER_ID };

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatLevelsDiscountsUsersDO() {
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
     pk.put(LDISC_ID, new Long(getLdiscId()));
        pk.put(LDISC_ID, new Long(getLdiscId()));
    }

    protected void setPk(HashMap pk) {
        setLdiscId(Long.parseLong((String)pk.get(LDISC_ID)));
        setLdiscId(Long.parseLong((String)pk.get(LDISC_ID)));
        setPk();
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatLevelsDiscountsUsersDO());
    }

    public void setLdiscId(long ldiscId) {
        put(LDISC_ID, new Double(ldiscId));
    }
    
   
  
    public long getLdiscId() {
        Double lTmp = (Double)get(LDISC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
   public void setUserId(String userId){
       put(USER_ID, new String(userId));
   }
   
   public String getUserId(){
       return (String)get(USER_ID);
   }

   
}
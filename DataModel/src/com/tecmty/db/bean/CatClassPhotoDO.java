package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CatClassPhotoDO extends DataObject{
    private static final String CLASS_NAME = "com.tecmty.bean.CatClassPhotoDO"; // nombre de la clase que estamos haciendo con todo y paquete
    
    private static final String DO_SCHEMA = Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = "CAT_CLASS_PHOTO"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE; // concatenacion del usuario y tabla
    
         // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!    
    private static final String CCP_ID = "CCP_ID";
    private static final String CCP_DESCRIPTION = "CCP_DESCRIPTION";
    private static final String CCP_STATUS = "CCP_STATUS";
    
    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = 
    { CCP_ID, CCP_DESCRIPTION , CCP_STATUS  };
    
    // variable que guarda la llave primaria
    private HashMap pk;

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
        setCcpId(Long.parseLong((String)pk.get(CCP_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CCP_ID, new Long(getCcpId()));
    }

    public HashMap getPk() {
        return pk;
    }
    public void setCcpId(long biltf) {
        put(CCP_ID, new Double(biltf));
    }

    public long getCcpId() {
        Double lTmp = (Double)get(CCP_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    /*public void setCcpId(long ccp_description) {
        put(CCP_ID, new Long(ccp_description));
    }*/
    public void setCcpDescription(String ccp_description) {
        put(CCP_DESCRIPTION, ccp_description);
    }

    public String getCcpDescription() {
        return (String)get(CCP_DESCRIPTION);
    }
    public void setCcpStatus(String ccp_status) {
        put(CCP_STATUS, ccp_status);
    }

    public String getCcpStatus() {
        return (String)get(CCP_STATUS);
    }
    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatClassPhotoDO());
    }
}
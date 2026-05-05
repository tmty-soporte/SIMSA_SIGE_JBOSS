package com.tecmty.db.bean;

import com.tecmty.db.DataObject;
import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CatBillingTypeDO extends DataObject {
   
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatBillingTypeDO"; // nombre de la clase que estamos haciendo con todo y paquete
    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_BILLING_TYPE"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla
    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
     private static final String BILLING_TYPE_ID   = "BILLING_TYPE_ID";
     private static final String BILLING_TYPE_DESCRIPTION = "BILLING_TYPE_DESCRIPTION";
     private static final String BILLING_TYPE_STATUS = "BILLING_TYPE_STATUS";

    private static final String[] fields = 
    {  BILLING_TYPE_ID,BILLING_TYPE_DESCRIPTION,BILLING_TYPE_STATUS};

    private HashMap pk;
    
    public CatBillingTypeDO() {}
    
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
            pk.put(BILLING_TYPE_ID, new Long(getBillingTypeId()));
        }

        protected void setPk(HashMap pk) {
            setBillingTypeId(Long.parseLong((String)pk.get(BILLING_TYPE_ID)));
            setPk();
        }

        public static DataObject buildFromDO(HashMap hmOrg) {
            return buildFromDO(hmOrg, new CatBillingTypeDO());
        }
        
    public long getBillingTypeId() {
        Double lTmp = (Double)get(BILLING_TYPE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0;
    }

    public void setBillingTypeId(long billingTypeId) {
        put(BILLING_TYPE_ID, new Double(billingTypeId));
    }
    
    
    public String getBillingTypeDescription() {
        return (String)get(BILLING_TYPE_DESCRIPTION);
    }

    public void setBillingTypeDescription(String billingTypeDescription) {
        put(BILLING_TYPE_DESCRIPTION, billingTypeDescription);
    }
    
    
    public String getBillingTypeStatus() {
        return (String)get(BILLING_TYPE_STATUS);
    }

    public void setBillingTypeStatus(String billingTypeStatus) {
        put(BILLING_TYPE_STATUS, billingTypeStatus);
    } 
   
}

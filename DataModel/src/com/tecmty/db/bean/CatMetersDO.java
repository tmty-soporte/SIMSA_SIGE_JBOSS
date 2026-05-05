package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatMetersDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CatMetersDO"; // nombre de la clase que estamos haciendo con todo y paquete

    private static final String DO_SCHEMA = 
        Constants.DO_SCHEMA; // usuario de la base de datos
    private static final String DO_TABLE = 
        "CAT_METERS"; // nombre de la tabla que estamos modelando
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : 
        DO_TABLE; // concatenacion del usuario y tabla

    // lista de los nombres de los campos dentro de la tabla, deben ir en mayusculas!!!
    private static final String MET_ID = "MET_ID";
    private static final String MBR_ID="MBR_ID";
    private static final String DMT_ID = "DMT_ID";
    private static final String MET_INVOICE = "MET_INVOICE";
    private static final String MTS_ID = "MTS_ID";
    private static final String MET_PO = "MET_PO";
    private static final String MET_INVOICE_DATE = "MET_INVOICE_DATE";
    private static final String MET_CREATED_DATE = "MET_CREATED_DATE";
    private static final String MET_COMMENTS = "MET_COMMENTS";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String MTYP_ID = "MTYP_ID";
    private static final String MET_CAP_MAX = "MET_CAP_MAX";
   
    
    // arreglo con los nombres de los campos dentro de la tabla, sirve para definir que campos estan en la tabla
    private static final String[] fields = { MET_ID,MBR_ID,DMT_ID,MET_INVOICE,MTS_ID,MET_PO,MET_INVOICE_DATE,MET_CREATED_DATE,
    MET_COMMENTS,LAST_UPDATE_DATETIME,LAST_UPDATE_USER,MTYP_ID,MET_CAP_MAX};

    // variable que guarda la llave primaria
    private HashMap pk;

    public CatMetersDO() {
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

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatMetersDO());
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(MET_ID, new String(getMetId()));
        pk.put(MBR_ID, new Long(getMbrId()));
    }

    protected void setPk(HashMap pk) {
        this.setMetId(String.valueOf(pk.get(MET_ID)));
        this.setMbrId(Long.parseLong((String)pk.get(MBR_ID)));
       
        setPk();
    }

    
    public void setMetId(String metId) {
        put(MET_ID, new String(metId));
    }

    public String getMetId() {
        String sTmp = (String)get(MET_ID);
        if (sTmp != null)
            return sTmp;
        return null;
    }
    
    public void setMbrId(long mbrId) {
        put(MBR_ID, new Double(mbrId));
    }

    public long getMbrId() {
        Double lTmp = (Double)get(MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }



    public void setDmtId(long dmtId) {
        put(DMT_ID, new Double(dmtId));
    }

    public long getDmtId() {
        Double lTmp = (Double)get(DMT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMetInvoice(String metInvoice) {
        put(MET_INVOICE, metInvoice);
    }

    public String getMetInvoice() {
        return (String)get(MET_INVOICE);
    }
    
    public void setMtsId(long mtsId){
        put(MTS_ID, new Double(mtsId));
       
    }
    public long getMtsId() {
        Double lTmp = (Double)get(MTS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMetPo(long metPo) {
        put(MET_PO, new Double (metPo));
    }

    public long getMetPo() {
        Double lTmp = (Double)get(MET_PO);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMetInvoiceDate(Date metInvoiceDate) {
        put(MET_INVOICE_DATE, metInvoiceDate);
    }

    public Date getMetInvoiceDate() {
        Date dTmp = (Date)get(MET_INVOICE_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setMetCreatedDate(Date metCreatedDate) {
        put(MET_CREATED_DATE, metCreatedDate);
    }

    public Date getMetCreatedDate() {
        Date dTmp = (Date)get(MET_CREATED_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setMetComments(String metComments) {
        put(MET_COMMENTS, metComments);
    }

    public String getMetComments() {
        return (String)get(MET_COMMENTS);
    }
   
    public void setLastUpdateDatetime(Date LastUpdateDatetime) {
        put(LAST_UPDATE_DATETIME, LastUpdateDatetime);
    }

    public Date getLastUpdateDatetime() {
        Date dTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (dTmp != null)
            return dTmp;
        return null;
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setMtypId(long mtypId) {
        put(MTYP_ID, new Double(mtypId));
    }

    public long getMtypId() {
        Double lTmp = (Double)get(MTYP_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


        public void setMetCapMax(long metCapMax) {
            put(MET_CAP_MAX, new Double(metCapMax));
        }

        public long getMetCapMax() {
            Double lTmp = (Double)get(MET_CAP_MAX);
            if (lTmp != null)
                return lTmp.longValue();
            return 0L;
        }

   
}

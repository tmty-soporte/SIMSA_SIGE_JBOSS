package com.tecmty.db.bean;
import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class SaveXmlInvoiceDO extends DataObject {

    private static final String CLASS_NAME = "com.tecmty.bean.SaveXmlInvoiceDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "SAVE_XML_INVOICE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
       
    private static final String ACC_ID = "ACC_ID";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String FOL_ID = "FOL_ID";
    private static final String XML_ID = "XML_ID";
    private static final String XML_TEXT = "XML_TEXT";
    private static final String CADENA_ORIGINAL = "CADENA_ORIGINAL";
    private static final String INSYS_ID = "INSYS_ID";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String USER_SERVICE = "USER_SERVICE";
    private static final String PASS_SERVICE = "PASS_SERVICE";
    private static final String URL_WS = "URL_WS";
    private static final String URI_SERVER = "URI_SERVER";
    
    private static final String[] fields = 
    {ACC_ID, CCC_PERIOD, FOL_ID, XML_ID, XML_TEXT, CADENA_ORIGINAL, INSYS_ID,CREATED_USER,CREATED_DATETIME,USER_SERVICE,PASS_SERVICE,URL_WS,URI_SERVER};

    private HashMap pk;

    public SaveXmlInvoiceDO() {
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
        setXmlId(String.valueOf(pk.get(XML_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(XML_ID, new Long(getRelationId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new RelationShipUuidDO());
    }

    public long getRelationId() {
        Double lTmp = (Double)get(XML_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRelationId(long relationId) {
        put(XML_ID, new Double(relationId));
    }

    public String getXmlId() {
        return (String)get(XML_ID);
    }
    public void setXmlId(String xml_Id) {
        put(XML_ID, xml_Id);
    }

    public String getXmlText() {
        return (String)get(XML_TEXT);
    }


    public void setXmlText(String XmlText) {
        put(XML_TEXT, XmlText);
    }
 
    public String getCadenaOriginal() {
        return (String)get(CADENA_ORIGINAL);
    }
    
    public void setCadenaOriginal(String cadenaOriginal) {
        put(CADENA_ORIGINAL, cadenaOriginal);
    }
 
    public long getInsysId() {
        Double lTmp = (Double)get(INSYS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setInsysId(long InsysId) {
        put(INSYS_ID, new Double(InsysId));
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }
    
    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }
    

    public void setCreatedDatetime(Date createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
    }
    
    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    public void setUsrServ(String user_service) {
        put(USER_SERVICE, user_service);
    }


    public String getUsrServ() {
        return (String)get(USER_SERVICE);
    }
    public void setPassSrv(String PassSrv) {
        put(PASS_SERVICE, PassSrv);
    }
    public String getPassSrv() {
        return (String)get(PASS_SERVICE);
    }

    public String getUrlWs() {
        return (String)get(URL_WS);
    }
    public void setUrlWs(String UrlWs) {
        put(URL_WS, UrlWs);
    }
    public String getUriSrv() {
        return (String)get(URI_SERVER);
    }
    public void setUriSrv(String UriSrv) {
        put(URI_SERVER, UriSrv);
    }

    public String getCccPeriod() {
        return (String)get(CCC_PERIOD);
    }


    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
    }
    
    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getFolId() {
        Double lTmp = (Double)get(FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
   
    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }   
}

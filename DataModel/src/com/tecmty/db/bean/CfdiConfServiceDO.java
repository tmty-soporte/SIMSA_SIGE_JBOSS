package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CfdiConfServiceDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CfdiConfServiceDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CFDI_LOG_ERROR";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String INSYS_ID = "INSYS_ID";
    private static final String USER_SERVICE = "USER_SERVICE";
    private static final String PASSWORD_SERVICE = "PASSWORD_SERVICE";
    private static final String URL_WEBSERVICE = "URL_WEBSERVICE";
    private static final String URI_SERVER = "URI_SERVER";


    private static final String[] fields = 
    { INSYS_ID, USER_SERVICE, PASSWORD_SERVICE, URL_WEBSERVICE, URI_SERVER, };

    private HashMap pk;

    public CfdiConfServiceDO() {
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
        setInsysId(Long.parseLong((String)pk.get(INSYS_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(INSYS_ID, new Long(getInsysId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CfdiConfServiceDO());
    }

    public long getInsysId() {
        Double dTmp = (Double)get(INSYS_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setInsysId(long insysId) {
        put(INSYS_ID, new Double(insysId));
    }

    public String getUserService() {
        return (String)get(USER_SERVICE);
    }

    public void setUserService(String userService) {
        put(USER_SERVICE, userService);
    }

    public String getPasswordService() {
        return (String)get(PASSWORD_SERVICE);
    }

    public void setPasswordService(String passwordService) {
        put(PASSWORD_SERVICE, passwordService);
    }

    public String getUrlWebservice() {
        return (String)get(URL_WEBSERVICE);
    }

    public void setUrlWebservice(String urlWebservice) {
        put(URL_WEBSERVICE, urlWebservice);
    }

    public String getUriServer() {
        return (String)get(URI_SERVER);
    }

    public void setUriServer(String uriServer) {
        put(URI_SERVER, uriServer);
    }

}

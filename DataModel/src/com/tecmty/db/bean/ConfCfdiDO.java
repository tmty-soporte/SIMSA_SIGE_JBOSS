package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class ConfCfdiDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.db.bean.ConfCfdiDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CFDI_CONF_SERVICE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String INSYS_ID = "INSYS_ID";
    private static final String USER_SERVICE = "USER_SERVICE";
    private static final String PASSWORD_SERVICE = "PASSWORD_SERVICE";
    private static final String URL_WEBSERVICE = "URL_WEBSERVICE";
    private static final String URI_SERVER = "URI_SERVER";
    private static final String[] fields = 
    { INSYS_ID, USER_SERVICE, PASSWORD_SERVICE, URL_WEBSERVICE, URI_SERVER };

    private HashMap pk;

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
        pk.put(INSYS_ID, new Long(getINSYS_ID()));

    }

    protected void setPk(HashMap pk) {
        setINSYS_ID(Long.parseLong((String)pk.get(INSYS_ID)));
    }

    public long getINSYS_ID() {
        Double long_temporal = (Double)get(INSYS_ID);
        if (long_temporal != null)
            return long_temporal.longValue();
        return 0L;
    }

    public void setINSYS_ID(long INSYS_ID) {
        put(this.INSYS_ID, new Double(INSYS_ID));
    }

    public String getUSER_SERVICE() {
        return (String)get(USER_SERVICE);
    }

    public void setUSER_SERVICE(String USER_SERVICE) {
        put(this.USER_SERVICE, USER_SERVICE);
    }

    public String getPASSWORD_SERVICE() {
        return (String)get(PASSWORD_SERVICE);
    }

    public void setPASSWORD_SERVICE(String PASSWORD_SERVICE) {
        put(this.PASSWORD_SERVICE, PASSWORD_SERVICE);
    }

    public String getURL_WEBSERVICE() {
        return (String)get(URL_WEBSERVICE);
    }

    public void setURL_WEBSERVICE(String URL_WEBSERVICE) {
        put(this.URL_WEBSERVICE, URL_WEBSERVICE);
    }

    public String getURI_SERVER() {
        return (String)get(URI_SERVER);
    }

    public void setURI_SERVER(String URI_SERVER) {
        put(this.URI_SERVER, URI_SERVER);
    }

    public static DataObject buildFromDO(HashMap hashMap) {
        return buildFromDO(hashMap, (ConfCfdiDO)null);
    }

}

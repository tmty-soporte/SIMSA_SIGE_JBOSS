package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;

public class ConfCfdiForm extends FormBase {
    private String INSYS_ID, USER_SERVICE, PASSWORD_SERVICE, URL_WEBSERVICE, URI_SERVER;
    private String INSYS_ID4E, USER_SERVICE4E, PASSWORD_SERVICE4E, URL_WEBSERVICE4E, URI_SERVER4E;
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        INSYS_ID = USER_SERVICE = PASSWORD_SERVICE = URL_WEBSERVICE = URI_SERVER = null;
        INSYS_ID4E = USER_SERVICE4E = PASSWORD_SERVICE4E = URL_WEBSERVICE4E = URI_SERVER4E = null;
    }

    public String getINSYS_ID() {
        return INSYS_ID;
    }

    public void setINSYS_ID(String INSYS_ID) {
        this.INSYS_ID = INSYS_ID;
    }

    public String getUSER_SERVICE() {
        return USER_SERVICE;
    }

    public void setUSER_SERVICE(String USER_SERVICE) {
        this.USER_SERVICE = USER_SERVICE;
    }

    public String getPASSWORD_SERVICE() {
        return PASSWORD_SERVICE;
    }

    public void setPASSWORD_SERVICE(String PASSWORD_SERVICE) {
        this.PASSWORD_SERVICE = PASSWORD_SERVICE;
    }

    public String getURL_WEBSERVICE() {
        return URL_WEBSERVICE;
    }

    public void setURL_WEBSERVICE(String URL_WEBSERVICE) {
        this.URL_WEBSERVICE = URL_WEBSERVICE;
    }

    public String getURI_SERVER() {
        return URI_SERVER;
    }

    public void setURI_SERVER(String URI_SERVER) {
        this.URI_SERVER = URI_SERVER;
    }

    public String getINSYS_ID4E() {
        return INSYS_ID4E;
    }

    public void setINSYS_ID4E(String INSYS_ID4E) {
        this.INSYS_ID4E = INSYS_ID4E;
    }

    public String getUSER_SERVICE4E() {
        return USER_SERVICE4E;
    }

    public void setUSER_SERVICE4E(String USER_SERVICE4E) {
        this.USER_SERVICE4E = USER_SERVICE4E;
    }

    public String getPASSWORD_SERVICE4E() {
        return PASSWORD_SERVICE4E;
    }

    public void setPASSWORD_SERVICE4E(String PASSWORD_SERVICE4E) {
        this.PASSWORD_SERVICE4E = PASSWORD_SERVICE4E;
    }

    public String getURL_WEBSERVICE4E() {
        return URL_WEBSERVICE4E;
    }

    public void setURL_WEBSERVICE4E(String URL_WEBSERVICE4E) {
        this.URL_WEBSERVICE4E = URL_WEBSERVICE4E;
    }

    public String getURI_SERVER4E() {
        return URI_SERVER4E;
    }

    public void setURI_SERVER4E(String URI_SERVER4E) {
        this.URI_SERVER4E = URI_SERVER4E;
    }
}

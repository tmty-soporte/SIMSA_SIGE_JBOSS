package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatNivelesDescuentosUsuariosForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String ldiscId;
    private String ldiscId4e;
    private String ldiscIdAux;
    private String userId;
    private String userIdAux;
    private String userId4e;
    private String name;
    private String name4e;
    private String lastName1;
    private String lastName14e;
    private String lastName2;
    private String lastName24e;
    private String ldiscDescription;
    private String ldiscDescription4e;
    
    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

       
        ldiscId4e = null;
        userId4e = null;
        name4e= null;
        lastName14e = null;
        lastName24e = null;
        ldiscDescription4e = null;
        setAxn(null);
        
    }


    public void setLdiscId(String ldiscId) {
        this.ldiscId = ldiscId;
    }

    public String getLdiscId() {
        return ldiscId;
    }

    public void setLdiscId4e(String ldiscId4e) {
        this.ldiscId4e = ldiscId4e;
    }

    public String getLdiscId4e() {
        return ldiscId4e;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId4e(String userId4e) {
        this.userId4e = userId4e;
    }

    public String getUserId4e() {
        return userId4e;
    }

  
    public void setLastName1(String lastName1) {
        this.lastName1 = lastName1;
    }

    public String getLastName1() {
        return lastName1;
    }

    public void setLastName14e(String lastName14e) {
        this.lastName14e = lastName14e;
    }

    public String getLastName14e() {
        return lastName14e;
    }

    public void setLastName2(String lastName2) {
        this.lastName2 = lastName2;
    }

    public String getLastName2() {
        return lastName2;
    }

    public void setLastName24e(String lastName24e) {
        this.lastName24e = lastName24e;
    }

    public String getLastName24e() {
        return lastName24e;
    }

    public void setLdiscDescription(String ldiscDescription) {
        this.ldiscDescription = ldiscDescription;
    }

    public String getLdiscDescription() {
        return ldiscDescription;
    }

    public void setLdiscDescription4e(String ldiscDescription4e) {
        this.ldiscDescription4e = ldiscDescription4e;
    }

    public String getLdiscDescription4e() {
        return ldiscDescription4e;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName4e(String name4e) {
        this.name4e = name4e;
    }

    public String getName4e() {
        return name4e;
    }

    public void setLdiscIdAux(String ldiscIdAux) {
        this.ldiscIdAux = ldiscIdAux;
    }

    public String getLdiscIdAux() {
        return ldiscIdAux;
    }

    public void setUserIdAux(String userIdAux) {
        this.userIdAux = userIdAux;
    }

    public String getUserIdAux() {
        return userIdAux;
    }
}


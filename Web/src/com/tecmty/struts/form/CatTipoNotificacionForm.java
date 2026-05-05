package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatTipoNotificacionForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String id;
    private String description;
    private String id4e;
    private String description4e;
    private String status;
    private String status4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        id4e = null;
        description4e = null;
        setAxn(null);
        status4e = null;
    }


    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getStatus() {
        return status;
    }
    

    public void setId4e(String id4e) {
        this.id4e = id4e;
    }

    public String getId4e() {
        return id4e;
    }

    public void setDescription4e(String description4e) {
        this.description4e = description4e;
    }

    public String getDescription4e() {
        return description4e;
    }
    
    public void setStatus4e(String status4e) {
        this.status4e = status4e;
    }

    public String getStatus4e() {
        return status4e;
    }
}


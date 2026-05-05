package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class TypePermissionsForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String permisoId;
    private String permisoName;
    private String permisoDescription;
    private String permisoId4e;
    private String permisoName4e;
    private String permisoDescription4e;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setPermisoId(String permisoId) {
        this.permisoId = permisoId;
    }

    public String getPermisoId() {
        return permisoId;
    }

    public void setPermisoName(String permisoName) {
        this.permisoName = permisoName;
    }

    public String getPermisoName() {
        return permisoName;
    }

    public void setPermisoDescription(String permisoDescription) {
        this.permisoDescription = permisoDescription;
    }

    public String getPermisoDescription() {
        return permisoDescription;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        permisoId4e = null;
        permisoName4e = null;
        permisoDescription4e = null;
        setAxn(null);
    }

    public void setPermisoId4e(String permisoId4e) {
        this.permisoId4e = permisoId4e;
    }

    public String getPermisoId4e() {
        return permisoId4e;
    }

    public void setPermisoName4e(String permisoName4e) {
        this.permisoName4e = permisoName4e;
    }

    public String getPermisoName4e() {
        return permisoName4e;
    }

    public void setPermisoDescription4e(String permisoDescription4e) {
        this.permisoDescription4e = permisoDescription4e;
    }

    public String getPermisoDescription4e() {
        return permisoDescription4e;
    }
}


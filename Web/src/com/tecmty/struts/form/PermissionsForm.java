package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class PermissionsForm extends FormBase {
    private static Log log = LogFactory.getLog(PermissionsForm.class);

    private String rolId;
    private String permisoId;
    private String funcId;
    private String rolId4e;
    private String permisoId4e;
    private String funcId4e;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setRolId(String rolId) {
        this.rolId = rolId;
    }

    public String getRolId() {
        return rolId;
    }

    public void setPermisoId(String permisoId) {
        this.permisoId = permisoId;
    }

    public String getPermisoId() {
        return permisoId;
    }

    public void setFuncId(String funcId) {
        this.funcId = funcId;
    }

    public String getFuncId() {
        return funcId;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        permisoId = null;
        funcId = null;
        rolId = null;
        setAxn(null);
    }

    public void setRolId4e(String rolId4e) {
        this.rolId4e = rolId4e;
    }

    public String getRolId4e() {
        return rolId4e;
    }

    public void setPermisoId4e(String permisoId4e) {
        this.permisoId4e = permisoId4e;
    }

    public String getPermisoId4e() {
        return permisoId4e;
    }

    public void setFuncId4e(String funcId4e) {
        this.funcId4e = funcId4e;
    }

    public String getFuncId4e() {
        return funcId4e;
    }
}

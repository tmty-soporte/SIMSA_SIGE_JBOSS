package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class FuncxPermissionsForm extends FormBase {
    private static Log log = LogFactory.getLog(FuncxPermissionsForm.class);

    private String permisoId;
    private String funcId;
    private String permisoId4e;
    private String funcId4e;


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

    public void setFuncId(String funcId) {
        this.funcId = funcId;
    }

    public String getFuncId() {
        return funcId;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        permisoId4e = null;
        funcId4e = null;
        setAxn(null);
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

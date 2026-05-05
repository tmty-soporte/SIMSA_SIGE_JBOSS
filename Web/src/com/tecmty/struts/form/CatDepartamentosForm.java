package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatDepartamentosForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String deptId;
    private String deptId4e;
    private String deptName;
    private String deptName4e;   


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

       deptId4e = null;
       deptName4e = null;
        setAxn(null);
       
    }


    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId4e(String deptId4e) {
        this.deptId4e = deptId4e;
    }

    public String getDeptId4e() {
        return deptId4e;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName4e(String deptName4e) {
        this.deptName4e = deptName4e;
    }

    public String getDeptName4e() {
        return deptName4e;
    }
}


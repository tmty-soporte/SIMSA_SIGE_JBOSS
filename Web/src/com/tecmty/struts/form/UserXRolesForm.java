package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;


public class UserXRolesForm extends FormBase{
    private String user;
    private String rol;
    private String status;
    private String user4e;
    private String rol4e;
    private String status4e;
    private String userH;
    private String rolH;
    
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        request.setAttribute("axnValue",getAxn());
        super.reset(mapping, request);
        user4e=null;
        rol4e=null;
        status4e=null;
        setAxn(null);
    }


  

    public void setUser(String user) {
        this.user = user;
    }

    public String getUser() {
        return user;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getRol() {
        return rol;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setUser4e(String user4e) {
        this.user4e = user4e;
    }

    public String getUser4e() {
        return user4e;
    }

    public void setRol4e(String rol4e) {
        this.rol4e = rol4e;
    }

    public String getRol4e() {
        return rol4e;
    }

    public void setStatus4e(String status4e) {
        this.status4e = status4e;
    }

    public String getStatus4e() {
        return status4e;
    }

    public void setUserH(String userH) {
        this.userH = userH;
    }

    public String getUserH() {
        return userH;
    }

    public void setRolH(String rolH) {
        this.rolH = rolH;
    }

    public String getRolH() {
        return rolH;
    }
}

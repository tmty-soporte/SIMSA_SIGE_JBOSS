package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;

public class PermisosForm extends FormBase{
       private String rolId;
        private String modId;
        private String scrId;
        private String tperId; 
    private String status;
    private String rolName4e;
     private String modId4e;
     private String scrId4e;
     private String tperId4e; 
    private String[] tperIdAssign4e;
    private String rolId4e;
    private String status4e;
     private String rolNameOld4e;
     private String cbId4e;
     
    private String rol;
    private String permiso;
    private String funcionalidad;
        
        
        public void reset(ActionMapping mapping, HttpServletRequest request) {
            request.setAttribute("axnValue",getAxn());
            super.reset(mapping, request);
            rolName4e=null;
            modId4e=null;
            scrId4e=null;
            tperId4e=null; 
            status4e=null; 
            setAxn(null);
            tperIdAssign4e=null;
        }

   

    public void setRolId(String rolId) {
        this.rolId = rolId;
    }

    public String getRolId() {
        return rolId;
    }

    public void setModId(String modId) {
        this.modId = modId;
    }

    public String getModId() {
        return modId;
    }

    public void setScrId(String scrId) {
        this.scrId = scrId;
    }

    public String getScrId() {
        return scrId;
    }

    public void setTperId(String tperId) {
        this.tperId = tperId;
    }

    public String getTperId() {
        return tperId;
    }

   

    public void setModId4e(String modId4e) {
        this.modId4e = modId4e;
    }

    public String getModId4e() {
        return modId4e;
    }

    public void setScrId4e(String scrId4e) {
        this.scrId4e = scrId4e;
    }

    public String getScrId4e() {
        return scrId4e;
    }

    public void setTperId4e(String tperId4e) {
        this.tperId4e = tperId4e;
    }

    public String getTperId4e() {
        return tperId4e;
    }

    public void setRolName4e(String rolName4e) {
        this.rolName4e = rolName4e;
    }

    public String getRolName4e() {
        return rolName4e;
    }

    public void setRolId4e(String rolId4e) {
        this.rolId4e = rolId4e;
    }

    public String getRolId4e() {
        return rolId4e;
    }

    public void setStatus4e(String status4e) {
        this.status4e = status4e;
    }

    public String getStatus4e() {
        return status4e;
    }

    public void setRolNameOld4e(String rolNameOld4e) {
        this.rolNameOld4e = rolNameOld4e;
    }

    public String getRolNameOld4e() {
        return rolNameOld4e;
    }

    public void setCbId4e(String cbId4e) {
        this.cbId4e = cbId4e;
    }

    public String getCbId4e() {
        return cbId4e;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getRol() {
        return rol;
    }

    public void setPermiso(String permiso) {
        this.permiso = permiso;
    }

    public String getPermiso() {
        return permiso;
    }

    public void setFuncionalidad(String funcionalidad) {
        this.funcionalidad = funcionalidad;
    }

    public String getFuncionalidad() {
        return funcionalidad;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setTperIdAssign4e(String[] tperIdAssign4e) {
        this.tperIdAssign4e = tperIdAssign4e;
    }

    public String[] getTperIdAssign4e() {
        return tperIdAssign4e;
    }
}

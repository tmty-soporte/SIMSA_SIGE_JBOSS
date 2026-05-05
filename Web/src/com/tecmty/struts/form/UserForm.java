package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class UserForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String userId;
    private String password;
    private String nombre;
    private String apPaterno;
    private String apMaterno;
    private String status;
    private String fechaIn;
    private String mail;
    private String statusAplicacion;
    private String tituloTrabajo;
    private String departamento;
    private String tipoEmpleado;
    private String rolId;
    private String userId4e;
    private String password4e;
    private String nombre4e;
    private String apPaterno4e;
    private String apMaterno4e;
    private String status4e;
    private String fechaIn4e;
    private String mail4e;
    private String statusAplicacion4e;
    private String tituloTrabajo4e;
    private String departamento4e;
    private String tipoEmpleado4e;
    private String rolId4e;
     private String pass4e;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        request.setAttribute("axnValue",getAxn());
        super.reset(mapping, request);
        userId4e = null;
        password4e = null;
        nombre4e = null;
        apPaterno4e = null;
        apMaterno4e = null;
        status4e = null;
        fechaIn4e = null;
        mail4e = null;
        statusAplicacion4e = null;
        tituloTrabajo4e = null;
        departamento4e = null;
        tipoEmpleado4e = null;
        rolId4e=null;
        pass4e=null;
        setAxn(null);
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setApPaterno(String apPaterno) {
        this.apPaterno = apPaterno;
    }

    public String getApPaterno() {
        return apPaterno;
    }

    public void setApMaterno(String apMaterno) {
        this.apMaterno = apMaterno;
    }

    public String getApMaterno() {
        return apMaterno;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setFechaIn(String fechaIn) {
        this.fechaIn = fechaIn;
    }

    public String getFechaIn() {
        return fechaIn;
    }

    public void setUserId4e(String userId4e) {
        this.userId4e = userId4e;
    }

    public String getUserId4e() {
        return userId4e;
    }

    public void setPassword4e(String password4e) {
        this.password4e = password4e;
    }

    public String getPassword4e() {
        return password4e;
    }

    public void setNombre4e(String nombre4e) {
        this.nombre4e = nombre4e;
    }

    public String getNombre4e() {
        return nombre4e;
    }

    public void setApPaterno4e(String apPaterno4e) {
        this.apPaterno4e = apPaterno4e;
    }

    public String getApPaterno4e() {
        return apPaterno4e;
    }

    public void setApMaterno4e(String apMaterno4e) {
        this.apMaterno4e = apMaterno4e;
    }

    public String getApMaterno4e() {
        return apMaterno4e;
    }

    public void setStatus4e(String status4e) {
        this.status4e = status4e;
    }

    public String getStatus4e() {
        return status4e;
    }

    public void setFechaIn4e(String fechaIn4e) {
        this.fechaIn4e = fechaIn4e;
    }

    public String getFechaIn4e() {
        return fechaIn4e;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getMail() {
        return mail;
    }

    public void setStatusAplicacion(String statusAplicacion) {
        this.statusAplicacion = statusAplicacion;
    }

    public String getStatusAplicacion() {
        return statusAplicacion;
    }

    public void setTituloTrabajo(String tituloTrabajo) {
        this.tituloTrabajo = tituloTrabajo;
    }

    public String getTituloTrabajo() {
        return tituloTrabajo;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setTipoEmpleado(String tipoEmpleado) {
        this.tipoEmpleado = tipoEmpleado;
    }

    public String getTipoEmpleado() {
        return tipoEmpleado;
    }

    public void setMail4e(String mail4e) {
        this.mail4e = mail4e;
    }

    public String getMail4e() {
        return mail4e;
    }

    public void setStatusAplicacion4e(String statusAplicacion4e) {
        this.statusAplicacion4e = statusAplicacion4e;
    }

    public String getStatusAplicacion4e() {
        return statusAplicacion4e;
    }

    public void setTituloTrabajo4e(String tituloTrabajo4e) {
        this.tituloTrabajo4e = tituloTrabajo4e;
    }

    public String getTituloTrabajo4e() {
        return tituloTrabajo4e;
    }

    public void setDepartamento4e(String departamento4e) {
        this.departamento4e = departamento4e;
    }

    public String getDepartamento4e() {
        return departamento4e;
    }

    public void setTipoEmpleado4e(String tipoEmpleado4e) {
        this.tipoEmpleado4e = tipoEmpleado4e;
    }

    public String getTipoEmpleado4e() {
        return tipoEmpleado4e;
    }

  

    public void setRolId(String rolId) {
        this.rolId = rolId;
    }

    public String getRolId() {
        return rolId;
    }

    public void setRolId4e(String rolId4e) {
        this.rolId4e = rolId4e;
    }

    public String getRolId4e() {
        return rolId4e;
    }

    public void setPass4e(String pass4e) {
        this.pass4e = pass4e;
    }

    public String getPass4e() {
        return pass4e;
    }
}

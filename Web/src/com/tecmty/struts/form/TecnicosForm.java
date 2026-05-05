package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class TecnicosForm extends FormBase {
    private static Log log = LogFactory.getLog(TecnicosForm.class);

    private String tchnId;
    private String tchnId4e;
    private String userId;
    private String userId4e;
    private String tchnStatus;
    private String tchnStatus4e;
    private String nombre;
    private String nombre4e;
    private String lastName1;
    private String lastName14e;
    private String lastName2;
    private String lastName24e;
    private String status;
    private String status4e;
    


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        tchnId4e = null;
        userId4e = null;
        tchnStatus4e = null;
        nombre4e = null;
        lastName14e = null;
        lastName24e = null;
        status4e = null;
        setAxn(null);
    }


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setTchnId(String tchnId) {
        this.tchnId = tchnId;
    }

    public String getTchnId() {
        return tchnId;
    }
    public void setTchnId4e(String tchnId4e) {
        this.tchnId4e = tchnId4e;
    }

    public String getTchnId4e() {
        return tchnId4e;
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

    public void setTchnStatus(String tchnStatus) {
        this.tchnStatus = tchnStatus;
    }

    public String getTchnStatus() {
        return tchnStatus;
    }
    public void setTchnStatus4e(String tchnStatus4e) {
        this.tchnStatus4e = tchnStatus4e;
    }

    public String getTchnStatus4e() {
        return tchnStatus4e;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre4e(String nombre4e) {
        this.nombre4e = nombre4e;
    }

    public String getNombre4e() {
        return nombre4e;
    }
    public void setLastName1(String lastname1) {
        this.lastName1 = lastname1;
    }

    public String getLastName1() {
        return lastName1;
    }
    public void setLastName14e(String lastname14e) {
        this.lastName14e = lastname14e;
    }

    public String getLastName14e() {
        return lastName14e;
    }
    public void setLastName2(String lastname2) {
        this.lastName2 = lastname2;
    }

    public String getLastName2() {
        return lastName2;
    }
    public void setLastName24e(String lastname24e) {
        this.lastName24e = lastname24e;
    }

    public String getLastName24e() {
        return lastName24e;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus4e(String status4e) {
        this.status4e = status4e;
    }

    public String getConStatus4e() {
        return status4e;
    }

  
}

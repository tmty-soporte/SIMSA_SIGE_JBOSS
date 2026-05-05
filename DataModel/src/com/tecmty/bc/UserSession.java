package com.tecmty.bc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class UserSession {

    private int pageSize;
    private String userId;
    private List permisos;
    private long department;
    private String depName;
    private long jobTitle;
    private String jobTitleName;
    private List menu;
    private List roles;
    private List accesos;
    private String ubicationPage;
    private HashMap hashUbications;

    public UserSession() {
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPermisos(List permisos) {
        this.permisos = permisos;
    }

    public void setDepartment(long department) {
        this.department = department;
    }

    public long getDepartment() {
        return department;
    }

    public void setDepName(String depName) {
        this.depName = depName;
    }

    public String getDepName() {
        return depName;
    }

    public void setJobTitle(long jobTitle) {
        this.jobTitle = jobTitle;
    }

    public long getJobTitle() {
        return jobTitle;
    }

    public void setJobTitleName(String jobTitleName) {
        this.jobTitleName = jobTitleName;
    }

    public String getJobTitleName() {
        return jobTitleName;
    }

    public void setMenu(List menu) {
        this.menu = menu;
    }

    public List getMenu() {
        return menu;
    }

    /** 
     * Obtiene la lista de permisos que el usuario tiene asignados para una accion en struts determinada
     * 
     * @param sPath El nombre de la accion en struts que se trata de ejecutar
     * @return la lista de permisos 
     */
    public List getPermisos(String sPath) {
        return getPermisos(sPath, null, null);
    }

    /** 
     * Obtiene la lista de permisos que el usuario tiene asignados para una accion en struts y subaccion determinada
     * 
     * @param sPath El nombre de la accion en struts que se trata de ejecutar
     * @param sAction El nombre de la subaccion dentro de la forma que se trata de ejecutar
     * @return la lista de permisos 
     */
    public List getPermisos(String sPath, String sAction) {
        return getPermisos(sPath, sAction, null);
    }

    /** 
     * Obtiene la lista de permisos que el usuario tiene asignados para una accion en struts y subaccion determinada
     * 
     * @param sPath El nombre de la accion en struts que se trata de ejecutar
     * @param sAction El nombre de la subaccion dentro de la forma que se trata de ejecutar
     * @param sFunc El nombre de la funcionalidad dentro de la pagina que se va a desplegar
     * @return la lista de permisos 
     */
    public List getPermisos(String sPath, String sAction, String sFunc) {
        List lRet = new ArrayList();

        // la cadena de permiso viene con el formato: path:accion:funcionalidad
        StringBuffer sbPermiso = new StringBuffer(sPath);
        if (sAction != null && sAction.length() != 0)
            sbPermiso.append(":").append(sAction);
        if (sFunc != null && sFunc.length() != 0)
            sbPermiso.append(":").append(sFunc);
        String sPermiso = sbPermiso.toString();
        for (Iterator i = permisos.iterator(); i.hasNext(); ) {
            String sTmp = (String)((HashMap)i.next()).get("PERMISO");
            if (sTmp.startsWith(sPermiso))
                lRet.add(sTmp);
        }
        return lRet;
    }

    public void setRoles(List roles) {
        this.roles = roles;
    }

    public List getRoles() {
        return roles;
    }

    public void setAccesos(List accesos) {
        this.accesos = accesos;
    }

    public List getAccesos(String sPath) {
        return getAccesos(sPath, null);
    }

    public List getAccesos(String sPath, String sFunc) {
        List lRet = new ArrayList();

        // la cadena de acceso viene con el formato: path:region
        StringBuffer sbAcceso = new StringBuffer(sPath);
        if (sFunc != null && sFunc.length() != 0)
            sbAcceso.append(":").append(sFunc);
        String sAcceso = sbAcceso.toString();
        for (Iterator i = accesos.iterator(); i.hasNext(); ) {
            String sTmp = (String)((HashMap)i.next()).get("ACCESO");
            if (sTmp.startsWith(sAcceso))
                lRet.add(sTmp);
        }
        return lRet;
    }

    public void setUbicationPage(String ubicationPage) {
        this.ubicationPage = ubicationPage;
    }

    public String getUbicationPage() {
        return ubicationPage;
    }

    public void setHashUbications(HashMap hashUbications) {
        this.hashUbications = hashUbications;
    }

    public HashMap getHashUbications() {
        return hashUbications;
    }
}

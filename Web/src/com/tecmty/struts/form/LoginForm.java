package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.Globals;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;


public class LoginForm extends FormBase {
    private String userid;
    private String passwd;
    private String newpasswd;
    private String confirmpasswd;
    private String ipacces;
    private String intranetFlag;
    private String token; //variable para almacenar el token de la peticion de login

	private String ipCliente;//variable creada para almacenar la ip del cliente
    private long appFlag;
    private String theme;

    private static Log log = LogFactory.getLog(LoginForm.class);
    
    private String typeLoginFlag;

    /**
     * 
     * Esta es la funcion que valida los datos que se podran acceder desde este form, para este caso
     * si la variable de axn al momneto de hacer la instancia de este form es "login" se validaran los datos 
     * del usuario y contraseña, esperando que los campos no sean nulos.
     * 
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     * 
     */
    public

    ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
        ActionErrors aes = new ActionErrors();
        MessageResources mr = 
            (MessageResources)request.getAttribute(Globals.MESSAGES_KEY);

        if ("login".equals(getAxn())) {
            if (userid == null || userid.length() == 0)
                aes.add("errLoginUserID",
                        new ActionMessage("general.campo.null", mr.getMessage("login.userid")));
            if (passwd == null || passwd.length() == 0)
                aes.add("errLoginPasswd",
                        new ActionMessage("general.campo.null", mr.getMessage("login.passwd")));
        }

        return aes;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getUserid() {
        return userid;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setNewpasswd(String newpasswd) {
        this.newpasswd = newpasswd;
    }

    public String getNewpasswd() {
        return newpasswd;
    }

    public void setConfirmpasswd(String confirmpasswd) {
        this.confirmpasswd = confirmpasswd;
    }

    public String getConfirmpasswd() {
        return confirmpasswd;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        setAxn(null);
        passwd = null;
        newpasswd = null;
        confirmpasswd = null;
    }

    public void setIpacces(String ipacces) {
        this.ipacces = ipacces;
    }

    public String getIpacces() {
        return ipacces;
    }

    public void setIpCliente(String ipCliente) {
        this.ipCliente = ipCliente;
    }

    public String getIpCliente() {
        return ipCliente;
    }

    public void setAppFlag(long appFlag) {
        this.appFlag = appFlag;
    }

    public long getAppFlag() {
        return appFlag;
    }

    public String getIntranetFlag() {
        return intranetFlag;
    }

    public void setIntranetFlag(String intranetFlag) {
        this.intranetFlag = intranetFlag;
    }
    public void setTheme(String theme) {
        this.theme = theme;
    }

    public String getTheme() {
        return theme;
    }
    
    public String getTypeLoginFlag() {
        return typeLoginFlag;
    }

    public void setTypeLoginFlag(String typeLoginFlag) {
        this.typeLoginFlag = typeLoginFlag;
    }
    
    public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
}

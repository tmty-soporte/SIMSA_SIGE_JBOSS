package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class RolesForm extends FormBase {
    private static Log log = LogFactory.getLog(RolesForm.class);

    private String rolId;
    private String rolName;
    private String rolStatus;
    private String rolId4e;
    private String rolName4e;
    private String rolStatus4e;

    public void setRolId(String rolId) {
        this.rolId = rolId;
    }

    public String getRolId() {
        return rolId;
    }

    public void setRolName(String rolName) {
        this.rolName = rolName;
    }

    public String getRolName() {
        return rolName;
    }

    public void setRolStatus(String rolStatus) {
        this.rolStatus = rolStatus;
    }

    public String getRolStatus() {
        return rolStatus;
    } /*
    public ActionErrors validate(ActionMapping mapping,
                                                             HttpServletRequest request) {
            super.validate(mapping, request);
            ActionErrors x = new ActionErrors();
            try{
               Long.parseLong(rolId);
            } catch(NumberFormatException e){
                x.add("",new ActionMessage("El dato debe ser numérico"));
            }
            return x;
    }*/

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        rolId4e = null;
        rolName4e = null;
        rolStatus4e = null;
        setAxn(null);
    }

    public void setRolId4e(String rolId4e) {
        this.rolId4e = rolId4e;
    }

    public String getRolId4e() {
        return rolId4e;
    }

    public void setRolName4e(String rolName4e) {
        this.rolName4e = rolName4e;
    }

    public String getRolName4e() {
        return rolName4e;
    }

    public void setRolStatus4e(String rolStatus4e) {
        this.rolStatus4e = rolStatus4e;
    }

    public String getRolStatus4e() {
        return rolStatus4e;
    }
}

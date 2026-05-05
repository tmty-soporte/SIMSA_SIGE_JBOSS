package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatMotivoCancelacionForm extends FormBase {
    private static Log log = LogFactory.getLog(CatMotivoCancelacionForm.class);

    private String rcanId;
    private String rcanName;
    private String rcanStatus;
    private String rcanId4e;
    private String rcanName4e;
    private String rcanStatus4e;

    public void setRcanId(String rcanId) {
        this.rcanId = rcanId;
    }

    public String getRcanId() {
        return rcanId;
    }

    public void setRcanName(String rcanName) {
        this.rcanName = rcanName;
    }

    public String getRcanName() {
        return rcanName;
    }

    public void setRcanStatus(String rcanStatus) {
        this.rcanStatus = rcanStatus;
    }

    public String getRcanStatus() {
        return rcanStatus;
    } /*
    public ActionErrors validate(ActionMapping mapping,
                                                             HttpServletRequest request) {
            super.validate(mapping, request);
            ActionErrors x = new ActionErrors();
            try{
               Long.parseLong(rcanId);
            } catch(NumberFormatException e){
                x.add("",new ActionMessage("El dato debe ser numérico"));
            }
            return x;
    }*/

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        rcanId4e = null;
        rcanName4e = null;
        rcanStatus4e = null;
        setAxn(null);
    }

    public void setRcanId4e(String rcanId4e) {
        this.rcanId4e = rcanId4e;
    }

    public String getRcanId4e() {
        return rcanId4e;
    }

    public void setRcanName4e(String rcanName4e) {
        this.rcanName4e = rcanName4e;
    }

    public String getRcanName4e() {
        return rcanName4e;
    }

    public void setRcanStatus4e(String rcanStatus4e) {
        this.rcanStatus4e = rcanStatus4e;
    }

    public String getRcanStatus4e() {
        return rcanStatus4e;
    }
}

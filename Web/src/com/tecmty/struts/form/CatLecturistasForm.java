package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class CatLecturistasForm extends FormBase {

    private static Log log = LogFactory.getLog(CatLecturistasForm.class);

    /**Reset all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     */
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        rdrId4e = null;
        userId4e = null;
        userPasswd4e = null;
        setAxn(null);

    }

    /**Validate all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     * @return ActionErrors A list of all errors found.
     */
    public ActionErrors validate(ActionMapping mapping, 
                                 HttpServletRequest request) {
        return super.validate(mapping, request);
    }

    private String rdrId;
    private String userId;

    private String rdrId4e;
    private String userId4e;
    private String userPasswd4e;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setRdrId(String rdrId) {
        this.rdrId = rdrId;
    }

    public String getRdrId() {
        return rdrId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setRdrId4e(String rdrId4e) {
        this.rdrId4e = rdrId4e;
    }

    public String getRdrId4e() {
        return rdrId4e;
    }

    public void setUserId4e(String userId4e) {
        this.userId4e = userId4e;
    }

    public String getUserId4e() {
        return userId4e;
    }

    public void setUserPasswd4e(String userPasswd4e) {
        this.userPasswd4e = userPasswd4e;
    }

    public String getUserPasswd4e() {
        return userPasswd4e;
    }
}

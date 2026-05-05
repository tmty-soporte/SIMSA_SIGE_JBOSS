package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class FormBase extends ActionForm {
    public static String KEY_PAGER = "KEY_PAGER";
    public static String KEY_PERMISOS = "KEY_PERMISOS";
    private static String[] EMPTY_STR_ARR = new String[] { };
    private String axn;
    private String j2p;
    private String pgs;
    private String sel;
    private String[] cbId;

    /**Reset all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     */
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        cbId = EMPTY_STR_ARR;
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

    public String getAxn() {
        return axn;
    }

    public void setAxn(String axn) {
        this.axn = axn;
    }

    public String[] getCbId() {
        return cbId;
    }

    public void setCbId(String[] cbId) {
        this.cbId = cbId;
    }

    public void setJ2p(String j2p) {
        this.j2p = j2p;
    }

    public String getJ2p() {
        return j2p;
    }

    public void setPgs(String pgs) {
        this.pgs = pgs;
    }

    public String getPgs() {
        return pgs;
    }

    public void setSel(String sel) {
        this.sel = sel;
    }

    public String getSel() {
        return sel;
    }
}

package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class NeighborhoodForm extends FormBase {

    private String id;
    private String name;
    private String total_area;
    private String rzntypeid;
    private String rznid;

    private String id4e;
    private String name4e;
    private String total_area4e;
    private String rzntypeid4e;
    private String rznid4e;

    /**Reset all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     */
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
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


    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setTotal_area(String total_area) {
        this.total_area = total_area;
    }

    public String getTotal_area() {
        return total_area;
    }

    public void setRznid(String rznid) {
        this.rznid = rznid;
    }

    public String getRznid() {
        return rznid;
    }

    public void setRzntypeid(String rzntypeid) {
        this.rzntypeid = rzntypeid;
    }

    public String getRzntypeid() {
        return rzntypeid;
    }

    public void setId4e(String id4e) {
        this.id4e = id4e;
    }

    public String getId4e() {
        return id4e;
    }

    public void setName4e(String name4e) {
        this.name4e = name4e;
    }

    public String getName4e() {
        return name4e;
    }

    public void setTotal_area4e(String total_area4e) {
        this.total_area4e = total_area4e;
    }

    public String getTotal_area4e() {
        return total_area4e;
    }

    public void setRznid4e(String rznid4e) {
        this.rznid4e = rznid4e;
    }

    public String getRznid4e() {
        return rznid4e;
    }

    public void setRzntypeid4e(String rzntypeid4e) {
        this.rzntypeid4e = rzntypeid4e;
    }

    public String getRzntypeid4e() {
        return rzntypeid4e;
    }
}

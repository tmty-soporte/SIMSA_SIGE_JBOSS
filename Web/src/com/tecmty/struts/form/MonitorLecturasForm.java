package com.tecmty.struts.form;

import com.tecmty.Constants;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

public class MonitorLecturasForm extends FormBase{
    
    private String subsistema;
    private String sector;
    private String subRuta;
    private String fecha = Constants.DATE_FORMAT.format(new Date());
    private boolean redireccion;
    private String startLatitude;
    private String startLongitude;
    private String startZoom;
    private String routePath;
    private String lecturePath;
    private String periodo;
    /**Reset all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     */
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        this.setSector(null);
        this.setSubRuta(null);
        this.setPeriodo(null);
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

    public String getSubsistema() {
        return subsistema;
    }

    public void setSubsistema(String subsistema) {
        this.subsistema = subsistema;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getSubRuta() {
        return subRuta;
    }

    public void setSubRuta(String subRuta) {
        this.subRuta = subRuta;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getFecha() {
        return fecha;
    }

    public boolean isRedireccion() {
        return redireccion;
    }

    public void setRedireccion(boolean redireccion) {
        this.redireccion = redireccion;
    }

    public String getStartLatitude() {
        return startLatitude;
    }

    public void setStartLatitude(String startlatitude) {
        this.startLatitude = startlatitude;
    }

    public String getStartLongitude() {
        return startLongitude;
    }

    public void setStartLongitude(String startlongitude) {
        this.startLongitude = startlongitude;
    }
    
    public String getStartZoom() {
        return startZoom;
    }

    public void setStartZoom(String startzoom) {
        this.startZoom = startzoom;
    }
    
    public String getRoutePath() {
        return routePath;
    }

    public void setRoutePath(String routePath) {
        this.routePath = routePath;
    }
    
    public String getLecturePath() {
        return lecturePath;
    }

    public void setLecturePath(String lecturePath) {
        this.lecturePath = lecturePath;
    }
    
    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }
}

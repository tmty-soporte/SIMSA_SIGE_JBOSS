package com.tecmty.struts.form;

import com.tecmty.struts.form.FormBase;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class GenerarRutasForm extends FormBase {
    private String subsistema;
    private String sector;
    private String subRuta;
    private String lecturista;
    private String axnPager;
    private String periodo;
    private List rutasSeleccionadas;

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

    public void setSubsistema(String subsistema) {
        this.subsistema = subsistema;
    }

    public String getSubsistema() {
        return subsistema;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getSector() {
        return sector;
    }

    public void setAxnPager(String axnPager) {
        this.axnPager = axnPager;
    }

    public String getAxnPager() {
        return axnPager;
    }

    public void setSubRuta(String subRuta) {
        this.subRuta = subRuta;
    }

    public String getSubRuta() {
        return subRuta;
    }

    public void setLecturista(String lecturista) {
        this.lecturista = lecturista;
    }

    public String getLecturista() {
        return lecturista;
    }
    
    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getPeriodo() {
        return periodo;
    }
    
    public void setRutasSeleccionadas(List rutasSeleccionadas) {
        this.rutasSeleccionadas = rutasSeleccionadas;
    }

    public List getRutasSeleccionadas() {
        return rutasSeleccionadas;
    }
}

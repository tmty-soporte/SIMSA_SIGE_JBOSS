package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class CatColoniasForm extends FormBase {

    private static Log log = LogFactory.getLog(CatColoniasForm.class);

    /**Reset all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     */
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        rznId4e = null;
        rznName4e = null;
        rznCardinal4e = null;
        rznZipCode4e = null;
        rznStatus4e = null;
        rznTypeId4e = null;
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

    private String rznId;
    private String rznColonia;
    private String rznCardinalidad;
    private String rznCodigoPostal;
    private String rznSubSistema;
    private String rznSector;
    private String rznTypeId;
    private String rznTypeDescription;
    private String rznEstatus;

    private String rznId4e;
    private String rznName4e;
    private String rznCardinal4e;
    private String rznZipCode4e;
    private String subID4e;
    private String secID4e;
    private String rznTypeId4e;
    private String rznTypeDescription4e;
    private String rznStatus4e;
    private String[] cbIdTmp;


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void setRznColonia(String rznColonia) {
        this.rznColonia = rznColonia;
    }

    public String getRznColonia() {
        return rznColonia;
    }

    public void setRznCodigoPostal(String rznCodigoPostal) {
        this.rznCodigoPostal = rznCodigoPostal;
    }

    public String getRznCodigoPostal() {
        return rznCodigoPostal;
    }

    public void setRznSubSistema(String rznSubSistema) {
        this.rznSubSistema = rznSubSistema;
    }

    public String getRznSubSistema() {
        return rznSubSistema;
    }

    public void setRznSector(String rznSector) {
        this.rznSector = rznSector;
    }

    public String getRznSector() {
        return rznSector;
    }

    public void setRznEstatus(String rznEstatus) {
        this.rznEstatus = rznEstatus;
    }

    public String getRznEstatus() {
        return rznEstatus;
    }

    public void setRznCardinalidad(String rznCardinalidad) {
        this.rznCardinalidad = rznCardinalidad;
    }

    public String getRznCardinalidad() {
        return rznCardinalidad;
    }

    public void setRznId(String rznId) {
        this.rznId = rznId;
    }

    public String getRznId() {
        return rznId;
    }

    public void setRznId4e(String rznId4e) {
        this.rznId4e = rznId4e;
    }

    public String getRznId4e() {
        return rznId4e;
    }

    public void setRznName4e(String rznName4e) {
        this.rznName4e = rznName4e;
    }

    public String getRznName4e() {
        return rznName4e;
    }

    public void setRznCardinal4e(String rznCardinal4e) {
        this.rznCardinal4e = rznCardinal4e;
    }

    public String getRznCardinal4e() {
        return rznCardinal4e;
    }

    public void setRznZipCode4e(String rznZipCode4e) {
        this.rznZipCode4e = rznZipCode4e;
    }

    public String getRznZipCode4e() {
        return rznZipCode4e;
    }

    public void setSubID4e(String subID4e) {
        this.subID4e = subID4e;
    }

    public String getSubID4e() {
        return subID4e;
    }

    public void setSecID4e(String secID4e) {
        this.secID4e = secID4e;
    }

    public String getSecID4e() {
        return secID4e;
    }

    public void setRznStatus4e(String rznStatus4e) {
        this.rznStatus4e = rznStatus4e;
    }

    public String getRznStatus4e() {
        return rznStatus4e;
    }

    public String[] getCbIdTmp() {
        return cbIdTmp;
    }

    public void setCbIdTmp(String[] cbIdTmp) {
        this.cbIdTmp = cbIdTmp;
    }

    public void setRznTypeId(String rznTypeId) {
        this.rznTypeId = rznTypeId;
    }

    public String getRznTypeId() {
        return rznTypeId;
    }

    public void setRznTypeId4e(String rznTypeId4e) {
        this.rznTypeId4e = rznTypeId4e;
    }

    public String getRznTypeId4e() {
        return rznTypeId4e;
    }

    public void setRznTypeDescription(String rznTypeDescription) {
        this.rznTypeDescription = rznTypeDescription;
    }

    public String getRznTypeDescription() {
        return rznTypeDescription;
    }

    public void setRznTypeDescription4e(String rznTypeDescription4e) {
        this.rznTypeDescription4e = rznTypeDescription4e;
    }

    public String getRznTypeDescription4e() {
        return rznTypeDescription4e;
    }
}



package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionForm;



public class CatConceptUnitForm extends FormBase{
  //Constructor de la clase PruebaForm
    public CatConceptUnitForm() {
    }
    private static Log log = LogFactory.getLog(CatConceptUnitForm.class);

    private String  unitId;
    private String  unitDescription;
    private String  unitStatus;
    private String  unitId4e;
    private String  unitDescription4e;
    private String  unitStatus4e;
    
    
   
    
    
/*Reiniciar las variables */
    
 public void reset(ActionMapping mapping, HttpServletRequest request) {
       this.unitId=null;
       this.unitDescription=null;
       this.unitStatus=null;
   }
   
    public void reset4e(){
        this.unitId4e = null;
        this.unitDescription4e = null;
        this.unitStatus4e = null;
    }


    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public String getUnitId() {
        return unitId;
    }

    public void setUnitDescription(String unitDescription) {
        this.unitDescription = unitDescription;
    }

    public String getUnitDescription() {
        return unitDescription;
    }

    public void setUnitStatus(String unitStatus) {
        this.unitStatus = unitStatus;
    }

    public String getUnitStatus() {
        return unitStatus;
    }

    public void setUnitId4e(String unitId4e) {
        this.unitId4e = unitId4e;
    }

    public String getUnitId4e() {
        return unitId4e;
    }

    public void setUnitDescription4e(String unitDescription4e) {
        this.unitDescription4e = unitDescription4e;
    }

    public String getUnitDescription4e() {
        return unitDescription4e;
    }

    public void setUnitStatus4e(String unitStatus4e) {
        this.unitStatus4e = unitStatus4e;
    }

    public String getUnitStatus4e() {
        return unitStatus4e;
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }
}

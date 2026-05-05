package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionForm;



public class CatPayTypeForm extends FormBase{
  //Constructor de la clase PruebaForm
    public CatPayTypeForm() {
    }
    
    private String  payTypeId;
    private String  payTypeDescription;
    private String  payTypeStatus;
    
    private String  payTypeId4e;
    private String  payTypeDescription4e;
    private String  payTypeStatus4e;
    
    
/*Reiniciar las variables */
    
 public void reset(ActionMapping mapping, HttpServletRequest request) {
       this.payTypeId=null;
       this.payTypeDescription=null;
       this.payTypeStatus=null;
   }

    public void reset4e() {
          this.payTypeId4e=null;
          this.payTypeDescription4e=null;
          this.payTypeStatus4e=null;
      }
   
    public void setPayTypeId(String payTypeId) {
        this.payTypeId = payTypeId;
    }

    public String getPayTypeId() {
        return payTypeId;
    }

    public void setPayTypeDescription(String payTypeDescription) {
        this.payTypeDescription = payTypeDescription;
    }

    public String getPayTypeDescription() {
        return payTypeDescription;
    }

    public void setPayTypeStatus(String payTypeStatus) {
        this.payTypeStatus = payTypeStatus;
    }

    public String getPayTypeStatus() {
        return payTypeStatus;
    }
    
    public void setPayTypeId4e(String payTypeId4e) {
        this.payTypeId4e = payTypeId4e;
    }

    public String getPayTypeId4e() {
        return payTypeId4e;
    }

    public void setPayTypeDescription4e(String payTypeDescription4e) {
        this.payTypeDescription4e = payTypeDescription4e;
    }

    public String getPayTypeDescription4e() {
        return payTypeDescription4e;
    }

      public void setPayTypeStatus4e(String payTypeStatus4e) {
        this.payTypeStatus4e = payTypeStatus4e;
    }

    public String getPayTypeStatus4e() {
        return payTypeStatus4e;
    }
}
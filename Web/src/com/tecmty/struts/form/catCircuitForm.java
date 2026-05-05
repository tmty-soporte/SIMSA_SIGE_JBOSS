package com.tecmty.struts.form;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class catCircuitForm extends FormBase {
    private static Log log = LogFactory.getLog(catCircuitForm.class);
    
    public catCircuitForm() {}
    private String circuitId;
    private String circuitEquiv;
    private String circuitDescription;
    private String circuitStatus;
    private String circuitLocation;//location esta variable esta de mas
    private String circInfoId4e;
    private String circInfoEquiv4e;
    private String circInfoDescripcion4e;
    private String circInfoStatus4e;
   
   
    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setCircuitId(String circuitId) {
        this.circuitId = circuitId;
    }

    public String getCircuitId() {
        return circuitId;
    }
    
    public void seCircuitDescription(String circuitDescription) {
        this.circuitDescription = circuitDescription;
    }

    public String getCircuitDescription() {
        return circuitDescription;
    }

    public void setCircuitStatus(String circuitStatus) {
        this.circuitStatus = circuitStatus;
    }

    public String getCircuitStatus() {
        return circuitStatus;
    }

    public void setCircuitLocation(String circuitLocation) {
        this.circuitLocation = circuitLocation;
    }

    public String getCircuitLocation() {
        return circuitLocation;
    }

    public void setCircuitEquiv(String circuitEquiv) {
        this.circuitEquiv = circuitEquiv;
    }

    public String getCircuitEquiv() {
        return circuitEquiv;
    }



    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        circInfoId4e = null;
        circInfoEquiv4e = null;
        circInfoDescripcion4e = null;
        circInfoStatus4e = null;
        setAxn(null);
    }


    public void setCircInfoId4e(String circInfoId4e) {
        this.circInfoId4e = circInfoId4e;
    }

    public String getCircInfoId4e() {
        return circInfoId4e;
    }
    
    public void setCircInfoEquiv4e(String circInfoEquiv4e) {
        this.circInfoEquiv4e = circInfoEquiv4e;
    }

    public String getCircInfoEquiv4e() {
        return circInfoEquiv4e;
    }

    public void setCircInfoDescripcion4e(String circInfoDescripcion4e) {
        this.circInfoDescripcion4e = circInfoDescripcion4e;
    }

    public String getCircInfoDescripcion4e() {
        return circInfoDescripcion4e;
    }
    
    public void setCircInfoStatus4e(String circInfoStatus4e) {
        this.circInfoStatus4e = circInfoStatus4e;
    }

    public String getCircInfoStatus4e() {
        return circInfoStatus4e;
    }
        
}

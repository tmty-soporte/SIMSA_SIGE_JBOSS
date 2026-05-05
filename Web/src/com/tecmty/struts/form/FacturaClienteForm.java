package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class FacturaClienteForm extends FormBase {
    private static Log log = LogFactory.getLog(FacturaClienteForm.class);

  
    private String folId;
    private String clnId; 
    private String Status;
    private String auxfol;
    private String auxcln;
    
    

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        folId = null;
        clnId=null;
        Status = null;
        auxfol=null;
        auxcln=null;
        setAxn(null);
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setFolId(String folId) {
        this.folId = folId;
    }

    public String getFolId() {
        return folId;
    }
    
    public void setClnId(String clnId) {
        this.clnId = clnId;
    }

    public String getClnId() {
        return clnId;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    public String getStatus() {
        return Status;
    }


    public void setAuxfol(String auxfol) {
        this.auxfol = auxfol;
    }

    public String getAuxfol() {
        return auxfol;
    }

    public void setAuxcln(String auxcln) {
        this.auxcln = auxcln;
    }

    public String getAuxcln() {
        return auxcln;
    }
}

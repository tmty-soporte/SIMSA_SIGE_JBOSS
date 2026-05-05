package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class GeneracionContratoForm extends FormBase {
    private static Log log = LogFactory.getLog(GeneracionContratoForm.class);

    private String folId;
    private String clnId;
    private String reqId;
    private String clienteName;
    private String reqStatus;
    private String lotId;
    private String accept;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        folId = null;
        clnId = null;
        reqId = null;
        clienteName = null;
        reqStatus = null;
        lotId = null;
        accept = null;
        setAxn(null);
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

    public void setReqId(String reqId) {
        this.reqId = reqId;
    }

    public String getReqId() {
        return reqId;
    }

    public void setClienteName(String clienteName) {
        this.clienteName = clienteName;
    }

    public String getClienteName() {
        return clienteName;
    }

    public void setReqStatus(String reqStatus) {
        this.reqStatus = reqStatus;
    }

    public String getReqStatus() {
        return reqStatus;
    }

    public void setLotId(String lotId) {
        this.lotId = lotId;
    }

    public String getLotId() {
        return lotId;
    }

    public void setAccept(String accept) {
        this.accept = accept;
    }

    public String getAccept() {
        return accept;
    }
}

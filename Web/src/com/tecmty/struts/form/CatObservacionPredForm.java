package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatObservacionPredForm extends FormBase {
    private static Log log = LogFactory.getLog(CatObservacionPredForm.class);

    private String obsId;
    private String obsEquiv;
    private String obsDescription;
    private String obsStatus;
    private String obsId4e;
    private String obsEquiv4e;
    private String obsDescription4e;
    private String obsStatus4e;


    public void setObsId(String obsId) {
        this.obsId = obsId;
    }

    public String getObsId() {
        return obsId;
    }

    public void setObsEquiv(String obsEquiv) {
        this.obsEquiv = obsEquiv;
    }

    public String getObsEquiv() {
        return obsEquiv;
    }

    public void setObsDescription(String obsDescription) {
        this.obsDescription = obsDescription;
    }

    public String getObsDescription() {
        return obsDescription;
    }

    public void setObsStatus(String obsStatus) {
        this.obsStatus = obsStatus;
    }

    public String getObsStatus() {
        return obsStatus;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        obsId4e = null;
        obsDescription4e = null;
        obsEquiv4e = null;
        obsStatus4e = null;
        setAxn(null);
    }

    public void setObsId4e(String obsId4e) {
        this.obsId4e = obsId4e;
    }

    public String getObsId4e() {
        return obsId4e;
    }

    public void setObsEquiv4e(String obsEquiv4e) {
        this.obsEquiv4e = obsEquiv4e;
    }

    public String getObsEquiv4e() {
        return obsEquiv4e;
    }

    public void setObsDescription4e(String obsDescription4e) {
        this.obsDescription4e = obsDescription4e;
    }

    public String getObsDescription4e() {
        return obsDescription4e;
    }

    public void setObsStatus4e(String obsStatus4e) {
        this.obsStatus4e = obsStatus4e;
    }

    public String getObsStatus4e() {
        return obsStatus4e;
    }
}

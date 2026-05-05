package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class FunctionalitiesForm extends FormBase {
    private static Log log = LogFactory.getLog(FunctionalitiesForm.class);

    private String panId;
    private String funId;
    private String funName;
    private String funStatus;
    private String panId4e;
    private String funId4e;
    private String funName4e;
    private String funStatus4e;

    public void setPanId(String panId) {
        this.panId = panId;
    }

    public String getPanId() {
        return panId;
    }

    public void setFunId(String funId) {
        this.funId = funId;
    }

    public String getFunId() {
        return funId;
    }

    public void setFunName(String funName) {
        this.funName = funName;
    }

    public String getFunName() {
        return funName;
    }

    public void setFunStatus(String funStatus) {
        this.funStatus = funStatus;
    }

    public String getFunStatus() {
        return funStatus;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        funId4e = null;
        panId4e = null;
        funName4e = null;
        funStatus4e = null;
        setAxn(null);
    }

    public void setPanId4e(String panId4e) {
        this.panId4e = panId4e;
    }

    public String getPanId4e() {
        return panId4e;
    }

    public void setFunId4e(String funId4e) {
        this.funId4e = funId4e;
    }

    public String getFunId4e() {
        return funId4e;
    }

    public void setFunName4e(String funName4e) {
        this.funName4e = funName4e;
    }

    public String getFunName4e() {
        return funName4e;
    }

    public void setFunStatus4e(String funStatus4e) {
        this.funStatus4e = funStatus4e;
    }

    public String getFunStatus4e() {
        return funStatus4e;
    }
}

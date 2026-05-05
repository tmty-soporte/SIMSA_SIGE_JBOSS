package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatSectorForm extends FormBase {
    private static Log log = LogFactory.getLog(CatSectorForm.class);

    private String secId;
    private String secName;
    private String secId4e;
    private String secName4e;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        secId4e = null;
        secName4e = null;
        setAxn(null);
    }

    public void setSecId(String secId) {
        this.secId = secId;
    }

    public String getSecId() {
        return secId;
    }

    public void setSecName(String secName) {
        this.secName = secName;
    }

    public String getSecName() {
        return secName;
    }

    public void setSecId4e(String secId4e) {
        this.secId4e = secId4e;
    }

    public String getSecId4e() {
        return secId4e;
    }

    public void setSecName4e(String secName4e) {
        this.secName4e = secName4e;
    }

    public String getSecName4e() {
        return secName4e;
    }
}
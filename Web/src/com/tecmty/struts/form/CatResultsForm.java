package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatResultsForm extends FormBase {
    private static Log log = LogFactory.getLog(CatResultsForm.class);

    private String resId;
    private String resEquiv;
    private String resDescription;
    private String resStatus;
    private String modId;
    private String resId4e;
    private String resEquiv4e;
    private String resDescription4e;
    private String resStatus4e;
    private String modId4e;


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        resId4e = null;
        resEquiv4e = null;
        resDescription4e = null;
        resStatus4e = null;
        setAxn(null);
    }

    public void setResId(String resId) {
        this.resId = resId;
    }

    public String getResId() {
        return resId;
    }

    public void setModId(String modId) {
        this.modId = modId;
    }

    public String getModId() {
        return modId;
    }

    public void setResEquiv(String resEquiv) {
        this.resEquiv = resEquiv;
    }

    public String getResEquiv() {
        return resEquiv;
    }

    public void setResDescription(String resDescription) {
        this.resDescription = resDescription;
    }

    public String getResDescription() {
        return resDescription;
    }

    public void setResStatus(String resStatus) {
        this.resStatus = resStatus;
    }

    public String getResStatus() {
        return resStatus;
    }

    public void setResId4e(String resId4e) {
        this.resId4e = resId4e;
    }

    public String getResId4e() {
        return resId4e;
    }

    public void setModId4e(String modId4e) {
        this.modId4e = modId4e;
    }

    public String getModId4e() {
        return modId4e;
    }

    public void setResEquiv4e(String resEquiv4e) {
        this.resEquiv4e = resEquiv4e;
    }

    public String getResEquiv4e() {
        return resEquiv4e;
    }

    public void setResDescription4e(String resDescription4e) {
        this.resDescription4e = resDescription4e;
    }

    public String getResDescription4e() {
        return resDescription4e;
    }

    public void setResStatus4e(String resStatus4e) {
        this.resStatus4e = resStatus4e;
    }

    public String getResStatus4e() {
        return resStatus4e;
    }
}


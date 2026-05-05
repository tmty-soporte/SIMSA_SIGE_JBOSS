package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class ScreensForm extends FormBase {
    private static Log log = LogFactory.getLog(ScreensForm.class);

    private String panId;
    private String modId;
    private String panName;
    private String panStatus;
    private String panTitle;
    private String panId4e;
    private String modId4e;
    private String panName4e;
    private String panStatus4e;
    private String panTitle4e;

    public void setPanId(String panId) {
        this.panId = panId;
    }

    public String getPanId() {
        return panId;
    }

    public void setModId(String modId) {
        this.modId = modId;
    }

    public String getModId() {
        return modId;
    }

    public void setPanName(String panName) {
        this.panName = panName;
    }

    public String getPanName() {
        return panName;
    }

    public void setPanStatus(String panStatus) {
        this.panStatus = panStatus;
    }

    public String getPanStatus() {
        return panStatus;
    }

    public void setPanTitle(String panTitle) {
        this.panTitle = panTitle;
    }

    public String getPanTitle() {
        return panTitle;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        panId4e = null;
        modId4e = null;
        panName4e = null;
        panStatus4e = null;
        panTitle4e = null;
        setAxn(null);
    }

    public void setPanId4e(String panId4e) {
        this.panId4e = panId4e;
    }

    public String getPanId4e() {
        return panId4e;
    }

    public void setModId4e(String modId4e) {
        this.modId4e = modId4e;
    }

    public String getModId4e() {
        return modId4e;
    }

    public void setPanName4e(String panName4e) {
        this.panName4e = panName4e;
    }

    public String getPanName4e() {
        return panName4e;
    }

    public void setPanStatus4e(String panStatus4e) {
        this.panStatus4e = panStatus4e;
    }

    public String getPanStatus4e() {
        return panStatus4e;
    }

    public void setPanTitle4e(String panTitle4e) {
        this.panTitle4e = panTitle4e;
    }

    public String getPanTitle4e() {
        return panTitle4e;
    }
}

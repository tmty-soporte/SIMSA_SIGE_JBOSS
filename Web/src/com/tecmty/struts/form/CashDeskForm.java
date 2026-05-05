package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CashDeskForm extends FormBase {
    private static Log log = LogFactory.getLog(CashDeskForm.class);

    private String cdskId;
    private String userId;
    private String cdskId4e;
    private String userId4e;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        cdskId4e = null;
        userId4e = null;
        setAxn(null);
    }


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void setCdskId(String cdskId) {
        this.cdskId = cdskId;
    }

    public String getCdskId() {
        return cdskId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setCdskId4e(String cdskId4e) {
        this.cdskId4e = cdskId4e;
    }

    public String getCdskId4e() {
        return cdskId4e;
    }

    public void setUserId4e(String userId4e) {
        this.userId4e = userId4e;
    }

    public String getUserId4e() {
        return userId4e;
    }
}

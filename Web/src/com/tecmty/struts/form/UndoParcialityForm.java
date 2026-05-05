

package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class UndoParcialityForm extends FormBase {
    private static Log log = LogFactory.getLog(UndoParcialityForm.class);

    private String accId;
    private String hparId;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        accId = null;
        hparId = null;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setHparId(String hparId) {
        this.hparId = hparId;
    }

    public String getHparId() {
        return hparId;
    }
}

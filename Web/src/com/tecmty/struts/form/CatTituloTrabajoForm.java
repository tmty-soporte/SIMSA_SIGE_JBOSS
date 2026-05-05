package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatTituloTrabajoForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String jobTitleId;
    private String jobTitleId4e;
    private String jobTitleName;
    private String jobTitleName4e;   


    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

       jobTitleId4e = null;
       jobTitleName4e = null;
        setAxn(null);
       
    }


    public void setJobTitleId(String jobTitleId) {
        this.jobTitleId = jobTitleId;
    }

    public String getJobTitleId() {
        return jobTitleId;
    }

    public void setJobTitleId4e(String jobTitleId4e) {
        this.jobTitleId4e = jobTitleId4e;
    }

    public String getJobTitleId4e() {
        return jobTitleId4e;
    }

    public void setJobTitleName(String jobTitleName) {
        this.jobTitleName = jobTitleName;
    }

    public String getJobTitleName() {
        return jobTitleName;
    }

    public void setJobTitleName4e(String jobTitleName4e) {
        this.jobTitleName4e = jobTitleName4e;
    }

    public String getJobTitleName4e() {
        return jobTitleName4e;
    }
}


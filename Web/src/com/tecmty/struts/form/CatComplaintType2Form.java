package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class CatComplaintType2Form extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String ctId;
    private String cmpt2Description;
    private String ctId4e;
    private String cmpt2Description4e;
    private String cmpt2Status;
    private String cmpt2Status4e;
    private String cmptId;
    private String cmptId4e; 
    private String cmpt2Id;
    private String cmpt2Id4e;
    private String cmptDescription;
    private String cmptDescription4e;
    



    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);

        ctId4e = null;
        cmpt2Description4e = null;
        setAxn(null);
        cmptId=null;
    }


    public void setCtId(String ctId) {
        this.ctId = ctId;
    }

    public String getCtId() {
        return ctId;
    }

    public void setcmpt2Description(String cmpt2Description) {
        this.cmpt2Description = cmpt2Description;
    }

    public String getDescription() {
        return cmpt2Description;
    }

    public void setCtId4e(String ctId4e) {
        this.ctId4e = ctId4e;
    }

    public String getCtId4e() {
        return ctId4e;
    }

    public void setcmpt2Description4e(String cmpt2Description4e) {
        this.cmpt2Description4e = cmpt2Description4e;
    }

    public String getcmpt2Description4e() {
        return cmpt2Description4e;
    }

    public void setcmpt2Status(String cmpt2Status) {
        this.cmpt2Status = cmpt2Status;
    }

    public String getcmpt2Status() {
        return cmpt2Status;
    }

    public void setStatus4e(String cmpt2Status4e) {
        this.cmpt2Status4e = cmpt2Status4e;
    }

    public String getStatus4e() {
        return cmpt2Status4e;
    }


    public void setCmptId(String cmptId) {
        this.cmptId = cmptId;
    }

    public String getCmptId() {
        return cmptId;
    }

    public void setCmptId4e(String cmptId4e) {
        this.cmptId4e = cmptId4e;
    }

    public String getCmptId4e() {
        return cmptId4e;
    }

    public void setCmpt2Id4e(String cmpt2Id4e) {
        this.cmpt2Id4e = cmpt2Id4e;
    }

    public void setCmpt2Id(String cmpt2Id) {
        this.cmpt2Id = cmpt2Id;
    }

    public String getCmpt2Id() {
        return cmpt2Id;
    }

    public String getCmpt2Id4e() {
        return cmpt2Id4e;
    }

    public void setCmpt2Description(String cmpt2Description) {
        this.cmpt2Description = cmpt2Description;
    }

    public String getCmpt2Description() {
        return cmpt2Description;
    }

    public void setCmpt2description4e(String cmpt2Description4e) {
        this.cmpt2Description4e = cmpt2Description4e;
    }

    public String getCmpt2Description4e() {
        return cmpt2Description4e;
    }

    public void setCmptDescription(String cmptDescription) {
        this.cmptDescription = cmptDescription;
    }

    public String getCmptDescription() {
        return cmptDescription;
    }

    public void setCmptDescription4e(String cmptDescription4e) {
        this.cmptDescription4e = cmptDescription4e;
    }

    public String getCmptDescription4e() {
        return cmptDescription4e;
    }
}

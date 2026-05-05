package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class RevisionCorteParcialForm extends FormBase {
    private static Log log = LogFactory.getLog(RevisionCorteParcialForm.class);

    private String pcdskbId;
    private String userId;
    private String corteId;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        pcdskbId = null;
        corteId = null;
        setAxn(null);
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setPcdskbId(String pcdskbId) {
        this.pcdskbId = pcdskbId;
    }

    public String getPcdskbId() {
        return pcdskbId;
    }

    public void setCorteId(String corteId) {
        this.corteId = corteId;
    }

    public String getCorteId() {
        return corteId;
    }
}

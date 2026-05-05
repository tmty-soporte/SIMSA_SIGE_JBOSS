package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class SubSecForm extends FormBase {
    private static Log log = LogFactory.getLog(SubSecForm.class);

    private String subId;
    private String secId;
    private String sxsBillPeriod;
    private String subId4e;
    private String secId4e;
    private String sxsBillPeriod4e;
    private String insys4e;
    private String insys;
    private String subIdT;
    private String secIdT;
    private String subRouteId;

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        subId4e = null;
        secId4e = null;
        sxsBillPeriod4e = null;
        insys4e=null;
        subRouteId = null;
        setAxn(null);
    }

    public void setSubId(String subId) {
        this.subId = subId;
    }

    public String getSubId() {
        return subId;
    }

    public void setSecId(String secId) {
        this.secId = secId;
    }

    public String getSecId() {
        return secId;
    }

    public void setSubId4e(String subId4e) {
        this.subId4e = subId4e;
    }

    public String getSubId4e() {
        return subId4e;
    }

    public void setSecId4e(String secId4e) {
        this.secId4e = secId4e;
    }

    public String getSecId4e() {
        return secId4e;
    }

    public void setSxsBillPeriod(String sxsBillPeriod) {
        this.sxsBillPeriod = sxsBillPeriod;
    }

    public String getSxsBillPeriod() {
        return sxsBillPeriod;
    }

    public void setSxsBillPeriod4e(String sxsBillPeriod4e) {
        this.sxsBillPeriod4e = sxsBillPeriod4e;
    }

    public String getSxsBillPeriod4e() {
        return sxsBillPeriod4e;
    }

    public void setInsys4e(String insys4e) {
        this.insys4e = insys4e;
    }

    public String getInsys4e() {
        return insys4e;
    }

    public void setSubIdT(String subIdT) {
        this.subIdT = subIdT;
    }

    public String getSubIdT() {
        return subIdT;
    }

    public void setSecIdT(String secIdT) {
        this.secIdT = secIdT;
    }

    public String getSecIdT() {
        return secIdT;
    }

    public void setInsys(String insys) {
        this.insys = insys;
    }

    public String getInsys() {
        return insys;
    }

    public void setSubRouteId(String subRouteId) {
        this.subRouteId = subRouteId;
    }

    public String getSubRouteId() {
        return subRouteId;
    }
}

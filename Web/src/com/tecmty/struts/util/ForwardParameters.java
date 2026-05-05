package com.tecmty.struts.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForward;


public class ForwardParameters {

    private static Log log = LogFactory.getLog(ForwardParameters.class);
    private ActionForward afOrg;
    private Map mParams;

    public ForwardParameters(ActionForward afOrg) {
        this.afOrg = afOrg;
        this.mParams = new HashMap();
    }

    public void put(String sParam, String sValue) {
        mParams.put(sParam, sValue);
    }

    public ActionForward forward() {
        return forward(null, false, true);
    }

    public ActionForward forward(boolean redirect) {
        return forward(null, redirect, true);
    }

    public ActionForward forward(boolean redirect, boolean contextRelative) {
        return forward(null, redirect, contextRelative);
    }

    public ActionForward forward(String sPrefix) {
        return forward(sPrefix, false, true);
    }

    public ActionForward forward(String sPrefix, boolean redirect) {
        return forward(sPrefix, redirect, true);
    }

    public ActionForward forward(String sPrefix, boolean redirect, 
                                 boolean contextRelative) {
        StringBuffer path = new StringBuffer(afOrg.getPath());
        Iterator i = mParams.entrySet().iterator();
        if (i.hasNext()) {
            if (sPrefix == null || sPrefix.length() == 0)
                sPrefix = "";
            else
                sPrefix += "&";
            Map.Entry entry = (Map.Entry)i.next();
            path.append("?").append(sPrefix).append(entry.getKey()).append("=").append(entry.getValue());
            while (i.hasNext()) {
                entry = (Map.Entry)i.next();
                path.append("&").append(entry.getKey()).append("=").append(entry.getValue());
            }
        }
        log.debug("path: " + path.toString());
        return new ActionForward("name", path.toString(), redirect);//, 
                                 //contextRelative);
    }
}

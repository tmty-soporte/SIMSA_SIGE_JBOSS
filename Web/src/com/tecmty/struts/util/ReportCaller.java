package com.tecmty.struts.util;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class ReportCaller{


    /**
     * Constante que identifica el forward global dentro de struts-config.xml
     */
    private static final String FORWARD_REPORTS = "reports";

    private ForwardParameters forward;
    private String report;
    private String type;
    private String name;
    private String format;
    private String prefix;
    private String distribute;
    private String dbusr;
    private String destination;
    private String blankpages;
    private String background;
    
    public ReportCaller(ActionMapping mapping, String report, String type, 
                        String name, String format, String prefix, String dbusr) {
        this.forward = 
                new ForwardParameters(mapping.findForward(FORWARD_REPORTS));
        this.report = report;
        this.type = type;
        this.name = name;
        this.format = format;
        this.prefix = prefix;
        this.dbusr = dbusr;
    }
    public ReportCaller(String report, String prefix, String dbusr, String distribute) throws SQLException{
        this.forward = 
                new ForwardParameters(getForwardParameter());
        this.report = report;
        this.distribute = distribute;
        this.prefix = prefix;
        this.dbusr = dbusr;
        //this.destination=destination;
    }
    
    private static final String GET_SERVICE_REPORTS_PATH =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
    
    private static String getServiceReportsPath(Connection con)throws SQLException{
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(Constants.SERVICE_REPORTS_PATH);
        for(Iterator it=DataAccessObject.select(GET_SERVICE_REPORTS_PATH, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
            sRet = (String)((HashMap)it.next()).get("VALUE");
        }
        return sRet;
    }
    
    public ReportCaller(String report, String type, 
                        String name, String format, String prefix, String dbusr) throws SQLException {
        this.forward = 
                new ForwardParameters(getForwardParameter());
        this.report = report;
        this.type = type;
        this.name = name;
        this.format = format;
        this.prefix = prefix;
        this.dbusr = dbusr;
    }

    public ReportCaller(String report, String type, String name, String format, 
                        String prefix, String dbusr, 
                        String blankpages) throws SQLException {
        this.forward = new ForwardParameters(getForwardParameter());
        this.report = report;
        this.type = type;
        this.name = name;
        this.format = format;
        this.prefix = prefix;
        this.dbusr = dbusr;
        this.blankpages = blankpages;
    }
    
    public ReportCaller(String report, String type, String name, String format, 
                        String prefix, String dbusr, 
                        String blankpages, String background) throws SQLException {
        this.forward = new ForwardParameters(getForwardParameter());
        this.report = report;
        this.type = type;
        this.name = name;
        this.format = format;
        this.prefix = prefix;
        this.dbusr = dbusr;
        this.blankpages = blankpages;
        this.background = background;
    }
    
    public ActionForward runReport(long dtrId) {
        forward.put("p_dtr_id", Long.toString(dtrId));
        if (blankpages != null && blankpages.length() > 0)
            forward.put("blankpages", blankpages);//Mostrar o no las paginas en blanco
        if (report != null && report.length() > 0)
            forward.put("report", prefix + report); // nombre del reporte, por ejemplo: REP_020.rtf
        if (type != null && type.length() > 0)
            forward.put("destype", type); // FILE | PRINTER | CACHE
        if (name != null && name.length() > 0)
            forward.put("desname", 
                        name); // path completo del archivo de salida en el servidor | nombre de la impresora dada de alta en el server
        if (format != null && format.length() > 0)
            forward.put("desformat", format); // PDF, HTML, TEXT
        if(distribute!= null && distribute.length() > 0){
            forward.put("distribute", "YES");
            forward.put("destination", distribute);
        }
        if (background != null && background.length() > 0)
            forward.put("background", background); // YES | NO
        return forward.forward(dbusr, true, false);
    }
    
    public ActionForward runReportIndividual(long dtrId) {
        forward.put("p_dtr_id", Long.toString(dtrId));
        if (blankpages != null && blankpages.length() > 0)
            forward.put("blankpages", blankpages);//Mostrar o no las paginas en blanco
        if (report != null && report.length() > 0)
            forward.put("report", prefix + report); // nombre del reporte, por ejemplo: REP_020.rtf
        if (destination != null && destination.length() > 0)
            forward.put("destination", destination);
        if(distribute!= null && distribute.length() > 0){
            forward.put("distribute", "YES");
            forward.put("destination", distribute);
        }
        if (background != null && background.length() > 0)
            forward.put("background", background); // YES | NO
        return forward.forward(dbusr, true, false);
    }
    
    public ActionForward runReport(String dtrId) {
        forward.put("p_dtr_id", dtrId);
        if (blankpages != null && blankpages.length() > 0)
            forward.put("blankpages", blankpages);//Mostrar o no las paginas en blanco
        if (report != null && report.length() > 0)
            forward.put("report", prefix + report); // nombre del reporte, por ejemplo: REP_020.rtf
        if (type != null && type.length() > 0)
            forward.put("destype", type); // FILE | PRINTER | CACHE
        if (name != null && name.length() > 0)
            forward.put("desname", name); // path completo del archivo de salida en el servidor | nombre de la impresora dada de alta en el server
        if (format != null && format.length() > 0)
            forward.put("desformat", format); // PDF, HTML, TEXT
        if (background != null && background.length() > 0)
            forward.put("background", background); // YES | NO
        return forward.forward(dbusr, true, false);
    }

    public String getReport() {
        return report;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public String getFormat() {
        return format;
    }
    
    private static ActionForward getForwardParameter() throws SQLException{
        ActionForward af = new ActionForward();
        af.setName(Constants.FP_NAME);
        af.setPath(getServiceReportsPath(null));
        af.setRedirect(Constants.FP_REDIRECT);
        //.af.setContextRelative(Constants.FP_CONTEXT_RELATIVE);
        return af;
    }

}

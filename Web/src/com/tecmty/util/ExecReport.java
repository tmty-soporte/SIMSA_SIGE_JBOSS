package com.tecmty.util;

import com.tecmty.Constants;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.struts.util.ForwardParameters;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import java.net.HttpURLConnection;
import java.net.URL;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.struts.action.ActionForward;


public class ExecReport {
  /*  public static final String URL_STR = 
          "jdbc:oracle:thin:@192.168.1.4:1521:desdemo";  */
    public static final String URL_STR = 
          "jdbc:oracle:thin:@//192.168.1.4:1521/desdemo.tecnomty.com";
    public static final String DO_SCHEMA = "SIGEDES";
    public static final String PASSWORD = "mty_t2017";
    public static final String DATASOURCE_NAME = "jdbc/SIGEDS";
    public static final boolean DATA_SOURCE_CONNECTION = false;
    public static final String DRIVER = "oracle.jdbc.driver.OracleDriver";
    private static final String FORWARD_REPORTS = "reports";
   // public static String URL_STR = "";
   // public static  String DO_SCHEMA = "";
    // public static  String PASSWORD = "";
    //private static final String FORWARD_REPORTS = "reports"; 
    public static ForwardParameters forward;
    public static String report = "";
    public static String type = "";
    public static String name = "";
    public static String format = "";
    public static String prefix = "";
    public static String distribute = "";
    public static String dbusr = "";
    public static String destination = "";
    public static String blankpages = "";
    public static String background = "";

    public ExecReport() {
    }

    public static void main(String[] args) throws SQLException, IOException, 
                                                  Exception {
        Connection con = null;
      //  URL_STR = args[0];
       //DO_SCHEMA = args[1];
        //PASSWORD = args[2];
        con = DBConnector.getConnection(URL_STR, DO_SCHEMA, PASSWORD, "",
                          false,"oracle.jdbc.driver.OracleDriver");
        getGeneratePayments(con);
        
     

    }
    public static String getGeneralParameter(String sNameGeneralParameter, Connection con)throws SQLException{
            String sRet = "";
            List lParams = new ArrayList();
            lParams.add(sNameGeneralParameter);
            for(Iterator it=DataAccessObject.select(GET_SERVICE_REPORTS_PATH, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
                sRet = (String)((HashMap)it.next()).get("VALUE");
            }
            return sRet;
        }
        private static final String GET_SERVICE_REPORTS_PATH =
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
        
    private static final String GET_GENERATE_REPPAYMENTS = 
        "select  HPXML.PAYMENT_ID PAYMENT_ID, P.USER_ID USER_ID  from his_payments_x_xml   hpxml inner join  payments p on (P.PAYMENT_ID = HPXML.PAYMENT_ID) \n" + 
        "where hpxml.flag_generate = 0 ";

    
    public static List getGeneratePayments(Connection con) throws SQLException, 
                                                                  IOException, 
                                                                  Exception {
 
        List lRet = new ArrayList();
        List lTmp = 
            DataAccessObject.select(GET_GENERATE_REPPAYMENTS, con, new ConnectorVO());
        if (lTmp.size() > 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HashMap hmReport = (HashMap)i.next();
                String lPayment_id = String.valueOf(hmReport.get("PAYMENT_ID"));
                String sUser_id = (String)hmReport.get("USER_ID");
                String sTmp = insertDtReports(lPayment_id, sUser_id, con);
                String prefixname = getPrefixname(con);
                String debusr = getDebuusr(con);
               String distribute=getDsitribution(con);
              String a = "309";
             // String distribute= "/sigg/distributionPago.xml";
                ActionForward afRet = null;
                long rdtId = Long.parseLong(sTmp);
               double pay = Double.parseDouble(lPayment_id);
                long p = (new Double(pay)).longValue();
               // ReportCaller(sReport, (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"),distribute);
                String num = getNumPay(p, con);
                createCBBPago(num ,URL_STR, DO_SCHEMA, PASSWORD, con);
                ReportCaller("SGG_COMP_PAG_CFDI_DIST.rdf",prefixname, debusr, distribute, "YES", con);
                afRet = runReport(rdtId);
              //  String sCommand = getGeneralParameter("JAVA_EXE_JAR_CBB", con);
                           
                            // función para reemplazar caracteres 
                            //String sXmlCFDI = ReplaceChar(xmlCFDI);
                           
                            //Se va formando la cadena con el comando que se ejecutará.
                           // sCommand += " "+ "\""+ xmlCFDI.replaceAll("\n", "") +"\""+ " "+ "\""+ xmlID +"\""+ " "+ "\""+ userCFDI+"\""+ " "+ "\""+ passCFDI+"\""+ " "+ "\""+ urlWS+"\""+ " "+ "\""+ serverURI+"\"";
                    //        sCommand += " " + Constants.URL_STR + " " + Constants.DO_SCHEMA + " " + Constants.PASSWORD;
                           //sCommand += " "+ xmlID + " "+ Insys_id + " " +  Constants.URL_STR + " " +  Constants.DO_SCHEMA + " " +  Constants.PASSWORD ;
                       //    Runtime.getRuntime().exec(sCommand);                 
                            //Funcion que mata el  proceso en un tiempo determinado(timeout)
                            //p.waitFor();
                String s = afRet.getPath();
                executeRep(s);
                
               
            }

        }
        return lRet;


    }
    public static void createCBBPago(String processPnum, String conString, String conUser, String conPass, Connection con)throws Exception {
        Process p;
        String sRes = "Resultado: ";
        try{
            String sPathCBB = getGeneralParameter(Constants.DIRECTORY_PATH_CBB, con) + "pagos/";
            
            sRes += QRCode.createCBBPagos(processPnum, sPathCBB, conString, conUser, conPass);

        }catch(Exception e){
            throw new Exception("Imposible generar el CBB: " + e.getMessage());
        }
    
        if(!"Resultado: CORRECTO".equals(sRes))
            throw new Exception("Imposible generar el CBB: " + sRes);    
    }
    public static void createCBBPagoOLD(String processPnum, String conString, String conUser, String conPass, Connection con)throws Exception {
        Process p;
        String sRes = "";
        try{
            String sCommand = getGeneralParameter("JAVA_EXE_JAR_CBB", con);
            String sPathCBB = getGeneralParameter(Constants.DIRECTORY_PATH_CBB, con) + "pagos/";
            //El primer parametro es el tipo de CBB. Aqui es Factura
            sCommand += " " + "Pagos" + " " + processPnum;
            sCommand += " " + sPathCBB;
            sCommand += " " + conString + " " + conUser + " " + conPass;
            //String sComand = "java -jar C://sigg/cbb/createQRTest.jar 13 1 201310 /sigg/cbb/";
            //String sComand = "java -version";
            p = Runtime.getRuntime().exec(sCommand);
            p.waitFor();
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = reader.readLine();
            sRes += line;
            while (line != null) {
                line = reader.readLine();
                if(line != null)
                    sRes += line;
            }
        }catch(Exception e){
            
            throw new Exception("Imposible generar el CBB: " + e.getMessage());
        }
    
        if(!"Resultado: CORRECTO".equals(sRes))
            throw new Exception("Imposible generar el CBB: " + sRes);    
    }
    
    public static void executeRep(String sURL) throws IOException {
        StringBuffer sbRet = new StringBuffer("");
        try {
            HttpURLConnection hucTmp = 
                (HttpURLConnection)new URL(sURL).openConnection();
            hucTmp.setRequestMethod("GET");
            hucTmp.connect();
            BufferedReader brIn = 
                new BufferedReader(new InputStreamReader(hucTmp.getInputStream()));
            String sTmp;
            if (hucTmp.getResponseCode() == HttpURLConnection.HTTP_OK)
                while ((sTmp = brIn.readLine()) != null)
                    sbRet.append(sTmp);
            hucTmp.disconnect();
            
        } catch (IOException e) {
            throw e;
        }
    }

    public static String concat(String user_id, String payment_id, 
                                HashMap hmParamGen) throws Exception {

        String cadena = "";
        try {
            cadena += 
                    "P_NOTA=" + "\"" + payment_id + "\"" + "USER_ID=" + "\"" + 
                    user_id + "\"" + " " + "\"";
        } catch (Exception e) {
            System.err.println("Error:" + e);

        }
        return cadena;

    }
    private static final String GET_NUMPAY = 
        "select HP.PROCESS_PAYMENT_NUM PROCESS_PAYMENT_NUM from his_payments_x_xml hp where HP.PAYMENT_ID = ?";

    public static String getNumPay(long lPayment_id, Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(lPayment_id));
        String lNumProc = "";
        List lTmp = 
            DataAccessObject.select(GET_NUMPAY, lParams, con, new ConnectorVO());
        if (lTmp.size() > 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HashMap hmReport = (HashMap)i.next();
               lNumProc= String.valueOf(hmReport.get("PROCESS_PAYMENT_NUM"));               
            }

        }
        return lNumProc;

    }
  
    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    public static String insertDtReports(String payment_id, String user, 
                                           Connection con) throws SQLException {

        long seq;
        String sTmp = "";

        sTmp = "P_NOTA=" + payment_id + "&USER_ID=" + user;
        List lParam = new ArrayList();
        try {
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));

            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, 
                                           new ConnectorVO());

            con.commit();
        } catch (SQLException e) {
            throw e;
        }

        return Long.toString(seq);
    }

    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }
    private static final String GET_DEBUSR = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'DBUSR_REPORTS'";

    public static String getDebuusr(Connection con) throws SQLException {
        return ((String)(((HashMap)DataAccessObject.select(GET_DEBUSR, con, 
                                                           new ConnectorVO()).get(0)).get("VALUE")));

    }
    private static final String GET_PREFIXNAME = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'REP_PREFIX_NAME'";

    public static String getPrefixname(Connection con) throws SQLException {

        return ((String)(((HashMap)DataAccessObject.select(GET_PREFIXNAME, con, 
                                                           new ConnectorVO()).get(0)).get("VALUE")));

    }

    private static ActionForward getForwardParameter(Connection con) throws SQLException {
        ActionForward af = new ActionForward();
        af.setName(Constants.FP_NAME);
        af.setPath(getServiceReportsPath(con));
        af.setRedirect(Constants.FP_REDIRECT);
        //af.setContextRelative(Constants.FP_CONTEXT_RELATIVE);
        return af;
    }
    
    private static String getServiceReportsPath(Connection con) throws SQLException {
        String sRet = "";
        List lParams = new ArrayList();
        lParams.add(Constants.SERVICE_REPORTS_PATH);
        for (Iterator it = 
             DataAccessObject.select(GET_SERVICE_REPORTS_PATH, lParams, con, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            sRet = (String)((HashMap)it.next()).get("VALUE");
        }
        return sRet;
    }

    public static ActionForward runReport(long dtrId) throws IOException {
        forward.put("p_dtr_id", Long.toString(dtrId));
        if (blankpages != null && blankpages.length() > 0)
            forward.put("blankpages", 
                        blankpages); //Mostrar o no las paginas en blanco
        if (report != null && report.length() > 0)
            forward.put("report", 
                        report); // nombre del reporte, por ejemplo: REP_020.rtf
        if (type != null && type.length() > 0)
            forward.put("destype", type); // FILE | PRINTER | CACHE
        if (name != null && name.length() > 0)
            forward.put("desname", 
                        name); // path completo del archivo de salida en el servidor | nombre de la impresora dada de alta en el server
        if (format != null && format.length() > 0)
            forward.put("desformat", format); // PDF, HTML, TEXT
        if (distribute != null && distribute.length() > 0) {
            forward.put("distribute", "YES");
            forward.put("destination", distribute);
        }
        if (background != null && background.length() > 0)
            forward.put("background", background); // YES | NO

        return forward.forward(dbusr, true, false);

    }
    
 //   private static Log log = LogFactory.getLog(ForwardParameters.class);
    private ActionForward afOrg;
    private Map mParams;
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
        //log.debug("path: " + path.toString());
        return new ActionForward("name", path.toString(), redirect);// , 
                                 //contextRelative);
    }

    private static String getDsitribution(Connection con) throws SQLException {
        List lTmp=getParameters(Constants.DISTRIBUTION_XML_PAY, con);
        HashMap valueRaw = (HashMap)lTmp.iterator().next();
        return valueRaw.get("VALUE").toString();
    }

    private static void ReportCaller(String string, String prefixname, String debusr,
                                     String distribut, String backgroun,  
                                     Connection con) throws SQLException{
            forward = new ForwardParameters(getForwardParameter(con));
           report = string;
           distribute = distribut;
           prefix = prefixname;
           dbusr = debusr;
        background = backgroun;
    }
    private static final String GENPARAMS_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    public static List getParameters(String parametro, Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(parametro);
        return ((List)((DataAccessObject.select(GENPARAMS_SQL, lParams, con, 
                                                           new ConnectorVO()))));
    }

}

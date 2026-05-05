
package com.tecmty.util;

import com.tecmty.Constants;

import java.sql.Connection;

import com.tecmty.db.DBConnector;

import com.tecmty.db.DataAccessObject;

import com.tecmty.db.bean.CfdiLogErrorDO;
import com.tecmty.db.bean.ConnectorVO;

import com.tecmty.db.bean.HisErrorDO;
import com.tecmty.db.dao.CfdiLogErrorDAO;

import com.tecmty.db.dao.HisErrorDAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.io.ByteArrayOutputStream;
import java.io.StringReader;
import java.io.StringWriter;

import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import javax.sql.DataSource;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;


public class TimbrarCFDI {
static String sPaso = "";
static String sHoraEntrada = Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
//static Date dIni = new Timestamp(System.currentTimeMillis());
    public static void main(String[] args) {     
            sPaso = "1.-Entro al JAR "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
            String sTimbrar = "";
            String xmlCFDI = "";
            String userCFDI = "";
            String passCFDI = "";
            String urlWS = "";
            String serverURI = "";
            
                        /*TEST*//*
            String xmlID =     "GNNN3984639";
            String INSYS_ID =  "0";
            long INSYSID = Long.parseLong(INSYS_ID);
            String conString = "jdbc:oracle:thin:@192.168.1.4:1521:desdemo";
            String conUser =   "SIGEDES";
            String conPass =   "mty_t2017";
            /**/
            String xmlID =     args[0];
            String INSYS_ID =  args[1];
            long INSYSID = Long.parseLong(INSYS_ID);
            String conString = args[2];
            String conUser =   args[3];
            String conPass =   args[4];
            Connection con = null;
            try {
                //System.out.println("******ANTES DE ABRIR LA CONEXION******* "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis())));
                con = getConnection(conString, conUser,conPass,"",false,"oracle.jdbc.driver.OracleDriver");
                //System.out.println("******SALE DE HACER LA CONEXION******* "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis())));
                List lParametersCFDI = getSaveXmlInvoice(xmlID,INSYSID,con); 
                 
                for(Iterator it = lParametersCFDI.iterator(); it.hasNext();){ 
                    HashMap hmP_CFDI = (HashMap)it.next();
                    xmlCFDI = String.valueOf(hmP_CFDI.get("XML_TEXT"));
                    xmlID = String.valueOf(hmP_CFDI.get("XML_ID"));
                    userCFDI = String.valueOf(hmP_CFDI.get("USER_SERVICE"));
                    passCFDI = String.valueOf(hmP_CFDI.get("PASS_SERVICE"));
                    urlWS = String.valueOf(hmP_CFDI.get("URL_WS"));
                    serverURI = String.valueOf(hmP_CFDI.get("URI_SERVER"));  
                }
               sTimbrar = timbrarCFDI(xmlCFDI,xmlID,userCFDI,passCFDI,urlWS,serverURI);
               sPaso = "3.-Regresa Timbrar "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
               //System.out.println(sPaso);
               
            } catch (Exception e) {
                sTimbrar = "ERROR **********" + e.getMessage();
                HisErrorDO doError = new HisErrorDO();
                doError.setErrorTxt(sHoraEntrada+" "+sPaso);
                doError.setFechaOperacion(new Timestamp(System.currentTimeMillis()));
                doError.setOperacion("TIMBRARCFDI JAR");
                doError.setDescripcionOperacion("Accion de generacion de timbre dentro del JAR");
                //System.out.println("ERROR ********** \n" + e.getMessage());
                 Connection con2 = null;
                try {
                     con2 = getConnection(conString, conUser,conPass,"",false,"oracle.jdbc.driver.OracleDriver");
                     HisErrorDAO.insert(doError, con2);
                     con2.commit();
                } catch (Exception f) {
                try {
                    con2.close();
                } catch (SQLException g) {
                     sTimbrar = "ERROR **********" + g.getMessage();
                }
            } finally {
                    try {
                        con2.close();
                    } catch (SQLException g) {
                         sTimbrar = "ERROR **********" + g.getMessage();
                    }
                }
            }finally{
                try {
                    con.close();
                } catch (SQLException g) {
                     sTimbrar = "ERROR **********" + g.getMessage();
                }
            }
            System.out.println(sTimbrar);
        }
        
    public static String timbrarCFDI(String xmlCFDI, String xmlID, String userCFDI, String passCFDI, String urlWS, String serverURI) throws Exception{
            sPaso = "2.- timbrarCFDI Entro "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
            //System.out.println(sPaso);
            
            // Create SOAP Connection
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            sPaso ="2.1.- soapConnection Armada " +Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
            //System.out.println(sPaso);
            // Send SOAP Message to SOAP Server
            sPaso ="2.2.- soapConnection Antes de entrar " +Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
            //System.out.println(sPaso);
            SOAPMessage soapResponse = soapConnection.call(timbradoSOAPRequest(xmlCFDI, xmlID, userCFDI, passCFDI, serverURI), urlWS);
            
            // Process the SOAP Response
            sPaso ="2.3.- getSOAPResponse Antes de entrar "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
            //System.out.println(sPaso);
            return getSOAPResponse(soapResponse);
    }
    private static String getSOAPResponse(SOAPMessage soapResponse) throws Exception {
        sPaso ="2.3.1- getSOAPResponse Entro "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
        //System.out.println(sPaso);
        StringWriter stringWriter = new StringWriter();
        Result result = new StreamResult(stringWriter);
        TransformerFactory factory = TransformerFactory.newInstance();
        Transformer transformer = factory.newTransformer();
        Source sourceContent = soapResponse.getSOAPPart().getContent();
        
        try{
            //Se guarda la respuesta del WS en writer
            transformer.transform(sourceContent, result);
        }catch(Exception ex){
            ByteArrayOutputStream os = new ByteArrayOutputStream();
            soapResponse.writeTo(os);
            String responseXml = new String(os.toByteArray());
            if(responseXml.indexOf("<return xsi:type=\"xsd:string\">") != -1){
                String sRes = responseXml.split("<return xsi:type=\"xsd:string\">")[1];
                return sRes.split("</return>")[0];
            }else
                throw ex;
        }
        
        //Se obtiene el String de la respuesta
        String strBody = stringWriter.getBuffer().toString();
        
        //Se parsea el XML y se obtiene el elemento "return" que contiene el resultado
        sPaso ="2.3.2- parseXMLForTag Antes de entrar "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
        //System.out.println(sPaso);
        return parseXMLForTag(strBody, "return");  
    }
    public static String parseXMLForTag(String xml, String tag)throws Exception {
         try {
             sPaso ="2.3.2- parseXMLForTag Entro "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
             // Create XMLPullParserFactory & XMLPullParser
             XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
             XmlPullParser parser = factory.newPullParser();
             parser.setInput(new StringReader(xml));
    
             // boolean to indicate desired tag has been found
             boolean foundTag = false;
             // variable to fill contents
             StringBuffer tagContents = new StringBuffer();
    
             // loop over document
             int eventType = parser.getEventType();
             while (eventType != XmlPullParser.END_DOCUMENT) {
                 switch (eventType) {
                 case XmlPullParser.START_TAG:
                     if (parser.getName().equals(tag)) {
                         // Found tag, start appending to tagContents
                         foundTag = true;
                     } else if (foundTag) {
                         // New start tag inside desired tag
                         tagContents.append("<" + parser.getName() + ">");
                     }
                     break;
                 case XmlPullParser.END_TAG:
                     if (parser.getName().equals(tag)) {
                         // Finished gathering text for tag
                         sPaso ="2.3.3- parseXMLForTag Regresa tagContents " +Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
                         return tagContents.toString();
                     } else if (foundTag) {
                         // end tag inside desired tag
                         tagContents.append("</" + parser.getName() + ">");
                     }
                     break;
                 case XmlPullParser.TEXT:
                     if (foundTag) {
                         // text inside desired tag
                         tagContents.append(parser.getText());
                     }
                     break;
                 }
                 // Get next event type
                 eventType = parser.next();
             }
             return null;
         } catch (Exception e) {
             sPaso ="2.3.4- parseXMLForTag Error " +Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
             throw e;
         }
     }
    private static SOAPMessage timbradoSOAPRequest(String xmlCFDI, String xmlID, String userCFDI, String passCFDI, String serverURI) throws Exception {
        sHoraEntrada += " "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
        sPaso ="2.2.0.-timbradoSOAPRequest Entro "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
        //System.out.println(sPaso);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("example", serverURI);

        // SOAP Body: Se genera el elemento TimbrarFactura, que es la funcion a consumir del WebService
        SOAPBody soapBody = envelope.getBody();
        SOAPElement soapBodyElem = soapBody.addChildElement("TimbrarFactura", "example");
        
        //Primer parametro de la funcion
        SOAPElement soapBodyElem1 = soapBodyElem.addChildElement("XMLCFDI", "example");
        soapBodyElem1.addTextNode(xmlCFDI);
        
        //Segundo parametro de la funcion
        SOAPElement soapBodyElem2 = soapBodyElem.addChildElement("ID", "example");
        soapBodyElem2.addTextNode(xmlID);
        
        //Tercer parametro de la funcion
        SOAPElement soapBodyElem3 = soapBodyElem.addChildElement("USUARIO", "example");
        soapBodyElem3.addTextNode(userCFDI);
        
        //Cuarto parametro de la funcion
        SOAPElement soapBodyElem4 = soapBodyElem.addChildElement("PWD", "example");
        soapBodyElem4.addTextNode(passCFDI);

        //Se establecen los headers con el nombre de la funcion
        MimeHeaders headers = soapMessage.getMimeHeaders();
        headers.addHeader("SOAPAction", serverURI  + "TimbrarFactura");

        soapMessage.saveChanges();
        sPaso ="2.2.1.- regresa de timbradoSOAPRequest "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis()));
        
        return soapMessage;
    }
    /**
     * Función que reemplaza caracteres en el XML CFDI
    **/
    
    public static String ReplaceChar(String xml_cfdi) {
        String sXmlCFDI = "";
        sXmlCFDI = xml_cfdi;
        sXmlCFDI = sXmlCFDI.replaceAll("_esp_", " ");
        sXmlCFDI = sXmlCFDI.replaceAll("_amp_", "&");
        sXmlCFDI = sXmlCFDI.replaceAll("_ADIE_", "Ä");
        sXmlCFDI = sXmlCFDI.replaceAll("_adie_", "ä");
        sXmlCFDI = sXmlCFDI.replaceAll("_EDIE_", "Ë");
        sXmlCFDI = sXmlCFDI.replaceAll("_edie_", "ë");
        sXmlCFDI = sXmlCFDI.replaceAll("_IDIE_", "Ï");
        sXmlCFDI = sXmlCFDI.replaceAll("_idie_", "ï");
        sXmlCFDI = sXmlCFDI.replaceAll("_ODIE_", "Ö");
        sXmlCFDI = sXmlCFDI.replaceAll("_odie_", "ö");
        sXmlCFDI = sXmlCFDI.replaceAll("_UDIE_", "Ü");
        sXmlCFDI = sXmlCFDI.replaceAll("_udie_", "ü");
        sXmlCFDI = sXmlCFDI.replaceAll("_ENE_", "Ñ");
        sXmlCFDI = sXmlCFDI.replaceAll("_ene_", "ñ");
        sXmlCFDI = sXmlCFDI.replaceAll("_gui_", "-");
        sXmlCFDI = sXmlCFDI.replaceAll("_aacento_", "á");
        sXmlCFDI = sXmlCFDI.replaceAll("_AACENTO_", "Á");
        sXmlCFDI = sXmlCFDI.replaceAll("_eacento_", "é");
        sXmlCFDI = sXmlCFDI.replaceAll("_EACENTO_", "É");
        sXmlCFDI = sXmlCFDI.replaceAll("_iacento_", "í");
        sXmlCFDI = sXmlCFDI.replaceAll("_IACENTO_", "Í");
        sXmlCFDI = sXmlCFDI.replaceAll("_oacento_", "ó");
        sXmlCFDI = sXmlCFDI.replaceAll("_OACENTO_", "Ó");
        sXmlCFDI = sXmlCFDI.replaceAll("_uacento_", "ú");
        sXmlCFDI = sXmlCFDI.replaceAll("_UACENTO_", "Ú");
    
        return sXmlCFDI;
    }
    private static final String GET_SAVE_XML_SERVICE = 
        "SELECT XML_ID,XML_TEXT,INSYS_ID,USER_SERVICE,PASS_SERVICE,URL_WS,URI_SERVER \n"  +
        "FROM SAVE_XML_INVOICE \n" + 
        "     WHERE 1=1 \n" +
        "         AND XML_ID = ? \n" + 
        "         AND INSYS_ID = ?";
        
    public static List getSaveXmlInvoice(String xmlId, long InsysId, Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(xmlId);
        lParams.add(new Long(InsysId));
        
        List lTmp = DataAccessObject.select(GET_SAVE_XML_SERVICE, lParams, conGlobal, new ConnectorVO());
        
        if (lTmp.size() > 0){
            for(Iterator i= lTmp.iterator(); i.hasNext();){
                    lRet.add(i.next());
            }
            
        }
        return lRet; 
        
    }
    public static Connection getConnection(String url_str, String user_id, 
                                           String passwd, 
                                           String datasource_name, 
                                           boolean datasource_connection, 
                                           String driver) throws SQLException {
        Connection cRet = null;
        if (datasource_connection) {
            try {
                InitialContext ic = new InitialContext();
                DataSource ds = (DataSource)ic.lookup(datasource_name);
                cRet = ds.getConnection();
            } catch (NamingException e) {
                SQLException sqlEx = 
                    new SQLException("Error al obtener la fuente de datos (DataSource)... verifica que este definida bajo " + 
                                     datasource_name);
                sqlEx.initCause(e);
                throw sqlEx;
            }
        } else {
            //System.out.println("******DATASOURCE FALSE******* "+Constants.HOUR_FORMAT.format(new Timestamp(System.currentTimeMillis())));
            try {
                Class.forName(driver);
            } catch (Exception e) {
                System.out.println("Error getConnection: " + e.getMessage());
            }
            cRet = DriverManager.getConnection(url_str, user_id, passwd);
        }
        // el commit lo hacemos manual...
        cRet.setAutoCommit(false);
        // manejamos el nivel de aislamiento de transaccion de la manera mas segura...
        cRet.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
        return cRet;
    }
}

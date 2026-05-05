package com.tecmty.util;

//import com.sun.mail.util.MailSSLSocketFactory;


import com.tecmty.Constants;
import com.tecmty.db.dao.HisInvoiceXMLDAO;

import java.security.GeneralSecurityException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Properties;


import javax.activation.DataHandler;

import javax.activation.FileDataSource;

import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;

import javax.mail.internet.MimeMultipart;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class MailSender extends Authenticator {
    private static Log log = LogFactory.getLog(MailSender.class);
    /**
     * Tipo de Mensaje del Mail: text/html para Salida HTML.
     */
    //static String mimeType = "text/html; charset=windows-1254";
    //Cambio a text/plain para tener linebreaks
    static String mimeType = "text/plain; charset=windows-1254";

    /**
     * Tipo de codificacion de texto: Cp1254.
     */
    static String encoding = "Cp1254";

    /**********************************************************************/


    /**
     * Constructor vacio.
     */
    public MailSender() {
    }

    /**********************************************************************/


    /**
     * Construye el mensaje de mail dados ciertos parametros.<br>
     * host : host smtp.<br>
     * from : direccion del que envia.<br>
     * to : direccion del que recibe.<br>
     * subject : Titulo del mensaje.<br>
     * content : Contenido del mensaje.
     * @param host Servidor de Mail.
     * @param from Email del que envia.
     * @param to Email del que recive
     * @param subject Titulo del Mensaje.
     * @param content Mensaje del Mail.
     * @return message Mensaje de Mail.
     * @exception AddressException Si la direccion electronica es errornea.
     * @exception MessagingException Si el contenido del mensaje es erroneo.
     */
    public static MimeMessage makeMessage(String host, String from, String to, 
                                          String subject, 
                                          String content, javax.mail.Session session) throws AddressException, 
                                                                 MessagingException {

//        Properties props = System.getProperties();
//
//         props.put("mail.smtp.host", host);
//         props.put("mail.smtp.starttls.enable", "true");
//
//        javax.mail.Session session = 
//            javax.mail.Session.getDefaultInstance(props, null);
        session.setDebug(true);
        MimeMessage message = new MimeMessage(session);
        try{
        	//should InternetAddress be host instead?
        	//message.setFrom(new InternetAddress(from));
        	message.setFrom(new InternetAddress(from));
	        message.addRecipient(Message.RecipientType.TO, 
	                             new InternetAddress(to));
	        //message.setSubject(subject);
	        String sContent = content.replaceAll("_", " ");
	        //sContent = sContent.replaceAll((String)Constants.SALTO_DE_LINEA_ORACLE, "\n");
	        sContent = sContent.replaceAll("LINEBREAK", (String)Constants.SALTO_DE_LINEA_CORREO); //"\n"
	        message.setSubject(subject);
	        message.setContent(sContent, mimeType);
        }catch(MessagingException e){
        	log.debug(e);
        }      

        return message;
    }

    /**
     * Adjunta un archivo al correo
     * @param  file Ruta del archivo
     * @return      Retorna un ojeto abstraido listo para agregar al correo
     */
    public static BodyPart attachFile(String file) throws MessagingException
    {
        BodyPart adjunto=new MimeBodyPart();
        adjunto.setDataHandler(new DataHandler(new FileDataSource(file)));        
        adjunto.setFileName(file);
        return adjunto;
    }
    public static BodyPart attachFiles()
    {
        return null;
    }

    /**
     * Manda un mail dados ciertos parametros.<br>
     * host : host smtp.<br>
     * from : direccion del que envia.<br>
     * to : direccion del que recibe.<br>
     * subject : Titulo del mensaje.<br>
     * content : Contenido del mensaje.
     * @param host Servidor de Mail.
     * @param account Email del que envia.
     * @param to Email del que recive
     * @param subject Titulo del Mensaje.
     * @param content Mensaje del Mail.
     * @exception AddressException Si la direccion electronica es errornea.
     * @exception MessagingException Si el contenido del mensaje es erroneo.
     */
    public static int sendEmail(String host, String to, String subject, 
                                 String content, String port, 
                                 String account) throws AddressException, 
                                                        MessagingException,
    													SQLException {
    	
        try {
        	
        	String tmpPass = "";
        	tmpPass = getPass();
            Properties props = System.getProperties();
            props.put("mail.transport.protocol", "smtp");
            props.put("mail.smtp.host", host);
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.port", port);
            props.put("mail.smtp.starttls.enable", "true");
            
            //final Authenticator auth = new SMTPAuthenticator(account, password);
            final Authenticator auth2 = new SMTPAuthenticator(account, tmpPass);
            
            //boolean ayy = auth.equals(auth2);
            
            javax.mail.Session session = 
                javax.mail.Session.getDefaultInstance(props, auth2);

            Transport transport = session.getTransport("smtp");
            //transport.connect(host, "", "");
            transport.connect(host, account, tmpPass);
            transport.send(makeMessage(host, account, to, subject, content, session));
            transport.close();
            return 1;
        } catch (AddressException ex) {
            System.err.print("AddressException: ");
            System.err.println(ex.getMessage());
            return 0;
        } catch (MessagingException e) {
            System.err.print("MessagingException: ");
            System.err.println(e.getMessage());
            return 0;
        }

    }

    /**
     * Obtiene un objeto de tipo Transport para el envio de mails.
     * @param host Servidor de Mail.
     * @return transport Objeto Transport.
     * @exception AddressException Si la direccion electronica es errornea.
     * @exception MessagingException Si el contenido del mensaje es erroneo.
     */
    public static Transport sendMultipleEmail(String host) throws AddressException, 
                                                                  MessagingException {

        Properties props = System.getProperties();
        props.put("mail.smtp.host", host);
        javax.mail.Session session = 
            javax.mail.Session.getDefaultInstance(props, null);
        Transport transport = session.getTransport("smtp");

        try {
            transport.connect(host, "eviveros@metalsa.com.mx", "123");
            //transport.send(makeMessage(host, from, to, subject, content));
            //transport.close();    //se agregó
        } catch (AddressException ex) {
            System.err.print("AddressException: ");
            System.err.println(ex.getMessage());
        } catch (MessagingException e) {
            System.err.print("MessagingException: ");
            System.err.println(e.getMessage());
        }
        return transport;
    }

    /**
     * Envia correo via SMTP
     * @param  de      qiuen envia el correo
     * @param  para    a quien va dirigido el correo
     * @param  pass    contrasea del correo que envia los correos
     * @param  asunto  Asunto del Correo
     * @param  cuerpo  Cuerpo del correo
     * @param  archivo lista de archivos adjuntos
     * @param  host    host del servidor smtp
     * @param  port    puerto del servidor de correos
     * @return         si se logro enviar o no
     */
    public boolean sendMailAuth(String de, String para, String pass, 
                                      String asunto, String cuerpo, 
                                      ArrayList archivo, String host, String port) {
        Properties props;
        try {
            props = setPropiertiesAuthTLS(host,port,de,pass);
        } catch (GeneralSecurityException e) {
            log.error("[Error al enviar el correo] A: "+para+ " Archivo: " +archivo+" De: "+de+ " ",e);
            return false;
        }
        Session session = Session.getInstance(props,auth(de,pass));
        try {
            MimeMessage message = createMailAuth(de, para, asunto, cuerpo, archivo, session);
            Transport.send(message);
        }
        catch (Exception e) {
            log.error("[Error al enviar el correo] A: "+para+ " Archivo: " +archivo+" De: "+de+ " ",e);
            return false;
        }
        log.debug("[Satisfactorio]A: "+para+ " Archivo: " +archivo+" De: "+de);
        return true;
    }
    public static void main (String [ ] args) {
        final MailSender obTmp=new MailSender();
        obTmp.sendMailAuth(args[0],args[1],args[2],args[3],args[4],args[5],args[6],args[7],args[8]);
    }
    public boolean sendMailAuth(String de, String para, String pass, 
                                      String asunto, String cuerpo, 
                                      String archivo, String pdf, String host, String port) {
        Properties props;
        try {
            props = setPropiertiesAuthTLS(host,port,de,pass);
        } catch (GeneralSecurityException e) {
            log.error("[Error al enviar el correo] A: "+para+ " Archivo: " +archivo+" De: "+de+ " ",e);
            return false;
        }
        Session session = Session.getInstance(props,auth(de,pass));
        try {
            MimeMessage message = createMailAuth(de, para, asunto, cuerpo, archivo, pdf, session);
            Transport.send(message);
        }
        catch (Exception e) {
            log.error("[Error al enviar el correo] A: "+para+ " Archivo: " +archivo+" De: "+de+ " ",e);
            return false;
        }
        log.debug("[Satisfactorio]A: "+para+ " Archivo: " +archivo+" De: "+de);
        return true;
    }

    /**
     * Agrega las propiedades del correo via TLS
     * @param  host host del Servidor SMTP
     * @param  port puesrto de Servidor SMTP
     * @return      las propiedades del correo
     */
    private Properties setPropiertiesAuthTLS(String host,String port,String email, String pass) throws GeneralSecurityException {
        Properties props = new Properties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.debug", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);
        props.put("mail.smtp.ssl.trust", host);
        props.put("mail.smtp.socketFactory.port", port);
        /*props.put("mail.smtp.socketFactory.class",
                  "javax.net.ssl.DummySSLSocketFactory");
        
                    //props.put("mail.smtp.auth.mechanisms","NTLM");
        //props.put("mail.smtp.auth.ntlm.domain", "THING");
                    //props.put("mail.smtp.auth.ntlm.domain","MyDomain");
        /*props.put("mail.smtp.host", host);
        //props.put("mail.smtp.socetFactory.port", port);
        
        props.put("mail.smtp.auth", "true");
        
        
        props.put("mail.smtp.port", port);*/
        
        /*props.put("mail.smtp.host", host);
        props.put("mail.smtp.socketFactory.port","80");
        props.put("mail.smtp.socketFactory.class",
                                        "javax.net.ssl.SSLSocketFactory");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.port", "80");
        props.put("mail.debug", "true");*/
        /*props.put("mail.smtp.host", host);
        props.put("mail.smtp.socketFactory.port", "587");
        props.put("mail.smtp.socketFactory.class",
                  "javax.net.ssl.SSLSocketFactory");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.port", "587");*/
        //props.put("mail.debug", "true");
        props.put("mail.smtp.starttls.enable", "true");

        return props;
    }
    /**
     * Crea el correo Texto, archivos adjuntos, asunto, para quien, etc
     * @param  de                 Quien envia el correo
     * @param  para               Para quien va dirigido
     * @param  asunto             Asunto del Correo
     * @param  cuerpo             cuerpo del correo
     * @param  archivos           Lista de Archivos a adjuntar
     * @param  session            Sesion del correo
     * @return                    el correo completo a enviar
     * @throws AddressException   [description]
     * @throws MessagingException [description]
     */
    private MimeMessage createMailAuth(String de, String para, 
                                          String asunto, String cuerpo, 
                                          ArrayList archivos, 
                                          Session session) throws AddressException, 
                                                                  MessagingException {
        BodyPart texto = new MimeBodyPart();
        texto.setContent(cuerpo,"text/plain");
        MimeMultipart multiParte = new MimeMultipart();
        multiParte.addBodyPart(texto);
        for(Iterator i = archivos.iterator();i.hasNext();)
            multiParte.addBodyPart(attachFiles((String)i.next()));
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(de));
        message.addRecipient(Message.RecipientType.TO, new InternetAddress(para));
        message.setSubject(asunto);
        message.setContent(multiParte);
        return message;
    }
    
    private MimeMessage createMailAuth(String de, String para, 
                                          String asunto, String cuerpo, 
                                          String archivo1, String archivo2,
                                          Session session) throws AddressException, 
                                                                  MessagingException {
        BodyPart texto = new MimeBodyPart();
        texto.setContent(cuerpo,"text/plain");
        MimeMultipart multiParte = new MimeMultipart();
        multiParte.addBodyPart(texto);
        multiParte.addBodyPart(attachFiles(archivo1));
        multiParte.addBodyPart(attachFiles(archivo2));
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(de));
        message.addRecipient(Message.RecipientType.TO, new InternetAddress(para));
        message.setSubject(asunto);
        message.setContent(multiParte);
        return message;
    }

    /**
     * ADjunta los archivos a enviar
     * @param  archivo            archivo a adjuntar
     * @return                    archivo adjunto
     * @throws MessagingException [description]
     */
    private BodyPart attachFiles(String archivo) throws MessagingException {
        BodyPart adjunto = new MimeBodyPart();
        adjunto.setDataHandler(new DataHandler(new FileDataSource(removerExtension(archivo))));
        adjunto.setFileName(removerBandera(removeSlash(archivo)));
        return adjunto;
    }
    
    
    
    /**
     * Autentica nuestro usuario y contraseña para enviar el correo
     * @param  usu  correo que se quiere auteticar
     * @param  pass contraseña del correo que se quiere autenticar
     * @return      [description]
     */
    private Authenticator auth(String usu,String pass){
        return new MyAuthenticator(usu,pass);
    }
    /**
     * Obtiene el nombre del archivo
     * @param  archivo la ruta completa del archivo
     * @return         el nombre del archivo
     */
    private String removeSlash(String archivo) {
        return archivo.substring(archivo.lastIndexOf("/")+1);
    }
    /**
     * remueve la extension del archivo si es que tiene
     * @param  archivo nombre del archivo con o sin extension
     * @return         nombre del archivo sin extension
     */
    private String removerExtension(String archivo) {
        return archivo.endsWith(Constants.EXTENSION_FLAG) ? archivo.substring(0,archivo.length()-1) : archivo;
    }
    /**
     * remueve la bandere aregada al archivo para determinar si tiene o no extensión
     * @param  archivo nombre del archivo con bandera
     * @return         nombre del archivo sin bandera 
     */
    private String removerBandera(String archivo) {
        return archivo.endsWith(Constants.EXTENSION_FLAG) ? archivo.substring(0,archivo.length()-1) : archivo;
    }

    /**
     * Clase privada, su uso es exclusivo para la autenticacion del correo
     */
    private class MyAuthenticator extends javax.mail.Authenticator {
        private String username;
        private String password;
        
        /**
         * Constructor de la Clase que deriva de Authenticator, inicializa el usuario y la contraseña de la cuenta
         * @param usu Usuario del correo que se desea autenticar
         * @param pass Contraseña del usuario del correo
         */
        public MyAuthenticator(String usu, String pass) {
            username = usu;
            password = pass;
        }
        
        /**
         * Método heredado de la clase Authenticator crea la autenticacion para poder enviar el correo
         * @return La autenticación del del correo
         */
        protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(username, password);
        }
    }
    private static class SMTPAuthenticator extends javax.mail.Authenticator{
        String username;
        String password;
        
        private /* synthetic */ void $init$() {
            this.username = "";
            this.password = "";
        }
        
        public SMTPAuthenticator(final String sUser, final String sPass) {
            this.$init$();
            this.username = sUser;
            this.password = sPass;
        }
        
        public PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(this.username, this.password);
        }
    }
    private static String getPass() throws SQLException {
        String sRet = "";
        for (Iterator i = 
             HisInvoiceXMLDAO.getParameters("MAIL_PASSWORD").iterator(); 
             i.hasNext(); ) {
            sRet = (String)((HashMap)i.next()).get("VALUE");
        }
        return sRet;
    }
}
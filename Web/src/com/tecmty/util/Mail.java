package com.tecmty.util;

import javax.mail.PasswordAuthentication;
import javax.mail.MessagingException;
import javax.activation.DataSource;
import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Authenticator;
import javax.mail.Transport;
import javax.activation.CommandMap;
import javax.activation.MailcapCommandMap;
import javax.mail.Multipart;
import javax.mail.Message;
import javax.mail.Address;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.InternetAddress;
import javax.mail.Session;
import java.util.Properties;

public class Mail
{
    public static void main(final String[] args) throws Exception {
        final Mail smtpMailSender = new Mail();
        String sRes = "INCORRECTO";
        boolean correoEnviado = true;
        try {
            smtpMailSender.postMail(args[0], args[1], args[2], args[3], args[4], args[5], args[6], args[7], args[8]);
        }
        catch (Exception e) {
            sRes = sRes + " " + e.getMessage();
            correoEnviado = false;
        }
        if (correoEnviado) {
            sRes = "CORRECTO";
        }
        System.out.println("Resultado: " + sRes);
    }
    
    public void postMail(final String sFromUser, final String sToUser, final String sPass, final String sSubject, String sMessage, final String sFile1, final String sFile2, final String sHost, final String sPort) throws Exception {
        final boolean debug = false;
        final Properties props = new Properties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.host", sHost);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.port", sPort);
        props.put("mail.smtp.starttls.enable", "true");
        final Authenticator auth = new SMTPAuthenticator(sFromUser, sPass);
        final Session session = Session.getDefaultInstance(props, auth);
        session.setDebug(debug);
        final InternetAddress addressFrom = new InternetAddress(sFromUser);
        final String[] sUsers = sToUser.split(",");
        final InternetAddress[] addressTo = new InternetAddress[sUsers.length];
        for (int i = 0; i < sUsers.length; ++i) {
            addressTo[i] = new InternetAddress(sUsers[i]);
        }
        final BodyPart texto = new MimeBodyPart();
        sMessage = replaceChar(sMessage);
        sMessage = sMessage.replaceAll("_", " ");
        texto.setContent(sMessage, "text/plain");
        final MimeMultipart multiParte = new MimeMultipart();
        multiParte.addBodyPart(texto);
        if (sFile1 != null && !sFile1.equals("") && !sFile1.equals("x")) {
            multiParte.addBodyPart(this.attachFiles(sFile1));
        }
        if (sFile2 != null && !sFile2.equals("") && !sFile2.equals("x")) {
            multiParte.addBodyPart(this.attachFiles(sFile2));
        }
        final MimeMessage mMessage = new MimeMessage(session);
        mMessage.setFrom(addressFrom);
        mMessage.setRecipients(Message.RecipientType.TO, addressTo);
        mMessage.setSubject(sSubject.replaceAll("_", " "));
        mMessage.setContent(multiParte);
        final MailcapCommandMap mc = (MailcapCommandMap)CommandMap.getDefaultCommandMap();
        mc.addMailcap("text/html;; x-java-content-handler=com.sun.mail.handlers.text_html");
        mc.addMailcap("text/xml;; x-java-content-handler=com.sun.mail.handlers.text_xml");
        mc.addMailcap("text/plain;; x-java-content-handler=com.sun.mail.handlers.text_plain");
        mc.addMailcap("multipart/*;; x-java-content-handler=com.sun.mail.handlers.multipart_mixed");
        mc.addMailcap("message/rfc822;; x-java-content-handler=com.sun.mail.handlers.message_rfc822");
        CommandMap.setDefaultCommandMap(mc);
        Transport.send(mMessage);
    }
    
    private BodyPart attachFiles(final String archivo) throws MessagingException {
        final BodyPart adjunto = new MimeBodyPart();
        adjunto.setDataHandler(new DataHandler(new FileDataSource(this.removerExtension(archivo))));
        adjunto.setFileName(this.removerBandera(this.removeSlash(archivo)));
        return adjunto;
    }
    
    private String removerBandera(final String archivo) {
        return archivo.endsWith("1") ? archivo.substring(0, archivo.length() - 1) : archivo;
    }
    
    private static String replaceChar(final String source) {
        String sRet = "";
        for (int i = 0; i < source.length(); ++i) {
            char cTmp = source.charAt(i);
            if (source.charAt(i) == '+') {
                cTmp = '\r';
                sRet += String.valueOf(cTmp);
                cTmp = '\n';
            }
            sRet += String.valueOf(cTmp);
        }
        return sRet;
    }
    
    private String removeSlash(final String archivo) {
        return archivo.substring(archivo.lastIndexOf("/") + 1);
    }
    
    private String removerExtension(final String archivo) {
        return archivo.endsWith("1") ? archivo.substring(0, archivo.length() - 1) : archivo.substring(0, archivo.length() - 3);
    }
    
    private class SMTPAuthenticator extends Authenticator
    {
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
}

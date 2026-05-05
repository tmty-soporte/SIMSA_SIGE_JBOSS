package com.tecmty.util;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.mngr.ConstantsMngr;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.cert.X509Certificate;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.commons.ssl.PKCS8Key;

import sun.misc.BASE64Encoder;


public class GenerateDigitalSeal {
    private static Log log = LogFactory.getLog(GenerateDigitalSeal.class);
    public GenerateDigitalSeal() {
    
    }
    
    public static String getDigitalSeal(String sCadenaOriginal, String pathKey, String clave, String pathKeyCert){
        String sDigitalSeal="";
        try{
            FileInputStream in = new FileInputStream(pathKey);
            byte[] clavePrivada = getBytes(in);
            PKCS8Key pkcs8 = new PKCS8Key(clavePrivada, clave.toCharArray());
            PrivateKey privateKey = pkcs8.getPrivateKey();
            Signature rsa = Signature.getInstance("MD5withRSA");
            rsa.initSign(privateKey);
            rsa.update(sCadenaOriginal.getBytes("UTF-8"));
            BASE64Encoder b64 = new BASE64Encoder();
            sDigitalSeal = (b64.encode(rsa.sign()));
            
            /*FileInputStream in = new FileInputStream(pathKey);
            byte[] clavePrivada = getBytes(in);
            PKCS8Key pkcs8 = new PKCS8Key(clavePrivada, clave.toCharArray());
            PrivateKey privateKey = pkcs8.getPrivateKey();
            Signature rsa = Signature.getInstance("MD5withRSA");
            rsa.initSign(privateKey);
            rsa.update(sCadenaOriginal.getBytes("UTF-8"));
            byte[] cadenaFirmada = rsa.sign();
            sDigitalSeal = new String(Base64.encodeBase64(cadenaFirmada));
            BASE64Encoder b64 = new BASE64Encoder();
            sDigitalSeal = (b64.encode(rsa.sign()));
            String cert=getCertificado(pathKeyCert); 
            System.out.println("cert->"+cert+"<-");*/
            
        }catch( UnsupportedEncodingException e){
           System.out.println("Unsupported character set");
        }
        catch (InvalidKeyException e) {
            System.out.println("ERROR----->"+e);
        }
        catch (IOException e) {
            System.out.println("ERROR----->"+e);
        }
        catch (GeneralSecurityException e) {
          System.out.println("ERROR----->"+e);
        }
        return sDigitalSeal;
    }
    
    public static String EncodeMD5RSA(String cadena_original, String clave_privada, String cert_publico, HashMap hmParamGen)throws SQLException, FileNotFoundException, Exception{
        Process p;
        FileInputStream fin = null;
        String sRes = "";
        
        try {
            fin = new FileInputStream (cert_publico);
            //Se obtiene la ruta del .jar GetSello.jar
            //String sCommand = ConstantsMngr.getGeneralParameter(Constants.JAVA_EXE_JAR_SELLO);//AQUI SERIA EL JAR GetSello regresa el sello digital.
            //C:/Program Files/Java/jdk1.8.0_181/bin/java.exe -jar /sigg/GetSello.jar
            //C:\Users\TecnoMty09\Desktop\sigg
            String test = System.getenv("JAVA_HOME");
            String sCommand = test + "\\bin\\java.exe -jar C:\\Users\\TecnoMty09\\Desktop\\sigg\\GetSello.jar ";
            //String sCommand = "C:\\Program Files\\Java\\jdk.1.8.0_211\\bin\\java.exe -jar C:\\Users\\TecnoMty09\\Desktop\\sigg\\GetSello.jar ";
            //Cannot run program "C:\Program": CreateProcess error=2, El sistema no puede encontrar el archivo especificado
            /*String sCadena = cadena_original.replaceAll(" ", "_esp_");
            //Se va formando la cadena con el comando que se ejecutara para
            sCommand += " "+ "\""+ sCadena +"\""+ " "+ "\""+ clave_privada +"\""+ " "+ "\""+ cert_publico+"\"";*/
            // función para reemplazar carácteres 
            String sCadena = ReplaceChar(cadena_original);
            
            
            //Se va formando la cadena con el comando que se ejecutara para
            sCommand += " "+  sCadena + " "+ clave_privada + " " + cert_publico;
            log.debug(sCommand);
            p = Runtime.getRuntime().exec(sCommand);                 
            //Funcion que mata el  proceso en un tiempo determinado(timeout)
            p.waitFor();
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = reader.readLine();
            sRes += line;
            while (line != null) {
                line = reader.readLine();
                if(line != null)
                sRes += line;
            }
            if(sRes.startsWith("ERROR")){
                throw new Exception(sRes.toString());
            }
        }catch (Exception e){
            //System.err.println("Error: problema fue encontrado durante la codificacion.");
            log.error("Error en digestión de cadena: " + e.getMessage());
            throw e;
        }
        finally {
            try {
                fin.close();
            }
            catch(Exception ex) {
                log.error("Error al cerrar archivo en digestión de cadena: " + ex.getMessage());
                throw ex;
            }
        }
        log.debug("Cadena Digerida " + sRes);
        return sRes;
    }
    
    public static String EncodeMD5RSAInCode(String cadena_original, String clave_privada, String cert_publico, HashMap hmParamGen)throws Exception{
            FileInputStream fin = null;
            String selloDigital="";
            try
            {
                fin = new FileInputStream (cert_publico);
                    
                PKCS8Key pkcs8 = new PKCS8Key(fin, clave_privada.toCharArray());
                    
                //obtiene clave privada
                java.security.PrivateKey pk = pkcs8.getPrivateKey(); 
    
                //to md5 & rsa
                //Signature firma = Signature.getInstance(getDigestionEncryption());
                Signature firma = Signature.getInstance( (String)hmParamGen.get( Constants.DIGESTION_ENCRYPTION ) );
                firma.initSign(pk); 
                
                //pasamos firma original
                firma.update(cadena_original.getBytes("UTF-8")); 
                
                //cadena encriptada
                byte[] cadenaFirmada = firma.sign(); 
    
                //sello digital
                
                selloDigital = new String(Base64.encodeBase64(cadenaFirmada)); 
        
            }
            catch(Exception e){
                log.debug("Error: problema fue encontrado durante la codificacion: " + e.getMessage());
                throw e;
            }
            finally {
                try {
                        fin.close();
                }
                catch(Exception ex) {
                    throw new SQLException("Error al cerrar la lectura del certificado: " + ex.getMessage());
                }
            }
            return selloDigital;
    }
    
    public static byte[] getBytes(InputStream is) {
        int totalBytes = 1024;
        byte[] buffer = null;
        try {
            buffer = new byte[totalBytes];
            is.read(buffer, 0, totalBytes);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return buffer;
    }
    
    public static String getCertificado(String cer_file){
    String certDigital = null;
    X509Certificate cert = null;
    FileInputStream fis = null;
    ByteArrayInputStream bais = null;
    try {                          
         fis = new FileInputStream(cer_file);                          
         byte value[] = new byte[fis.available()];
         fis.read(value);
         bais = new ByteArrayInputStream(value);
         java.security.cert.CertificateFactory cf = java.security.cert.CertificateFactory.getInstance("X.509");
         cert = (X509Certificate)cf.generateCertificate(bais);
         certDigital = new String(Base64.encodeBase64(cert.getEncoded()));
        }catch (FileNotFoundException e) {
            System.err.println ("Error: el archivo '" + cer_file + "' no fue encontrado. ");
            e.printStackTrace();
        }
        catch(Exception e){
        System.err.println("Error: problema al leer el certificado publico.");
        e.printStackTrace();
        }                  
        finally {
            try {
                fis.close();
                bais.close();
            }
        catch(Exception ex){
        }                  
        }
        return certDigital;
    }
    
    public static String[] getCertificadoInfo(String cer_file) throws Exception{
        String sRet [] = {"","",""};
        String certDigital = null;
        String IssuerName = null;
        String serialNumber = null;
        X509Certificate cert = null;
        FileInputStream fis = null;
        ByteArrayInputStream bais = null;
        try {                          
            fis = new FileInputStream(cer_file);                          
            byte value[] = new byte[fis.available()];
            fis.read(value);
            bais = new ByteArrayInputStream(value);
            java.security.cert.CertificateFactory cf = java.security.cert.CertificateFactory.getInstance("X.509");
            cert = (X509Certificate)cf.generateCertificate(bais);
            serialNumber = String.valueOf(cert.getSerialNumber());
            IssuerName = cert.getIssuerX500Principal().getName("RFC1779");
            certDigital = new String(Base64.encodeBase64(cert.getEncoded()));
            sRet[0] = certDigital;
            sRet[1] = IssuerName;
            sRet[2] = serialNumber;
        }catch (FileNotFoundException e) {
            throw new Exception ("Error: el archivo '" + cer_file + "' no fue encontrado. ");
        }
        catch(Exception e){
            throw new Exception ("Error: problema al leer el certificado publico.");
        }                  
        finally {
            try {
                fis.close();
                bais.close();
            }
                catch(Exception ex){
            }                  
        }
        return sRet;
    }
    
    private static final String GET_DIGESTION_ENCRYPTION = 
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";

    private static String getDigestionEncryption() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.DIGESTION_ENCRYPTION));
        List lTmp = 
            DataAccessObject.select(GET_DIGESTION_ENCRYPTION, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }
    /**
     * Función que reemplaza caracteres en la cadena original
    **/
    public static String ReplaceChar(String cadena_original) {
        String sCadena_Original = "";
        sCadena_Original = cadena_original;
        sCadena_Original = sCadena_Original.replaceAll(" ", "_esp_");
        sCadena_Original = sCadena_Original.replaceAll("&", "_amp_");
        sCadena_Original = sCadena_Original.replaceAll("Ä", "_ADIE_");
        sCadena_Original = sCadena_Original.replaceAll("ä", "_adie_");
        sCadena_Original = sCadena_Original.replaceAll("Ë", "_EDIE_");
        sCadena_Original = sCadena_Original.replaceAll("ë", "_edie_");
        sCadena_Original = sCadena_Original.replaceAll("Ï", "_IDIE_");
        sCadena_Original = sCadena_Original.replaceAll("ï", "_idie_");
        sCadena_Original = sCadena_Original.replaceAll("Ö", "_ODIE_");
        sCadena_Original = sCadena_Original.replaceAll("ö", "_odie_");
        sCadena_Original = sCadena_Original.replaceAll("Ü", "_UDIE_");
        sCadena_Original = sCadena_Original.replaceAll("ü", "_udie_");
        sCadena_Original = sCadena_Original.replaceAll("Ñ", "_ENE_");
        sCadena_Original = sCadena_Original.replaceAll("ñ", "_ene_");
        sCadena_Original = sCadena_Original.replaceAll("-", "_gui_");
        sCadena_Original = sCadena_Original.replaceAll("á", "_aacento_");
        sCadena_Original = sCadena_Original.replaceAll("Á", "_AACENTO_");
        sCadena_Original = sCadena_Original.replaceAll("é", "_eacento_");
        sCadena_Original = sCadena_Original.replaceAll("É", "_EACENTO_");
        sCadena_Original = sCadena_Original.replaceAll("í", "_iacento_");
        sCadena_Original = sCadena_Original.replaceAll("Í", "_IACENTO_");
        sCadena_Original = sCadena_Original.replaceAll("ó", "_oacento_");
        sCadena_Original = sCadena_Original.replaceAll("Ó", "_OACENTO_");
        sCadena_Original = sCadena_Original.replaceAll("ú", "_uacento_");
        sCadena_Original = sCadena_Original.replaceAll("Ú", "_UACENTO_");
        
        
        return sCadena_Original;
        
    }
}

package com.tecmty.util;

import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.regex.Pattern;
import javax.naming.*;
import javax.naming.directory.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Esta clase sirve para verificar si existe o no un correo,
 * por medio de la sintaxis y el dominio
 */
public class CheckEmail {
    /**
     * Expresion Regular del correo
     */
    private static final Pattern rfc2822 = Pattern.compile(
        "^[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?$"
);
    private static Log log = LogFactory.getLog(CheckEmail.class);
    /**
     * usuario del correo
     */
    private String username;
    /**
     * host del correo
     */
    private String host;
    /**
     * correo
     */
    private String email;
    /**
     * bandera utilizada para saber si hubo error
     * al separar usuario y host
     */
    private boolean error;
    /**
     * Constructor de la clase recibe el email de parámetro
     * @param email correo del usuario
     */
    public CheckEmail(String email){
        this.email=email;
        extraerDatos();
    }
    /**
     * Checa el email del objeto por numeroso métodos
     * @return Regresa un true o un false dependiendo si esiste o no el correo
     */
    public boolean checkEmail() {
        log.debug("Checando correo: " + email);
        if(getEmail().length() == 0){
            log.debug("Error la cadena es nula:" + email);
            return false;
        }
        log.debug("Checando si tiene usuario y host: " + email);
        if(error){
            log.debug("Error al checar usuario y dominio: " + email);
            return false;
        }
        log.debug("Comprobando si coincide con el patrón: " + email);
        if(!rfc2822.matcher(email).matches()){
            log.debug("Error no coincide el correo: " + email);
            return false;
        }            
        log.debug("Checando Servidor a: " + host);
        try {
            return checkServer();
        }
        catch( NamingException e ) {
            log.debug("Error al checar el servidor: " + host);
            return false;
        }
    }
    
    /**
     * Checa si existe el host al que se va a enviar el correo
     * @return Regresa un booleano para saber si exsite o no el Host
     * @throws NamingException Retorna un error si no se puede conectar al servidor
     */
    private boolean checkServer() throws NamingException {
        Hashtable env = new Hashtable();
        env.put("java.naming.factory.initial",
                "com.sun.jndi.dns.DnsContextFactory");
        DirContext ictx = new InitialDirContext( env );
        Attributes attrs = 
           ictx.getAttributes( host, new String[] { "MX" });
        Attribute attr = attrs.get( "MX" );
        if( attr == null ){
            log.debug("No existe el servidor: " + host);
            return false;
        }
        log.debug("Se encontro el servidor: " + host);
        return true;
    }
    /**
     * @return el usuario del correo
     */
    public String getUsername(){
        return username;
    }
    
    /**
     * Extrae el usuario y el dominio del correo
     */
    private void extraerDatos() {
        StringTokenizer tokens = new StringTokenizer(email,"@");
        error=true;
        log.debug("Separando usuario y dominio a: " + email);
        if(tokens.countTokens()==2){
            username=tokens.nextToken();
            host=tokens.nextToken();
            error=false;
        }
    }

    /**
     * @return el host del correo
     */
    public String getHost() {
        return host;
    }

    /**
     * @return el email
     */
    public String getEmail() {
        return email;
    }
}
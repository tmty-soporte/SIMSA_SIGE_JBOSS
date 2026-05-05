package com.tecmty.mngr;

import com.tecmty.SCAException;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.util.Correo;

import java.io.File;

import java.util.ArrayList;
import java.util.Iterator;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class MailSenderMngr {
    private int _limite;
    private int _cuantos;
    private ArrayList _correos;
    private ArrayList _correosFallidos;
    private Correo _de;
    private String correoFrom;
    private String pass;
    private String host;
    private String port;
    private int _cuantosCorreosEnvieEnUnaHora;
    
    private static Log log = LogFactory.getLog(MailSenderMngr.class);
    
    public MailSenderMngr(){
    }
    
    public MailSenderMngr(ArrayList correos, int cuantos, Correo de, int enviados) {
        _limite = de.getServidor().getLimite();
        _cuantos = cuantos;
        _correos = correos;
        correoFrom=de.getCorreo();
        pass=de.getPass();
        host=de.getServidor().getHost();
        port=de.getServidor().getPort();
        _cuantosCorreosEnvieEnUnaHora = enviados;
        _correosFallidos = new ArrayList();
    }
    
    public int getLimite() {
        return _limite;
    }
    
    public int getCorreosEnUnaHora() {
        return _cuantosCorreosEnvieEnUnaHora;
    }

    public void setLimite(int limite) {
        _limite = limite;
    }
    
    public ArrayList getFallidos() {
        return _correosFallidos;
    }

    public int getCuantos() {
        return _cuantos;
    }

    public ArrayList getCorreos() {
        return _correos;
    }

    public Correo getDe() {
        return _de;
    }
    
    public boolean puedoEnviar(){
        return (_limite >= _cuantosCorreosEnvieEnUnaHora);
    }
    
    private int cuantosPuedoEnviar(){
        return _limite - _cuantosCorreosEnvieEnUnaHora;
    }
    
    public int cuantosEnviare(){
        if(cuantosPuedoEnviar() >= _cuantos)
            return _cuantos;
        else
            return cuantosPuedoEnviar();
    }
    
    public int Enviar(){
        int j = cuantosEnviare();
        long timeoutemail = FacturacionMngr.getTimeSeconds();
        for(int i = 0; j > i; i++){
            Correo correo = (Correo) _correos.get(i);
            String sTmp="";
            for(Iterator k=correo.getCorreos().iterator();k.hasNext();){
                String checkEmail =(String)k.next();
                sTmp+=checkEmail+",";
            }
            sTmp = sTmp.substring(0, sTmp.length() - 1);
            if(!chequeoDeCorreo(sTmp,correo.getAsunto(),correo.getCuerpo(),correo.getArchivos(), timeoutemail)){
                log.debug("Se cambia el status a false : " + sTmp);
                correo.setStatus(false);
                _correos.set(i,correo);
                log.debug("Se agrega a correos fallidos : " + sTmp);
                try {
                    HisInvoiceXMLDAO.updateStatus(correo.getId(),"F");
                } catch (SCAException e) {
                    log.error(e.getMessage());
                }
                _correosFallidos.add(correo);
            }else{
                log.debug("Se cambia el status a true : " + sTmp);
                correo.setStatus(true);
                try {
                    HisInvoiceXMLDAO.updateStatus(correo.getId(),"E");
                } catch (SCAException e) {
                     log.error(e.getMessage());
                }
                _correos.set(i,correo);
            }
        }
        if(_correosFallidos.size() == 0 && cuantosEnviare() == _correos.size())
            return 0;
        else{
            if(cuantosEnviare() < _correos.size())
                return 1;
            else
                return 2;
        }
    }
    private boolean chequeoDeCorreo(String correo, String asunto, String cuerpo,
                                    ArrayList archivos, long timeout){
        log.debug("Se comprueba si el correo puede enviarse: " + correo);
        if(existenArchivos(archivos)){
            try{
                FacturacionMngr.sendMail(correoFrom, correo, pass, asunto, 
                                             cuerpo, archivos.get(0).toString(),archivos.get(1).toString(), host, 
                                             port, timeout);
                    return true;
            }
            catch(Exception e){
                return false;
            }
        }
        return false;
    }

    private boolean existenArchivos(ArrayList archivos) {
        for(Iterator i = archivos.iterator(); i.hasNext(); ){
            String fileName = (String)i.next();
            fileName=fileName.endsWith("1")?fileName.substring(0,fileName.length()-1):fileName;
            log.debug("Se comprueba si existe el archivo: " + fileName);
            File archivo = new File(fileName);
            if(!archivo.exists()){
                log.debug("No existe el archivo: " + fileName);
                return false;
            }
        }
        log.debug("Si existen los archivos");
        return true;
    }
}

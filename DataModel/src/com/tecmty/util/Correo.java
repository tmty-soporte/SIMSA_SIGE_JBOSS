package com.tecmty.util;

import java.util.ArrayList;

public class Correo {
    private String _correo;
    private ArrayList _correos;
    private String _cuerpo;
    private String _id;
    private boolean _status;
    private ArrayList _archivos;
    private String _password;
    private String _asunto;
    private ServidorCorreos _servidor;
    
    public Correo(String id, String correo,String asunto,String cuerpo,ArrayList archivos) {
        _id = id;
        _status=false;
        _correo = correo;
        _cuerpo = cuerpo;
        _archivos = archivos;
        _asunto = asunto;
    }
    
    public Correo(String id, ArrayList correos,String asunto,String cuerpo,ArrayList archivos) {
        _id = id;
        _status=false;
        _correos = correos;
        _cuerpo = cuerpo;
        _archivos = archivos;
        _asunto = asunto;
    }
    
    public Correo(String correo,String asunto,String cuerpo,ArrayList archivos) {
        _correo = correo;
        _status=false;
        _cuerpo = cuerpo;
        _archivos = archivos;
        _asunto = asunto;
    }
    
    public Correo(String correo,String pass,String host,String port,String tipo,int limite){
        _correo = correo;
        _password = pass;
        _status=false;
        _servidor=new ServidorCorreos(host,port,tipo,limite);
    }
    
    public Correo(String correo){
        _correo = correo;
        _status=false;
    }
    public String getCorreo() {
        return _correo;
    }

    public String getCuerpo() {
        return _cuerpo;
    }
    
    public String getPass() {
        return _password;
    }
    
    public boolean getStatus() {
        return _status;
    }
    
    public void setStatus(boolean status) {
        _status = status;
    }
    
    public ArrayList getCorreos(){
        return _correos;
    }
    
    public String getAsunto() {
        return _asunto;
    }
    
    public String getId() {
        return _id;
    }

    public void setCuerpo(String cuerpo) {
        _cuerpo = cuerpo;
    }

    public ArrayList getArchivos() {
        return _archivos;
    }
    
    public ServidorCorreos getServidor() {
        return _servidor;
    }

    public void setArchivos(ArrayList archivos) {
        _archivos = archivos;
    }
}

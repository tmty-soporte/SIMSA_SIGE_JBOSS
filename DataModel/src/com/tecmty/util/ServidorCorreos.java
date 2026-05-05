package com.tecmty.util;

public class ServidorCorreos {
    private String _host;
    private String _port;
    private String _tipo;
    private int _limite;
    public ServidorCorreos(String host, String port, String tipo,int limite) {
        _host = host;
        _port = port;
        _tipo = tipo;
        _limite = limite;
    }

    public String getHost() {
        return _host;
    }

    public String getPort() {
        return _port;
    }

    public String getTipo() {
        return _tipo;
    }

    public void setTipo(String tipo) {
        _tipo = tipo;
    }
    
    public int getLimite() {
        return _limite;
    }
}

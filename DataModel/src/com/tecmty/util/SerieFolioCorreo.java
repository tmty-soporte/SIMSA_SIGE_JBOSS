package com.tecmty.util;

public class SerieFolioCorreo {
    private String _serie;
    private String _folio;
    private String _correo;
    private String _nombre;
    public SerieFolioCorreo(String serie,String folio,String correo) {
        _serie = serie;
        _folio = folio;
        _correo = correo;
    }

    public String getSerie() {
        return _serie;
    }

    public void setSerie(String serie) {
        _serie = serie;
    }

    public String getFolio() {
        return _folio;
    }

    public void setFolio(String folio) {
        _folio = folio;
    }

    public String getCorreo() {
        return _correo;
    }

    public void setCorreo(String correo) {
        _correo = correo;
    }

    public String getNombre() {
        return _nombre;
    }

    public void setNombre(String nombre) {
        _nombre = nombre;
    }
}

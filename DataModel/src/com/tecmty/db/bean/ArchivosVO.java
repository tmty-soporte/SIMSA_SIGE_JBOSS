package com.tecmty.db.bean;

public class ArchivosVO {
    private String nombreArchivo;
    private String estadoArchivo;
    private String numRegistros;
    private String lecturista;
    private String subSec;
    private String folder;
    private String archivoCorrecto;
    private String sinCapturar;
    private int index;


    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setEstadoArchivo(String estadoArchivo) {
        this.estadoArchivo = estadoArchivo;
    }

    public String getEstadoArchivo() {
        return estadoArchivo;
    }

    public void setNumRegistros(String numregistros) {
        this.numRegistros = numregistros;
    }

    public String getNumRegistros() {
        return numRegistros;
    }

    public void setLecturista(String lecturista) {
        this.lecturista = lecturista;
    }

    public String getLecturista() {
        return lecturista;
    }

    public void setSubSec(String subSec) {
        this.subSec = subSec;
    }

    public String getSubSec() {
        return subSec;
    }

    public void setFolder(String folder) {
        this.folder = folder;
    }

    public String getFolder() {
        return folder;
    }

    public void setArchivoCorrecto(String archivoCorrecto) {
        this.archivoCorrecto = archivoCorrecto;
    }

    public String getArchivoCorrecto() {
        return archivoCorrecto;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public int getIndex() {
        return index;
    }

    public void setSinCapturar(String sinCapturar) {
        this.sinCapturar = sinCapturar;
    }

    public String getSinCapturar() {
        return sinCapturar;
    }
}

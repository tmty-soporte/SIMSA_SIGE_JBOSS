package com.tecmty.db.bean;

public class GeneraPacialidadDO {
    private String descripcion;
    private long estatus;


    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setEstatus(int estatus) {
        this.estatus = estatus;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public long getEstatus() {
        return this.estatus;
    }
}
